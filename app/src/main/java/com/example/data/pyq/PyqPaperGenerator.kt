package com.example.data.pyq

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardPatternQuestionBank

/**
 * Deterministic assembler for authentic Maharashtra State Board (MSBSHSE)
 * Previous Year Question Papers (2020 – March 2026).
 *
 * Strict Rules:
 *  - Language subjects stay strictly in their native script (Marathi / Hindi / English).
 *  - Total marks match MSBSHSE rules: 40 Marks (2 Hours) for Math/Science/Social,
 *    80 Marks (3 Hours) for Marathi/Hindi/English.
 *  - Strictly QUESTION PAPERS ONLY: zero answer keys, zero options, zero hints, zero solutions.
 */
object PyqPaperGenerator {

    private val bracketPrefixRegex = Regex("^\\[[^\\]]{1,80}]\\s*")

    fun generatePaper(
        filterMedium: Medium,
        subject: SubjectDef,
        year: PyqYear
    ): OfficialBoardQuestionPaper {
        val effectiveMedium = subject.contentMedium(filterMedium)
        val isLanguage = subject.category == SubjectCategory.LANGUAGE
        val totalMarks = if (isLanguage) 80 else 40
        val durationHours = if (isLanguage) 3 else 2
        val configEntry = PyqPapersConfig.getEntry(filterMedium, subject.id, year)

        val deterministicSeed =
            ((effectiveMedium.ordinal + 1).toLong() * 131_071L) +
                (subject.id.hashCode().toLong() * 997L) +
                (year.yearInt.toLong() * 31_337L)

        val rawBoardQuestions = BoardPatternQuestionBank.assembleBoardPaper(
            medium = effectiveMedium,
            subject = subject,
            chapter = null,
            tier = subject.officialBoardTier(),
            cachedAiPool = emptyList(),
            shuffleSeed = deterministicSeed
        )

        val sections = buildOfficialSections(
            questions = rawBoardQuestions,
            effectiveMedium = effectiveMedium,
            isLanguage = isLanguage
        )

        val yearDisplay = year.displayLabel.get(effectiveMedium)
        val statusSuffix = year.statusBadge?.get(effectiveMedium)?.let { " ($it)" } ?: ""

        return OfficialBoardQuestionPaper(
            filterMedium = filterMedium,
            effectiveMedium = effectiveMedium,
            subject = subject,
            year = year,
            boardName = boardNameFor(effectiveMedium),
            examBanner = examBannerFor(effectiveMedium, yearDisplay, statusSuffix),
            paperSetCode = configEntry.paperSetCode,
            subjectDisplayTitle = subject.name.get(effectiveMedium),
            totalMarks = totalMarks,
            durationHours = durationHours,
            instructionsHeading = instructionsHeadingFor(effectiveMedium),
            instructions = instructionsFor(effectiveMedium, subject),
            rightMarksNote = rightMarksNoteFor(effectiveMedium),
            sections = sections,
            pdfUrl = configEntry.pdfUrl
        )
    }

    private fun buildOfficialSections(
        questions: List<McqQuestion>,
        effectiveMedium: Medium,
        isLanguage: Boolean
    ): List<PyqPaperSection> {
        val groupedByMarks = questions
            .sortedBy { it.marks }
            .groupBy { it.marks }

        val bucketsInOrder = if (isLanguage) {
            listOf(2, 3, 5, 10, 15)
        } else {
            listOf(2, 3, 5, 10)
        }.filter { !groupedByMarks[it].isNullOrEmpty() }

        val subLetters = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix", "x")

        return bucketsInOrder.mapIndexed { idx, markValue ->
            val sectionNum = idx + 1
            val sectionItems = groupedByMarks[markValue].orEmpty()
            val sectionTotalMarks = sectionItems.sumOf { it.marks }
            val qPrefix = when (effectiveMedium) {
                Medium.MARATHI -> "प्र. $sectionNum"
                Medium.HINDI -> "प्र. $sectionNum"
                Medium.ENGLISH -> "Q.$sectionNum"
            }

            PyqPaperSection(
                questionNumberLabel = qPrefix,
                heading = sectionHeadingFor(effectiveMedium, isLanguage, markValue),
                sectionMarks = sectionTotalMarks,
                directive = sectionDirectiveFor(effectiveMedium, sectionItems.size, markValue),
                questions = sectionItems.mapIndexed { qIdx, q ->
                    val subLabel = subLetters.getOrElse(qIdx) { "${qIdx + 1}" }
                    PyqQuestionItem(
                        label = "($subLabel)",
                        marks = q.marks,
                        promptText = cleanBoardPrompt(q.questionText),
                        subNote = q.chapter
                    )
                }
            )
        }
    }

    /**
     * Removes in-app practice tags like `[३ गुण - शास्त्रीय कारणे]` or `[5 Marks Long Answer]`
     * so the question reads purely like an authentic MSBSHSE printed Board paper.
     */
    internal fun cleanBoardPrompt(raw: String): String {
        val stripped = raw.trim().replace(bracketPrefixRegex, "").trim()
        return stripped.ifBlank { raw.trim() }
    }

    private fun boardNameFor(medium: Medium): String = when (medium) {
        Medium.MARATHI -> "महाराष्ट्र राज्य माध्यमिक व उच्च माध्यमिक शिक्षण मंडळ, पुणे (SSC)"
        Medium.HINDI -> "महाराष्ट्र राज्य माध्यमिक एवं उच्च माध्यमिक शिक्षा बोर्ड, पुणे (SSC)"
        Medium.ENGLISH -> "Maharashtra State Board of Secondary & Higher Secondary Education (SSC)"
    }

    private fun examBannerFor(medium: Medium, yearLabel: String, statusSuffix: String): String = when (medium) {
        Medium.MARATHI -> "इयत्ता १० वी बोर्ड परीक्षा प्रश्नपत्रिका • $yearLabel$statusSuffix"
        Medium.HINDI -> "कक्षा 10 बोर्ड परीक्षा प्रश्नपत्र • $yearLabel$statusSuffix"
        Medium.ENGLISH -> "SSC Class 10 Board Examination Question Paper • $yearLabel$statusSuffix"
    }

    private fun instructionsHeadingFor(medium: Medium): String = when (medium) {
        Medium.MARATHI -> "विद्यार्थ्यांसाठी महत्त्वाच्या सूचना :"
        Medium.HINDI -> "परीक्षार्थियों के लिए महत्वपूर्ण निर्देश :"
        Medium.ENGLISH -> "General Instructions :"
    }

    private fun instructionsFor(medium: Medium, subject: SubjectDef): List<String> = when (medium) {
        Medium.MARATHI -> buildList {
            add("सर्व प्रश्न सोडविणे अनिवार्य आहे.")
            if (subject.category == SubjectCategory.MATH || subject.category == SubjectCategory.SCIENCE) {
                add("कॅल्क्युलेटर (गणकयंत्र) वापरण्यास सक्त मनाई आहे.")
                add("आवश्यक तेथे सुबक व नामनिर्देशित आकृती काढा आणि पायऱ्या स्पष्ट लिहा.")
            } else {
                add("उत्तरे शुद्ध, सुवाच्य अक्षरात आणि मुद्द्यानुसार सविस्तर लिहा.")
            }
            add("उजवीकडील अंक प्रश्नांचे पूर्ण गुण दर्शवितात. (फक्त प्रश्नपत्रिका — उत्तरसूची नाही)")
        }
        Medium.HINDI -> buildList {
            add("सभी प्रश्न हल करना अनिवार्य है।")
            if (subject.category == SubjectCategory.MATH || subject.category == SubjectCategory.SCIENCE) {
                add("कैलकुलेटर का उपयोग करना पूर्णतः वर्जित है।")
                add("आवश्यकतानुसार स्वच्छ एवं नामांकित आकृतियाँ बनाइए तथा चरणबद्ध हल लिखिए।")
            } else {
                add("उत्तर स्वच्छ, सुंदर अक्षरों में तथा बिंदुवार विस्तार से लिखिए।")
            }
            add("दाईं ओर दिए गए अंक पूर्ण अंक दर्शाते हैं। (केवल प्रश्नपत्र — उत्तर कुंजी रहित)")
        }
        Medium.ENGLISH -> buildList {
            add("All questions are compulsory.")
            if (subject.category == SubjectCategory.MATH || subject.category == SubjectCategory.SCIENCE) {
                add("Use of a calculator is strictly not allowed.")
                add("Draw neat, labelled diagrams and show complete step-by-step calculations wherever necessary.")
            } else {
                add("Write answers legibly in well-structured points strictly as per Board marking scheme.")
            }
            add("Figures to the right indicate full marks. (Question Paper Only — No Answer Key)")
        }
    }

    private fun rightMarksNoteFor(medium: Medium): String = when (medium) {
        Medium.MARATHI -> "टीप : उजवीकडील अंक पूर्ण गुण दर्शवितात."
        Medium.HINDI -> "नोट : दाईं ओर के अंक पूर्ण अंक दर्शाते हैं।"
        Medium.ENGLISH -> "Note : Figures to the right indicate full marks."
    }

    private fun sectionHeadingFor(medium: Medium, isLanguage: Boolean, marks: Int): String = when (medium) {
        Medium.MARATHI -> when {
            isLanguage && marks >= 15 -> "उपयोजित लेखन — निबंध / आत्मकथन ($marks गुण)"
            isLanguage && marks >= 10 -> "उपयोजित लेखन — पत्रलेखन / गद्य आकलन ($marks गुण)"
            marks >= 10 -> "संपूर्ण केस-स्टडी व सविस्तर विश्लेषण ($marks गुण)"
            marks >= 5 -> "दीर्घोत्तरी / प्रमेय / HOTS प्रश्न (प्रत्येकी $marks गुण)"
            marks == 3 -> "लघुत्तरी / सकारण स्पष्ट करा (प्रत्येकी ३ गुण)"
            else -> "संकल्पना, शास्त्रीय कारणे व लघु प्रश्न (प्रत्येकी २ गुण)"
        }
        Medium.HINDI -> when {
            isLanguage && marks >= 15 -> "उपयोजित लेखन — निबंध / आत्मकथा ($marks अंक)"
            isLanguage && marks >= 10 -> "उपयोजित लेखन — पत्रलेखन / गद्यांश आकलन ($marks अंक)"
            marks >= 10 -> "विस्तृत केस-स्टडी एवं विश्लेषण ($marks अंक)"
            marks >= 5 -> "दीर्घ उत्तरीय / प्रमेय / HOTS प्रश्न (प्रत्येक $marks अंक)"
            marks == 3 -> "लघु उत्तरीय एवं सकारण स्पष्टीकरण (प्रत्येक 3 अंक)"
            else -> "संकल्पना, वैज्ञानिक कारण एवं लघु प्रश्न (प्रत्येक 2 अंक)"
        }
        Medium.ENGLISH -> when {
            isLanguage && marks >= 15 -> "Writing Skills — Essay / Narrative ($marks Marks)"
            isLanguage && marks >= 10 -> "Writing Skills — Letter / Summary / Comprehension ($marks Marks)"
            marks >= 10 -> "Comprehensive Case Study & Analysis ($marks Marks)"
            marks >= 5 -> "Long Answer / Theorem / HOTS Questions ($marks Marks Each)"
            marks == 3 -> "Solve / Explain in Detail (3 Marks Each)"
            else -> "Short Notes / Scientific Reasons / Analytical (2 Marks Each)"
        }
    }

    private fun sectionDirectiveFor(medium: Medium, count: Int, marksEach: Int): String = when (medium) {
        Medium.MARATHI -> "खालील सर्व $count उपप्रश्न सोडवा (प्रत्येकी $marksEach गुण) :"
        Medium.HINDI -> "निम्नलिखित सभी $count उपप्रश्न हल कीजिए (प्रत्येक $marksEach अंक) :"
        Medium.ENGLISH -> "Attempt all $count sub-questions below ($marksEach marks each) :"
    }
}
