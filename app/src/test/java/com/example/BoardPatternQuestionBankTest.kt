package com.example

import com.example.data.model.ExamMode
import com.example.data.model.ExamTier
import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.syllabus.BoardPatternQuestionBank
import com.example.data.syllabus.MaharashtraSscSyllabus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardPatternQuestionBankTest {

    private val allowedBoardMarks = setOf(2, 3, 5, 10, 15)

    @Test
    fun boardPatternTierSpecsAreConfiguredProperly() {
        assertEquals(ExamMode.BOARD_PATTERN, ExamTier.BOARD_CHAPTER.mode)
        assertEquals(25.0, ExamTier.BOARD_CHAPTER.maxMarks, 0.001)
        assertEquals(45, ExamTier.BOARD_CHAPTER.durationMinutes)
        assertTrue(ExamTier.BOARD_CHAPTER.requiresPro)

        assertEquals(ExamMode.BOARD_PATTERN, ExamTier.BOARD_40.mode)
        assertEquals(40.0, ExamTier.BOARD_40.maxMarks, 0.001)
        assertEquals(120, ExamTier.BOARD_40.durationMinutes)
        assertTrue(!ExamTier.BOARD_40.requiresPro)

        assertEquals(ExamMode.BOARD_PATTERN, ExamTier.BOARD_80.mode)
        assertEquals(80.0, ExamTier.BOARD_80.maxMarks, 0.001)
        assertEquals(180, ExamTier.BOARD_80.durationMinutes)
        assertTrue(!ExamTier.BOARD_80.requiresPro)

        assertEquals(ExamMode.BOARD_PATTERN, ExamTier.BOARD_50.mode)
        assertEquals(50.0, ExamTier.BOARD_50.maxMarks, 0.001)
        assertEquals(90, ExamTier.BOARD_50.durationMinutes)
        assertTrue(ExamTier.BOARD_50.requiresPro)

        assertEquals(ExamMode.BOARD_PATTERN, ExamTier.BOARD_100.mode)
        assertEquals(100.0, ExamTier.BOARD_100.maxMarks, 0.001)
        assertEquals(180, ExamTier.BOARD_100.durationMinutes)
        assertTrue(ExamTier.BOARD_100.requiresPro)
    }

    @Test
    fun allSubjectsAndMediumsAssembleExactBoardMarksWithZero1MarkQuestionsAndDetailedSolutions() {
        for (medium in Medium.entries) {
            for (subject in MaharashtraSscSyllabus.subjects) {
                val officialTier = subject.officialBoardTier()
                val expectedOfficial = if (subject.category == SubjectCategory.LANGUAGE) ExamTier.BOARD_80 else ExamTier.BOARD_40
                assertEquals(expectedOfficial, officialTier)

                val boardTiers = listOf(officialTier, ExamTier.BOARD_50, ExamTier.BOARD_100)
                for (tier in boardTiers) {
                    val startNs = System.nanoTime()
                    val paper = BoardPatternQuestionBank.assembleBoardPaper(
                        medium = medium,
                        subject = subject,
                        chapter = null,
                        tier = tier,
                        shuffleSeed = 101L
                    )
                    val elapsedMs = (System.nanoTime() - startNs) / 1_000_000L

                    val totalMarks = paper.sumOf { it.marks }
                    assertEquals(
                        "Mark sum mismatch for ${medium.code}/${subject.id}/${tier.code}",
                        tier.maxMarks.toInt(),
                        totalMarks
                    )
                    assertTrue(
                        "Zero 1-mark questions allowed in ${medium.code}/${subject.id}/${tier.code}",
                        paper.all { it.marks >= 2 && it.marks in allowedBoardMarks }
                    )
                    val uniqueQuestions = paper.map { it.questionText.trim().lowercase() }.toSet().size
                    assertEquals(
                        "Duplicate questions found in ${medium.code}/${subject.id}/${tier.code}",
                        paper.size,
                        uniqueQuestions
                    )
                    val expectedMediumName = subject.contentMedium(medium).englishName
                    assertTrue(
                        "Language lock violated in ${medium.code}/${subject.id}",
                        paper.all { it.medium == expectedMediumName }
                    )
                    assertTrue(
                        "All board questions must have 4 descriptive options (>=18 chars), valid answer, sectionLabel, and detailedSolution",
                        paper.all { q ->
                            q.options.size == 4 &&
                                q.options.all { opt -> opt.trim().length >= 18 } &&
                                q.correctIndex in 0..3 &&
                                q.sectionLabel.isNotBlank() &&
                                q.detailedSolution.isNotBlank()
                        }
                    )
                    // Sorted in ascending mark-weightage order (2M -> 3M -> 5M -> 10M -> 15M)
                    val marksSeq = paper.map { it.marks }
                    assertEquals(marksSeq.sorted(), marksSeq)
                    assertTrue(
                        "Board assembly took ${elapsedMs}ms for ${subject.id}/${tier.code}",
                        elapsedMs < 1000L
                    )
                }
            }
        }
    }

    @Test
    fun everyChapterAcrossAllSubjectsAndMediumsAssemblesExact25MarkBoardSetWithZero1MarkQuestions() {
        for (medium in Medium.entries) {
            for (subject in MaharashtraSscSyllabus.subjects) {
                for (chapter in subject.chapters) {
                    val paper = BoardPatternQuestionBank.assembleBoardPaper(
                        medium = medium,
                        subject = subject,
                        chapter = chapter,
                        tier = ExamTier.BOARD_CHAPTER,
                        shuffleSeed = 55L
                    )
                    assertEquals(
                        "Board chapter marks mismatch for ${medium.code}/${subject.id}/${chapter.id}",
                        25,
                        paper.sumOf { it.marks }
                    )
                    assertTrue(
                        "All chapter board questions must have marks in {2,3,5,10,15} for ${subject.id}/${chapter.id}",
                        paper.all { it.marks >= 2 && it.marks in allowedBoardMarks }
                    )
                    val expectedMediumName = subject.contentMedium(medium).englishName
                    assertTrue(paper.all { it.medium == expectedMediumName })
                    assertTrue(
                        paper.all { q ->
                            q.options.size == 4 &&
                                q.options.all { opt -> opt.trim().length >= 18 } &&
                                q.detailedSolution.isNotBlank() &&
                                q.sectionLabel.isNotBlank()
                        }
                    )
                }
            }
        }
    }
}
