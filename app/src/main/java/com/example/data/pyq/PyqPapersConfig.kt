package com.example.data.pyq

import com.example.data.model.Medium
import com.example.data.syllabus.MaharashtraSscSyllabus

/**
 * ============================================================================
 *  GURUKUL SSC EXAM MAHARASHTRA — PYQ PDF ARCHIVE CONFIGURATION (2020–2026)
 * ============================================================================
 *
 * Easily configure:
 *  1) Access Rules ([LOCK_OLDER_YEARS_BEHIND_PRO] & [FREE_PREVIEW_YEARS])
 *  2) Direct real PDF links ([pdfUrl]) for any Medium -> Subject -> Year entry.
 *
 * Behavior of "Download PDF":
 *  - If [pdfUrl] is non-empty (e.g. "https://.../ssc_mar2026_science1.pdf"),
 *    tapping "Download PDF" downloads/opens that exact external PDF directly.
 *  - If [pdfUrl] is empty (""), the app automatically generates and saves/prints
 *    a crisp A4 formatted Maharashtra SSC Question Paper PDF (without answer key).
 */
object PyqPapersConfig {

    /**
     * Toggle whether 2020–March 2026 papers require the ₹599 / 6 Months Gurukul Pro plan.
     * When `true`, all years not in [FREE_PREVIEW_YEARS] require Gurukul Pro.
     */
    const val LOCK_OLDER_YEARS_BEHIND_PRO: Boolean = true

    /**
     * Years available as a FREE preview even when [LOCK_OLDER_YEARS_BEHIND_PRO] is true.
     * Empty so all years from 2020 through March 2026 require Gurukul Pro (₹599 / 6 Months).
     */
    val FREE_PREVIEW_YEARS: Set<PyqYear> = emptySet()

    /**
     * Quick check used across UI cards, PDF viewer, and download handlers.
     */
    fun isPaperLocked(year: PyqYear, isProUnlocked: Boolean): Boolean {
        if (!LOCK_OLDER_YEARS_BEHIND_PRO || isProUnlocked) return false
        return year !in FREE_PREVIEW_YEARS
    }

    /**
     * Custom external scanned PDF URLs per (Medium, subjectId, PyqYear).
     *
     * HOW TO ADD A REAL PDF URL:
     * Simply add or edit an entry inside [customPdfUrls] below, e.g.:
     * ```kotlin
     * Triple(Medium.ENGLISH, "science_1", PyqYear.MARCH_2026) to "https://your-cdn.com/papers/sci1_mar2026_en.pdf",
     * Triple(Medium.MARATHI, "math_1", PyqYear.MARCH_2025) to "https://drive.google.com/uc?export=download&id=FILE_ID",
     * ```
     * Note for language subjects (`lang_marathi`, `lang_hindi`, `lang_english`):
     * their effective paper content is always strictly in their own native language.
     */
    private val customPdfUrls: Map<Triple<Medium, String, PyqYear>, String> = mapOf(
        // Marathi Medium — populate actual MSBSHSE scanned PDF URLs here when hosted
        Triple(Medium.MARATHI, "lang_marathi", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "lang_hindi", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "lang_english", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "math_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "math_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "science_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "science_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "history_polsci", PyqYear.MARCH_2026) to "",
        Triple(Medium.MARATHI, "geography", PyqYear.MARCH_2026) to "",

        // Hindi Medium — populate actual MSBSHSE scanned PDF URLs here when hosted
        Triple(Medium.HINDI, "lang_marathi", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "lang_hindi", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "lang_english", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "math_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "math_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "science_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "science_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "history_polsci", PyqYear.MARCH_2026) to "",
        Triple(Medium.HINDI, "geography", PyqYear.MARCH_2026) to "",

        // English Medium — populate actual MSBSHSE scanned PDF URLs here when hosted
        Triple(Medium.ENGLISH, "lang_marathi", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "lang_hindi", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "lang_english", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "math_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "math_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "science_1", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "science_2", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "history_polsci", PyqYear.MARCH_2026) to "",
        Triple(Medium.ENGLISH, "geography", PyqYear.MARCH_2026) to ""
    )

    /**
     * Full structured config matrix across all 3 Mediums × 9 Subjects × 7 Years (189 entries).
     */
    val entries: Map<Medium, Map<String, Map<PyqYear, PyqPaperConfigEntry>>> by lazy {
        Medium.entries.associateWith { medium ->
            MaharashtraSscSyllabus.subjects.associate { subject ->
                subject.id to PyqYear.newestFirst.associateWith { year ->
                    val resolvedMedium = subject.contentMedium(medium)
                    val explicitUrl = customPdfUrls[Triple(medium, subject.id, year)]
                        ?: customPdfUrls[Triple(resolvedMedium, subject.id, year)]
                        ?: ""
                    val setPrefix = when (resolvedMedium) {
                        Medium.MARATHI -> "M"
                        Medium.HINDI -> "H"
                        Medium.ENGLISH -> "E"
                    }
                    PyqPaperConfigEntry(
                        medium = medium,
                        subjectId = subject.id,
                        year = year,
                        pdfUrl = explicitUrl.trim(),
                        paperSetCode = "SSC-$setPrefix-${subject.code}-${year.yearInt}"
                    )
                }
            }
        }
    }

    fun getEntry(medium: Medium, subjectId: String, year: PyqYear): PyqPaperConfigEntry {
        return entries[medium]?.get(subjectId)?.get(year)
            ?: PyqPaperConfigEntry(medium = medium, subjectId = subjectId, year = year)
    }

    fun buildListItems(
        filterMedium: Medium,
        subjectFilterId: String?,
        yearFilter: PyqYear?,
        isProUnlocked: Boolean
    ): List<PyqPaperListItem> {
        val years = if (yearFilter != null) listOf(yearFilter) else PyqYear.newestFirst
        val subjects = if (subjectFilterId != null) {
            MaharashtraSscSyllabus.subjects.filter { it.id == subjectFilterId }
        } else {
            MaharashtraSscSyllabus.subjects
        }
        return buildList {
            for (year in years) {
                for (subject in subjects) {
                    val effectiveMedium = subject.contentMedium(filterMedium)
                    val cfg = getEntry(filterMedium, subject.id, year)
                    val isLanguage = subject.forcedLanguage != null
                    add(
                        PyqPaperListItem(
                            id = "${filterMedium.code}_${subject.id}_${year.code}",
                            filterMedium = filterMedium,
                            effectiveMedium = effectiveMedium,
                            subject = subject,
                            year = year,
                            totalMarks = if (isLanguage) 80 else 40,
                            durationHours = if (isLanguage) 3 else 2,
                            pdfUrl = cfg.pdfUrl,
                            paperSetCode = cfg.paperSetCode,
                            isLocked = isPaperLocked(year, isProUnlocked)
                        )
                    )
                }
            }
        }
    }
}
