package com.example.data.syllabus

import com.example.data.model.ChapterDef
import com.example.data.model.LocalizedText
import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.model.SubjectDef

/**
 * Complete Maharashtra State Board Class 10 (SSC) Revised 2018-19 Curriculum
 * with authentic, strictly localized titles across Marathi, Hindi, and English mediums.
 */
object MaharashtraSscSyllabus {

    private val historySection = LocalizedText("इतिहास", "इतिहास", "History")
    private val polSciSection = LocalizedText("राज्यशास्त्र", "राजनीति विज्ञान", "Political Science")

    val subjects: List<SubjectDef> = listOf(
        // A. Mathematics Part - 1 (Algebra)
        SubjectDef(
            id = "math_1",
            code = "MATH-1",
            category = SubjectCategory.MATH,
            name = LocalizedText(
                marathi = "गणित भाग - १ (बीजगणित)",
                hindi = "गणित भाग - 1 (बीजगणित)",
                english = "Mathematics Part - 1 (Algebra)"
            ),
            subtitle = LocalizedText(
                marathi = "समीकरणे, श्रेढी, अर्थनियोजन व सांख्यिकी",
                hindi = "समीकरण, श्रृंखला, अर्थनियोजन एवं सांख्यिकी",
                english = "Equations, Progressions, Financial Planning & Statistics"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • गणित भाग १", "कक्षा 10 • गणित भाग 1", "Class 10 • Algebra"),
            chapters = listOf(
                ChapterDef("m1_c1", 1, title = LocalizedText("दोन चलांतील रेषीय समीकरणे", "दो चरांकों वाले रैखिक समीकरण", "Linear Equations in Two Variables")),
                ChapterDef("m1_c2", 2, title = LocalizedText("वर्गसमीकरणे", "वर्गसमीकरण", "Quadratic Equations")),
                ChapterDef("m1_c3", 3, title = LocalizedText("अंकगणिती श्रेढी", "अंकगणितीय श्रृंखला", "Arithmetic Progression")),
                ChapterDef("m1_c4", 4, title = LocalizedText("अर्थनियोजन", "अर्थनियोजन", "Financial Planning")),
                ChapterDef("m1_c5", 5, title = LocalizedText("संभाव्यता", "संभाव्यता", "Probability")),
                ChapterDef("m1_c6", 6, title = LocalizedText("सांख्यिकी", "सांख्यिकी", "Statistics"))
            )
        ),

        // B. Mathematics Part - 2 (Geometry)
        SubjectDef(
            id = "math_2",
            code = "MATH-2",
            category = SubjectCategory.MATH,
            name = LocalizedText(
                marathi = "गणित भाग - २ (भूमिती)",
                hindi = "गणित भाग - 2 (भूमिती)",
                english = "Mathematics Part - 2 (Geometry)"
            ),
            subtitle = LocalizedText(
                marathi = "समरूपता, वर्तुळ, त्रिकोणमिती व महत्त्वमापन",
                hindi = "समरूपता, वृत्त, त्रिकोणमिति एवं महत्वमापन",
                english = "Similarity, Circle, Trigonometry & Mensuration"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • गणित भाग २", "कक्षा 10 • गणित भाग 2", "Class 10 • Geometry"),
            chapters = listOf(
                ChapterDef("m2_c1", 1, title = LocalizedText("समरूपता", "समरूपता", "Similarity")),
                ChapterDef("m2_c2", 2, title = LocalizedText("पायथागोरसचे प्रमेय", "पायथागोरस का प्रमेय", "Pythagoras Theorem")),
                ChapterDef("m2_c3", 3, title = LocalizedText("वर्तुळ", "वृत्त", "Circle")),
                ChapterDef("m2_c4", 4, title = LocalizedText("भौमितिक रचना", "भौमितिक रचनाएँ", "Geometric Constructions")),
                ChapterDef("m2_c5", 5, title = LocalizedText("निर्देशक भूमिती", "निर्देशांक भूमिती", "Co-ordinate Geometry")),
                ChapterDef("m2_c6", 6, title = LocalizedText("त्रिकोणमिती", "त्रिकोणमिति", "Trigonometry")),
                ChapterDef("m2_c7", 7, title = LocalizedText("महत्त्वमापन", "महत्वमापन", "Mensuration"))
            )
        ),

        // C. Science & Technology Part - 1
        SubjectDef(
            id = "science_1",
            code = "SCI-1",
            category = SubjectCategory.SCIENCE,
            name = LocalizedText(
                marathi = "विज्ञान आणि तंत्रज्ञान भाग - १",
                hindi = "विज्ञान और प्रौद्योगिकी भाग - 1",
                english = "Science & Technology Part - 1"
            ),
            subtitle = LocalizedText(
                marathi = "भौतिकशास्त्र व रसायनशास्त्र (१० प्रकरणे)",
                hindi = "भौतिकी और रसायन विज्ञान (10 अध्याय)",
                english = "Physics & Chemistry (10 Chapters)"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • विज्ञान भाग १", "कक्षा 10 • विज्ञान भाग 1", "Class 10 • Science 1"),
            chapters = listOf(
                ChapterDef("s1_c1", 1, title = LocalizedText("गुरुत्वाकर्षण", "गुरुत्वाकर्षण", "Gravitation")),
                ChapterDef("s1_c2", 2, title = LocalizedText("मूलद्रव्यांचे आवर्ती वर्गीकरण", "तत्वों का आवर्ती वर्गीकरण", "Periodic Classification of Element")),
                ChapterDef("s1_c3", 3, title = LocalizedText("रासायनिक अभिक्रिया व समीकरणे", "रासायनिक अभिक्रियाएँ और समीकरण", "Chemical Reactions and Equations")),
                ChapterDef("s1_c4", 4, title = LocalizedText("विद्युतधारेचे परिणाम", "विद्युत धारा के प्रभाव", "Effects of Electric Current")),
                ChapterDef("s1_c5", 5, title = LocalizedText("उष्णता", "ऊष्मा", "Heat")),
                ChapterDef("s1_c6", 6, title = LocalizedText("प्रकाशाचे अपवर्तन", "प्रकाश का अपवर्तन", "Refraction of Light")),
                ChapterDef("s1_c7", 7, title = LocalizedText("भिंगे व त्यांचे उपयोग", "लेंस", "Lenses")),
                ChapterDef("s1_c8", 8, title = LocalizedText("धातुविज्ञान", "धातुविज्ञान", "Metallurgy")),
                ChapterDef("s1_c9", 9, title = LocalizedText("कार्बनी संयुगे", "कार्बनिक यौगिक", "Carbon Compounds")),
                ChapterDef("s1_c10", 10, title = LocalizedText("अवकाश मोहिमा", "अंतरिक्ष अभियान", "Space Missions"))
            )
        ),

        // D. Science & Technology Part - 2
        SubjectDef(
            id = "science_2",
            code = "SCI-2",
            category = SubjectCategory.SCIENCE,
            name = LocalizedText(
                marathi = "विज्ञान आणि तंत्रज्ञान भाग - २",
                hindi = "विज्ञान और प्रौद्योगिकी भाग - 2",
                english = "Science & Technology Part - 2"
            ),
            subtitle = LocalizedText(
                marathi = "जीवशास्त्र, पर्यावरण व आपत्ती व्यवस्थापन",
                hindi = "जीवविज्ञान, पर्यावरण एवं आपदा प्रबंधन",
                english = "Biology, Environment & Disaster Management"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • विज्ञान भाग २", "कक्षा 10 • विज्ञान भाग 2", "Class 10 • Science 2"),
            chapters = listOf(
                ChapterDef("s2_c1", 1, title = LocalizedText("आनुवंशिकता व उत्क्रांती", "आनुवंशिकता और उत्क्रांति", "Heredity and Evolution")),
                ChapterDef("s2_c2", 2, title = LocalizedText("सजीवांतील जीवनप्रक्रिया भाग - १", "सजीवों में जीवनप्रक्रिया भाग - 1", "Life Processes in Living Organisms Part - 1")),
                ChapterDef("s2_c3", 3, title = LocalizedText("सजीवांतील जीवनप्रक्रिया भाग - २", "सजीवों में जीवनप्रक्रिया भाग - 2", "Life Processes in Living Organisms Part - 2")),
                ChapterDef("s2_c4", 4, title = LocalizedText("पर्यावरणीय व्यवस्थापन", "पर्यावरणीय प्रबंधन", "Environmental Management")),
                ChapterDef("s2_c5", 5, title = LocalizedText("हरित ऊर्जेच्या दिशेने", "हरित ऊर्जा की दिशा में", "Towards Green Energy")),
                ChapterDef("s2_c6", 6, title = LocalizedText("प्राण्यांचे वर्गीकरण", "प्राणियों का वर्गीकरण", "Animal Classification")),
                ChapterDef("s2_c7", 7, title = LocalizedText("ओळख सूक्ष्मजीवशास्त्राची", "सूक्ष्मजीवविज्ञान का परिचय", "Introduction to Microbiology")),
                ChapterDef("s2_c8", 8, title = LocalizedText("पेशीविज्ञान व जैवतंत्रज्ञान", "कोशिका विज्ञान और जैव प्रौद्योगिकी", "Cell Biology and Biotechnology")),
                ChapterDef("s2_c9", 9, title = LocalizedText("सामाजिक आरोग्य", "सामाजिक स्वास्थ्य", "Social Health")),
                ChapterDef("s2_c10", 10, title = LocalizedText("आपत्ती व्यवस्थापन", "आपदा प्रबंधन", "Disaster Management"))
            )
        ),

        // E. History & Political Science
        SubjectDef(
            id = "history_polsci",
            code = "HIST-PS",
            category = SubjectCategory.SOCIAL,
            name = LocalizedText(
                marathi = "इतिहास व राज्यशास्त्र",
                hindi = "इतिहास और राजनीति विज्ञान",
                english = "History & Political Science"
            ),
            subtitle = LocalizedText(
                marathi = "इतिहास (९ प्रकरणे) + राज्यशास्त्र (५ प्रकरणे)",
                hindi = "इतिहास (9 अध्याय) + राजनीति विज्ञान (5 अध्याय)",
                english = "History (9 Chapters) + Political Science (5 Chapters)"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • इतिहास व राज्यशास्त्र", "कक्षा 10 • इतिहास एवं राजनीति विज्ञान", "Class 10 • History & Civics"),
            chapters = listOf(
                ChapterDef("h_c1", 1, historySection, LocalizedText("इतिहासलेखन : पाश्चात्त्य परंपरा", "इतिहासलेखन : पश्चिमी परंपरा", "Historiography: Development in the West")),
                ChapterDef("h_c2", 2, historySection, LocalizedText("इतिहासलेखन : भारतीय परंपरा", "इतिहासलेखन : भारतीय परंपरा", "Historiography: Indian Tradition")),
                ChapterDef("h_c3", 3, historySection, LocalizedText("उपयोजित इतिहास", "उपयोजित इतिहास", "Applied History")),
                ChapterDef("h_c4", 4, historySection, LocalizedText("भारतीय कलांचा इतिहास", "भारतीय कलाओं का इतिहास", "History of Indian Arts")),
                ChapterDef("h_c5", 5, historySection, LocalizedText("प्रसारमाध्यमे आणि इतिहास", "प्रसार माध्यम और इतिहास", "Mass Media and History")),
                ChapterDef("h_c6", 6, historySection, LocalizedText("करमणुकीची माध्यमे आणि इतिहास", "मनोरंजन के माध्यम और इतिहास", "Entertainment and History")),
                ChapterDef("h_c7", 7, historySection, LocalizedText("खेळ आणि इतिहास", "खेल और इतिहास", "Sports and History")),
                ChapterDef("h_c8", 8, historySection, LocalizedText("पर्यटन आणि इतिहास", "पर्यटन और इतिहास", "Tourism and History")),
                ChapterDef("h_c9", 9, historySection, LocalizedText("ऐतिहासिक ठेव्यांचे जतन", "ऐतिहासिक धरोहरों का संरक्षण", "Heritage Management")),
                ChapterDef("ps_c1", 1, polSciSection, LocalizedText("संविधानाची वाटचाल", "संविधान की प्रगति", "Working of the Constitution")),
                ChapterDef("ps_c2", 2, polSciSection, LocalizedText("निवडणूक प्रक्रिया", "चुनाव प्रक्रिया", "The Electoral Process")),
                ChapterDef("ps_c3", 3, polSciSection, LocalizedText("राजकीय पक्ष", "राजनीतिक दल", "Political Parties")),
                ChapterDef("ps_c4", 4, polSciSection, LocalizedText("सामाजिक व राजकीय चळवळी", "सामाजिक और राजनीतिक आंदोलन", "Social and Political Movements")),
                ChapterDef("ps_c5", 5, polSciSection, LocalizedText("भारतीय लोकशाहीसमोरील आव्हाने", "भारतीय लोकतंत्र के समक्ष चुनौतियाँ", "Challenges faced by Indian Democracy"))
            )
        ),

        // F. Geography
        SubjectDef(
            id = "geography",
            code = "GEOG",
            category = SubjectCategory.SOCIAL,
            name = LocalizedText(
                marathi = "भूगोल",
                hindi = "भूगोल",
                english = "Geography"
            ),
            subtitle = LocalizedText(
                marathi = "भारत आणि ब्राझील तुलनात्मक अभ्यास (९ प्रकरणे)",
                hindi = "भारत और ब्राज़ील तुलनात्मक अध्ययन (9 अध्याय)",
                english = "Comparative Study of India & Brazil (9 Chapters)"
            ),
            textbookLabel = LocalizedText("इयत्ता १० वी • भूगोल", "कक्षा 10 • भूगोल", "Class 10 • Geography"),
            chapters = listOf(
                ChapterDef("g_c1", 1, title = LocalizedText("क्षेत्रभेट", "क्षेत्र अध्ययन", "Field Visit")),
                ChapterDef("g_c2", 2, title = LocalizedText("स्थान व विस्तार", "स्थान एवं विस्तार", "Location and Extent")),
                ChapterDef("g_c3", 3, title = LocalizedText("प्राकृतिक रचना व जलप्रणाली", "प्राकृतिक संरचना एवं अपवाह तंत्र", "Physiography and Drainage")),
                ChapterDef("g_c4", 4, title = LocalizedText("हवामान", "जलवायु", "Climate")),
                ChapterDef("g_c5", 5, title = LocalizedText("नैसर्गिक वनस्पती व प्राणी", "प्राकृतिक वनस्पति एवं वन्य प्राणी", "Natural Vegetation and Wildlife")),
                ChapterDef("g_c6", 6, title = LocalizedText("लोकसंख्या", "जनसंख्या", "Population")),
                ChapterDef("g_c7", 7, title = LocalizedText("मानवी वस्ती", "मानवीय बस्तियाँ", "Human Settlements")),
                ChapterDef("g_c8", 8, title = LocalizedText("अर्थव्यवस्था आणि व्यवसाय", "अर्थव्यवस्था एवं व्यवसाय", "Economy and Occupations")),
                ChapterDef("g_c9", 9, title = LocalizedText("पर्यटन, वाहतूक व संदेशवहन", "पर्यटन, परिवहन एवं संचार", "Tourism, Transport and Communication"))
            )
        ),

        // G1. Marathi Language — ALWAYS strictly in Marathi (Devanagari script) across all mediums
        SubjectDef(
            id = "lang_marathi",
            code = "MAR",
            category = SubjectCategory.LANGUAGE,
            forcedLanguage = Medium.MARATHI,
            name = LocalizedText(
                marathi = "मराठी (कुमारभारती)",
                hindi = "मराठी (अक्षरभारती)",
                english = "मराठी (अक्षरभारती)"
            ),
            subtitle = LocalizedText(
                marathi = "गद्य, पद्य, स्थूलवाचन व व्याकरण",
                hindi = "गद्य, पद्य, स्थूलवाचन व व्याकरण (संपूर्ण मराठी)",
                english = "गद्य, पद्य, स्थूलवाचन व व्याकरण (संपूर्ण मराठी)"
            ),
            textbookLabel = LocalizedText(
                marathi = "बालभारती • मराठी (कुमारभारती)",
                hindi = "बालभारती • मराठी (अक्षरभारती)",
                english = "बालभारती • मराठी (अक्षरभारती)"
            ),
            chapters = listOf(
                ChapterDef("lm_c1", 1, title = LocalizedText("गद्य विभाग (पाठ व आकलन)", "गद्य विभाग (पाठ व आकलन)", "गद्य विभाग (पाठ व आकलन)")),
                ChapterDef("lm_c2", 2, title = LocalizedText("पद्य विभाग (कविता व रसग्रहण)", "पद्य विभाग (कविता व रसग्रहण)", "पद्य विभाग (कविता व रसग्रहण)")),
                ChapterDef("lm_c3", 3, title = LocalizedText("स्थूलवाचन (कुमारभारती / अक्षरभारती)", "स्थूलवाचन (अक्षरभारती)", "स्थूलवाचन (अक्षरभारती)")),
                ChapterDef("lm_c4", 4, title = LocalizedText("व्याकरण व उपयोजित लेखन", "व्याकरण व उपयोजित लेखन", "व्याकरण व उपयोजित लेखन"))
            )
        ),

        // G2. Hindi Language — ALWAYS strictly in Hindi (Devanagari script) across all mediums
        SubjectDef(
            id = "lang_hindi",
            code = "HIN",
            category = SubjectCategory.LANGUAGE,
            forcedLanguage = Medium.HINDI,
            name = LocalizedText(
                marathi = "हिंदी (लोकभारती / लोकवाणी)",
                hindi = "हिंदी (कुमारभारती / लोकभारती)",
                english = "हिंदी (लोकभारती / लोकवाणी)"
            ),
            subtitle = LocalizedText(
                marathi = "गद्य, पद्य, पूरक पठन एवं व्याकरण (संपूर्ण हिंदी)",
                hindi = "गद्य, पद्य, पूरक पठन एवं उपयोजित लेखन",
                english = "गद्य, पद्य, पूरक पठन एवं व्याकरण (संपूर्ण हिंदी)"
            ),
            textbookLabel = LocalizedText(
                marathi = "बालभारती • हिंदी (लोकभारती / लोकवाणी)",
                hindi = "बालभारती • हिंदी (कुमारभारती / लोकभारती)",
                english = "बालभारती • हिंदी (लोकभारती / लोकवाणी)"
            ),
            chapters = listOf(
                ChapterDef("lh_c1", 1, title = LocalizedText("गद्य विभाग (पाठ एवं आकलन)", "गद्य विभाग (पाठ एवं आकलन)", "गद्य विभाग (पाठ एवं आकलन)")),
                ChapterDef("lh_c2", 2, title = LocalizedText("पद्य विभाग (कविता एवं भावार्थ)", "पद्य विभाग (कविता एवं भावार्थ)", "पद्य विभाग (कविता एवं भावार्थ)")),
                ChapterDef("lh_c3", 3, title = LocalizedText("स्थूलवाचन / पूरक पठन", "स्थूलवाचन / पूरक पठन", "स्थूलवाचन / पूरक पठन")),
                ChapterDef("lh_c4", 4, title = LocalizedText("व्याकरण एवं उपयोजित लेखन", "व्याकरण एवं उपयोजित लेखन", "व्याकरण एवं उपयोजित लेखन"))
            )
        ),

        // G3. English Language — ALWAYS strictly in English across all mediums
        SubjectDef(
            id = "lang_english",
            code = "ENG",
            category = SubjectCategory.LANGUAGE,
            forcedLanguage = Medium.ENGLISH,
            name = LocalizedText(
                marathi = "English (My English Coursebook)",
                hindi = "English (My English Coursebook)",
                english = "English (Kumarbharati)"
            ),
            subtitle = LocalizedText(
                marathi = "Prose, Poetry, Rapid Reading & Grammar",
                hindi = "Prose, Poetry, Rapid Reading & Grammar",
                english = "Prose, Poetry, Rapid Reading & Grammar"
            ),
            textbookLabel = LocalizedText(
                marathi = "Balbharati • My English Coursebook",
                hindi = "Balbharati • My English Coursebook",
                english = "Balbharati • English Kumarbharati"
            ),
            chapters = listOf(
                ChapterDef("le_c1", 1, title = LocalizedText("Prose (Textual Passages & Lessons)", "Prose (Textual Passages & Lessons)", "Prose (Kumarbharati Lessons)")),
                ChapterDef("le_c2", 2, title = LocalizedText("Poetry & Poem Appreciation", "Poetry & Poem Appreciation", "Poetry & Poem Appreciation")),
                ChapterDef("le_c3", 3, title = LocalizedText("Rapid Reading & Non-Textual Comprehension", "Rapid Reading & Non-Textual Comprehension", "Rapid Reading & Non-Textual Comprehension")),
                ChapterDef("le_c4", 4, title = LocalizedText("Grammar & Writing Skills (Language Study)", "Grammar & Writing Skills (Language Study)", "Grammar & Writing Skills (Language Study)"))
            )
        )
    )

    fun getSubjectById(id: String): SubjectDef =
        subjects.firstOrNull { it.id == id } ?: subjects.first()

    fun formatChapterLabel(chapter: ChapterDef, medium: Medium): String {
        val prefix = chapter.sectionLabel?.get(medium)?.let { "$it " } ?: ""
        return "$prefix${chapter.number}. ${chapter.title.get(medium)}"
    }

    fun formatChapterLabel(subject: SubjectDef, chapter: ChapterDef, selectedMedium: Medium): String {
        val effective = subject.contentMedium(selectedMedium)
        return formatChapterLabel(chapter, effective)
    }
}
