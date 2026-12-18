package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Instant (<15ms) MSBSHSE Class 10 (2026-27 Balbharati) Board-Standard Pool Provider
 * for Science Part 1, Science Part 2, History & Political Science, and Geography.
 *
 * Produces 116-128+ unique, descriptive Board questions (2M, 3M, 5M, 10M) per subject
 * across all chapters with multi-line analytical options and full Board Model Answer Sheets.
 */
object ScienceSocialBankGenerator {

    fun generateScience1Pool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardScience1Bank.generate(medium, subject)

    fun generateScience2Pool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardScience2Bank.generate(medium, subject)

    fun generateHistoryPolSciPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardHistoryBank.generate(medium, subject)

    fun generateGeographyPool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardGeographyBank.generate(medium, subject)
}
