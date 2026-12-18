package com.example.data.model

import androidx.annotation.Keep

enum class Medium(
    val code: String,
    val nativeTitle: String,
    val englishName: String,
    val scriptTag: String
) {
    MARATHI(
        code = "MARATHI",
        nativeTitle = "मराठी माध्यम",
        englishName = "Marathi",
        scriptTag = "म"
    ),
    HINDI(
        code = "HINDI",
        nativeTitle = "हिंदी माध्यम",
        englishName = "Hindi",
        scriptTag = "हिं"
    ),
    ENGLISH(
        code = "ENGLISH",
        nativeTitle = "English Medium",
        englishName = "English",
        scriptTag = "En"
    );

    companion object {
        fun fromCode(raw: String?): Medium =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: MARATHI
    }
}

enum class ExamMode {
    OBJECTIVE_MCQ,
    BOARD_PATTERN
}

enum class ExamTier(
    val code: String,
    val questionCount: Int,
    val maxMarks: Double,
    val marksPerQuestion: Double,
    val durationMinutes: Int,
    val requiresPro: Boolean,
    val mode: ExamMode = ExamMode.OBJECTIVE_MCQ
) {
    CHAPTER_WISE(
        code = "CHAPTER_WISE",
        questionCount = 25,
        maxMarks = 25.0,
        marksPerQuestion = 1.0,
        durationMinutes = 30,
        requiresPro = true,
        mode = ExamMode.OBJECTIVE_MCQ
    ),
    MOCK_10(
        code = "MOCK_10",
        questionCount = 20,
        maxMarks = 10.0,
        marksPerQuestion = 0.5,
        durationMinutes = 20,
        requiresPro = false,
        mode = ExamMode.OBJECTIVE_MCQ
    ),
    FULL_50(
        code = "FULL_50",
        questionCount = 50,
        maxMarks = 50.0,
        marksPerQuestion = 1.0,
        durationMinutes = 60,
        requiresPro = true,
        mode = ExamMode.OBJECTIVE_MCQ
    ),
    MEGA_100(
        code = "MEGA_100",
        questionCount = 100,
        maxMarks = 100.0,
        marksPerQuestion = 1.0,
        durationMinutes = 120,
        requiresPro = true,
        mode = ExamMode.OBJECTIVE_MCQ
    ),
    BOARD_CHAPTER(
        code = "BOARD_CHAPTER",
        questionCount = 10,
        maxMarks = 25.0,
        marksPerQuestion = 2.5,
        durationMinutes = 45,
        requiresPro = true,
        mode = ExamMode.BOARD_PATTERN
    ),
    BOARD_40(
        code = "BOARD_40",
        questionCount = 17,
        maxMarks = 40.0,
        marksPerQuestion = 2.35,
        durationMinutes = 120,
        requiresPro = false,
        mode = ExamMode.BOARD_PATTERN
    ),
    BOARD_80(
        code = "BOARD_80",
        questionCount = 21,
        maxMarks = 80.0,
        marksPerQuestion = 3.81,
        durationMinutes = 180,
        requiresPro = false,
        mode = ExamMode.BOARD_PATTERN
    ),
    BOARD_50(
        code = "BOARD_50",
        questionCount = 20,
        maxMarks = 50.0,
        marksPerQuestion = 2.5,
        durationMinutes = 90,
        requiresPro = true,
        mode = ExamMode.BOARD_PATTERN
    ),
    BOARD_100(
        code = "BOARD_100",
        questionCount = 38,
        maxMarks = 100.0,
        marksPerQuestion = 2.63,
        durationMinutes = 180,
        requiresPro = true,
        mode = ExamMode.BOARD_PATTERN
    );

    companion object {
        fun fromCode(raw: String?): ExamTier =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: MOCK_10
    }
}

data class LocalizedText(
    val marathi: String,
    val hindi: String,
    val english: String
) {
    fun get(medium: Medium): String = when (medium) {
        Medium.MARATHI -> marathi
        Medium.HINDI -> hindi
        Medium.ENGLISH -> english
    }
}

data class ChapterDef(
    val id: String,
    val number: Int,
    val sectionLabel: LocalizedText? = null,
    val title: LocalizedText
)

enum class SubjectCategory {
    MATH, SCIENCE, SOCIAL, LANGUAGE
}

data class SubjectDef(
    val id: String,
    val code: String,
    val category: SubjectCategory,
    val name: LocalizedText,
    val subtitle: LocalizedText,
    val textbookLabel: LocalizedText,
    val chapters: List<ChapterDef>,
    val forcedLanguage: Medium? = null
) {
    /**
     * Language subjects always stay strictly in their own native language & script
     * regardless of which home Medium is active. Non-language subjects follow selectedMedium.
     */
    fun contentMedium(selectedMedium: Medium): Medium = forcedLanguage ?: selectedMedium

    fun officialBoardTier(): ExamTier =
        if (category == SubjectCategory.LANGUAGE) ExamTier.BOARD_80 else ExamTier.BOARD_40
}

/**
 * Matches both compact Objective MCQ JSON and detailed Board Pattern Model Solution JSON:
 * questionId, medium, subject, chapter, questionText, options (4), correctIndex (0..3),
 * explanation, marks, sectionLabel, detailedSolution
 */
data class McqQuestion(
    val questionId: Int,
    val medium: String,
    val subject: String,
    val chapter: String,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val marks: Int = 2,
    val sectionLabel: String = "",
    val detailedSolution: String = ""
)

enum class QuestionSource {
    GEMINI_AI,
    CACHED_AI,
    OFFLINE_PREVIEW,
    OFFLINE_FALLBACK
}

object SubscriptionPlanConfig {
    const val RAZORPAY_PAYMENT_LINK: String = "https://rzp.io/rzp/ru89xsM9"
    const val PLAN_FREE: String = "FREE"
    const val PLAN_PRO_599: String = "PRO_599"
    const val ORIGINAL_PRICE_INR: Int = 2500
    const val OFFER_PRICE_INR: Int = 599
    const val VALIDITY_DAYS: Int = 180
    const val VALIDITY_MONTHS: Int = 6
    const val VALIDITY_MILLIS: Long = VALIDITY_DAYS.toLong() * 24L * 60L * 60L * 1000L

    fun calculateExpiryMillis(activatedAtMillis: Long): Long = activatedAtMillis + VALIDITY_MILLIS

    fun normalizeIndianMobile10(raw: String): String {
        val digits = raw.filter { it.isDigit() }
        return if (digits.length >= 10) digits.takeLast(10) else digits
    }

    fun buildRazorpayPaymentUrl(
        fullName: String,
        mobileNumber: String,
        email: String
    ): String {
        fun encodeParam(value: String): String =
            java.net.URLEncoder.encode(value.trim(), "UTF-8").replace("+", "%20")

        val cleanEmail = InputSanitizer.sanitizeSingleLine(email, 160).lowercase()
        val cleanMobile = normalizeIndianMobile10(mobileNumber)
        val cleanName = InputSanitizer.sanitizeSingleLine(fullName, 100)
        return "$RAZORPAY_PAYMENT_LINK?email=${encodeParam(cleanEmail)}&phone=${encodeParam(cleanMobile)}&name=${encodeParam(cleanName)}"
    }

    val STATIC_VALID_ACTIVATION_CODES: Set<String> = setOf(
        "GURUKUL599PRO",
        "SSC2026VIP"
    )

    enum class ActivationFailureReason {
        EMPTY_CODE,
        ALREADY_USED,
        INVALID_CODE
    }

    sealed interface ActivationCodeValidationResult {
        data class Valid(val canonicalCode: String) : ActivationCodeValidationResult
        data class Invalid(val reason: ActivationFailureReason) : ActivationCodeValidationResult
    }

    fun normalizeActivationCode(raw: String): String =
        raw.trim().uppercase()

    /**
     * Deterministic per-student 1-time verification code derived from registered email + mobile SHA-256 hash.
     * Format: GRK-XXXXXX
     */
    fun computeStudentVerificationCode(email: String, mobileNumber: String): String {
        val cleanEmail = email.trim().lowercase()
        val cleanMobile = normalizeIndianMobile10(mobileNumber)
        if (cleanEmail.isBlank() || cleanMobile.length != 10) return ""
        val seed = "GURUKUL_SSC_2026_PRO_KEY|$cleanEmail|$cleanMobile"
        val digest = java.security.MessageDigest.getInstance("SHA-256")
            .digest(seed.toByteArray(Charsets.UTF_8))
        val hex = digest.joinToString(separator = "") { b -> "%02X".format(b) }
        return "GRK-${hex.take(6)}"
    }

    fun validateActivationCode(
        rawCode: String,
        registeredEmail: String,
        registeredMobile: String,
        usedCodes: Set<String>
    ): ActivationCodeValidationResult {
        val normalized = normalizeActivationCode(rawCode)
        if (normalized.isEmpty()) {
            return ActivationCodeValidationResult.Invalid(ActivationFailureReason.EMPTY_CODE)
        }

        val normalizedUsed = usedCodes.map(::normalizeActivationCode).toSet()
        val studentCode = computeStudentVerificationCode(registeredEmail, registeredMobile)
        val studentCompact = studentCode.replace("-", "")

        val canonicalMatchedCode = when {
            normalized in STATIC_VALID_ACTIVATION_CODES -> normalized
            studentCode.isNotEmpty() && (normalized == studentCode || normalized == studentCompact) -> studentCode
            else -> null
        } ?: return ActivationCodeValidationResult.Invalid(ActivationFailureReason.INVALID_CODE)

        if (canonicalMatchedCode in normalizedUsed) {
            return ActivationCodeValidationResult.Invalid(ActivationFailureReason.ALREADY_USED)
        }

        return ActivationCodeValidationResult.Valid(canonicalMatchedCode)
    }

    fun buildActivationHelpWhatsAppUrl(
        fullName: String,
        mobileNumber: String,
        email: String
    ): String {
        val cleanName = InputSanitizer.sanitizeSingleLine(fullName, 100).ifBlank { "Student" }
        val cleanMobile = normalizeIndianMobile10(mobileNumber).ifBlank {
            InputSanitizer.sanitizeSingleLine(mobileNumber, 20)
        }
        val cleanEmail = InputSanitizer.sanitizeSingleLine(email, 160).lowercase()
        val message = "Namaste Gurukul E-Learning! I have paid ₹599 on Razorpay. " +
            "Please share my 6-Month Pro Activation Code. " +
            "Name: $cleanName, Mobile: $cleanMobile, Email: $cleanEmail"
        val encoded = java.net.URLEncoder.encode(message, "UTF-8").replace("+", "%20")
        return "https://wa.me/919307686043?text=$encoded"
    }

    fun formatExpiryDate(expiresAtMillis: Long): String {
        if (expiresAtMillis <= 0L) return "$VALIDITY_MONTHS Months ($VALIDITY_DAYS Days)"
        return java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.ENGLISH)
            .format(java.util.Date(expiresAtMillis))
    }

    fun isSubscriptionActive(
        proUnlocked: Boolean,
        expiresAtMillis: Long,
        nowMillis: Long = System.currentTimeMillis()
    ): Boolean {
        if (!proUnlocked) return false
        return expiresAtMillis > 0L && nowMillis <= expiresAtMillis
    }

    fun remainingDays(
        expiresAtMillis: Long,
        nowMillis: Long = System.currentTimeMillis()
    ): Int {
        if (expiresAtMillis <= nowMillis) return 0
        val diff = expiresAtMillis - nowMillis
        val dayMs = 24L * 60L * 60L * 1000L
        return ((diff + dayMs - 1L) / dayMs).toInt().coerceIn(0, VALIDITY_DAYS)
    }
}

@Keep
data class UserProfile(
    val userId: String = "",
    val displayName: String = "",
    val fullName: String = "",
    val city: String = "",
    val mobileNumber: String = "",
    val email: String = "",
    val activeSessionId: String = "",
    val registrationCompleted: Boolean = false,
    val preferredMedium: String = Medium.MARATHI.code,
    val proUnlocked: Boolean = false,
    val planName: String = SubscriptionPlanConfig.PLAN_FREE,
    val proActivatedAtMillis: Long = 0L,
    val proExpiresAtMillis: Long = 0L,
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L
)

object InputSanitizer {
    private val controlCharRegex = Regex("[\\u0000-\\u001F\\u007F]")
    private val htmlTagRegex = Regex("<[^>]*>")
    private val dangerousPatterns = listOf(
        "<script",
        "</script",
        "javascript:",
        "vbscript:",
        "data:text/html",
        "onerror=",
        "onload=",
        "onclick=",
        "<iframe",
        "<img",
        "<svg",
        "{{",
        "}}",
        "\${"
    )

    fun containsDangerousPattern(raw: String): Boolean {
        if (raw.any { it == '<' || it == '>' || it == '\u0000' }) return true
        val lower = raw.lowercase()
        return dangerousPatterns.any { it in lower }
    }

    fun sanitizeSingleLine(raw: String, maxLength: Int = 120): String {
        var cleaned = raw
            .replace(controlCharRegex, "")
            .replace(htmlTagRegex, "")
            .replace("<", "")
            .replace(">", "")
        val lower = cleaned.lowercase()
        if (lower.contains("javascript:") || lower.contains("vbscript:") || lower.contains("data:text/html")) {
            cleaned = cleaned
                .replace(Regex("javascript:", RegexOption.IGNORE_CASE), "")
                .replace(Regex("vbscript:", RegexOption.IGNORE_CASE), "")
                .replace(Regex("data:text/html", RegexOption.IGNORE_CASE), "")
        }
        return cleaned.trim().take(maxLength)
    }
}

object StudentRegistrationValidator {
    private val indianMobileRegex = Regex("^[6-9][0-9]{9}$")
    private val emailRegex = Regex("^[^@\\s<>\"'`;]+@[^@\\s<>\"'`;]+\\.[^@\\s<>\"'`;]+$")

    fun isValidFullName(name: String): Boolean {
        val trimmed = name.trim()
        return trimmed.length in 2..100 &&
            !InputSanitizer.containsDangerousPattern(trimmed)
    }

    fun isValidCity(city: String): Boolean {
        val trimmed = city.trim()
        return trimmed.length in 2..100 &&
            !InputSanitizer.containsDangerousPattern(trimmed)
    }

    fun isValidIndianMobile(mobile: String): Boolean = indianMobileRegex.matches(mobile.trim())

    fun isValidEmail(email: String): Boolean {
        val trimmed = email.trim()
        return trimmed.length in 5..160 &&
            !InputSanitizer.containsDangerousPattern(trimmed) &&
            emailRegex.matches(trimmed)
    }

    fun isAllValid(fullName: String, city: String, mobileNumber: String, email: String): Boolean =
        isValidFullName(fullName) &&
            isValidCity(city) &&
            isValidIndianMobile(mobileNumber) &&
            isValidEmail(email)
}

@Keep
data class ExamAttempt(
    val id: String = "",
    val userId: String = "",
    val medium: String = Medium.MARATHI.code,
    val subjectId: String = "",
    val subjectName: String = "",
    val chapterId: String = "",
    val chapterName: String = "",
    val examType: String = ExamTier.MOCK_10.code,
    val totalQuestions: Long = 0L,
    val answeredCount: Long = 0L,
    val correctCount: Long = 0L,
    val scoreObtained: Double = 0.0,
    val maxMarks: Double = 10.0,
    val accuracyPercent: Double = 0.0,
    val durationSeconds: Long = 0L,
    val weakChapters: List<String> = emptyList(),
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

data class WeakChapterInsight(
    val chapterName: String,
    val subjectId: String,
    val subjectName: String,
    val missCount: Int
)

data class ProgressAnalytics(
    val totalTests: Int = 0,
    val averageAccuracy: Double = 0.0,
    val bestPercentage: Double = 0.0,
    val totalQuestionsSolved: Int = 0,
    val weakChapters: List<WeakChapterInsight> = emptyList(),
    val recentAccuracies: List<Double> = emptyList()
)
