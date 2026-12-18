package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Instant (<15ms) MSBSHSE Class 10 (2026-27) Board Pattern Generator for Languages:
 * - Marathi (Kumarbharati / Aksharbharati) — ALWAYS strictly in Marathi (Devanagari)
 * - Hindi (Lokbharati / Lokvani / Kumarbharati) — ALWAYS strictly in Hindi (Devanagari)
 * - English (Kumarbharati / My English Coursebook) — ALWAYS strictly in English
 *
 * Strictly enforces marks >= 2 (2M, 3M, 5M, 10M, 15M) — zero 1-mark or 1-word trivia.
 */
object BoardLanguageBankGenerator {

    internal fun langSectionTitle(marks: Int, nativeMedium: Medium): String = when (marks.coerceAtLeast(2)) {
        2 -> when (nativeMedium) {
            Medium.MARATHI -> "विभाग १ • २ गुण (स्वमत / भाषिक विश्लेषण व व्याकरण)"
            Medium.HINDI -> "विभाग 1 • 2 अंक (स्वमत / भाषिक विश्लेषण एवं व्याकरण)"
            Medium.ENGLISH -> "Section 1 • 2-Mark (Personal Response & Applied Grammar)"
        }
        3 -> when (nativeMedium) {
            Medium.MARATHI -> "विभाग २ • ३ गुण (सविस्तर उत्तरे / शुद्धलेखन-संवाद)"
            Medium.HINDI -> "विभाग 2 • 3 अंक (भावार्थ / संवाद एवं प्रश्न निर्माण)"
            Medium.ENGLISH -> "Section 2 • 3-Mark (Appreciation / Speech / Synthesis)"
        }
        5 -> when (nativeMedium) {
            Medium.MARATHI -> "विभाग ३ • ५ गुण (कवितेचे रसग्रहण / जाहिरात-बातमी-कथा)"
            Medium.HINDI -> "विभाग 3 • 5 अंक (कविता का रसास्वादन / विज्ञापन-वृत्तांत)"
            Medium.ENGLISH -> "Section 3 • 5-Mark (Poem Appreciation / Expansion / Report)"
        }
        10 -> when (nativeMedium) {
            Medium.MARATHI -> "विभाग ४ • १० गुण (पत्रलेखन / सारांश व गद्य आकलन)"
            Medium.HINDI -> "विभाग 4 • 10 अंक (पत्रलेखन / सारांश एवं गद्यांश आकलन)"
            Medium.ENGLISH -> "Section 4 • 10-Mark (Letter Writing / Summary / Comprehension)"
        }
        else -> when (nativeMedium) {
            Medium.MARATHI -> "विभाग ४ • ${marks.coerceAtLeast(2)} गुण (निबंध लेखन / आत्मकथन)"
            Medium.HINDI -> "विभाग 4 • ${marks.coerceAtLeast(2)} अंक (निबंध लेखन / आत्मकथा)"
            Medium.ENGLISH -> "Section 4 • ${marks.coerceAtLeast(2)}-Mark (Essay Writing / Composition)"
        }
    }

    internal fun langQ(
        nativeMedium: Medium,
        subjectName: String,
        chapterLabel: String,
        marks: Int,
        questionText: String,
        options: List<String>,
        correctIndex: Int,
        shortExplanation: String,
        detailedSolution: String
    ): McqQuestion {
        val safeMarks = marks.coerceAtLeast(2)
        return McqQuestion(
            questionId = 0,
            medium = nativeMedium.englishName,
            subject = subjectName,
            chapter = chapterLabel,
            questionText = questionText,
            options = options.take(4),
            correctIndex = correctIndex.coerceIn(0, 3),
            explanation = shortExplanation,
            marks = safeMarks,
            sectionLabel = langSectionTitle(safeMarks, nativeMedium),
            detailedSolution = detailedSolution
        )
    }

    fun generateMarathiBoardPool(subject: SubjectDef): List<McqQuestion> =
        BoardMarathiBank.generate(subject)

    fun generateHindiBoardPool(subject: SubjectDef): List<McqQuestion> =
        BoardHindiBank.generate(subject)

    fun generateEnglishBoardPool(subject: SubjectDef): List<McqQuestion> =
        BoardEnglishBank.generate(subject)
}
