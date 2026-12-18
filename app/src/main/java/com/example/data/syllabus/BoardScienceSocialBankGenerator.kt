package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Instant (<15ms) MSBSHSE Class 10 (2026-27) Board Pattern Generator for:
 * - Science & Technology Part - 1 (Physics & Chemistry)
 * - Science & Technology Part - 2 (Biology, Environment & Disaster Management)
 * - History & Political Science
 * - Geography
 *
 * Delegates to modular, syllabus-complete Board banks containing 116-128+ unique questions per subject
 * strictly in {2, 3, 5, 10} Marks with 4 descriptive options and complete Board Model Answer Sheets.
 */
object BoardScienceSocialBankGenerator {

    fun generateScience1BoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardScience1Bank.generate(medium, subject)

    fun generateScience2BoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardScience2Bank.generate(medium, subject)

    fun generateHistoryPolSciBoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardHistoryBank.generate(medium, subject)

    fun generateGeographyBoardPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardGeographyBank.generate(medium, subject)
}
