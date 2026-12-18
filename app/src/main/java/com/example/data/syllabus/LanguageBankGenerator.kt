package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.SubjectDef

/**
 * Unified MSBSHSE Class 10 (2026-27 Balbharati) question generator for Language subjects
 * with STRICT NATIVE LANGUAGE LOCK:
 * - Marathi (lang_marathi): ALWAYS strictly in Marathi (Devanagari).
 * - Hindi (lang_hindi): ALWAYS strictly in Hindi (Devanagari).
 * - English (lang_english): ALWAYS strictly in English.
 *
 * Delegates directly to BoardLanguageBankGenerator (116+ Board-Standard questions per language,
 * marks >= 2, zero 1M trivia, 4 descriptive options, and complete Model Answer Sheets).
 */
object LanguageBankGenerator {

    fun generateMarathiLangPool(subject: SubjectDef): List<McqQuestion> =
        BoardLanguageBankGenerator.generateMarathiBoardPool(subject)

    fun generateHindiLangPool(subject: SubjectDef): List<McqQuestion> =
        BoardLanguageBankGenerator.generateHindiBoardPool(subject)

    fun generateEnglishLangPool(subject: SubjectDef): List<McqQuestion> =
        BoardLanguageBankGenerator.generateEnglishBoardPool(subject)
}
