package com.example.data.pyq

import com.example.data.model.LocalizedText
import com.example.data.model.Medium
import com.example.data.model.SubjectDef

/**
 * Official Maharashtra SSC Board (MSBSHSE) Examination Years covered in the PYQ Archive.
 * March 2021 Board Exams were cancelled due to COVID-19 and are explicitly labeled as
 * "Board Cancelled / Practice Set".
 */
enum class PyqYear(
    val yearInt: Int,
    val code: String,
    val isBoardCancelledPractice: Boolean = false,
    val displayLabel: LocalizedText,
    val statusBadge: LocalizedText? = null
) {
    MARCH_2026(
        yearInt = 2026,
        code = "MAR_2026",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२६",
            hindi = "मार्च 2026",
            english = "March 2026"
        )
    ),
    MARCH_2025(
        yearInt = 2025,
        code = "MAR_2025",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२५",
            hindi = "मार्च 2025",
            english = "March 2025"
        )
    ),
    MARCH_2024(
        yearInt = 2024,
        code = "MAR_2024",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२४",
            hindi = "मार्च 2024",
            english = "March 2024"
        )
    ),
    MARCH_2023(
        yearInt = 2023,
        code = "MAR_2023",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२३",
            hindi = "मार्च 2023",
            english = "March 2023"
        )
    ),
    MARCH_2022(
        yearInt = 2022,
        code = "MAR_2022",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२२",
            hindi = "मार्च 2022",
            english = "March 2022"
        )
    ),
    PRACTICE_2021(
        yearInt = 2021,
        code = "PRAC_2021",
        isBoardCancelledPractice = true,
        displayLabel = LocalizedText(
            marathi = "२०२१ (सराव संच)",
            hindi = "2021 (अभ्यास सेट)",
            english = "2021 (Practice Set)"
        ),
        statusBadge = LocalizedText(
            marathi = "बोर्ड रद्द / सराव संच",
            hindi = "बोर्ड रद्द / अभ्यास सेट",
            english = "Board Cancelled / Practice Set"
        )
    ),
    MARCH_2020(
        yearInt = 2020,
        code = "MAR_2020",
        displayLabel = LocalizedText(
            marathi = "मार्च २०२०",
            hindi = "मार्च 2020",
            english = "March 2020"
        )
    );

    companion object {
        val newestFirst: List<PyqYear> = listOf(
            MARCH_2026,
            MARCH_2025,
            MARCH_2024,
            MARCH_2023,
            MARCH_2022,
            PRACTICE_2021,
            MARCH_2020
        )
    }
}

/**
 * Config record for a single (Medium, Subject, Year) entry in the PYQ archive.
 * When [pdfUrl] is populated with a direct HTTPS link (e.g. Firebase Storage / Drive / CDN PDF),
 * "Download PDF" opens/downloads that exact scanned Board Paper PDF directly.
 * When [pdfUrl] is empty, the app generates a crisp, print-ready A4 PDF directly from the structured paper.
 */
data class PyqPaperConfigEntry(
    val medium: Medium,
    val subjectId: String,
    val year: PyqYear,
    val pdfUrl: String = "",
    val paperSetCode: String = "N-${year.yearInt % 100}"
)

/**
 * UI Row item representing one Subject + Year + Medium entry in the PYQ Archive list.
 */
data class PyqPaperListItem(
    val id: String,
    val filterMedium: Medium,
    val effectiveMedium: Medium,
    val subject: SubjectDef,
    val year: PyqYear,
    val totalMarks: Int,
    val durationHours: Int,
    val pdfUrl: String,
    val paperSetCode: String,
    val isLocked: Boolean
)

/**
 * Question item inside an official MSBSHSE Board Question Paper.
 * Intentionally contains ZERO answer keys, ZERO correctIndex, ZERO hints, and ZERO explanations.
 */
data class PyqQuestionItem(
    val label: String,
    val marks: Int,
    val promptText: String,
    val subNote: String = ""
)

/**
 * Main Question Section (e.g. Q.1, Q.2, Q.3, Q.4) inside an Official Board Paper.
 */
data class PyqPaperSection(
    val questionNumberLabel: String,
    val heading: String,
    val sectionMarks: Int,
    val directive: String,
    val questions: List<PyqQuestionItem>
)

/**
 * Complete formatted Maharashtra State Board (SSC) Question Paper without answer key.
 */
data class OfficialBoardQuestionPaper(
    val filterMedium: Medium,
    val effectiveMedium: Medium,
    val subject: SubjectDef,
    val year: PyqYear,
    val boardName: String,
    val examBanner: String,
    val paperSetCode: String,
    val subjectDisplayTitle: String,
    val totalMarks: Int,
    val durationHours: Int,
    val instructionsHeading: String,
    val instructions: List<String>,
    val rightMarksNote: String,
    val sections: List<PyqPaperSection>,
    val pdfUrl: String
)
