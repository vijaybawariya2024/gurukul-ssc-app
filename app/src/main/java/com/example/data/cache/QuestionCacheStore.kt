package com.example.data.cache

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.core.content.edit
import com.example.data.model.ChapterDef
import com.example.data.model.ExamTier
import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.ConcurrentHashMap

private const val TAG = "QuestionCacheStore"
private const val PREFS_NAME = "gurukul_ssc_question_cache_v2"
private const val POOL_PREFIX = "ai_pool_"
private const val MAX_CACHED_KEYS = 80
private const val DEFAULT_MAX_AI_POOL_SIZE = 200

/**
 * Local storage cache (SharedPreferences + hot in-memory map) for generated Maharashtra SSC
 * question sets AND silently enriched Gemini AI subject pools.
 * Enables 0ms instant exam launch while growing a persistent local pool of fresh board MCQs.
 */
class QuestionCacheStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val memoryCache = ConcurrentHashMap<String, List<McqQuestion>>()

    fun buildKey(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef?,
        tier: ExamTier
    ): String {
        val effectiveMedium = subject.contentMedium(medium)
        val scope = chapter?.id ?: "FULL"
        return "${effectiveMedium.code}_${subject.id}_${scope}_${tier.code}"
    }

    fun buildPoolKey(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef? = null,
        mode: com.example.data.model.ExamMode = com.example.data.model.ExamMode.OBJECTIVE_MCQ
    ): String {
        val effectiveMedium = subject.contentMedium(medium)
        val scope = chapter?.id ?: "FULL"
        val modeTag = if (mode == com.example.data.model.ExamMode.BOARD_PATTERN) "board_" else ""
        return "${POOL_PREFIX}${modeTag}${effectiveMedium.code}_${subject.id}_$scope"
    }

    fun getAllCachedKeys(): Set<String> =
        (prefs.all.keys.toSet() + memoryCache.keys).filterNot { it.startsWith(POOL_PREFIX) }.toSet()

    fun hasCachedPaper(key: String): Boolean =
        memoryCache.containsKey(key) || prefs.contains(key)

    /**
     * Loads a cached syllabus question set in ~0ms from memory or local SharedPreferences.
     */
    fun getCachedQuestions(key: String): List<McqQuestion>? {
        memoryCache[key]?.let { if (it.isNotEmpty()) return it }

        val raw = prefs.getString(key, null) ?: return null
        return try {
            val parsed = deserializeQuestions(raw)
            if (parsed.isNotEmpty()) {
                memoryCache[key] = parsed
                parsed
            } else {
                null
            }
        } catch (e: Exception) {
            Log.w(TAG, "Corrupted cache entry for $key; clearing", e)
            prefs.edit { remove(key) }
            null
        }
    }

    /**
     * Reads all silently pre-fetched Gemini AI questions accumulated for a subject/chapter in ~0ms.
     */
    fun getSubjectAiPool(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef? = null,
        mode: com.example.data.model.ExamMode = com.example.data.model.ExamMode.OBJECTIVE_MCQ
    ): List<McqQuestion> {
        val fullPoolKey = buildPoolKey(medium, subject, null, mode)
        val fullPool = getCachedQuestions(fullPoolKey).orEmpty()
        if (chapter == null) return fullPool

        val chapterPoolKey = buildPoolKey(medium, subject, chapter, mode)
        val chapterPool = getCachedQuestions(chapterPoolKey).orEmpty()
        return chapterPool + fullPool
    }

    /**
     * Silently merges newly fetched Gemini AI questions into the persistent subject AI pool,
     * deduplicating by question text and keeping the freshest items up to [maxPoolSize].
     */
    fun mergeIntoSubjectAiPool(
        poolKey: String,
        freshQuestions: List<McqQuestion>,
        maxPoolSize: Int = DEFAULT_MAX_AI_POOL_SIZE
    ): Int {
        if (freshQuestions.isEmpty()) return 0
        val existing = getCachedQuestions(poolKey).orEmpty()
        val seen = HashSet<String>(existing.size + freshQuestions.size)
        val merged = ArrayList<McqQuestion>(maxPoolSize)

        // Fresh Gemini questions take priority at the front of the pool
        for (q in freshQuestions + existing) {
            if (merged.size >= maxPoolSize) break
            val norm = q.questionText.trim().lowercase().replace(Regex("\\s+"), " ")
            if (norm.isNotEmpty() && q.options.size == 4 && q.marks >= 2 && seen.add(norm)) {
                merged.add(q)
            }
        }

        if (merged.isNotEmpty()) {
            saveQuestions(poolKey, merged)
        }
        return merged.size
    }

    /**
     * Saves or updates a generated question set or AI pool in local cache.
     */
    fun saveQuestions(key: String, questions: List<McqQuestion>) {
        if (questions.isEmpty()) return
        memoryCache[key] = questions
        try {
            val serialized = serializeQuestions(questions)
            val existingKeys = prefs.all.keys
            prefs.edit {
                if (existingKeys.size >= MAX_CACHED_KEYS && !existingKeys.contains(key)) {
                    existingKeys.firstOrNull { !it.startsWith(POOL_PREFIX) }?.let { oldest ->
                        remove(oldest)
                        memoryCache.remove(oldest)
                    }
                }
                putString(key, serialized)
            }
        } catch (e: Exception) {
            Log.w(TAG, "Failed to persist question cache for $key", e)
        }
    }

    fun clearKey(key: String) {
        memoryCache.remove(key)
        prefs.edit { remove(key) }
    }

    private fun serializeQuestions(questions: List<McqQuestion>): String {
        val array = JSONArray()
        questions.forEach { q ->
            val obj = JSONObject().apply {
                put("id", q.questionId)
                put("m", q.medium)
                put("s", q.subject)
                put("ch", q.chapter)
                put("q", q.questionText)
                put("o", JSONArray(q.options))
                put("c", q.correctIndex)
                put("e", q.explanation)
                put("mk", q.marks.coerceAtLeast(2))
                put("sec", q.sectionLabel)
                put("ds", q.detailedSolution)
            }
            array.put(obj)
        }
        return array.toString()
    }

    private fun deserializeQuestions(raw: String): List<McqQuestion> {
        val array = JSONArray(raw)
        val list = ArrayList<McqQuestion>(array.length())
        for (i in 0 until array.length()) {
            val obj = array.optJSONObject(i) ?: continue
            val optsArr = obj.optJSONArray("o") ?: continue
            val opts = ArrayList<String>(4)
            for (j in 0 until optsArr.length()) {
                opts.add(optsArr.optString(j, ""))
            }
            if (opts.size < 4) continue
            list.add(
                McqQuestion(
                    questionId = obj.optInt("id", i + 1),
                    medium = obj.optString("m", "English"),
                    subject = obj.optString("s", ""),
                    chapter = obj.optString("ch", ""),
                    questionText = obj.optString("q", ""),
                    options = opts.take(4),
                    correctIndex = obj.optInt("c", 0).coerceIn(0, 3),
                    explanation = obj.optString("e", ""),
                    marks = obj.optInt("mk", 2).coerceAtLeast(2),
                    sectionLabel = obj.optString("sec", ""),
                    detailedSolution = obj.optString("ds", "")
                )
            )
        }
        return list
    }
}
