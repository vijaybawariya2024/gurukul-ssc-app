package com.example

import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.pyq.PyqPaperGenerator
import com.example.data.pyq.PyqPapersConfig
import com.example.data.pyq.PyqPdfExporter
import com.example.data.pyq.PyqYear
import com.example.data.syllabus.MaharashtraSscSyllabus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PyqPaperGeneratorTest {

    @Test
    fun all189MediumSubjectYearPapersAssembleExactOfficialMarksWithoutAnswerKeys() {
        var count = 0
        for (medium in Medium.entries) {
            for (subject in MaharashtraSscSyllabus.subjects) {
                for (year in PyqYear.newestFirst) {
                    count++
                    val paper = PyqPaperGenerator.generatePaper(
                        filterMedium = medium,
                        subject = subject,
                        year = year
                    )

                    val isLanguage = subject.category == SubjectCategory.LANGUAGE
                    val expectedMarks = if (isLanguage) 80 else 40
                    val expectedHours = if (isLanguage) 3 else 2

                    assertEquals(expectedMarks, paper.totalMarks)
                    assertEquals(expectedHours, paper.durationHours)

                    when (subject.id) {
                        "lang_marathi" -> assertEquals(Medium.MARATHI, paper.effectiveMedium)
                        "lang_hindi" -> assertEquals(Medium.HINDI, paper.effectiveMedium)
                        "lang_english" -> assertEquals(Medium.ENGLISH, paper.effectiveMedium)
                        else -> assertEquals(medium, paper.effectiveMedium)
                    }

                    assertTrue("Paper sections must not be empty", paper.sections.isNotEmpty())
                    val sectionSum = paper.sections.sumOf { it.sectionMarks }
                    assertEquals(
                        "Section marks must sum to ${paper.totalMarks} for ${subject.id} ${year.code}",
                        paper.totalMarks,
                        sectionSum
                    )

                    for (section in paper.sections) {
                        val questionsSum = section.questions.sumOf { it.marks }
                        assertEquals(section.sectionMarks, questionsSum)
                        for (q in section.questions) {
                            assertTrue(q.promptText.isNotBlank())
                            assertFalse(
                                "Bracket practice tag should be stripped: ${q.promptText}",
                                q.promptText.startsWith("[")
                            )
                        }
                    }
                }
            }
        }
        assertEquals(189, count)
    }

    @Test
    fun year2021IsMarkedAsBoardCancelledPracticeSet() {
        assertTrue(PyqYear.PRACTICE_2021.isBoardCancelledPractice)
        assertNotNull(PyqYear.PRACTICE_2021.statusBadge)
        val badgeEn = PyqYear.PRACTICE_2021.statusBadge!!.get(Medium.ENGLISH)
        assertTrue(badgeEn.contains("Cancelled", ignoreCase = true))
        assertTrue(badgeEn.contains("Practice", ignoreCase = true))
    }

    @Test
    fun pyqProGatingAndFiltersWorkCorrectly() {
        for (year in PyqYear.newestFirst) {
            assertTrue(
                "Year ${year.code} must be locked for free users",
                PyqPapersConfig.isPaperLocked(year, isProUnlocked = false)
            )
            assertFalse(
                "Year ${year.code} must be unlocked for Pro users",
                PyqPapersConfig.isPaperLocked(year, isProUnlocked = true)
            )
        }

        val allForMarathi = PyqPapersConfig.buildListItems(
            filterMedium = Medium.MARATHI,
            subjectFilterId = null,
            yearFilter = null,
            isProUnlocked = false
        )
        assertEquals(63, allForMarathi.size)
        assertTrue(allForMarathi.all { it.isLocked })

        val singleSubject = PyqPapersConfig.buildListItems(
            filterMedium = Medium.ENGLISH,
            subjectFilterId = "science_1",
            yearFilter = null,
            isProUnlocked = true
        )
        assertEquals(7, singleSubject.size)
        assertTrue(singleSubject.none { it.isLocked })

        val singleYearFree = PyqPapersConfig.buildListItems(
            filterMedium = Medium.HINDI,
            subjectFilterId = null,
            yearFilter = PyqYear.MARCH_2026,
            isProUnlocked = false
        )
        assertEquals(9, singleYearFree.size)
        assertTrue(singleYearFree.all { it.isLocked })

        val singleYearPro = PyqPapersConfig.buildListItems(
            filterMedium = Medium.HINDI,
            subjectFilterId = null,
            yearFilter = PyqYear.MARCH_2026,
            isProUnlocked = true
        )
        assertEquals(9, singleYearPro.size)
        assertTrue(singleYearPro.none { it.isLocked })
    }

    @Test
    fun generatedPrintHtmlHasPrintCssAndStrictlyZeroAnswerKeys() {
        val sci1 = MaharashtraSscSyllabus.getSubjectById("science_1")
        val paper = PyqPaperGenerator.generatePaper(
            filterMedium = Medium.ENGLISH,
            subject = sci1,
            year = PyqYear.MARCH_2026
        )
        val html = PyqPdfExporter.buildOfficialQuestionPaperHtml(paper)

        assertTrue(html.contains("@media print"))
        assertTrue(html.contains(com.example.ui.components.formatMarkdownBoldToHtml(paper.subjectDisplayTitle)))
        assertTrue(html.contains(com.example.ui.components.formatMarkdownBoldToHtml(paper.boardName)))
        assertFalse(html.contains("Correct Answer"))
        assertFalse(html.contains("Answer Sheet"))
        assertFalse(html.contains("आदर्श उत्तर"))
    }
}
