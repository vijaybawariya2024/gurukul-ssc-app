package com.example.data.syllabus

import com.example.data.model.ChapterDef
import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Offline MSBSHSE Class 10 (2026-27 Balbharati) Board-Standard fallback question provider.
 *
 * Delegates directly to the modular 2M-15M Board-Standard syllabus pools (116-175+ unique
 * questions per subject, 4 multi-line descriptive options, full Board Model Answer Sheets).
 * Zero 1-mark or 1-word trivia remains in any subject or medium.
 */
object OfflineSampleQuestions {

    fun getSampleQuestions(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef? = null
    ): List<McqQuestion> {
        val effectiveMedium = subject.contentMedium(medium)
        val bank = SyllabusQuestionBank.generateLocalPoolForSubject(effectiveMedium, subject)
        if (chapter == null) return bank.take(25)

        val chapterTitle = chapter.title.get(effectiveMedium)
        val chapterLabel = MaharashtraSscSyllabus.formatChapterLabel(subject, chapter, medium)
        val filtered = bank.filter {
            it.chapter.equals(chapterLabel, ignoreCase = true) ||
                it.chapter.contains(chapterTitle, ignoreCase = true) ||
                it.chapter.startsWith("${chapter.number}.")
        }
        return if (filtered.isNotEmpty()) filtered else bank.take(10)
    }

    fun getFallbackQuestions(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef? = null,
        maxCount: Int = 25
    ): List<McqQuestion> {
        val effectiveMedium = subject.contentMedium(medium)
        val fullBank = SyllabusQuestionBank.generateLocalPoolForSubject(effectiveMedium, subject)
        val ordered = if (chapter != null) {
            val chapterTitle = chapter.title.get(effectiveMedium)
            val chapterLabel = MaharashtraSscSyllabus.formatChapterLabel(subject, chapter, medium)
            val matching = fullBank.filter {
                it.chapter.equals(chapterLabel, ignoreCase = true) ||
                    it.chapter.contains(chapterTitle, ignoreCase = true) ||
                    it.chapter.startsWith("${chapter.number}.")
            }
            val others = fullBank - matching.toSet()
            matching + others
        } else {
            fullBank
        }
        return ordered.take(maxCount.coerceAtLeast(1)).mapIndexed { idx, q ->
            q.copy(questionId = idx + 1)
        }
    }
}
