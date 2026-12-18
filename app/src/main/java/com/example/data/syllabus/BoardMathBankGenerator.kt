package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Unified MSBSHSE Class 10 (2026-27) Board Pattern Generator for Mathematics Part 1 & Part 2.
 * Produces 156 unique Algebra Board questions and 175 unique Geometry Board questions (zero 1M trivia).
 */
object BoardMathBankGenerator {

    internal fun sectionTitle(marks: Int, medium: Medium): String = when (marks) {
        2 -> when (medium) {
            Medium.MARATHI -> "विभाग १ • २ गुण प्रश्न (लघु उत्तरे / पायरी-पायरीने हल)"
            Medium.HINDI -> "अनुभाग 1 • 2 अंक प्रश्न (लघु उत्तरीय / चरणबद्ध हल)"
            Medium.ENGLISH -> "Section 1 • 2-Mark Questions (Analytical & Short Sums)"
        }
        3 -> when (medium) {
            Medium.MARATHI -> "विभाग २ • ३ गुण प्रश्न (सविस्तर सोडवा / प्रमेय उपयोजन)"
            Medium.HINDI -> "अनुभाग 2 • 3 अंक प्रश्न (विस्तृत चरणबद्ध हल / अनुप्रयोग)"
            Medium.ENGLISH -> "Section 2 • 3-Mark Questions (Detailed Board Sums)"
        }
        5 -> when (medium) {
            Medium.MARATHI -> "विभाग ३ • ५ गुण प्रश्न (प्रमेय / HOTS दीर्घोत्तरी)"
            Medium.HINDI -> "अनुभाग 3 • 5 अंक प्रश्न (प्रमेय / HOTS दीर्घ उत्तरीय)"
            Medium.ENGLISH -> "Section 3 • 5-Mark Questions (Theorems / HOTS)"
        }
        else -> when (medium) {
            Medium.MARATHI -> "विभाग ४ • $marks गुण प्रश्न (संयुक्त केस-स्टडी / दीर्घ लेखन)"
            Medium.HINDI -> "अनुभाग 4 • $marks अंक प्रश्न (केस-स्टडी / विस्तृत लेखन)"
            Medium.ENGLISH -> "Section 4 • $marks-Mark Questions (Comprehensive Board Case Study)"
        }
    }

    internal fun buildBoardQ(
        medium: Medium,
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
            medium = medium.englishName,
            subject = subjectName,
            chapter = chapterLabel,
            questionText = questionText,
            options = options.take(4),
            correctIndex = correctIndex.coerceIn(0, 3),
            explanation = shortExplanation,
            marks = safeMarks,
            sectionLabel = sectionTitle(safeMarks, medium),
            detailedSolution = detailedSolution
        )
    }

    fun generateMath1BoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardMath1Bank.generate(medium, subject)

    fun generateMath2BoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardMath2Bank.generate(medium, subject)
}
