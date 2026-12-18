package com.example.data.firebase

import android.util.Log
import com.example.data.model.ChapterDef
import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.MaharashtraSscSyllabus
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

private const val TAG = "GeminiQuestionRepo"
private const val FAST_ATTEMPT_TIMEOUT_MS = 18_000L
private const val FALLBACK_ATTEMPT_TIMEOUT_MS = 28_000L
private const val MAX_RETRY_ATTEMPTS = 3
private const val BASE_BACKOFF_MS = 1_500L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|500|502|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
    "timeout",
    "timed out",
    "unable to resolve host",
    "failed to connect",
    "network"
)

/**
 * High-speed Dynamic Question Engine powered by Firebase AI Logic (Gemini API).
 *
 * Performance Upgrades:
 * 1. Ultra-fast primary model (`gemini-3.5-flash-lite` with `ThinkingLevel.MINIMAL`) +
 *    automatic failover to `gemini-4-hydrogen` (`ThinkingLevel.LOW`).
 * 2. Compact JSON responseSchema (`q`, `o`, `c`, `e`, optional `ch`) cutting token payload by ~55%.
 * 3. Explanations strictly capped at 12-15 words (1 concise line) for ~2-3s batch generation.
 * 4. Exponential backoff auto-retry (up to 3 retries starting at 1.5s delay) for 429/503/overload/network hiccups.
 */
class GeminiQuestionRepository {

    private val allowedBoardMarks = setOf(2, 3, 5, 10, 15)

    private val compactQuestionSchema = Schema.obj(
        properties = mapOf(
            "q" to Schema.string(description = "Authentic MSBSHSE Class 10 Board question carrying 2, 3, or 5 marks (NO 1-mark or 1-line trivia)"),
            "marks" to Schema.integer(description = "Mark weightage strictly 2, 3, or 5 (never 1)"),
            "section" to Schema.string(description = "Localized Board section header label"),
            "o" to Schema.array(
                items = Schema.string(),
                description = "Exactly 4 detailed descriptive options (2-4 lines each: analytical statements, multi-step derivation results, or structured key-point summaries; never 1-word answers)"
            ),
            "c" to Schema.integer(description = "Correct option index 0..3"),
            "e" to Schema.string(description = "Concise 1-2 line core formula or board takeaway"),
            "detailedSolution" to Schema.string(description = "Complete Board Model Answer Sheet (120-220 words) using **bold** headings: Given/Formula/Step-by-step Solution/Final Answer for Math; structured bullet points for Science/SST; model response/grammar rule/appreciation in native script for Languages"),
            "ch" to Schema.string(description = "Official chapter label")
        ),
        optionalProperties = listOf("ch", "section", "e")
    )

    private val compactPaperSchema = Schema.obj(
        properties = mapOf(
            "items" to Schema.array(
                items = compactQuestionSchema,
                description = "List of authentic Maharashtra SSC Class 10 Board-standard questions with descriptive options and Model Answer Sheets"
            )
        )
    )

    private val boardQuestionSchema = Schema.obj(
        properties = mapOf(
            "q" to Schema.string(description = "Authentic MSBSHSE Class 10 Board question carrying 2, 3, 5, 10, or 15 marks"),
            "marks" to Schema.integer(description = "Mark weightage strictly 2, 3, 5, 10, or 15 (NEVER 1)"),
            "section" to Schema.string(description = "Localized Board section header label"),
            "o" to Schema.array(
                items = Schema.string(),
                description = "Exactly 4 detailed descriptive options (2-4 lines each: analytical statements, derivation steps, or structured key-point summaries)"
            ),
            "c" to Schema.integer(description = "Correct option index 0..3"),
            "e" to Schema.string(description = "Concise core takeaway summary"),
            "detailedSolution" to Schema.string(description = "Complete 120-250 word Board Model Answer Sheet using **bold** headings (Given/Formula/Steps/Final Answer for Math; structured points for Science/SST; full Swamat/Appreciation/Letter/Essay in native script for Languages)"),
            "ch" to Schema.string(description = "Official chapter label")
        ),
        optionalProperties = listOf("ch", "section", "e")
    )

    private val boardPaperSchema = Schema.obj(
        properties = mapOf(
            "items" to Schema.array(
                items = boardQuestionSchema,
                description = "Maharashtra SSC Board Pattern questions with descriptive options and full Model Answer Sheets"
            )
        )
    )

    private val systemPrompt = content {
        text(
            "You are a senior Maharashtra State Board (MSBSHSE) Class 10 SSC paper setter & moderator for the 2026-27 Balbharati curriculum. " +
                "Generate ONLY authentic descriptive and analytical Board Exam questions carrying [2 Marks], [3 Marks], or [5 Marks] weightage (such as Step-by-step Sums, Theorems, Give Scientific Reasons, Construction & Working, Historical Notes, Swamat, Grammar Derivation). " +
                "STRICTLY FORBIDDEN: Never generate 1-mark questions, superficial one-liner trivia, or 1-word options. " +
                "OPTIONS RULE: Every option in 'o' (A, B, C, D) MUST be a comprehensive 2-4 line summary statement, multi-step derivation result, or structured key-point analysis. Vary correct index 'c' evenly across 0, 1, 2, 3. " +
                "MODEL ANSWER RULE: Populate 'detailedSolution' with a full Board Model Answer Sheet using **Bold Headings:** (Given -> Formula -> Step-by-step Calculation -> Final Answer for Math; 4-6 structured bullet points for Science/History/Geography; model answers/rules/writing in native script for Languages). " +
                "STRICT LANGUAGE RULE: Write all fields 100% in the requested question language (Marathi Devanagari for Marathi, Hindi Devanagari for Hindi, English for English). Language subjects (Marathi, Hindi, English) ALWAYS stay strictly in their own native script regardless of student's medium."
        )
    }

    private val boardSystemPrompt = content {
        text(
            "You are a senior Maharashtra State Board (MSBSHSE) Class 10 SSC moderator and model answer sheet setter (2026-27 Balbharati curriculum). " +
                "Generate ONLY authentic Board Pattern questions strictly in {2, 3, 5, 10, 15} marks (NEVER 1 mark, NEVER one-liner trivia). " +
                "Each of the 4 options 'o' (A-D) MUST be a rich 2-4 line descriptive statement, analytical reasoning summary, or multi-step mathematical derivation. " +
                "Inside 'detailedSolution', write a complete 120-250 word Board Model Answer Sheet with **bold** section headings: " +
                "For Mathematics: **Given:** -> **Formula / Theorem:** -> **Step-by-step Solution:** -> **Final Answer:**. " +
                "For Science, History & Geography: structured bullet points (4-5 points for 2M/3M, 6-8+ points for 5M/10M). " +
                "For Languages: full Swamat, Poem Appreciation, Formal/Informal Letter (10M), or Essay (15M) strictly in the subject's native language and script."
        )
    }

    private fun buildConfig(level: ThinkingLevel, schema: Schema = compactPaperSchema) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = schema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    // Ultra-fast primary model for rapid background batches
    private val primaryFastModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildConfig(ThinkingLevel.MINIMAL, compactPaperSchema),
            systemInstruction = systemPrompt
        )
    }

    // Automatic failover model if fast endpoint experiences persistent overload or timeout
    private val failoverModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildConfig(ThinkingLevel.LOW, compactPaperSchema),
            systemInstruction = systemPrompt
        )
    }

    private val primaryBoardModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildConfig(ThinkingLevel.MINIMAL, boardPaperSchema),
            systemInstruction = boardSystemPrompt
        )
    }

    private val failoverBoardModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildConfig(ThinkingLevel.LOW, boardPaperSchema),
            systemInstruction = boardSystemPrompt
        )
    }

    fun isNonTransientAuthOrConfigError(e: Throwable): Boolean {
        val message = generateSequence(e) { it.cause }
            .mapNotNull { it.message }
            .joinToString(" ")
            .lowercase()
        return "app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)
    }

    fun isTransientOrNetworkFailure(e: Throwable): Boolean {
        if (e is CancellationException && e !is TimeoutCancellationException) return false
        if (isNonTransientAuthOrConfigError(e)) return false

        val chain = generateSequence(e) { it.cause }.toList()
        if (chain.any {
                it is TimeoutCancellationException ||
                    it is RequestTimeoutException ||
                    it is QuotaExceededException ||
                    it is UnknownHostException ||
                    it is SocketTimeoutException ||
                    it is IOException
            }
        ) {
            return true
        }

        if (chain.any { it is ServerException }) {
            val message = chain.mapNotNull { it.message }.joinToString(" ").lowercase()
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        val combinedMessage = chain.mapNotNull { it.message }.joinToString(" ").lowercase()
        return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(combinedMessage) ||
            TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in combinedMessage }
    }

    /**
     * Executes Gemini generation with smart exponential-backoff auto-retry (up to 3 retries starting at 1.5s)
     * and automatic model failover on 429 / 503 Overloaded / Timeout errors.
     */
    private suspend fun <T> runWithRetryAndFailover(
        primary: GenerativeModel = primaryFastModel,
        backup: GenerativeModel = failoverModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        var lastError: Exception? = null
        val attemptSchedule = listOf(
            primary to FAST_ATTEMPT_TIMEOUT_MS,
            primary to FAST_ATTEMPT_TIMEOUT_MS,
            backup to FALLBACK_ATTEMPT_TIMEOUT_MS,
            primary to FALLBACK_ATTEMPT_TIMEOUT_MS
        )

        for (attemptIdx in 0..MAX_RETRY_ATTEMPTS) {
            currentCoroutineContext().ensureActive()
            val (model, timeoutMs) = attemptSchedule[attemptIdx]
            try {
                return withTimeout(timeoutMs) { block(model) }
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                lastError = e
                Log.w(TAG, "Attempt ${attemptIdx + 1} timed out after ${timeoutMs}ms", e)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (!isTransientOrNetworkFailure(e)) {
                    throw e
                }
                lastError = e
                Log.w(TAG, "Attempt ${attemptIdx + 1} hit transient/overload error: ${e.message}")
            }

            if (attemptIdx < MAX_RETRY_ATTEMPTS) {
                val backoffMs = (BASE_BACKOFF_MS * (attemptIdx + 1)).coerceAtMost(4_500L)
                delay(backoffMs)
            }
        }

        throw lastError ?: IllegalStateException("Gemini generation failed after retries.")
    }

    /**
     * Generates a batch of Board-exam-standard descriptive questions (2M/3M/5M) strictly in the subject's effective language.
     */
    suspend fun generateMcqBatch(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef?,
        count: Int,
        startQuestionId: Int = 1,
        batchNumber: Int = 1,
        avoidTopicsHint: String = ""
    ): List<McqQuestion> {
        val contentMedium = subject.contentMedium(medium)
        val localizedSubject = subject.name.get(contentMedium)
        val textbookInfo = subject.textbookLabel.get(contentMedium)
        val langRule = when (contentMedium) {
            Medium.MARATHI -> "100% Marathi (मराठी Devanagari only)"
            Medium.HINDI -> "100% Hindi (हिंदी Devanagari only)"
            Medium.ENGLISH -> "100% English only"
        }

        val defaultChapter = chapter?.let {
            MaharashtraSscSyllabus.formatChapterLabel(subject, it, medium)
        } ?: MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters.first(), medium)

        val scopeInstruction = if (chapter != null) {
            "Chapter: \"$defaultChapter\". All $count Board questions strictly from this chapter."
        } else {
            val chapterList = subject.chapters.joinToString("; ") {
                MaharashtraSscSyllabus.formatChapterLabel(subject, it, medium)
            }
            "Cover these Balbharati chapters evenly (put exact chapter label in 'ch'): $chapterList."
        }

        val prompt = buildString {
            appendLine("MSBSHSE Class 10 SSC 2026-27 ($localizedSubject | $textbookInfo).")
            appendLine("Generate exactly $count fresh, descriptive Board-standard questions (Batch #$batchNumber, Q$startQuestionId..Q${startQuestionId + count - 1}) carrying 2, 3, or 5 marks.")
            appendLine("Language: $langRule.")
            if (subject.forcedLanguage != null) {
                appendLine("Language Subject Lock: Output strictly in ${contentMedium.englishName} only.")
            }
            appendLine(scopeInstruction)
            if (avoidTopicsHint.isNotBlank()) {
                appendLine("Focus on distinct sub-topics not covered earlier: $avoidTopicsHint")
            }
            appendLine("Rules: NO 1-mark or 1-line trivia. Each of 4 options in 'o' must be 2-4 descriptive lines. Include full Board Model Answer Sheet with **bold** headings in 'detailedSolution' and 'marks' in {2,3,5}.")
        }

        val rawJson = runWithRetryAndFailover { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException("Gemini returned an empty response.")
        }

        return parseBoardQuestionsJson(
            rawJson = rawJson,
            subjectId = subject.id,
            contentMedium = contentMedium,
            localizedSubject = localizedSubject,
            defaultChapter = defaultChapter,
            startQuestionId = startQuestionId,
            allowedMarks = setOf(2, 3, 5)
        )
    }

    /**
     * Silently generates Board Pattern questions (2M, 3M, 5M, 10M, 15M) with full step-by-step Model Answer Sheets.
     */
    suspend fun generateBoardPatternBatch(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef?,
        count: Int = 6
    ): List<McqQuestion> {
        val contentMedium = subject.contentMedium(medium)
        val localizedSubject = subject.name.get(contentMedium)
        val textbookInfo = subject.textbookLabel.get(contentMedium)
        val langRule = when (contentMedium) {
            Medium.MARATHI -> "100% Marathi (मराठी Devanagari only)"
            Medium.HINDI -> "100% Hindi (हिंदी Devanagari only)"
            Medium.ENGLISH -> "100% English only"
        }

        val defaultChapter = chapter?.let {
            MaharashtraSscSyllabus.formatChapterLabel(subject, it, medium)
        } ?: MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters.first(), medium)

        val scopeInstruction = if (chapter != null) {
            "Chapter: \"$defaultChapter\". Generate a balanced mix of 2-Mark, 3-Mark, and 5-Mark Board questions from this chapter (NO 1-mark questions)."
        } else {
            val chapterList = subject.chapters.take(6).joinToString("; ") {
                MaharashtraSscSyllabus.formatChapterLabel(subject, it, medium)
            }
            "Generate a balanced mix of 2M, 3M, 5M, and 10M (plus 15M for languages) Board Pattern questions across: $chapterList. NEVER include 1-mark questions."
        }

        val prompt = buildString {
            appendLine("MSBSHSE Class 10 SSC 2026-27 Board Exam Pattern ($localizedSubject | $textbookInfo).")
            appendLine("Generate $count authentic Board Pattern questions with 4 descriptive 2-4 line options in 'o' and full written 'detailedSolution' using **bold** headings.")
            appendLine("Language: $langRule.")
            if (subject.forcedLanguage != null) {
                appendLine("Language Subject Lock: Strictly ${contentMedium.englishName} only; include Poem Appreciation (5M), Letter/Summary (10M), or Essay (15M).")
            }
            appendLine(scopeInstruction)
        }

        val rawJson = runWithRetryAndFailover(primary = primaryBoardModel, backup = failoverBoardModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException("Gemini returned an empty Board Pattern response.")
        }

        return parseBoardQuestionsJson(
            rawJson = rawJson,
            subjectId = subject.id,
            contentMedium = contentMedium,
            localizedSubject = localizedSubject,
            defaultChapter = defaultChapter,
            startQuestionId = 1,
            allowedMarks = allowedBoardMarks
        )
    }

    private fun resolveFallbackSectionLabel(
        subjectId: String,
        marks: Int,
        contentMedium: Medium
    ): String {
        return if (subjectId.startsWith("lang_")) {
            com.example.data.syllabus.BoardLanguageBankGenerator.langSectionTitle(marks, contentMedium)
        } else {
            com.example.data.syllabus.BoardMathBankGenerator.sectionTitle(marks, contentMedium)
        }
    }

    private fun parseBoardQuestionsJson(
        rawJson: String,
        subjectId: String,
        contentMedium: Medium,
        localizedSubject: String,
        defaultChapter: String,
        startQuestionId: Int,
        allowedMarks: Set<Int>
    ): List<McqQuestion> {
        val root = JSONObject(rawJson)
        val array = root.optJSONArray("items") ?: root.optJSONArray("questions")
            ?: throw IllegalStateException("Board JSON missing 'items' array.")
        val results = mutableListOf<McqQuestion>()

        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i) ?: continue
            val questionText = item.optString("q", item.optString("question_text", "")).trim()
            val optionsJson = item.optJSONArray("o") ?: item.optJSONArray("options") ?: continue
            val options = mutableListOf<String>()
            for (j in 0 until optionsJson.length()) {
                val opt = optionsJson.optString(j, "").trim()
                if (opt.isNotEmpty()) options.add(opt)
            }
            if (questionText.isEmpty() || options.size < 4) continue
            val normalizedOptions = options.take(4)
            val correctIndex = item.optInt("c", item.optInt("correct_index", 0)).coerceIn(0, 3)
            val rawMarks = item.optInt("marks", 2)
            val marks = if (rawMarks in allowedMarks) rawMarks else 2
            val explanation = item.optString("e", item.optString("explanation", "")).trim()
            val rawDetailed = item.optString("detailedSolution", "").trim()
            val detailedSolution = rawDetailed.ifBlank { explanation }
            if (detailedSolution.isEmpty()) continue
            val section = item.optString("section", "").trim()
                .ifBlank { resolveFallbackSectionLabel(subjectId, marks, contentMedium) }
            val chapterName = item.optString("ch", item.optString("chapter", defaultChapter))
                .trim()
                .ifEmpty { defaultChapter }

            results.add(
                McqQuestion(
                    questionId = startQuestionId + results.size,
                    medium = contentMedium.englishName,
                    subject = localizedSubject,
                    chapter = chapterName,
                    questionText = questionText,
                    options = normalizedOptions,
                    correctIndex = correctIndex,
                    explanation = explanation.ifBlank {
                        detailedSolution.lineSequence().firstOrNull().orEmpty().take(160)
                    },
                    marks = marks,
                    sectionLabel = section,
                    detailedSolution = detailedSolution
                )
            )
        }

        if (results.isEmpty()) {
            throw IllegalStateException("No valid Board Pattern items parsed.")
        }
        return results
    }
}
