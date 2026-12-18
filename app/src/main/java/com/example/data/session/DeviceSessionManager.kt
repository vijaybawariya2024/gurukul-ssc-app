package com.example.data.session

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.core.content.edit
import com.example.BuildConfig
import com.example.data.model.ExamAttempt
import com.example.data.model.InputSanitizer
import com.example.data.model.Medium
import com.example.data.model.StudentRegistrationValidator
import com.example.data.model.SubscriptionPlanConfig
import com.example.data.model.UserProfile
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import java.security.MessageDigest
import java.util.UUID
import javax.crypto.KeyGenerator
import javax.crypto.Mac
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec

data class PendingStudentRegistration(
    val fullName: String,
    val city: String,
    val mobileNumber: String,
    val email: String
)

data class LocalRegisteredSession(
    val accountKey: String,
    val fullName: String,
    val city: String,
    val mobileNumber: String,
    val email: String,
    val deviceSessionId: String,
    val preferredMedium: String,
    val proUnlocked: Boolean,
    val planName: String,
    val proActivatedAtMillis: Long = 0L,
    val proExpiresAtMillis: Long = 0L
) {
    fun toUserProfile(nowMillis: Long = System.currentTimeMillis()): UserProfile {
        val active = SubscriptionPlanConfig.isSubscriptionActive(proUnlocked, proExpiresAtMillis, nowMillis)
        return UserProfile(
            userId = accountKey,
            displayName = fullName,
            fullName = fullName,
            city = city,
            mobileNumber = mobileNumber,
            email = email,
            activeSessionId = deviceSessionId,
            registrationCompleted = true,
            preferredMedium = preferredMedium,
            proUnlocked = active,
            planName = if (active) SubscriptionPlanConfig.PLAN_PRO_599 else SubscriptionPlanConfig.PLAN_FREE,
            proActivatedAtMillis = if (active) proActivatedAtMillis else 0L,
            proExpiresAtMillis = if (active) proExpiresAtMillis else 0L
        )
    }
}

/**
 * Manages the per-device UUID (`deviceSessionId`), direct form-based student login state,
 * persistent student profile, subscription state, and local exam attempt history
 * bound to `(email, mobileNumber)` without requiring Google Sign-In.
 */
class DeviceSessionManager(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getOrCreateSessionId(): String {
        val existing = prefs.getString(KEY_SESSION_ID, null)?.trim().orEmpty()
        if (existing.isNotEmpty()) return existing
        val generated = UUID.randomUUID().toString()
        prefs.edit { putString(KEY_SESSION_ID, generated) }
        return generated
    }

    fun rotateSessionIdOnLogout(): String {
        val fresh = UUID.randomUUID().toString()
        prefs.edit {
            putString(KEY_SESSION_ID, fresh)
        }
        return fresh
    }

    /**
     * Direct form-based registration / login without Google Sign-In.
     * Generates/binds a fresh deviceSessionId (UUID), stores the student profile per accountKey,
     * marks `isAuthenticated = true`, and returns the active session immediately.
     */
    fun loginOrRegisterDirect(
        fullName: String,
        city: String,
        mobileNumber: String,
        email: String,
        medium: Medium
    ): LocalRegisteredSession {
        val cleanName = InputSanitizer.sanitizeSingleLine(fullName, 100)
        val cleanCity = InputSanitizer.sanitizeSingleLine(city, 100)
        val cleanMobile = mobileNumber.trim().filter { it.isDigit() }.take(10)
        val cleanEmail = InputSanitizer.sanitizeSingleLine(email, 160).lowercase()
        require(StudentRegistrationValidator.isAllValid(cleanName, cleanCity, cleanMobile, cleanEmail)) {
            "Invalid student registration details."
        }

        val accountKey = computeAccountKey(cleanEmail, cleanMobile)
        val sessionId = UUID.randomUUID().toString()

        // Preserve any prior active & verified 6-month (180-day) Pro subscription for this registered account on device
        val nowMillis = System.currentTimeMillis()
        val existing = readAccountProfileJson(accountKey)
        val rawPro = existing?.optBoolean("proUnlocked", false) ?: false
        val proActivatedAt = existing?.optLong("proActivatedAtMillis", 0L) ?: 0L
        val proExpiresAt = existing?.optLong("proExpiresAtMillis", 0L) ?: 0L
        val storedToken = existing?.optString("subscriptionToken", "").orEmpty()
        val verified = resolveVerifiedSubscriptionState(
            accountKey = accountKey,
            rawPro = rawPro,
            proActivatedAtMillis = proActivatedAt,
            proExpiresAtMillis = proExpiresAt,
            storedToken = storedToken,
            nowMillis = nowMillis
        )
        val existingPro = verified.proUnlocked
        val existingPlan = verified.planName
        val finalActivatedAt = verified.activatedAtMillis
        val finalExpiresAt = verified.expiresAtMillis
        val finalToken = verified.subscriptionToken
        val preferredMedium = medium.code

        val profileObj = JSONObject().apply {
            put("accountKey", accountKey)
            put("fullName", cleanName)
            put("city", cleanCity)
            put("mobileNumber", cleanMobile)
            put("email", cleanEmail)
            put("deviceSessionId", sessionId)
            put("preferredMedium", preferredMedium)
            put("proUnlocked", existingPro)
            put("planName", existingPlan)
            put("proActivatedAtMillis", finalActivatedAt)
            put("proExpiresAtMillis", finalExpiresAt)
            put("subscriptionToken", finalToken)
        }

        prefs.edit {
            putBoolean(KEY_IS_AUTHENTICATED, true)
            putString(KEY_ACTIVE_ACCOUNT_KEY, accountKey)
            putString(KEY_SESSION_ID, sessionId)
            putString("$KEY_ACCOUNT_PREFIX$accountKey", profileObj.toString())
            remove(KEY_FULL_NAME)
            remove(KEY_CITY)
            remove(KEY_MOBILE)
            remove(KEY_EMAIL)
        }

        return LocalRegisteredSession(
            accountKey = accountKey,
            fullName = cleanName,
            city = cleanCity,
            mobileNumber = cleanMobile,
            email = cleanEmail,
            deviceSessionId = sessionId,
            preferredMedium = preferredMedium,
            proUnlocked = existingPro,
            planName = existingPlan,
            proActivatedAtMillis = finalActivatedAt,
            proExpiresAtMillis = finalExpiresAt
        )
    }

    fun getActiveAuthenticatedSession(nowMillis: Long = System.currentTimeMillis()): LocalRegisteredSession? {
        if (!prefs.getBoolean(KEY_IS_AUTHENTICATED, false)) return null
        val accountKey = prefs.getString(KEY_ACTIVE_ACCOUNT_KEY, null)?.trim().orEmpty()
        if (accountKey.isEmpty()) return null
        val obj = readAccountProfileJson(accountKey) ?: return null
        val fullName = obj.optString("fullName").trim()
        val city = obj.optString("city").trim()
        val mobile = obj.optString("mobileNumber").trim()
        val email = obj.optString("email").trim()
        if (!StudentRegistrationValidator.isAllValid(fullName, city, mobile, email)) return null
        val sessionId = obj.optString("deviceSessionId").ifBlank { getOrCreateSessionId() }

        val rawPro = obj.optBoolean("proUnlocked", false)
        val proActivatedAt = obj.optLong("proActivatedAtMillis", 0L)
        val proExpiresAt = obj.optLong("proExpiresAtMillis", 0L)
        val storedToken = obj.optString("subscriptionToken", "")
        val verified = resolveVerifiedSubscriptionState(
            accountKey = accountKey,
            rawPro = rawPro,
            proActivatedAtMillis = proActivatedAt,
            proExpiresAtMillis = proExpiresAt,
            storedToken = storedToken,
            nowMillis = nowMillis
        )

        val proUnlocked = verified.proUnlocked
        val planName = verified.planName
        val finalActivatedAt = verified.activatedAtMillis
        val finalExpiresAt = verified.expiresAtMillis
        val expectedToken = verified.subscriptionToken

        if (rawPro != proUnlocked ||
            obj.optString("planName") != planName ||
            obj.optString("subscriptionToken", "") != expectedToken
        ) {
            obj.put("proUnlocked", proUnlocked)
            obj.put("planName", planName)
            obj.put("proActivatedAtMillis", finalActivatedAt)
            obj.put("proExpiresAtMillis", finalExpiresAt)
            obj.put("subscriptionToken", expectedToken)
            prefs.edit { putString("$KEY_ACCOUNT_PREFIX$accountKey", obj.toString()) }
        }

        val preferredMedium = obj.optString("preferredMedium", Medium.MARATHI.code)
        return LocalRegisteredSession(
            accountKey = accountKey,
            fullName = fullName,
            city = city,
            mobileNumber = mobile,
            email = email,
            deviceSessionId = sessionId,
            preferredMedium = preferredMedium,
            proUnlocked = proUnlocked,
            planName = planName,
            proActivatedAtMillis = finalActivatedAt,
            proExpiresAtMillis = finalExpiresAt
        )
    }

    fun updateLocalMedium(accountKey: String, medium: Medium): LocalRegisteredSession? {
        val obj = readAccountProfileJson(accountKey) ?: return null
        obj.put("preferredMedium", medium.code)
        prefs.edit { putString("$KEY_ACCOUNT_PREFIX$accountKey", obj.toString()) }
        return getActiveAuthenticatedSession()
    }

    sealed interface ActivationCodeRedemptionResult {
        data class Success(val session: LocalRegisteredSession) : ActivationCodeRedemptionResult
        data class Failure(val reason: SubscriptionPlanConfig.ActivationFailureReason) : ActivationCodeRedemptionResult
    }

    fun getUsedActivationCodes(): Set<String> {
        val raw = prefs.getString(KEY_USED_ACTIVATION_CODES, null).orEmpty()
        if (raw.isBlank()) return emptySet()
        return runCatching {
            val arr = JSONArray(raw)
            buildSet {
                for (i in 0 until arr.length()) {
                    val code = SubscriptionPlanConfig.normalizeActivationCode(arr.optString(i))
                    if (code.isNotEmpty()) add(code)
                }
            }
        }.getOrDefault(emptySet())
    }

    private fun recordUsedActivationCode(canonicalCode: String) {
        val updated = (getUsedActivationCodes() + SubscriptionPlanConfig.normalizeActivationCode(canonicalCode))
            .sorted()
        val arr = JSONArray()
        updated.forEach { arr.put(it) }
        prefs.edit { putString(KEY_USED_ACTIVATION_CODES, arr.toString()) }
    }

    fun redeemActivationCode(
        accountKey: String,
        rawCode: String,
        nowMillis: Long = System.currentTimeMillis()
    ): ActivationCodeRedemptionResult {
        val obj = readAccountProfileJson(accountKey)
            ?: return ActivationCodeRedemptionResult.Failure(SubscriptionPlanConfig.ActivationFailureReason.INVALID_CODE)
        val email = obj.optString("email").trim()
        val mobile = obj.optString("mobileNumber").trim()

        val validation = SubscriptionPlanConfig.validateActivationCode(
            rawCode = rawCode,
            registeredEmail = email,
            registeredMobile = mobile,
            usedCodes = getUsedActivationCodes()
        )
        if (validation is SubscriptionPlanConfig.ActivationCodeValidationResult.Invalid) {
            return ActivationCodeRedemptionResult.Failure(validation.reason)
        }

        val canonicalCode = (validation as SubscriptionPlanConfig.ActivationCodeValidationResult.Valid).canonicalCode
        recordUsedActivationCode(canonicalCode)

        val expiresAt = SubscriptionPlanConfig.calculateExpiryMillis(nowMillis)
        val planName = SubscriptionPlanConfig.PLAN_PRO_599
        val token = SubscriptionTokenSigner.sign(accountKey, planName, nowMillis, expiresAt, true)

        obj.put("proUnlocked", true)
        obj.put("planName", planName)
        obj.put("proActivatedAtMillis", nowMillis)
        obj.put("proExpiresAtMillis", expiresAt)
        obj.put("subscriptionToken", token)
        prefs.edit { putString("$KEY_ACCOUNT_PREFIX$accountKey", obj.toString()) }

        val updatedSession = getActiveAuthenticatedSession(nowMillis)
            ?: return ActivationCodeRedemptionResult.Failure(SubscriptionPlanConfig.ActivationFailureReason.INVALID_CODE)
        return ActivationCodeRedemptionResult.Success(updatedSession)
    }

    fun getLocalExamAttempts(accountKey: String): List<ExamAttempt> {
        val raw = prefs.getString("$KEY_ATTEMPTS_PREFIX$accountKey", null).orEmpty()
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val weakArr = obj.optJSONArray("weakChapters")
                    val weakList = buildList {
                        if (weakArr != null) {
                            for (j in 0 until weakArr.length()) {
                                val item = weakArr.optString(j).trim()
                                if (item.isNotEmpty()) add(item)
                            }
                        }
                    }
                    val createdMillis = obj.optLong("createdAtMillis", System.currentTimeMillis())
                    val updatedMillis = obj.optLong("updatedAtMillis", createdMillis)
                    add(
                        ExamAttempt(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", accountKey),
                            medium = obj.optString("medium", Medium.MARATHI.code),
                            subjectId = obj.optString("subjectId"),
                            subjectName = obj.optString("subjectName"),
                            chapterId = obj.optString("chapterId"),
                            chapterName = obj.optString("chapterName"),
                            examType = obj.optString("examType"),
                            totalQuestions = obj.optLong("totalQuestions", 0L),
                            answeredCount = obj.optLong("answeredCount", 0L),
                            correctCount = obj.optLong("correctCount", 0L),
                            scoreObtained = obj.optDouble("scoreObtained", 0.0),
                            maxMarks = obj.optDouble("maxMarks", 10.0),
                            accuracyPercent = obj.optDouble("accuracyPercent", 0.0),
                            durationSeconds = obj.optLong("durationSeconds", 0L),
                            weakChapters = weakList,
                            createdAtMillis = createdMillis,
                            updatedAtMillis = updatedMillis
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveLocalExamAttempt(accountKey: String, attempt: ExamAttempt): List<ExamAttempt> {
        val current = getLocalExamAttempts(accountKey).toMutableList()
        val withId = if (attempt.id.isBlank()) {
            attempt.copy(id = UUID.randomUUID().toString())
        } else {
            attempt
        }
        current.add(0, withId)
        persistLocalAttempts(accountKey, current.take(100))
        return getLocalExamAttempts(accountKey)
    }

    fun deleteLocalExamAttempt(accountKey: String, attemptId: String): List<ExamAttempt> {
        val filtered = getLocalExamAttempts(accountKey).filterNot { it.id == attemptId }
        persistLocalAttempts(accountKey, filtered)
        return filtered
    }

    fun logoutDirect(): String {
        val fresh = UUID.randomUUID().toString()
        prefs.edit {
            putBoolean(KEY_IS_AUTHENTICATED, false)
            remove(KEY_ACTIVE_ACCOUNT_KEY)
            putString(KEY_SESSION_ID, fresh)
            remove(KEY_FULL_NAME)
            remove(KEY_CITY)
            remove(KEY_MOBILE)
            remove(KEY_EMAIL)
        }
        return fresh
    }

    fun savePendingRegistration(
        fullName: String,
        city: String,
        mobileNumber: String,
        email: String
    ) {
        prefs.edit {
            putString(KEY_FULL_NAME, fullName.trim())
            putString(KEY_CITY, city.trim())
            putString(KEY_MOBILE, mobileNumber.trim())
            putString(KEY_EMAIL, email.trim().lowercase())
        }
    }

    fun getPendingRegistration(): PendingStudentRegistration? {
        val fullName = prefs.getString(KEY_FULL_NAME, null)?.trim().orEmpty()
        val city = prefs.getString(KEY_CITY, null)?.trim().orEmpty()
        val mobile = prefs.getString(KEY_MOBILE, null)?.trim().orEmpty()
        val email = prefs.getString(KEY_EMAIL, null)?.trim().orEmpty()
        if (fullName.isEmpty() || city.isEmpty() || mobile.isEmpty() || email.isEmpty()) {
            return null
        }
        return PendingStudentRegistration(
            fullName = fullName,
            city = city,
            mobileNumber = mobile,
            email = email
        )
    }

    fun clearPendingRegistration() {
        prefs.edit {
            remove(KEY_FULL_NAME)
            remove(KEY_CITY)
            remove(KEY_MOBILE)
            remove(KEY_EMAIL)
        }
    }

    private fun readAccountProfileJson(accountKey: String): JSONObject? {
        val raw = prefs.getString("$KEY_ACCOUNT_PREFIX$accountKey", null) ?: return null
        return runCatching { JSONObject(raw) }.getOrNull()
    }

    private fun persistLocalAttempts(accountKey: String, attempts: List<ExamAttempt>) {
        val arr = JSONArray()
        attempts.forEach { a ->
            val obj = JSONObject().apply {
                put("id", a.id)
                put("userId", a.userId)
                put("medium", a.medium)
                put("subjectId", a.subjectId)
                put("subjectName", a.subjectName)
                put("chapterId", a.chapterId)
                put("chapterName", a.chapterName)
                put("examType", a.examType)
                put("totalQuestions", a.totalQuestions)
                put("answeredCount", a.answeredCount)
                put("correctCount", a.correctCount)
                put("scoreObtained", a.scoreObtained)
                put("maxMarks", a.maxMarks)
                put("accuracyPercent", a.accuracyPercent)
                put("durationSeconds", a.durationSeconds)
                put("createdAtMillis", a.createdAtMillis)
                put("updatedAtMillis", a.updatedAtMillis)
                put("weakChapters", JSONArray(a.weakChapters))
            }
            arr.put(obj)
        }
        prefs.edit { putString("$KEY_ATTEMPTS_PREFIX$accountKey", arr.toString()) }
    }

    companion object {
        private const val PREFS_NAME = "gurukul_device_session_prefs"
        private const val KEY_IS_AUTHENTICATED = "is_authenticated"
        private const val KEY_ACTIVE_ACCOUNT_KEY = "active_account_key"
        private const val KEY_ACCOUNT_PREFIX = "account_profile_"
        private const val KEY_ATTEMPTS_PREFIX = "account_attempts_"
        private const val KEY_USED_ACTIVATION_CODES = "used_activation_codes"
        private const val KEY_SESSION_ID = "device_session_id"
        private const val KEY_FULL_NAME = "pending_full_name"
        private const val KEY_CITY = "pending_city"
        private const val KEY_MOBILE = "pending_mobile"
        private const val KEY_EMAIL = "pending_email"

        /**
         * Produces a deterministic 64-char SHA-256 hex document key from `email + "|" + mobileNumber`.
         * Used as the stable student account ID and Firestore `/deviceLocks/{accountKey}` ID.
         */
        fun computeAccountKey(email: String, mobileNumber: String): String {
            val normalized = "${email.trim().lowercase()}|${mobileNumber.trim()}"
            val digest = MessageDigest.getInstance("SHA-256").digest(normalized.toByteArray(Charsets.UTF_8))
            return digest.joinToString(separator = "") { byte -> "%02x".format(byte) }
        }

        data class VerifiedSubscriptionState(
            val proUnlocked: Boolean,
            val planName: String,
            val activatedAtMillis: Long,
            val expiresAtMillis: Long,
            val subscriptionToken: String
        )

        fun resolveVerifiedSubscriptionState(
            accountKey: String,
            rawPro: Boolean,
            proActivatedAtMillis: Long,
            proExpiresAtMillis: Long,
            storedToken: String,
            nowMillis: Long = System.currentTimeMillis()
        ): VerifiedSubscriptionState {
            val tokenValid = rawPro && proExpiresAtMillis > 0L && SubscriptionTokenSigner.verify(
                accountKey = accountKey,
                planName = SubscriptionPlanConfig.PLAN_PRO_599,
                activatedAtMillis = proActivatedAtMillis,
                expiresAtMillis = proExpiresAtMillis,
                proUnlocked = true,
                token = storedToken
            )
            val isActive = tokenValid && SubscriptionPlanConfig.isSubscriptionActive(true, proExpiresAtMillis, nowMillis)
            return if (isActive) {
                VerifiedSubscriptionState(
                    proUnlocked = true,
                    planName = SubscriptionPlanConfig.PLAN_PRO_599,
                    activatedAtMillis = proActivatedAtMillis,
                    expiresAtMillis = proExpiresAtMillis,
                    subscriptionToken = storedToken
                )
            } else {
                VerifiedSubscriptionState(
                    proUnlocked = false,
                    planName = SubscriptionPlanConfig.PLAN_FREE,
                    activatedAtMillis = 0L,
                    expiresAtMillis = 0L,
                    subscriptionToken = ""
                )
            }
        }
    }
}

/**
 * Generates and verifies tamper-evident HMAC-SHA256 subscription tokens using Android KeyStore
 * (with a deterministic HMAC-SHA256 fallback in local JVM unit-test environments).
 */
object SubscriptionTokenSigner {
    private const val ANDROID_KEYSTORE = "AndroidKeyStore"
    private const val KEY_ALIAS = "gurukul_sub_hmac_v1"
    private const val HMAC_ALGORITHM = "HmacSHA256"

    fun sign(
        accountKey: String,
        planName: String,
        activatedAtMillis: Long,
        expiresAtMillis: Long,
        proUnlocked: Boolean
    ): String {
        val payload = "$accountKey|$planName|$activatedAtMillis|$expiresAtMillis|$proUnlocked"
        val key = resolveSecretKey()
        val mac = Mac.getInstance(HMAC_ALGORITHM).apply { init(key) }
        val signature = mac.doFinal(payload.toByteArray(Charsets.UTF_8))
        return signature.joinToString(separator = "") { b -> "%02x".format(b) }
    }

    fun verify(
        accountKey: String,
        planName: String,
        activatedAtMillis: Long,
        expiresAtMillis: Long,
        proUnlocked: Boolean,
        token: String
    ): Boolean {
        if (token.length != 64 || !token.all { it in '0'..'9' || it in 'a'..'f' }) return false
        val expected = sign(accountKey, planName, activatedAtMillis, expiresAtMillis, proUnlocked)
        return MessageDigest.isEqual(
            expected.toByteArray(Charsets.UTF_8),
            token.toByteArray(Charsets.UTF_8)
        )
    }

    private fun resolveSecretKey(): SecretKey {
        val keystoreKey = runCatching {
            val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }
            val existing = (keyStore.getEntry(KEY_ALIAS, null) as? KeyStore.SecretKeyEntry)?.secretKey
            if (existing != null) {
                existing
            } else {
                val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_HMAC_SHA256, ANDROID_KEYSTORE)
                val spec = KeyGenParameterSpec.Builder(
                    KEY_ALIAS,
                    KeyProperties.PURPOSE_SIGN or KeyProperties.PURPOSE_VERIFY
                ).build()
                generator.init(spec)
                generator.generateKey()
            }
        }.getOrNull()

        if (keystoreKey != null) return keystoreKey

        // Fallback for local JVM unit tests where AndroidKeyStore provider is absent
        val seedBytes = MessageDigest.getInstance("SHA-256")
            .digest("${BuildConfig.APPLICATION_ID}|gurukul_sub_hmac_v1".toByteArray(Charsets.UTF_8))
        return SecretKeySpec(seedBytes, HMAC_ALGORITHM)
    }
}
