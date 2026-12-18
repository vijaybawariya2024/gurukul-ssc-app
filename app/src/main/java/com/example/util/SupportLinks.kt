package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.data.model.SubscriptionPlanConfig

/**
 * Official Gurukul E-Learning Razorpay Payment Link & WhatsApp Support links (+91 9307686043).
 */
object SupportLinks {
    const val RAZORPAY_PAYMENT_LINK = SubscriptionPlanConfig.RAZORPAY_PAYMENT_LINK
    const val SUPPORT_PHONE_DISPLAY = "+91 9307686043"
    const val WHATSAPP_SUPPORT_URL =
        "https://wa.me/919307686043?text=Hello%20Gurukul%20E-Learning%2C%20I%20need%20support%20for%20the%20SSC%20Exam%20app."
    const val WHATSAPP_FEEDBACK_URL =
        "https://wa.me/919307686043?text=Namaste%20Gurukul%20E-Learning!%20App%20Feedback%3A%20"

    fun buildRazorpayPaymentUrl(
        studentName: String,
        mobileNumber: String,
        email: String
    ): String = SubscriptionPlanConfig.buildRazorpayPaymentUrl(
        fullName = studentName,
        mobileNumber = mobileNumber,
        email = email
    )

    fun openRazorpayPaymentLink(
        context: Context,
        studentName: String,
        mobileNumber: String,
        email: String
    ): Boolean = openUrl(
        context = context,
        url = buildRazorpayPaymentUrl(
            studentName = studentName,
            mobileNumber = mobileNumber,
            email = email
        )
    )

    fun buildActivationHelpWhatsAppUrl(
        studentName: String,
        mobileNumber: String,
        email: String
    ): String = SubscriptionPlanConfig.buildActivationHelpWhatsAppUrl(
        fullName = studentName,
        mobileNumber = mobileNumber,
        email = email
    )

    fun openActivationHelpWhatsApp(
        context: Context,
        studentName: String,
        mobileNumber: String,
        email: String
    ): Boolean = openUrl(
        context = context,
        url = buildActivationHelpWhatsAppUrl(
            studentName = studentName,
            mobileNumber = mobileNumber,
            email = email
        )
    )

    fun openWhatsAppSupport(context: Context): Boolean = openUrl(context, WHATSAPP_SUPPORT_URL)

    fun openWhatsAppFeedback(context: Context): Boolean = openUrl(context, WHATSAPP_FEEDBACK_URL)

    private fun openUrl(context: Context, url: String): Boolean {
        return runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }
}
