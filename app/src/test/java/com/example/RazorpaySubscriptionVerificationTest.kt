package com.example

import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.SubscriptionPlanConfig
import com.example.util.SupportLinks
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RazorpaySubscriptionVerificationTest {

    @Test
    fun razorpayPaymentLink_andActivationHelpWhatsAppUrl_areExactAndEncoded() {
        assertEquals("https://rzp.io/rzp/ru89xsM9", SubscriptionPlanConfig.RAZORPAY_PAYMENT_LINK)
        assertEquals("https://rzp.io/rzp/ru89xsM9", SupportLinks.RAZORPAY_PAYMENT_LINK)

        val url = SubscriptionPlanConfig.buildRazorpayPaymentUrl(
            fullName = "Aarav Deshmukh",
            mobileNumber = "+91 98765 43210",
            email = " Aarav.Deshmukh@Example.COM "
        )
        assertEquals(
            "https://rzp.io/rzp/ru89xsM9?email=aarav.deshmukh%40example.com&phone=9876543210&name=Aarav%20Deshmukh",
            url
        )

        val helpUrl = SupportLinks.buildActivationHelpWhatsAppUrl(
            studentName = "Aarav Deshmukh",
            mobileNumber = "+91 98765 43210",
            email = "Aarav.Deshmukh@Example.COM"
        )
        assertTrue(helpUrl.startsWith("https://wa.me/919307686043?text="))
        val decoded = java.net.URLDecoder.decode(helpUrl.substringAfter("?text="), "UTF-8")
        assertTrue(decoded.contains("Name: Aarav Deshmukh"))
        assertTrue(decoded.contains("Mobile: 9876543210"))
        assertTrue(decoded.contains("Email: aarav.deshmukh@example.com"))
    }

    @Test
    fun activationCodeValidator_rejectsEmptyInvalidOtherStudentAndReusedCodes() {
        val email = "aarav.patil@example.com"
        val mobile = "9876543210"

        // Empty / blank code -> rejected
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid(
                SubscriptionPlanConfig.ActivationFailureReason.EMPTY_CODE
            ),
            SubscriptionPlanConfig.validateActivationCode("   ", email, mobile, emptySet())
        )

        // Random / guessed code -> rejected
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid(
                SubscriptionPlanConfig.ActivationFailureReason.INVALID_CODE
            ),
            SubscriptionPlanConfig.validateActivationCode("FREEPRO999", email, mobile, emptySet())
        )

        // Another student's per-student code -> rejected
        val otherStudentCode = SubscriptionPlanConfig.computeStudentVerificationCode(
            "other@example.com",
            "9123456789"
        )
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid(
                SubscriptionPlanConfig.ActivationFailureReason.INVALID_CODE
            ),
            SubscriptionPlanConfig.validateActivationCode(otherStudentCode, email, mobile, emptySet())
        )

        // Valid static code succeeds once, then rejects reuse (1-time code)
        val firstPromo = SubscriptionPlanConfig.validateActivationCode(
            "  gurukul599pro  ",
            email,
            mobile,
            emptySet()
        )
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Valid("GURUKUL599PRO"),
            firstPromo
        )
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid(
                SubscriptionPlanConfig.ActivationFailureReason.ALREADY_USED
            ),
            SubscriptionPlanConfig.validateActivationCode(
                "GURUKUL599PRO",
                email,
                mobile,
                setOf("GURUKUL599PRO")
            )
        )
    }

    @Test
    fun activationCodeValidator_supportsPerStudentHashAndStaticVipCodes() {
        val email = "priya.kulkarni@example.com"
        val mobile = "9307686043"

        val studentCode = SubscriptionPlanConfig.computeStudentVerificationCode(email, mobile)
        assertTrue(studentCode.startsWith("GRK-"))
        assertEquals(10, studentCode.length)
        assertNotEquals(
            studentCode,
            SubscriptionPlanConfig.computeStudentVerificationCode("different@example.com", mobile)
        )

        // Exact & lowercase/no-hyphen forms match canonical per-student code
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Valid(studentCode),
            SubscriptionPlanConfig.validateActivationCode(studentCode.lowercase(), email, mobile, emptySet())
        )
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Valid(studentCode),
            SubscriptionPlanConfig.validateActivationCode(studentCode.replace("-", ""), email, mobile, emptySet())
        )

        // Reusing per-student code after consumption is blocked
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid(
                SubscriptionPlanConfig.ActivationFailureReason.ALREADY_USED
            ),
            SubscriptionPlanConfig.validateActivationCode(studentCode, email, mobile, setOf(studentCode))
        )

        // Second valid code SSC2026VIP works when unused
        assertEquals(
            SubscriptionPlanConfig.ActivationCodeValidationResult.Valid("SSC2026VIP"),
            SubscriptionPlanConfig.validateActivationCode("ssc2026vip", email, mobile, emptySet())
        )
    }

    @Test
    fun localizedStrings_includeActivationFlowStringsAcrossAllMediums() {
        val expectedNote =
            "UPI, GPay, PhonePe, Card, NetBanking, or parents'/friend's UPI ID से पेमेंट करें। पेमेंट पूरा होने के बाद नीचे दिए गए Activation Code से अपना 6-Month Pro Access तुरंत चालू करें।"
        for (medium in Medium.entries) {
            val s = LocalizedStrings.forMedium(medium)
            assertEquals("Pay ₹599 & Unlock Pro (6 Months)", s.activateProButton)
            assertEquals("Pay ₹599 & Unlock Pro (6 Months)", s.goToUpgradeButton)
            assertEquals(expectedNote, s.paymentInstructionsNote)
            assertEquals("Enter Activation Code", s.activationCodeLabel)
            assertEquals("Activate Pro Access", s.activateWithCodeButton)
            assertEquals("Get Activation Code / Help", s.getActivationCodeHelpLabel)
            assertEquals("Pro Active — Valid till 16 Jun 2027", s.proActiveValidTillFormat("16 Jun 2027"))
        }
    }
}
