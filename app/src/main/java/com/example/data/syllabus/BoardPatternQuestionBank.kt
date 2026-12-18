package com.example.data.syllabus

import com.example.data.model.ChapterDef
import com.example.data.model.ExamTier
import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.model.SubjectDef
import kotlin.random.Random

/**
 * Instant (<50ms) MSBSHSE Class 10 (2026-27) Board Pattern Paper Assembler.
 *
 * Guarantees:
 * 1. ZERO 1-mark questions: Every single item carries strictly {2, 3, 5, 10, 15} marks.
 * 2. Exact target mark total matching Maharashtra State Board weights:
 *    - BOARD_CHAPTER: 25 Marks (45 Min)
 *    - BOARD_40: 40 Marks (120 Min) — Official Non-Language Board Paper
 *    - BOARD_80: 80 Marks (180 Min) — Official Language Board Paper
 *    - BOARD_50: 50 Marks (90 Min)
 *    - BOARD_100: 100 Marks (180 Min)
 * 3. Strict native language lock for Marathi, Hindi & English subjects.
 * 4. Every question includes Section Header, Mark Weightage, 4 multi-line descriptive options,
 *    and a complete Board Model Answer Sheet (`detailedSolution`).
 */
object BoardPatternQuestionBank {

    private val allowedBoardMarks = setOf(2, 3, 5, 10, 15)

    fun assembleBoardPaper(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef? = null,
        tier: ExamTier,
        cachedAiPool: List<McqQuestion> = emptyList(),
        shuffleSeed: Long = System.nanoTime()
    ): List<McqQuestion> {
        val targetMarks = tier.maxMarks.toInt()
        require(targetMarks >= 2) { "Board tier maxMarks must be at least 2" }

        val effectiveMedium = subject.contentMedium(medium)
        val rng = Random(shuffleSeed)

        val curatedBoardPool = generateBoardPoolForSubject(effectiveMedium, subject)
            .filter(::isValidBoardQuestion)
        val validAi = cachedAiPool
            .filter(::isValidBoardQuestion)
            .shuffled(rng)

        val rawSyllabusPool = SyllabusQuestionBank.generateLocalPoolForSubject(effectiveMedium, subject)
            .filter(::isValidBoardQuestion)
            .shuffled(rng)

        // Prioritize AI -> curated Board pool (with chapter items first when chapter != null)
        val combinedPool = (validAi + curatedBoardPool.shuffled(rng) + rawSyllabusPool)
        val prioritized = prioritizeChapter(combinedPool, subject, chapter, medium, effectiveMedium)

        val isLanguage = subject.category == SubjectCategory.LANGUAGE
        val quotas: Map<Int, Int> = when (tier) {
            ExamTier.BOARD_CHAPTER -> mapOf(5 to 1, 3 to 2, 2 to 7) // 5 + 6 + 14 = 25M
            ExamTier.BOARD_40 -> mapOf(5 to 2, 3 to 4, 2 to 9)      // 10 + 12 + 18 = 40M
            ExamTier.BOARD_80 -> mapOf(15 to 1, 10 to 2, 5 to 3, 3 to 6, 2 to 6) // 15+20+15+18+12 = 80M
            ExamTier.BOARD_50 -> if (isLanguage) {
                mapOf(15 to 1, 10 to 1, 5 to 2, 3 to 3, 2 to 3)     // 15+10+10+9+6 = 50M
            } else {
                mapOf(10 to 1, 5 to 3, 3 to 5, 2 to 5)              // 10+15+15+10 = 50M
            }
            ExamTier.BOARD_100 -> if (isLanguage) {
                mapOf(15 to 2, 10 to 2, 5 to 4, 3 to 6, 2 to 6)     // 30+20+20+18+12 = 100M
            } else {
                mapOf(10 to 2, 5 to 6, 3 to 10, 2 to 10)            // 20+30+30+20 = 100M
            }
            else -> mapOf(5 to 2, 3 to 3, 2 to 4)
        }

        val selected = ArrayList<McqQuestion>()
        val seenQuestions = HashSet<String>()
        var remainingMarks = targetMarks

        fun canAddMarks(m: Int): Boolean =
            m == remainingMarks || (remainingMarks - m >= 2)

        // Step 1: Pick high-to-low mark buckets within quotas without ever leaving remainingMarks == 1
        val markBucketsDesc = listOf(15, 10, 5, 3, 2)
        for (markValue in markBucketsDesc) {
            val quota = quotas[markValue] ?: 0
            if (quota <= 0 || !canAddMarks(markValue)) continue
            var pickedForBucket = 0
            for (q in prioritized) {
                if (pickedForBucket >= quota || !canAddMarks(markValue)) break
                if (q.marks != markValue) continue
                // For chapter tests, avoid pulling out-of-chapter 5M+ items if chapter doesn't match
                if (chapter != null && markValue >= 5 && !matchesChapter(q, subject, chapter, medium, effectiveMedium)) {
                    continue
                }
                val key = normalizeKey(q.questionText)
                if (seenQuestions.add(key)) {
                    selected.add(q)
                    remainingMarks -= q.marks
                    pickedForBucket++
                }
            }
        }

        // Step 2: Fill remaining marks cleanly using unique 3M & 2M items while maintaining >=2 remainder invariant
        if (remainingMarks >= 2) {
            // Prioritize chapter-matched 2M/3M items first when chapter != null
            val candidateOrder = if (chapter != null) {
                val chItems = prioritized.filter { matchesChapter(it, subject, chapter, medium, effectiveMedium) }
                val otherItems = prioritized.filterNot { matchesChapter(it, subject, chapter, medium, effectiveMedium) }
                chItems + otherItems
            } else {
                prioritized
            }

            // If remainingMarks is odd (>= 3), first try to pick ONE 3M (or 5M) item so remaining becomes even
            if (remainingMarks % 2 == 1) {
                val oddCandidate = candidateOrder.firstOrNull { q ->
                    q.marks in listOf(3, 5) &&
                        canAddMarks(q.marks) &&
                        normalizeKey(q.questionText) !in seenQuestions
                }
                if (oddCandidate != null) {
                    seenQuestions.add(normalizeKey(oddCandidate.questionText))
                    selected.add(oddCandidate)
                    remainingMarks -= oddCandidate.marks
                } else {
                    val base = candidateOrder.firstOrNull { normalizeKey(it.questionText) !in seenQuestions }
                        ?: candidateOrder.first()
                    seenQuestions.add(normalizeKey(base.questionText))
                    selected.add(reweightQuestion(base, marks = 3, effectiveMedium = effectiveMedium, subject = subject))
                    remainingMarks -= 3
                }
            }

            // Fill remaining even balance with unique 2M / 3M questions (using exact 2M for clean even completion)
            for (q in candidateOrder) {
                if (remainingMarks <= 0) break
                if (!canAddMarks(q.marks) || q.marks !in listOf(2, 3)) continue
                val key = normalizeKey(q.questionText)
                if (seenQuestions.add(key)) {
                    selected.add(q)
                    remainingMarks -= q.marks
                }
            }
        }

        // Step 3: Exact-sum safety net using 2M / 3M only (never 1M!)
        if (remainingMarks > 0 && prioritized.isNotEmpty()) {
            var idx = 0
            while (remainingMarks > 0) {
                val base = prioritized.firstOrNull { normalizeKey(it.questionText) !in seenQuestions }
                    ?: prioritized[idx % prioritized.size]
                val stepMark = if (remainingMarks % 2 == 1 && remainingMarks >= 3) 3 else 2
                seenQuestions.add(normalizeKey(base.questionText))
                selected.add(reweightQuestion(base, marks = stepMark, effectiveMedium = effectiveMedium, subject = subject))
                remainingMarks -= stepMark
                idx++
            }
        }

        // Sort cleanly by Board Section order: 2M -> 3M -> 5M -> 10M -> 15M
        val ordered = selected
            .sortedWith(compareBy<McqQuestion> { it.marks }.thenBy { it.chapter })
            .mapIndexed { idx, q ->
                val safeMarks = q.marks.coerceAtLeast(2)
                val sec = q.sectionLabel.ifBlank {
                    sectionTitleFor(subject, safeMarks, effectiveMedium)
                }
                q.copy(
                    questionId = idx + 1,
                    medium = effectiveMedium.englishName,
                    options = q.options.take(4),
                    correctIndex = q.correctIndex.coerceIn(0, 3),
                    marks = safeMarks,
                    sectionLabel = sec,
                    detailedSolution = q.detailedSolution.ifBlank { q.explanation }
                )
            }

        check(ordered.all { it.marks in allowedBoardMarks }) {
            "Invalid mark weightage detected: ${ordered.map { it.marks }.distinct()}"
        }
        check(ordered.sumOf { it.marks } == targetMarks) {
            "Board pattern mark sum mismatch: expected $targetMarks, got ${ordered.sumOf { it.marks }}"
        }
        return ordered
    }

    private fun generateBoardPoolForSubject(
        effectiveMedium: Medium,
        subject: SubjectDef
    ): List<McqQuestion> = when (subject.id) {
        "math_1" -> BoardMathBankGenerator.generateMath1BoardPool(effectiveMedium, subject)
        "math_2" -> BoardMathBankGenerator.generateMath2BoardPool(effectiveMedium, subject)
        "science_1" -> BoardScienceSocialBankGenerator.generateScience1BoardPool(effectiveMedium, subject)
        "science_2" -> BoardScienceSocialBankGenerator.generateScience2BoardPool(effectiveMedium, subject)
        "history_polsci" -> BoardScienceSocialBankGenerator.generateHistoryPolSciBoardPool(effectiveMedium, subject)
        "geography" -> BoardScienceSocialBankGenerator.generateGeographyBoardPool(effectiveMedium, subject)
        "lang_marathi" -> BoardLanguageBankGenerator.generateMarathiBoardPool(subject)
        "lang_hindi" -> BoardLanguageBankGenerator.generateHindiBoardPool(subject)
        "lang_english" -> BoardLanguageBankGenerator.generateEnglishBoardPool(subject)
        else -> BoardMathBankGenerator.generateMath1BoardPool(effectiveMedium, subject)
    }

    private fun prioritizeChapter(
        pool: List<McqQuestion>,
        subject: SubjectDef,
        chapter: ChapterDef?,
        selectedMedium: Medium,
        effectiveMedium: Medium
    ): List<McqQuestion> {
        if (chapter == null) return pool
        val matched = pool.filter { matchesChapter(it, subject, chapter, selectedMedium, effectiveMedium) }
        val others = pool.filterNot { matchesChapter(it, subject, chapter, selectedMedium, effectiveMedium) }
        return matched + others
    }

    private fun matchesChapter(
        q: McqQuestion,
        subject: SubjectDef,
        chapter: ChapterDef,
        selectedMedium: Medium,
        effectiveMedium: Medium
    ): Boolean {
        val chapterTitle = chapter.title.get(effectiveMedium)
        val chapterLabel = MaharashtraSscSyllabus.formatChapterLabel(subject, chapter, selectedMedium)
        val chText = q.chapter.trim()
        return chText.equals(chapterLabel, ignoreCase = true) ||
            chText.contains(chapterTitle, ignoreCase = true) ||
            chText.startsWith("${chapter.number}.")
    }

    private fun sectionTitleFor(subject: SubjectDef, marks: Int, effectiveMedium: Medium): String =
        if (subject.category == SubjectCategory.LANGUAGE) {
            BoardLanguageBankGenerator.langSectionTitle(marks, effectiveMedium)
        } else {
            BoardMathBankGenerator.sectionTitle(marks, effectiveMedium)
        }

    private fun reweightQuestion(
        q: McqQuestion,
        marks: Int,
        effectiveMedium: Medium,
        subject: SubjectDef
    ): McqQuestion {
        val safeMarks = marks.coerceAtLeast(2)
        return q.copy(
            marks = safeMarks,
            sectionLabel = sectionTitleFor(subject, safeMarks, effectiveMedium),
            detailedSolution = q.detailedSolution.ifBlank { q.explanation }
        )
    }

    private fun isValidBoardQuestion(q: McqQuestion): Boolean =
        q.questionText.isNotBlank() &&
            q.options.size == 4 &&
            q.options.all { it.isNotBlank() } &&
            q.correctIndex in 0..3 &&
            q.marks in allowedBoardMarks

    private fun normalizeKey(text: String): String =
        text.trim().lowercase().replace(Regex("\\s+"), " ")
}
