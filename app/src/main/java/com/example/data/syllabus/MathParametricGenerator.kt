package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import kotlin.math.abs

/**
 * Deterministic, <10ms parametric question generator for Maharashtra SSC Class 10 (2026-27 Balbharati)
 * Mathematics Part - 1 (Algebra) and Mathematics Part - 2 (Geometry).
 * Produces 120+ unique, mathematically exact, strictly localized MCQs per subject.
 */
object MathParametricGenerator {

    fun generateMath1Pool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardMathBankGenerator.generateMath1BoardPool(medium, subject)

    fun generateMath2Pool(medium: Medium, subject: SubjectDef): List<McqQuestion> =
        BoardMathBankGenerator.generateMath2BoardPool(medium, subject)

    /**
     * Deterministically rotates 4 descriptive options (correct + 3 detailed distractors)
     * using [seed] so the correct option index varies evenly across A, B, C, D.
     */
    internal fun shuffledDescriptiveOptions(
        correct: String,
        wrongs: List<String>,
        seed: Int
    ): Pair<List<String>, Int> = shuffledDescriptiveOptions(correct, wrongs, seed.toLong())

    internal fun shuffledDescriptiveOptions(
        correct: String,
        wrongs: List<String>,
        seed: Long
    ): Pair<List<String>, Int> {
        val uniqueWrongs = LinkedHashSet<String>()
        wrongs.forEach { candidate ->
            val trimmed = candidate.trim()
            if (trimmed.isNotEmpty() && trimmed != correct.trim()) {
                uniqueWrongs.add(trimmed)
            }
        }
        var fallbackIdx = 1
        while (uniqueWrongs.size < 3) {
            val filler = "${correct.trim()} (Alternate variation #$fallbackIdx)"
            if (filler != correct.trim()) uniqueWrongs.add(filler)
            fallbackIdx++
        }
        val pool = listOf(correct.trim()) + uniqueWrongs.take(3)
        val rotateBy = (abs(seed) % 4L).toInt()
        val rotated = List(4) { idx -> pool[(idx + rotateBy) % 4] }
        return rotated to rotated.indexOf(correct.trim())
    }
}
