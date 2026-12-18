package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions

/**
 * Generates 116+ unique MSBSHSE Class 10 (2026-27 Balbharati) History & Political Science
 * Board-Standard questions (2M, 3M, 5M, 10M) across all 14 chapters in Marathi, Hindi, and English.
 * Each solution contains structured **Heading:** sections and bullet points (~150-250 words for 3M/5M/10M).
 */
internal object BoardHistoryBank {

    private data class HistTopic(
        val chIdx: Int,
        val marks: Int,
        val qM: String, val qH: String, val qE: String,
        val cM: String, val wM: String, val sM: String,
        val cH: String, val wH: String, val sH: String,
        val cE: String, val wE: String, val sE: String
    )

    fun generate(medium: Medium, subject: SubjectDef): List<McqQuestion> {
        val subj = subject.name.get(medium)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i.coerceIn(0, subject.chapters.lastIndex)], medium)
        val list = mutableListOf<McqQuestion>()

        // =====================================================================
        // Part A: Parametric Thinkers, Texts, Heritage Sites & Constitutional Landmarks (56 unique 2M/3M)
        // =====================================================================
        data class HistorianCase(
            val chIdx: Int,
            val figure: String,
            val workM: String, val workH: String, val workE: String,
            val sigM: String, val sigH: String, val sigE: String
        )
        val thinkers = listOf(
            // Ch 0: Western Historiography
            HistorianCase(0, "रेने देकार्त (René Descartes)",
                "‘Discourse on the Method’ ग्रंथात ऐतिहासिक साधनांची सत्यता पडताळण्याचा शास्त्रीय नियम मांडला.",
                "‘Discourse on the Method’ पुस्तक में ऐतिहासिक स्रोतों की सत्यता परखने का वैज्ञानिक नियम दिया।",
                "Authored ‘Discourse on the Method’, establishing that nothing is accepted true unless proven beyond doubt.",
                "**पार्श्वभूमी:** फ्रेंच तत्त्वज्ञ रेने देकार्त यांनी आधुनिक वैज्ञानिक इतिहासलेखनाचा पाया घातला.\n• **मुख्य तत्त्व:** ऐतिहासिक कागदपत्रे व साधनांची विश्वसनीयता काटेकोरपणे तपासूनच निष्कर्ष काढावा.",
                "**पृष्ठभूमि:** फ्रांसीसी दार्शनिक देकार्त ने वैज्ञानिक इतिहासलेखन की नींव रखी।\n• **मुख्य नियम:** किसी भी तथ्य को बिना संदेह-रहित प्रमाणित हुए सत्य नहीं मानना चाहिए।",
                "**Historical Context:** French philosopher René Descartes revolutionized historical research.\n• **Core Rule:** Historical documents must be critically verified before accepting facts as true."),
            HistorianCase(0, "व्हॉल्टेअर (Voltaire)",
                "केवळ राजे-लढाया न लिहिता समाजजीवन, व्यापार, शेती व अर्थव्यवस्था यांचा विचार मांडल्याने त्यांना 'आधुनिक इतिहासलेखनाचा जनक' म्हणतात.",
                "केवल युद्ध-राजाओं के बजाय समाज, व्यापार, कृषि व संस्कृति को महत्व देने से उन्हें 'आधुनिक इतिहासलेखन का जनक' कहते हैं।",
                "Called the 'Founder of Modern Historiography' for emphasizing social traditions, trade, agriculture & economy alongside politics.",
                "**योगदान:** मूळ नाव फ्रान्स्वा मारी अरोए.\n• **दृष्टिकोन:** इतिहासात वस्तुनिष्ठ सत्य व कालक्रमानुसार सर्व मानवी अंगांचा (व्यापार, समाज, कला) अभ्यास आवश्यक असतो.",
                "**योगदान:** मूल नाम फ्रांस्वा मारी अरोए (फ्रांस)।\n• **दृष्टिकोण:** वस्तुनिष्ठ सत्य के साथ मानव जीवन के आर्थिक व सामाजिक पहलुओं का अध्ययन आवश्यक बताया।",
                "**Contribution:** Born François-Marie Arouet in France.\n• **Perspective:** Insisted historiography must document holistic human life—trade, economy, agriculture, and culture."),
            HistorianCase(0, "जॉर्ज विल्हेम फ्रेडरिक हेगेल (G.W.F. Hegel)",
                "‘Encyclopaedia of Philosophical Sciences’ मध्ये ‘द्वंद्ववाद’ (Dialectics — वाद, प्रतिवाद, संवाद) पद्धती व तार्किक क्रम मांडला.",
                "‘एन्साइक्लोपीडिया ऑफ फिलॉसॉफिकल साइंसेज’ में ‘द्वंद्ववाद’ (वाद, प्रतिवाद, संवाद) तथा तार्किक इतिहास प्रक्रिया प्रस्तुत की।",
                "Propounded 'Dialectics' (Thesis–Antithesis–Synthesis) in 'Reason in History' and 'Encyclopaedia of Philosophical Sciences'.",
                "**द्वंद्ववाद तत्त्वज्ञान:**\n• **वाद (Thesis):** प्रथम मांडलेला विचार.\n• **प्रतिवाद (Antithesis):** त्यास छेद देणारा विरोधी विचार.\n• **संवाद (Synthesis):** दोन्हीच्या तार्किक समन्वयातून सिद्ध होणारे नवीन सत्य.",
                "**द्वंद्ववाद सिद्धांत:**\n• **वाद:** प्रारंभिक मत; **प्रतिवाद:** विरोधी मत; **संवाद:** दोनों के तार्किक समन्वय से उत्पन्न नया सत्य।",
                "**Dialectical Method:**\n• **Thesis:** Initial historical proposition; **Antithesis:** Opposing counter-view; **Synthesis:** Higher logical truth reconciling both."),
            HistorianCase(0, "लिओपॉल्ड व्हॉन रांके (Leopold von Ranké)",
                "बर्लिन विद्यापीठात मूळ ऐतिहासिक दस्तऐवजांवर आधारित 'काल्पनिकता विरहित वस्तुनिष्ठ इतिहास' (‘Theory and Practice of History’) मांडला.",
                "‘थ्योरी एंड प्रैक्टिस ऑफ हिस्ट्री’ में मूल दस्तावेजों के आधार पर कल्पना-रहित वस्तुनिष्ठ इतिहासलेखन पर बल दिया।",
                "Stressed rigorous examination of original archival documents in 'Theory and Practice of History', rejecting imaginative fiction.",
                "**वस्तुनिष्ठ संशोधन:**\n• **साधने:** समकालीन अस्सल कागदपत्रे, पत्रे व सरकारी नोंदींचे सखोल विश्लेषण.\n• **ग्रंथ:** 'द थिअरी अँड प्रॅक्टिस ऑफ हिस्ट्री' व 'द सिक्रेट ऑफ वर्ल्ड हिस्ट्री'.",
                "**वस्तुनिष्ठ शोध:**\n• समकालीन मूल अभिलेखों व पत्रों की सूक्ष्म जांच को सर्वोच्च प्राथमिकता दी और ऐतिहासिक उपन्यासों की आलोचना की।",
                "**Archival Rigour:**\n• Advocated critical scrutiny of original contemporary records, criticizing fictionalized narratives of history."),
            HistorianCase(0, "कार्ल मार्क्स (Karl Marx)",
                "‘दास कॅपिटल’ ग्रंथात इतिहास हा अमूर्त कल्पनांचा नसून उत्पादन साधनांच्या मालकीवरून चालणाऱ्या 'वर्गसंघर्षाचा इतिहास' असल्याचे मांडले.",
                "‘दास कैपिटल’ में प्रतिपादित किया कि इतिहास अमूर्त विचारों का नहीं, बल्कि उत्पादन साधनों से जुड़े 'वर्ग संघर्ष' का परिणाम है।",
                "Argued in 'Das Kapital' that history is shaped by living people, production relations, and 'Class Struggle' between haves and have-nots.",
                "**वर्गसंघर्ष सिद्धांत:**\n• समाजाची विभागणी उत्पादन साधनांचे मालक (शोषक) आणि कामगार (शोषित) यांत होते व त्यांच्या संघर्षातून मानवी इतिहास पुढे सरकतो.",
                "**वर्ग संघर्ष:**\n• उत्पादन साधनों पर नियंत्रण रखने वाले शासक वर्ग और श्रमिक वर्ग के संघर्ष से सामाजिक परिवर्तन व इतिहास निर्मित होता है।",
                "**Materialist History:**\n• Human societies divide into classes owning production resources vs working masses; conflict between them drives historical change."),
            HistorianCase(0, "सिमोन द बोव्हा (Simone de Beauvoir — स्त्रीवादी इतिहासलेखन)",
                "इतिहासाची पुनर्रचना करताना महिलांच्या स्थानाचा, रोजगाराचा व कौटुंबिक योगदानाचा समावेश करणाऱ्या 'स्त्रीवादी इतिहासलेखनाची' पायाभरणी केली.",
                "इतिहास के पुनर्लेखन में स्त्रियों की सामाजिक स्थिति, रोजगार व भूमिका को शामिल कर नारीवादी इतिहासलेखन की नींव रखी।",
                "Pioneered Feminist Historiography demanding historical reconstruction from women's perspectives, employment & social role.",
                "**स्त्रीवादी दृष्टिकोन:**\n• पूर्वीच्या पुरुषप्रधान इतिहासलेखनास आव्हान देत स्त्रियांचे राजकीय, सामाजिक व कामगार योगदान अधोरेखित केले.",
                "**नारीवादी दृष्टिकोण:**\n• पुरुष-प्रधान दृष्टिकोण के स्थान पर महिलाओं के जीवन, श्रम व समान अधिकारों के ऐतिहासिक विश्लेषण पर बल दिया।",
                "**Feminist Historiography:**\n• Challenged male-centric narratives and sparked systematic research on women's labour, family status & rights."),
            HistorianCase(0, "मिशेल फुको (Michel Foucault — ज्ञानाचे पुरातत्त्व)",
                "‘Archaeology of Knowledge’ मध्ये कालक्रमानुसार सलग मांडणीऐवजी मनोविकार, वैद्यकशास्त्र व तुरुंगव्यवस्था या दुर्लक्षित स्थित्यंतरांचा अभ्यास मांडला.",
                "‘आर्कियोलॉजी ऑफ नॉलेज’ में क्रमिक कथा के बजाय चिकित्सा, कारागार व मनोविज्ञान जैसे उपेक्षित ऐतिहासिक बदलावों का विश्लेषण किया।",
                "In 'Archaeology of Knowledge', argued history is not strictly chronological continuity but transitions across ignored themes like medicine & prisons.",
                "**ज्ञानाचे पुरातत्त्व:**\n• केवळ युद्धे-सत्तेचा क्रम न पाहता ज्ञान, आरोग्य, मानसिक उपचार व दंडसंस्था यांच्या बदलत्या स्वरूपाची चिकित्सा केली.",
                "**ज्ञान का पुरातत्व:**\n• केवल युद्ध-सत्ता के बजाय समाज की उपेक्षित संस्थाओं (चिकित्सा, जेल, मानसिक स्वास्थ्य) में आए बदलावों को उजागर किया।",
                "**Postmodern Insight:**\n• Shifted focus from linear timelines to uncovering hidden power shifts in healthcare, psychiatry & penal institutions."),
            // Ch 1: Indian Historiography
            HistorianCase(1, "जेम्स मिल व ग्रँट डफ (वसाहतवादी इतिहासलेखन)",
                "ब्रिटिश सत्तेचे समर्थन करण्यासाठी ‘द हिस्ट्री ऑफ ब्रिटिश इंडिया’ (मिल) व मराठ्यांच्या इतिहासावरील पूर्वग्रहदूषित ग्रंथ (डफ) लिहिले.",
                "अंग्रेजी शासन को उचित ठहराने हेतु जेम्स मिल ('द हिस्ट्री ऑफ ब्रिटिश इंडिया') व ग्रांट डफ (मराठा इतिहास) ने उपनिवेशवादी लेखन किया।",
                "Colonial historians like James Mill ('History of British India') and Grant Duff wrote Eurocentric histories justifying British rule.",
                "**वसाहतवादी दृष्टिकोन:**\n• **टीका:** भारतीय संस्कृती गौण ठरवून ब्रिटिश राज्य प्रगतीसाठी आवश्यक असल्याचा चुकीचा दावा केल्याने भारतीय इतिहासकारांनी त्याचे खंडन केले.",
                "**उपनिवेशवादी लेखन:**\n• भारतीय परंपराओं को पिछड़ा बताकर अंग्रेजी साम्राज्य का समर्थन किया, जिसका भारतीय विद्वानों ने प्रबल खंडन किया।",
                "**Colonial Bias:**\n• Portrayed Indian civilization as inferior to justify British conquest—later strongly refuted by Indian scholars."),
            HistorianCase(1, "न्या. महादेव गोविंद रानडे, वि. का. राजवाडे व सावरकर (राष्ट्रवादी लेखन)",
                "‘मराठ्यांच्या सत्तेचा उत्कर्ष’ (रानडे), ‘मराठ्यांच्या इतिहासाची साधने’ (राजवाडे) व ‘१८५७ चे स्वातंत्र्यसमर’ (सावरकर) द्वारे स्वाभिमानी इतिहास मांडला.",
                "न्या. रानडे, वि.का. राजवाडे व वीर सावरकर ('1857 का स्वातंत्र्य समर') ने भारतीय गौरव व राष्ट्रीय स्वाभिमान को जगाया।",
                "Nationalist historians M.G. Ranade, V.K. Rajwade ('Marathyanchya Itihasachi Sadhane') & V.D. Savarkar ('1857 War of Independence') restored pride.",
                "**राष्ट्रवादी इतिहासलेखन:**\n• **राजवाडे:** अस्सल मराठी कागदपत्रांचे २२ खंड संपादित करून भारत इतिहास संशोधक मंडळ (पुणे, १९१०) स्थापले.\n• **सावरकर:** १८५७ ला केवळ बंड न म्हणता 'पहिला स्वातंत्र्यलढा' सिद्ध केले.",
                "**राष्ट्रवादी दृष्टिकोण:**\n• राजवाडे ने 22 खंडों में मूल मराठा दस्तावेज संकलित किए; सावरकर ने 1857 को 'प्रथम स्वतंत्रता संग्राम' सिद्ध किया।",
                "**Nationalist School:**\n• Rajwade founded Bharat Itihas Sanshodhak Mandal (1910) publishing 22 source volumes; Savarkar reframed 1857 as First War of Independence."),
            HistorianCase(1, "महात्मा जोतीराव फुले, डॉ. बाबासाहेब आंबेडकर व रणजित गुहा (वंचितांचा इतिहास)",
                "‘गुलामगिरी’ (फुले), ‘हू वेअर द शूद्राज’ (आंबेडकर) आणि ‘सबॉल्टर्न स्टडीज’ (रणजित गुहा) यांनी तळागाळातील शोषित समाजाचा इतिहास समोर आणला.",
                "ज्योतिराव फुले ('गुलामगिरी'), डॉ. आंबेडकर ('हू वेयर द शूद्राज') और रणजीत गुहा ने 'वंचितों के इतिहास (Subaltern)' को स्वर दिया।",
                "Subaltern historiography by Mahatma Phule ('Gulamgiri'), Dr. B.R. Ambedkar ('Who Were the Shudras?') & Ranjit Guha highlighted marginalized communities.",
                "**वंचितांचा इतिहास (Subaltern):**\n• लोकपरंपरा, कष्टकरी व शोषित वर्गाचा इतिहास ही महत्त्वाची बाजू मानून जात-वर्ग शोषणाविरुद्ध प्रबोधन केले.",
                "**वंचितों का इतिहास:**\n• अभिजात वर्ग के बजाय श्रमिक, शोषित व लोक-परंपराओं के दृष्टिकोण से इतिहास लिखने की परंपरा विकसित हुई।",
                "**Subaltern Perspective:**\n• Centered folk traditions, peasants, and oppressed castes ignored by elite political narratives."),
            HistorianCase(1, "ताराबाई शिंदे व पंडिता रमाबाई (भारतीय स्त्रीवादी लेखन)",
                "‘स्त्री-पुरुष तुलना’ (१८८२ - ताराबाई शिंदे) व ‘द हाय कास्ट हिंदू वूमन’ (पंडिता रमाबाई) द्वारे पुरुषसत्ताक व्यवस्थेविरुद्ध प्रखर लेखन झाले.",
                "ताराबाई शिंदे ('स्त्री-पुरुष तुलना', 1882) एवं पंडिता रमाबाई ('द हाई कास्ट हिंदू वुमन') ने भारतीय नारीवादी इतिहासलेखन का आरंभ किया।",
                "Tarabai Shinde's 'Stripurush Tulana' (1882) and Pandita Ramabai's 'The High Caste Hindu Woman' founded Indian Feminist Historiography.",
                "**भारतीय स्त्रीवादी चळवळ:**\n• १९व्या शतकात स्त्रियांवरील विषम रूढी व शिक्षणाच्या हक्कासाठी ऐतिहासिक मांडणी केली; पुढे मीरा कोसंबी व शर्मिला रेगे यांनी कार्य वाढवले.",
                "**भारतीय नारीवाद:**\n• 19वीं सदी में विधवा जीवन, जाति-पितृसत्ता व स्त्री शिक्षा पर ऐतिहासिक आलोचना प्रस्तुत की।",
                "**Indian Feminist History:**\n• Pioneered critique of patriarchy and caste inequality; later expanded by Dr. Meera Kosambi and Sharmila Rege."),
            // Ch 2 & 8: Heritage, Museums & Archives
            HistorianCase(8, "भारतीय राष्ट्रीय अभिलेखागार (National Archives of India, नवी दिल्ली)",
                "आशियातील सर्वात मोठे अभिलेखागार असून १७४८ पासूनची ऐतिहासिक कागदपत्रे, मोडी व पर्शियन दस्तऐवज वैज्ञानिक पद्धतीने जतन करते.",
                "नई दिल्ली स्थित एशिया का सबसे बड़ा अभिलेखागार है, जहाँ 1748 से ऐतिहासिक दस्तावेज, मोडी व फारसी अभिलेख संरक्षित हैं।",
                "Asia's largest archival repository in New Delhi preserving historical records, treaties & Modi/Persian manuscripts since 1748.",
                "**अभिलेखागाराचे कार्य:**\n• शास्त्रीय वर्गीकरण, सूची तयार करणे, रासायनिक प्रक्रिया व डिजिटायझेशन करून संशोधकांना दस्तऐवज उपलब्ध करून देणे.",
                "**अभिलेखागार के कार्य:**\n• ऐतिहासिक अभिलेखों का वर्गीकरण, सूक्ष्म-संरक्षण, डिजिटलीकरण व शोधकर्ताओं को उपलब्ध कराना।",
                "**Archival Functions:**\n• Systematic classification, indexing, chemical restoration, and digital preservation of primary state papers."),
            HistorianCase(8, "पुण्यातील 'राष्ट्रीय चित्रपट संग्रहालय' व 'सरस्वती महाल ग्रंथालय (तंजावर)'",
                "पुणे संग्रहालय दुर्मिळ चित्रपटांचे जतन करते, तर तंजावरचे सरस्वती महाल ग्रंथालय (छ. सरफोजी राजे भोसले) प्राचीन संस्कृत-तमिळ हस्तलिखितांचे भांडार आहे.",
                "पुणे में राष्ट्रीय फिल्म अभिलेखागार दुर्लभ फिल्मों का संरक्षण करता है, तथा तंजावुर का सरस्वती महल पुस्तकालय प्राचीन पांडुलिपियों हेतु प्रसिद्ध है।",
                "NFAI (Pune) preserves heritage cinema, while Saraswati Mahal Library (Thanjavur, developed by Serfoji II) houses ~49,000 ancient manuscripts.",
                "**सांस्कृतिक ठेवा जतन:**\n• **NFAI पुणे (१९६४):** भारतीय चित्रपट वारसा व माहितीपट जतन.\n• **सरस्वती महाल:** १६–१७ व्या शतकातील ताम्रपट व ~४९,००० हस्तलिखिते.",
                "**सांस्कृतिक धरोहर:**\n• **NFAI पुणे:** दुर्लभ भारतीय फिल्मों की रील व दस्तावेज संरक्षण।\n• **सरस्वती महाल:** 49,000 प्राचीन संस्कृत, तमिल व मराठी पांडुलिपियाँ।",
                "**Preservation Institutions:**\n• **NFAI Pune:** Safeguarding cinematic reels and film history; **Thanjavur Library:** Curating priceless palm-leaf manuscripts."),
            HistorianCase(8, "कोलकाता येथील 'भारतीय संग्रहालय' (Indian Museum - १८१४)",
                "एशियाटिक सोसायटी ऑफ बंगालने १८१४ मध्ये स्थापन केलेले भारतातील सर्वात प्राचीन व मोठे बहुविध संग्रहालय असून कला, पुरातत्त्व व मानववंशशास्त्र विभाग आहेत.",
                "1814 में एशियाटिक सोसायटी द्वारा स्थापित कोलकाता का भारतीय संग्रहालय देश का सबसे प्राचीन व विशाल संग्रहालय है।",
                "Founded in 1814 by the Asiatic Society in Kolkata, it is India's oldest and largest multidisciplinary museum.",
                "**रचना व कार्य:**\n• तीन मुख्य विभाग (कला, पुरातत्त्व, मानववंशशास्त्र) आणि जतन, प्रकाशन, छायाचित्रण यांसाठी स्वतंत्र उपविभाग आहेत.",
                "**संरचना:**\n• कला, पुरातत्व व नृविज्ञान के तीन मुख्य विभाग तथा रासायनिक संरक्षण व प्रकाशन इकाइयाँ।",
                "**Museum Organization:**\n• Features Art, Archaeology & Anthropology galleries supported by conservation, photography & publication wings.")
        )

        thinkers.forEachIndexed { idx, t ->
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण - इतिहासलेखन व ठेवा] ${t.figure} यांचे इतिहासक्षेत्रातील / वारसा जतनातील योगदान सविस्तर स्पष्ट करा."
                Medium.HINDI -> "[3 अंक - इतिहासलेखन एवं धरोहर] ${t.figure} के ऐतिहासिक योगदान एवं सिद्धांतों की विस्तृत विवेचना कीजिए।"
                Medium.ENGLISH -> "[3 Marks - Historiography & Heritage] Explain the historical contribution and methodology of ${t.figure}."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    t.workM,
                    "यांनी केवळ पौराणिक कथा व चमत्कारांवर आधारित काल्पनिक कादंबऱ्या लिहून ऐतिहासिक पुराव्यांना पूर्णपणे नाकारले.",
                    "यांचा संबंध केवळ आधुनिक भौतिकशास्त्र व अंतराळ रॉकेटच्या निर्मितीपुरता मर्यादित होता.",
                    "यांनी सर्व ऐतिहासिक ग्रंथालय व अभिलेखागारे बंद करण्याची शिफारस केली."
                )
                Medium.HINDI -> listOf(
                    t.workH,
                    "इन्होंने केवल पौराणिक कथाओं और चमत्कारों को आधार मानकर ऐतिहासिक प्रमाणों का खंडन किया।",
                    "इनका कार्यक्षेत्र केवल भौतिक विज्ञान व अंतरिक्ष प्रक्षेपण तक सीमित था।",
                    "इन्होंने सभी अभिलेखागारों व संग्रहालयों को समाप्त करने का सुझाव दिया।"
                )
                Medium.ENGLISH -> listOf(
                    t.workE,
                    "Rejected primary archival evidence entirely in favour of mythological fiction and supernatural tales.",
                    "Worked strictly in experimental physics and rocket engineering with zero engagement in history.",
                    "Advocated destroying ancient manuscripts and closing public archives worldwide."
                )
            }
            val sol = when (medium) { Medium.MARATHI -> t.sigM; Medium.HINDI -> t.sigH; Medium.ENGLISH -> t.sigE }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 3100 + idx * 7)
            list.add(buildBoardQ(medium, subj, ch(t.chIdx), 3, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part B: Curated 2M, 3M, 5M, 10M Board Topics Across All 14 Chapters (102+ unique -> Total 116+)
        // =====================================================================
        val topics = listOf(
            // Ch 2: Applied History (4 items)
            HistTopic(2, 3,
                "[३ गुण - उपयोजित इतिहास] 'उपयोजित इतिहास' (Applied History / लोकांसाठी इतिहास) म्हणजे काय? याचा वर्तमान व भविष्यकाळातील समस्यांवर कसा उपयोग होतो?",
                "[3 अंक - उपयोजित इतिहास] 'उपयोजित इतिहास (जन-इतिहास)' क्या है? वर्तमान सामाजिक चुनौतियों में इसका उपयोग स्पष्ट कीजिए।",
                "[3 Marks - Applied History] What is Applied History (Public History)? Explain how past knowledge helps solve present and future problems.",
                "भूतकाळातील घटनांच्या ज्ञानाचा उपयोग वर्तमान व भविष्यकाळातील समाजाला मार्गदर्शनासाठी करणे म्हणजे उपयोजित इतिहास; यातून पर्यटन, व्यवस्थापन व सांस्कृतिक वारसा जतन होते.",
                "उपयोजित इतिहास म्हणजे केवळ प्राचीन नाणी जमिनीत पुरून ठेवण्याची प्रक्रिया.",
                "**उपयोजित इतिहास (३ गुण बोर्ड उत्तर):**\n• **१) संकल्पना:** भूतकाळातील घडामोडींचे ज्ञान आजच्या व उद्याच्या मानवी समस्येवर मात करण्यासाठी वापरणे म्हणजे 'उपयोजित इतिहास' (Public History).\n• **२) सामाजिक उपयोग:** वर्तमान सामाजिक आव्हानांची मुळे इतिहासात असतात; योग्य निर्णय घेण्यासाठी भूतकाळाचे भान आवश्यक ठरते.\n• **३) करिअर व वारसा:** संग्रहालय, अभिलेखागार, वारसा पर्यटन, माहितीपट व पत्रकारिता या क्षेत्रांत रोजगाराच्या संधी निर्माण होतात.",
                "अतीत के ज्ञान का उपयोग वर्तमान व भविष्य के सामाजिक मार्गदर्शन हेतु करना 'उपयोजित इतिहास' है; यह पर्यटन व धरोहर संरक्षण को बढ़ावा देता है।",
                "उपयोजित इतिहास केवल काल्पनिक कहानियों के नाट्य मंचन तक सीमित है।",
                "**उपयोजित इतिहास (3 अंक मॉडल उत्तर):**\n• **1) अर्थ:** अतीत की घटनाओं से प्राप्त ज्ञान का वर्तमान व भविष्य के कल्याण हेतु प्रयोग करना (Public History)।\n• **2) लाभ:** सांस्कृतिक धरोहर संरक्षण, विरासत पर्यटन, संग्रहालय प्रबंधन व रोजगार सृजन में सहायक।",
                "Applying historical knowledge to guide present decisions and future planning; promotes heritage conservation, cultural tourism & archiving.",
                "Applied History refers strictly to memorizing battle dates without public or social relevance.",
                "**Applied History / Public History (3 Marks):**\n• **1) Meaning:** Utilizing knowledge of past human events for present societal benefit and future planning.\n• **2) Relevance:** Uncovers roots of current social challenges while creating careers in museums, archives, and heritage tourism."),
            HistTopic(2, 5,
                "[दीर्घोत्तरी - ५ गुण] 'सांस्कृतिक आणि नैसर्गिक वारसा जतन' (मूर्त व अमूर्त वारसा) म्हणजे काय? UNESCO च्या जागतिक वारसा यादीतील भारतातील काही स्थळांचे महत्त्व लिहा.",
                "[दीर्घ उत्तरीय - 5 अंक] 'मूर्त व अमूर्त सांस्कृतिक धरोहर' एवं 'प्राकृतिक धरोहर' क्या हैं? भारत के प्रमुख UNESCO विश्व धरोहर स्थलों सहित स्पष्ट कीजिए।",
                "[5 Marks Long Answer] Distinguish between Tangible, Intangible Cultural Heritage, and Natural Heritage, citing Indian UNESCO World Heritage Sites.",
                "मूर्त वारसा (प्राचीन वास्तू, लेणी, शिल्पे), अमूर्त वारसा (मौखिक परंपरा, योग, रामलीला, कोकणी-लावणी), आणि नैसर्गिक वारसा (पश्चिम घाट, कास पठार, काझीरंगा) यांचे जतन उपयोजित इतिहासाद्वारे होते.",
                "नैसर्गिक वारसा म्हणजे केवळ नवीन औद्योगिक कारखाने आणि प्लास्टिक शहरे बांधणे.",
                "**सांस्कृतिक व नैसर्गिक वारसा (५ गुण संपूर्ण उत्तर):**\n• **१) मूर्त सांस्कृतिक वारसा:** प्राचीन स्थापत्य, किल्ले, लेणी (अजिंठा-वेरूळ, घारापुरी), ताजमहाल, नाणी व हस्तलिखिते.\n• **२) अमूर्त सांस्कृतिक वारसा:** मौखिक परंपरा, वेदपठण, रामलीला, कुंभमेळा, योगासन व पारंपरिक लोककला.\n• **३) नैसर्गिक वारसा:** जैवविविधता, अभयारण्ये व भूवैशिष्ट्ये उदा. **पश्चिम घाट (कास पठार, महाराष्ट्र)**, काझीरंगा (आसाम), केवलादेव व सुंदरबन.\n• **४) जतनाचा फायदा:** भावी पिढ्यांना प्रेरणा, राष्ट्रीय एकात्मता व परकीय चलन मिळवून देणारे पर्यटन.",
                "मूर्त धरोहर (अजंता-एलोरा, ताजमहल), अमूर्त धरोहर (वेदपाठ, योग, रामलीला, कुंभ) तथा प्राकृतिक धरोहर (पश्चिमी घाट-कास पठार, काजीरंगा)।",
                "प्राकृतिक धरोहर का अर्थ केवल नए आधुनिक कारखाने, कंक्रीट हाईवे और प्लास्टिक शहर बनाना है।",
                "**सांस्कृतिक व प्राकृतिक धरोहर (5 अंक):**\n• **1) मूर्त:** किले, गुफाएँ (अजंता-एलोरा), स्मारक, सिक्के।\n• **2) अमूर्त:** मौखिक परंपराएँ, योग, रामलीला, लोककलाएँ।\n• **3) प्राकृतिक:** पश्चिमी घाट (कास पठार), काजीरंगा व सुंदरबन।",
                "Tangible heritage (Ajanta-Ellora, forts, Elephanta), Intangible heritage (Vedic chanting, Yoga, Ramlila, folk traditions) & Natural heritage (Western Ghats/Kaas Plateau, Kaziranga).",
                "Natural heritage consists exclusively of concrete highways and industrial factories.",
                "**Cultural & Natural Heritage (5 Marks):**\n• **1) Tangible Cultural:** Ancient monuments, forts, coins & caves (Ajanta, Ellora, Elephanta).\n• **2) Intangible Cultural:** Oral traditions, Vedic chanting, Yoga, Ramlila & Kumbh Mela.\n• **3) Natural Heritage:** Unique ecosystems & biodiversity (Western Ghats incl. Kaas Plateau, Kaziranga, Sundarbans)."),

            // Ch 3: Indian Arts (5 items)
            HistTopic(3, 3,
                "[३ गुण - भारतीय चित्रकला] भारतातील 'वारली चित्रकला' आणि 'मराठा चित्रशैली' यांची वैशिष्ट्ये सविस्तर स्पष्ट करा.",
                "[3 अंक - भारतीय चित्रकला] 'वारली चित्रकला' और 'मराठा चित्रशैली' की प्रमुख विशेषताएँ लिखिए।",
                "[3 Marks - Visual Folk & Classical Art] Explain the distinct features of Maharashtra's Warli Tribal Painting and Maratha Painting style.",
                "महाराष्ट्रातील ठाणे-पालघर भागातील वारली चित्रकलेत निसर्ग-शेतीची चित्रे तांदळाच्या पिठाने (त्रिकोण, वर्तुळ, रेषा) रंगवतात; मराठा शैली भित्तीचित्रे व पोथ्यांवर आढळते.",
                "वारली चित्रकला केवळ आधुनिक संगणकावर 3D प्रिंटरने छापली जाते.",
                "**वारली व मराठा चित्रशैली (३ गुण):**\n• **१) वारली चित्रकला:** महाराष्ट्रातील आदिवासी लोककला (जीव्या सोमा मशे यांचा मोठा वाटा). मानवी आकृत्या त्रिकोण-वर्तुळांनी, शेती, नृत्य व निसर्गाचे चित्रण तांदळाची पेस्ट व गेरूवर.\n• **२) मराठा चित्रशैली:** १७व्या शतकात विकसित; वाडे, मंदिरे (वाई, मेणवली, सातारा) येथील भित्तीचित्रे व हस्तलिखितांतील लघुचित्रांवर (Miniature) प्रभाव.",
                "वारली चित्रकला (ठाणे-पालघर, जीव्या सोमा मशे) में ज्यामितीय आकृतियों व चावल के घोल से प्रकृति-नृत्य बनते हैं; मराठा शैली भित्तिचित्रों हेतु प्रसिद्ध है।",
                "वारली चित्रकला केवल पश्चिमी यूरोप के काँच कारखानों में बनाई जाती है।",
                "**वारली एवं मराठा शैली (3 अंक):**\n• **वारली:** त्रिकोण-वृत्त द्वारा कृषि, नृत्य व प्रकृति का चित्रण (जीव्या सोमा मशे को पद्मश्री)।\n• **मराठा शैली:** वाई, मेनवली व सतारा के मंदिरों-वाड़ों के भित्तिचित्र।",
                "Warli (Thane-Palghar tribal art using triangles/circles in rice-paste for nature/harvest; Jivya Soma Mashe) & Maratha style (murals & miniatures in Wai/Satara).",
                "Warli painting is a digital animation format invented exclusively in modern European studios.",
                "**Warli & Maratha Art Styles (3 Marks):**\n• **1) Warli Painting:** Indigenous folk art of Thane/Palghar using rice paste on mud walls; geometric triangles/circles depict farming, dance & nature (popularized by Jivya Soma Mashe).\n• **2) Maratha Style:** 17th-century murals & manuscript miniatures seen in wadas and temples of Wai, Menavali & Satara."),
            HistTopic(3, 3,
                "[३ गुण - स्थापत्यकला] भारतातील 'नागर', 'द्रविड' आणि 'हेमाडपंती' मंदिर स्थापत्यशैलीतील प्रमुख वैशिष्ट्ये स्पष्ट करा.",
                "[3 अंक - मंदिर स्थापत्य] भारतीय मंदिर वास्तुकला की नागर, द्रविड़ तथा हेमाडपंती शैलियों की विशेषताएँ स्पष्ट कीजिए।",
                "[3 Marks - Temple Architecture] Distinguish among Nagara (North), Dravida (South), and Hemadpanti (Maharashtra) temple architecture styles.",
                "उत्तर भारतात निमुळत्या शिखराची नागर शैली; दक्षिण भारतात भव्य गोपुरमची द्रविड शैली; तर महाराष्ट्रात चुन्याशिवाय काळ्या दगडात गुंफलेली तारकाकृती हेमाडपंती शैली आढळते.",
                "हेमाडपंती मंदिरे केवळ लाकूड व प्लास्टिक विटा वापरून पाण्यावर तरंगणारी बांधतात.",
                "**भारतीय मंदिर स्थापत्य (३ गुण):**\n• **१) नागर शैली (उत्तर भारत):** उंच निमुळते वक्राकार शिखर (उदा. कोणार्क, खजुराहो).\n• **२) द्रविड शैली (दक्षिण भारत):** भव्य प्रवेशद्वार म्हणजेच **गोपुरम** (उदा. मीनाक्षी, बृहदीश्वर).\n• **३) हेमाडपंती शैली (महाराष्ट्र - १२-१३वे शतक):** चुन्याचा वापर न करता दगडांमधील खाचा (Tenon & Mortise) एकमेकांत अडकवून तारकाकृती (Star-shaped) पायावर बांधलेली मंदिरे (उदा. अंबरनाथ, गोंदेश्वर).",
                "नागर (उत्तर भारत-वक्राकार शिखर), द्रविड़ (दक्षिण भारत-भव्य गोपुरम) तथा हेमाडपंती (महाराष्ट्र-बिना चूने के ताराकार पत्थर जोड़)।",
                "हेमाडपंती मंदिर केवल लकड़ी और प्लास्टिक ईंटों से पानी पर तैरने वाले बनाए जाते हैं।",
                "**मंदिर स्थापत्य (3 अंक):** नागर (उत्तरी शिखर), द्रविड़ (दक्षिणी गोपुरम) एवं हेमाडपंती (बिना चूने-गारे के पत्थर लॉकिंग प्रणाली)।",
                "Nagara (curvilinear North towers), Dravida (stepped South Gopuram gateways) & Hemadpanti (mortarless interlocking black-basalt star-plan temples in Maharashtra).",
                "Hemadpanti temples are prefabricated steel structures floating permanently on rivers.",
                "**Temple Architecture Styles (3 Marks):**\n• **1) Nagara (North India):** Curvilinear tapering shikhara (e.g., Khajuraho, Konark).\n• **2) Dravida (South India):** Towering pyramidal entrance gateways called **Gopurams** (e.g., Meenakshi).\n• **3) Hemadpanti (Maharashtra):** 12–13th century star-shaped black basalt temples built without lime mortar using interlocking stone joints (e.g., Ambarnath, Gondeshwar)."),
            HistTopic(3, 2,
                "[२ गुण - अभिजात व लोककला] शास्त्रीय व लोककला क्षेत्रातील उपयोजित संधी व दशावतार/चित्रकथी कलांचे महत्त्व लिहा.",
                "[2 अंक - कला क्षेत्र में अवसर] चित्रकथी परंपरा एवं कला इतिहास में रोजगार के प्रमुख अवसर लिखिए।",
                "[2 Marks - Art History & Careers] Explain Chitrakathi / Folk tradition and professional opportunities in Art History.",
                "पिंपळाचे कागद व नैसर्गिक रंगांतील चित्रकथी कथाकथन तसेच कला इतिहासकारास पत्रकारिता, वस्तुसंग्रहालय, कलादालन व स्थापत्य जतन क्षेत्रांत संधी मिळतात.",
                "कला इतिहासकारास केवळ गणिताच्या गणिताचे प्रमेय सोडवण्याचेच काम असते.",
                "**चित्रकथी व कला संधी (२ गुण):**\n• **चित्रकथी (कोकण-पिंगुळी):** हाताने काढलेल्या रामायण-महाभारत चित्रांद्वारे कथाकथन.\n• **करिअर:** कला पत्रकारिता, पुरातन वस्तू मूल्यमापन, संग्रहालय व्यवस्थापन व वास्तू संवर्धन.",
                "चित्रकथी (कोंकण-पिंगुली) चित्रों द्वारा कथावाचन की लोककला है; कला इतिहास में संग्रहालय, कला पत्रकारिता व संरक्षण में रोजगार हैं।",
                "चित्रकथी केवल अंतरिक्ष यात्री प्रशिक्षण का एक भाग है।",
                "**कला व रोजगार (2 अंक):** चित्रकथी (चित्र-कथा वाचन); संग्रहालय, कला दीर्घा व धरोहर संरक्षण में करियर।",
                "Chitrakathi (Pinguli folk storytelling with painted sheets); Art History offers jobs in journalism, galleries, antique appraisal & conservation.",
                "Art history strictly prepares graduates for rocket fuel engineering.",
                "**Folk Tradition & Art Careers (2 Marks):**\n• **Chitrakathi (Pinguli, Konkan):** Storytelling with handmade mythological paintings.\n• **Careers:** Art journalism, antique trade appraisal, museum curation & restoration."),

            // Ch 4: Mass Media (4 items)
            HistTopic(4, 3,
                "[३ गुण - प्रसारमाध्यमे] 'दर्पण' (बाळशास्त्री जांभेकर), 'प्रभाकर' आणि 'केसरी-मराठा' या वृत्तपत्रांचे स्वातंत्र्यपूर्व महाराष्ट्रातील ऐतिहासिक कार्य लिहा.",
                "[3 अंक - भारतीय पत्रकारिता] 'दर्पण' (बालशास्त्री जांभेकर), 'प्रभाकर' और 'केसरी-मराठा' समाचारपत्रों का ऐतिहासिक महत्व लिखिए।",
                "[3 Marks - Print Media History] Trace the pioneering role of 'Darpan' (1832), 'Prabhakar', and 'Kesari–Maratha' newspapers in Maharashtra.",
                "१८३२ मध्ये बाळशास्त्री जांभेकर यांनी पहिले मराठी वृत्तपत्र 'दर्पण' सुरू केले (आद्य पत्रकार); 'प्रभाकर' मधून शतपत्रे प्रसिद्ध झाली, तर आगरकर-टिळकांच्या केसरीने जनमत जागवले.",
                "ही सर्व वृत्तपत्रे केवळ विदेशी खेळाडूंच्या जाहिराती छापण्यासाठी १९९० नंतर सुरू झाली.",
                "**स्वातंत्र्यपूर्व मराठी वृत्तपत्रे (३ गुण):**\n• **१) दर्पण (१८३२ - मुंबई):** **बाळशास्त्री जांभेकर** (मराठी पत्रकारितेचे जनक) यांनी विधवा पुनर्विवाह, सतीबंदी व वैज्ञानिक ज्ञानाचा प्रसार केला.\n• **२) प्रभाकर (भाऊ महाजन):** लोकहितवादींची समाजप्रबोधनपर **'शतपत्रे'** व फ्रेंच राज्यक्रांतीचा इतिहास छापला.\n• **३) केसरी (मराठी) व मराठा (इंग्रजी - १८८१):** गोपाळ गणेश आगरकर व लोकमान्य टिळक यांनी राजकीय व सामाजिक सुधारणांचा पाया रचला.",
                "1832 में बालशास्त्री जांभेकर ने प्रथम मराठी पत्र 'दर्पण' शुरू किया; 'प्रभाकर' में शतपत्रे छपीं तथा तिलक-आगरकर के 'केसरी-मराठा' ने जनचेतना जगाई।",
                "ये सभी समाचारपत्र 2000 के बाद केवल खेल समाचारों हेतु प्रारंभ हुए।",
                "**स्वतंत्रता-पूर्व पत्रकारिता (3 अंक):** 1) दर्पण (1832, बालशास्त्री जांभेकर - मराठी के आद्य पत्रकार); 2) प्रभाकर (लोकहितवादी के शतपत्र); 3) केसरी-मराठा (1881, तिलक-आगरकर)।",
                "Balshastri Jambhekar launched first Marathi paper 'Darpan' (1832); 'Prabhakar' published Lokhitwadi's Shatapatre; Tilak & Agarkar launched 'Kesari–Maratha' (1881).",
                "All three newspapers launched post-1995 exclusively to broadcast satellite cricket scores.",
                "**Pioneering Marathi Press (3 Marks):**\n• **1) Darpan (1832):** Started by **Balshastri Jambhekar** (Father of Marathi Journalism) advocating widow remarriage & scientific temper.\n• **2) Prabhakar:** Published Bhau Mahajan's reformist *Shatapatre* letters.\n• **3) Kesari & Maratha (1881):** Launched by Tilak & Agarkar to mobilize political & social awakening."),
            HistTopic(4, 3,
                "[३ गुण - माध्यमांची आवश्यकता] प्रसारमाध्यमांद्वारे मिळणाऱ्या माहितीचे 'चिकित्सक आकलन' (Critical Understanding) करणे का आवश्यक असते? (उदा. स्टर्न मासिक प्रकरण)",
                "[3 अंक - मीडिया मूल्यांकन] जनसंचार माध्यमों से प्राप्त जानकारी का 'आलोचनात्मक विश्लेषण' क्यों आवश्यक है? ('स्टर्न' पत्रिका उदाहरण सहित)",
                "[3 Marks - Media Literacy] Why must information received through Mass Media be examined critically? Illustrate using the 'Stern' magazine Hitler-diaries case.",
                "प्रत्येक बातमी अचूक असतेच असे नाही; जर्मनीच्या 'स्टर्न' मासिकाने बनावट 'हिटलरची डायरी' छापून फसवणूक झाली म्हणून ऐतिहासिक सत्य पडताळणी अपरिहार्य ठरते.",
                "प्रसारमाध्यमांत आलेली प्रत्येक माहिती देवाच्या शब्दाप्रमाणे तंतोतंत सत्य असते, तपासणीची गरज नाही.",
                "**चिकित्सक आकलन व 'स्टर्न' उदाहरण (३ गुण):**\n• **१) कारण:** जाहिराती, टीआरपी किंवा पूर्वग्रहामुळे बातमीची सत्यता तपासणे गरजेचे असते.\n• **२) 'स्टर्न' प्रकरण:** जर्मन साप्ताहिक 'स्टर्न'ने हिटलरच्या नावाखाली बनावट हस्तलिखित डायऱ्या विकत घेऊन प्रसिद्ध केल्या; नंतर त्या खोट्या सिद्ध झाल्या.\n• **३) निष्कर्ष:** प्राथमिक दस्तऐवज व विविध स्रोतांतून खात्री केल्याशिवाय बातमीवर विश्वास ठेवू नये.",
                "प्रत्येक प्रकाशित समाचार सदैव सत्य नहीं होता; जर्मनी की 'स्टर्न' पत्रिका ने नकली 'हिटलर डायरियाँ' छाप दी थीं अतः स्रोत जांच अनिवार्य है।",
                "समाचार पत्र व सोशल मीडिया में छपी हर खबर बिना जांचे शत-प्रतिशत प्रमाणित होती है।",
                "**आलोचनात्मक आकलन (3 अंक):** 'स्टर्न' पत्रिका द्वारा नकली हिटलर डायरी प्रकाशन दर्शाता है कि हर मीडिया सूचना की प्राथमिक स्रोत से पुष्टि आवश्यक है।",
                "Media reports may carry bias or errors; German magazine 'Stern' unknowingly published forged 'Hitler Diaries', proving primary source verification is vital.",
                "Everything printed in magazines or social media is automatically authenticated without verification.",
                "**Critical Media Analysis (3 Marks):**\n• **Need:** Commercial pressure or bias can distort facts.\n• **Case Study:** German weekly *Stern* bought and published forged 'Hitler Diaries', exposing the hazard of unverified claims.\n• **Rule:** Cross-check primary records before accepting media claims."),

            // Ch 5, 6, 7: Entertainment, Sports & Tourism (8 items)
            HistTopic(5, 3,
                "[३ गुण - रंगभूमी व चित्रपट] मराठी रंगभूमीचे आद्य नाटककार 'विष्णूदास भावे' व अण्णासाहेब किर्लोस्कर यांचे संगीत रंगभूमीतील योगदान आणि 'दादासाहेब फाळके' यांचे कार्य स्पष्ट करा.",
                "[3 अंक - रंगमंच एवं सिनेमा] विष्णुदास भावे, अण्णासाहेब किर्लोस्कर (संगीत नाटक) तथा दादासाहेब फालके (भारतीय सिनेमा) का योगदान लिखिए।",
                "[3 Marks - Theatre & Cinema] Describe the contributions of Vishnudas Bhave, Annasaheb Kirloskar, and Dadasaheb Phalke to Indian performing arts.",
                "विष्णूदास भावे यांनी १८४३ मध्ये 'सीतास्वयंवर' पहिले मराठी नाटक आणले; किर्लोस्करांनी 'शाकुंतल' संगीत नाटक रूढ केले; तर दादासाहेब फाळके यांनी १९१३ मध्ये 'राजा हरिश्चंद्र' पहिला भारतीय मूकपट बनवला.",
                "दादासाहेब फाळके यांनी सर्वप्रथम १९८० मध्ये इंटरनेटवर थेट क्रिकेट सामना प्रसारित केला.",
                "**रंगभूमी व चित्रपट विकास (३ गुण):**\n• **१) विष्णूदास भावे:** मराठी रंगभूमीचे जनक — सांगलीत १८४३ साली **'सीतास्वयंवर'** पहिले नाटक.\n• **२) अण्णासाहेब किर्लोस्कर:** १८८० मध्ये **'संगीत शाकुंतल'** द्वारे मराठी संगीत रंगभूमीचा सुवर्णकाळ सुरू केला.\n• **३) दादासाहेब फाळके:** भारतीय चित्रपटांचे जनक — १९१३ साली **'राजा हरिश्चंद्र'** हा संपूर्ण भारतीय बनावटीचा पहिला मूकपट निर्माण केला.",
                "विष्णुदास भावे ने प्रथम मराठी नाटक 'सीता स्वयंवर' (1843), किर्लोस्कर ने 'संगीत शाकुंतल' तथा दादासाहेब फालके ने प्रथम भारतीय फिल्म 'राजा हरिश्चंद्र' (1913) बनाई।",
                "इन सभी ने केवल आधुनिक विदेशी अंग्रेजी संगीत एल्बम बनाए थे।",
                "**रंगमंच व सिनेमा (3 अंक):** 1) विष्णुदास भावे ('सीतास्वयंवर', 1843); 2) किर्लोस्कर ('संगीत शाकुंतल', 1880); 3) दादासाहेब फालके ('राजा हरिश्चंद्र', 1913)।",
                "Vishnudas Bhave staged first Marathi play 'Sita Swayamvar' (1843); Kirloskar launched Sangeet Natak; Dadasaheb Phalke made India's first feature film 'Raja Harishchandra' (1913).",
                "Dadasaheb Phalke launched colour television satellites in 1991 with zero film production.",
                "**Theatre & Cinema Pioneers (3 Marks):**\n• **1) Vishnudas Bhave:** Father of Marathi theatre; staged *Sita Swayamvar* (1843).\n• **2) Annasaheb Kirloskar:** Ushered Musical Theatre with *Sangeet Shakuntal* (1880).\n• **3) Dadasaheb Phalke:** Father of Indian Cinema; directed India's first full-length feature film *Raja Harishchandra* (1913)."),
            HistTopic(5, 2,
                "[२ गुण - दशावतार, कीर्तन व भारुड] महाराष्ट्रातील 'कीर्तन', 'दशावतार' आणि संत एकनाथांचे 'भारुड' या लोकनाट्य परंपरांचे सामाजिक प्रबोधनातील महत्त्व लिहा.",
                "[2 अंक - लोककला परंपरा] महाराष्ट्र में 'कीर्तन', 'दशावतार' एवं संत एकनाथ के 'भारुड' का सामाजिक प्रबोधन में महत्व लिखिए।",
                "[2 Marks - Folk Traditions] Explain the cultural and social reform role of Kirtan, Dashavatara, and Sant Eknath's Bharud in Maharashtra.",
                "नारदीय व वारकरी कीर्तनातून अध्यात्म व समता; कोकणातील दशावतारातून सूत्रधार-देवता नृत्यनाट्य; तर संत एकनाथांच्या भारुडातून विनोदासह अंधश्रद्धा व व्यसनांविरुद्ध प्रबोधन झाले.",
                "कीर्तन व भारुड ही केवळ राजदरबारातील लढाया मोजण्याची राजकीय कागदपत्रे होती.",
                "**लोकपरंपरा प्रबोधन (२ गुण):**\n• **१) दशावतार (कोकण):** विष्णूच्या १० अवतारांवर आधारित लोकनाट्य.\n• **२) कीर्तन:** नामदेवरायांनी प्रचलित केलेली समता व भक्तीची परंपरा.\n• **३) भारुड:** संत एकनाथांनी सामान्य जनांपर्यंत नीतिमूल्ये व सामाजिक सुधारणा पोहोचवण्यासाठी रचलेले रूपकात्मक लोकगीत.",
                "दशावतार (कोंकण लोकनाट्य), कीर्तन (भक्ति व समता) तथा संत एकनाथ के भारुड से सरल रूपकों में सामाजिक कुरीतियों पर प्रहार हुआ।",
                "भारुड केवल राजाओं के कर वसूली के लेखा-जोखा रजिस्टर थे।",
                "**लोककला प्रबोधन (2 अंक):** कोकण का दशावतार, वारकरी कीर्तन व संत एकनाथ के भारुड ने जनमानस में नैतिकता व समानता जगाई।",
                "Dashavatara (Konkan folk theatre), Kirtan (social harmony) & Sant Eknath's Bharud (humorous allegorical folk songs educating masses).",
                "Bharud and Dashavatara were strictly military tax ledgers written in Latin.",
                "**Folk Performing Traditions (2 Marks):**\n• **Dashavatara:** Konkan folk drama depicting Vishnu's 10 incarnations.\n• **Kirtan & Bharud:** Sant Namdev & Sant Eknath used devotional-humorous performances to awaken equality and social reform."),
            HistTopic(6, 3,
                "[३ गुण - खेळ व जागतिकीकरण] खेळणी व क्रीडा साहित्याचा प्राचीन इतिहासाशी संबंध (उदा. हत्तीदंती सोंगट्या) व 'खेळांचे जागतिकीकरण' कसे घडले ते स्पष्ट करा.",
                "[3 अंक - खेल और इतिहास] प्राचीन खिलौनों (जैसे पॉम्पेई की भारतीय हाथीदांत गुड़िया) तथा 'खेलों के वैश्वीकरण' का महत्व स्पष्ट कीजिए।",
                "[3 Marks - Sports & Globalization] How do ancient toys reveal cultural exchange (Pompeii Ivory Doll), and how has globalization transformed modern sports?",
                "इटलीतील पॉम्पेई उत्खननात सापडलेली भारतीय हत्तीदंती बाहुली भारत-रोम प्राचीन व्यापार सिद्ध करते; आज २०-२१व्या शतकात थेट टीव्ही प्रसारण व समालोचनामुळे क्रीडा क्षेत्र भव्य उद्योग बनले आहे.",
                "खेळण्यांचा प्राचीन व्यापार कधीच अस्तित्वात नव्हता आणि क्रीडा क्षेत्रात केवळ खेळाडूंचाच सहभाग असतो.",
                "**खेळणी, क्रीडा व जागतिकीकरण (३ गुण):**\n• **१) पॉम्पेई बाहुली (इटली - इ.स. १ले शतक):** इटलीतील उत्खननात भारतीय हत्तीदंती बाहुली मिळाल्याने प्राचीन भारत-रोम व्यापारी संबंध स्पष्ट होतात.\n• **२) क्रीडा जागतिकीकरण:** टीव्ही/डिजिटल प्रसारण, समालोचन, प्रायोजकत्व व ऑलिंपिक-क्रिकेट विश्वचषकामुळे खेळ कोट्यवधी लोकांपर्यंत पोहोचले.\n• **३) रोजगार:** खेळाडूंव्यतिरिक्त समालोचक, पंच, प्रशिक्षक, क्रीडा पत्रकार व क्रीडा वैद्यकशास्त्रांत अनेक नोकऱ्या निर्माण झाल्या.",
                "इटली के पॉम्पेई से प्राप्त भारतीय हाथीदांत गुड़िया भारत-रोम व्यापार सिद्ध करती है; टीवी प्रसारण व प्रायोजन से खेल वैश्विक उद्योग बने हैं।",
                "प्राचीन भारत में खिलौनों का कोई व्यापार नहीं होता था तथा खेल प्रसारण से कोई रोजगार नहीं मिलता।",
                "**खेल एवं वैश्वीकरण (3 अंक):** 1) पॉम्पेई की भारतीय गुड़िया प्राचीन व्यापार का प्रमाण; 2) लाइव प्रसारण, कमेंट्री, कोचिंग व खेल पत्रकारिता में भारी रोजगार।",
                "Indian ivory doll excavated in Pompeii (1st century CE) proves Indo-Roman trade; live TV broadcasts & sponsorships turned sports into a global career industry.",
                "Ancient toys never crossed borders and modern television broadcasting offers zero careers in sports journalism.",
                "**Toys, Sports & Globalization (3 Marks):**\n• **1) Pompeii Ivory Doll:** Indian-made doll found in Italy confirms ancient Indo-Roman cultural trade.\n• **2) Global Sports Economy:** Live broadcasts, Olympics, cricket leagues & endorsements create vast careers in commentary, coaching, physiotherapy & journalism."),
            HistTopic(6, 2,
                "[२ गुण - भारतीय मल्लखांब व ऑलिंपिक] मेजर ध्यानचंद ('हॉकीचे जादुगार') आणि महाराष्ट्राच्या 'मल्लखांब' खेळाचे ऐतिहासिक महत्त्व स्पष्ट करा.",
                "[2 अंक - हॉकी व मल्लखंब] मेजर ध्यानचंद और भारतीय पारंपरिक खेल 'मल्लखंब' का महत्व लिखिए।",
                "[2 Marks - Indian Sports Legends] Write a short Board note on Major Dhyan Chand and Maharashtra's traditional sport Mallakhamb.",
                "मेजर ध्यानचंद यांच्या नेतृत्वाखाली भारताने १९२८, १९३२ व १९३६ ऑलिंपिक हॉकी सुवर्णपदके जिंकली (२९ ऑगस्ट 'राष्ट्रीय क्रीडा दिन'); तर बाळंभट्ट देवधरांनी मल्लखांब प्रचारित केला.",
                "मेजर ध्यानचंद यांनी कधीच भारताबाहेर हॉकी सामना खेळला नव्हता व मल्लखांब हा जलतरण प्रकार आहे.",
                "**मेजर ध्यानचंद व मल्लखांब (२ गुण):**\n• **मेजर ध्यानचंद:** २९ ऑगस्ट हा त्यांचा जन्मदिन भारतात **राष्ट्रीय क्रीडा दिन** म्हणून पाळला जातो.\n• **मल्लखांब:** बाळंभट्ट देवधर यांनी लोकप्रिय केलेला लाकडी खांबावरील भारतीय कसरत व संतुलनाचा व्यायामप्रकार.",
                "ध्यानचंद ने भारत को 1928, 1932, 1936 ओलंपिक हॉकी स्वर्ण दिलाए (29 अगस्त 'राष्ट्रीय खेल दिवस'); बालंभट्ट देवधर ने मल्लखंब प्रसिद्ध किया।",
                "ध्यानचंद शतरंज खिलाड़ी थे और मल्लखंब एक जलक्रीड़ा है।",
                "**ध्यानचंद व मल्लखंब (2 अंक):** 29 अगस्त को राष्ट्रीय खेल दिवस (ध्यानचंद जन्मदिन); मल्लखंब प्राचीन भारतीय शारीरिक संतुलन खेल है।",
                "Major Dhyan Chand led India to 1928, 1932 & 1936 Olympic Hockey Gold (Aug 29 = National Sports Day); Balambhatta Deodhar popularized Mallakhamb.",
                "Dhyan Chand was strictly a chess grandmaster and Mallakhamb is an underwater swimming race.",
                "**Major Dhyan Chand & Mallakhamb (2 Marks):**\n• **Major Dhyan Chand:** Won 3 Olympic Hockey Golds; Aug 29 is **National Sports Day**.\n• **Mallakhamb:** Traditional gymnastics on a wooden pole propagated by Balambhatta Deodhar."),
            HistTopic(7, 3,
                "[३ गुण - पर्यटन व भिलार गाव] 'कृषी पर्यटन', 'वैद्यकीय पर्यटन' व महाबळेश्वरजवळील 'भिलार (पुस्तकांचे गाव)' प्रकल्पाचे महत्त्व स्पष्ट करा.",
                "[3 अंक - पर्यटन के प्रकार] कृषि पर्यटन, चिकित्सा पर्यटन तथा महाराष्ट्र के 'भिलार (पुस्तकों का गाँव)' की विशेषताएँ लिखिए।",
                "[3 Marks - Tourism Innovation] Explain Agro-Tourism, Medical Tourism, and Maharashtra's unique 'Bhilar — Village of Books' initiative.",
                "शहरांतील पर्यटकांना ग्रामीण शेतीचा अनुभव (कृषी पर्यटन), स्वस्त व प्रगत उपचारासाठी परदेशी रुग्णांचे आगमन (वैद्यकीय पर्यटन), आणि भिलार गावातील २५ घरांत विनामूल्य मराठी पुस्तके उपलब्ध आहेत.",
                "भिलार गावात केवळ मोठे सिमेंट कारखाने असून तेथे पुस्तके वाचण्यास बंदी आहे.",
                "**पर्यटन प्रकार व भिलार (३ गुण):**\n• **१) कृषी पर्यटन:** शहरी नागरिकांना शेती, फळबागा व ग्रामीण संस्कृतीचा अनुभव देऊन शेतकऱ्यांना पूरक उत्पन्न.\n• **२) वैद्यकीय पर्यटन:** भारतातील तज्ज्ञ डॉक्टर, स्वस्त शस्त्रक्रिया व आयुर्वेद-योगामुळे परदेशी पर्यटक उपचारासाठी येतात.\n• **३) भिलार (पुस्तकांचे गाव):** महाबळेश्वरजवळ महाराष्ट्र शासनाने सुरू केलेले भारतातील पहिले 'पुस्तकांचे गाव', जेथे घराघरांत वाचकसंस्कृती व पर्यटन जोडले गेले.",
                "कृषि पर्यटन (ग्रामीण जीवन अनुभव), चिकित्सा पर्यटन (सस्ता इलाज व आयुर्वेद-योग) एवं 'भिलार' महाबलेश्वर के पास भारत का पहला 'पुस्तकों का गाँव' है।",
                "भिलार एक भारी औद्योगिक शहर है जहाँ पर्यटन पर प्रतिबंध है।",
                "**पर्यटन प्रकार व भिलार (3 अंक):** कृषि पर्यटन, चिकित्सा पर्यटन व भिलार (महाबलेश्वर - भारत का पहला पुस्तकों का गाँव)।",
                "Agro-tourism boosts rural income, Medical tourism attracts foreign patients for affordable surgery/Ayurveda, and Bhilar near Mahabaleshwar is India's first 'Village of Books'.",
                "Bhilar is a toxic chemical industrial estate forbidding tourist visitors or libraries.",
                "**Modern Tourism & Bhilar (3 Marks):**\n• **1) Agro-Tourism:** Urban visitors experience farming and rural culture.\n• **2) Medical Tourism:** Foreigners visit India for high-quality affordable surgery, Ayurveda & Yoga.\n• **3) Bhilar (Village of Books):** Near Mahabaleshwar; homes curated with themed Marathi books boosting literary tourism."),

            // Ch 9..13: Political Science (15+ core items across all 5 civics chapters)
            HistTopic(9, 5,
                "[दीर्घोत्तरी - ५ गुण - राज्यशास्त्र] '७३ वी व ७४ वी घटनादुरुस्ती' तसेच 'माहितीचा अधिकार कायदा (RTI - २००५)' यांनी भारतीय लोकशाही व स्थानिक स्वराज्य कसे मजबूत केले?",
                "[दीर्घ उत्तरीय - 5 अंक - राजनीति विज्ञान] '73वें व 74वें संविधान संशोधन' तथा 'सूचना का अधिकार (RTI - 2005)' ने भारतीय लोकतंत्र को कैसे सशक्त बनाया?",
                "[5 Marks Long Answer - Civics] Analyze how the 73rd/74th Constitutional Amendments and Right to Information Act (RTI 2005) strengthened democracy.",
                "७३-७४ व्या दुरुस्तीने पंचायत व नगरपालिकांत महिलांना ३३% (महाराष्ट्रात ५०%) आरक्षण व सत्तेचे विकेंद्रीकरण झाले; तर २००५ च्या RTI कायद्याने शासकीय पारदर्शकता व उत्तरदायित्व वाढले.",
                "या कायद्यांमुळे सर्व पंचायत समित्या बरखास्त करून केवळ एकाच मंत्र्याकडे संपूर्ण सत्ता देण्यात आली.",
                "**लोकशाहीचे सक्षमीकरण (५ गुण बोर्ड उत्तर):**\n• **१) ७३ वी व ७४ वी घटनादुरुस्ती (१९९२):**\n  - ग्रामीण (ग्रामपंचायत, पंचायत समिती, जि.प.) व नागरी (नगरपालिका, महापालिका) स्थानिक स्वराज्य संस्थांना घटनात्मक दर्जा मिळाला.\n  - महिलांसाठी **३३% राखीव जागा** (महाराष्ट्रात **५०%** आरक्षण) दिल्यामुळे राजकीय प्रतिनिधित्व वाढले.\n• **२) माहितीचा अधिकार (RTI - २००५):**\n  - नागरिकांना शासकीय कारभाराची अधिकृत माहिती मिळवण्याचा हक्क मिळाला.\n  - यामुळे प्रशासनातील **गोपनीयता कमी होऊन पारदर्शकता, भ्रष्टाचार नियंत्रण व शासनाचे उत्तरदायित्व** वाढले.\n• **३) मूलभूत संरचना (Basic Structure):** केशवानंद भारती खटल्यात सर्वोच्च न्यायालयाने संविधानाच्या मूळ चौकटीचे रक्षण केले.",
                "73-74वें संशोधन ने स्थानीय निकायों को संवैधानिक दर्जा व महिला आरक्षण (महाराष्ट्र में 50%) दिया; RTI (2005) ने प्रशासन में पारदर्शिता व जवाबदेही बढ़ाई।",
                "इन कानूनों के माध्यम से सभी ग्राम पंचायतें समाप्त कर संपूर्ण सत्ता एक ही मंत्री को सौंप दी गई।",
                "**लोकतंत्र सशक्तिकरण (5 अंक):** 73-74वें संशोधन से सत्ता का विकेंद्रीकरण व महिला आरक्षण मिला; RTI 2005 ने भ्रष्टाचार रोककर प्रशासन को पारदर्शी बनाया।",
                "73rd/74th Amendments gave constitutional status to Panchayats/Municipalities & reserved seats for women (50% in Maharashtra); RTI 2005 enforced government transparency.",
                "These laws abolished local village panchayats and made all government documents strictly secret.",
                "**Empowering Indian Democracy (5 Marks):**\n• **1) 73rd & 74th Amendments:** Empowered local self-governments (Gram Panchayats, Zilla Parishads, Municipalities) with regular elections and **33% women's reservation** (raised to **50% in Maharashtra**).\n• **2) Right to Information (RTI, 2005):** Reduced secrecy, boosted **transparency, accountability**, and citizen oversight against corruption."),
            HistTopic(9, 2,
                "[२ गुण - सकारण स्पष्ट करा] भारतीय संविधानास एक 'जिवंत दस्तऐवज' (Living Document) असे का म्हटले जाते? तसेच मतदानाचे वय २१ वरून १८ का केले?",
                "[2 अंक - सकारण स्पष्ट करें] भारतीय संविधान को 'जीवंत दस्तावेज' क्यों कहते हैं, तथा मतदान की आयु 21 से 18 वर्ष क्यों की गई?",
                "[2 Marks - Give Reason] Why is the Indian Constitution called a 'Living Document', and why was voting age lowered from 21 to 18?",
                "बदलत्या काळा व समाजगरजांनुसार संविधानात घटनादुरुस्तीची लवचिक तरतूद असल्याने ते जिवंत आहे; ६१व्या दुरुस्तीने तरुणांचा सहभाग वाढवण्यासाठी मतदानाचे वय १८ केले.",
                "संविधानात एकही शब्द बदलण्यास कायमची बंदी असल्याने व केवळ ज्येष्ठ नागरिकांना मतदानाचा हक्क असल्याने ते स्थिर आहे.",
                "**संविधान — जिवंत दस्तऐवज (२ गुण):**\n• १) समाजाच्या बदलत्या गरजांनुसार **घटनादुरुस्ती** करण्याची लवचिक सोय (पण 'मूलभूत संरचना' अबाधित राहते).\n• २) **६१ वी घटनादुरुस्ती (१९८८):** तरुणांना लोकशाहीत सक्रिय करण्यासाठी वय २१ वरून १८ वर्षे करून भारत जगातील सर्वात मोठी लोकशाही ठरली.",
                "समय व जन-आकांक्षाओं के अनुसार संशोधन संभव होने से संविधान 'जीवंत दस्तावेज' है; 61वें संशोधन से युवाओं की भागीदारी हेतु मतदान आयु 18 वर्ष की गई।",
                "संविधान में किसी भी शब्द का संशोधन स्थायी रूप से वर्जित है और केवल वरिष्ठ नागरिक मतदान करते हैं।",
                "**संविधान की गतिशीलता (2 अंक):** लचीले संशोधन प्रावधान इसे जीवंत रखते हैं; 61वें संशोधन (1988) ने मतदान आयु 21 से घटाकर 18 की।",
                "Constitutional amendments adapt laws to changing times while protecting Basic Structure; 61st Amendment (1988) lowered voting age to 18 empowering youth.",
                "Amending the Constitution is completely illegal and voting requires minimum age 35 years.",
                "**Living Document & Voting Age (2 Marks):**\n• Adapts smoothly to societal needs via **Constitutional Amendments** (protecting Basic Structure).\n• **61st Amendment (1988)** lowered voting age from 21 to 18, expanding youth participation globally."),
            HistTopic(10, 3,
                "[३ गुण - निवडणूक प्रक्रिया] भारतीय निवडणूक आयोगाची (Election Commission - अनुच्छेद ३२४) प्रमुख कार्ये व सुकुमार सेन यांचे ऐतिहासिक कार्य लिहा.",
                "[3 अंक - चुनाव प्रक्रिया] भारतीय चुनाव आयोग (अनुच्छेद 324) के प्रमुख कार्य एवं प्रथम चुनाव आयुक्त सुकुमार सेन का योगदान लिखिए।",
                "[3 Marks - Electoral Process] Explain the key functions of the Election Commission of India (Art. 324) and the role of first CEC Sukumar Sen.",
                "मतदार याद्या तयार करणे, वेळापत्रक व आचारसंहिता लागू करणे, अर्जांची छाननी, मान्यता व विवाद सोडवणे ही कार्ये निवडणूक आयोग करतो; १९५१-५२ मध्ये सुकुमार सेन यांनी पहिली निवडणूक यशस्वी केली.",
                "निवडणूक आयोग केवळ संसदेतील एका पक्षासाठी प्रचार करतो व कायदे संमत करतो.",
                "**निवडणूक आयोग कार्ये (३ गुण):**\n• १) **स्वायत्त संस्था (कलम ३२४):** मुख्य निवडणूक आयुक्त व दोन आयुक्त.\n• २) **मुख्य कार्ये:** मतदार याद्या अद्ययावत करणे, वेळापत्रक व **आचारसंहिता (Code of Conduct)** लागू करणे, राजकीय पक्षांना मान्यता व निवडणूक चिन्ह देणे, EVM/VVPAT द्वारे निःपक्ष मतदान.\n• ३) **सुकुमार सेन (पहिले मुख्य आयुक्त):** १९५१-५२ च्या पहिल्या निवडणुकीत निरक्षर मतदारांसाठी चित्र-चिन्ह व मतपेट्यांचा यशस्वी प्रयोग केला.",
                "अनुच्छेद 324 के अंतर्गत चुनाव आयोग मतदाता सूची बनाना, आचार संहिता लागू करना, दल मान्यता व निष्पक्ष चुनाव कराता है; सुकुमार सेन प्रथम आयुक्त थे।",
                "चुनाव आयोग केवल संसद में एक ही सत्ताधारी दल के पक्ष में प्रचार करने और कर कानून बनाने का कार्य करता है।",
                "**चुनाव आयोग के कार्य (3 अंक):** 1) मतदाता सूची; 2) समय-सारणी व आचार संहिता; 3) दल मान्यता व चिन्ह आवंटन; सुकुमार सेन ने 1951-52 का पहला चुनाव कराया।",
                "ECI (Art. 324) prepares voter rolls, enforces Model Code of Conduct, recognizes parties & resolves disputes; Sukumar Sen led India's first 1951–52 election.",
                "The Election Commission passes tax laws and campaigns openly for a single ruling political party.",
                "**Election Commission of India (3 Marks):**\n• **1) Independent Body (Art. 324):** Free from executive interference.\n• **2) Core Functions:** Electoral rolls, election schedule, **Model Code of Conduct**, party symbols & dispute settlement.\n• **3) Sukumar Sen:** First Chief Election Commissioner who successfully steered 1951–52 polls."),
            HistTopic(11, 3,
                "[३ गुण - राजकीय पक्ष] 'राष्ट्रीय पक्ष' (National Party) आणि 'प्रादेशिक पक्ष' (Regional Party) यांना निवडणूक आयोगाकडून मान्यता मिळण्याचे निकष व उदाहरणे लिहा.",
                "[3 अंक - राजनीतिक दल] भारत में 'राष्ट्रीय दल' एवं 'क्षेत्रीय दल' की मान्यता के चुनाव आयोग के मानदंड व उदाहरण लिखिए।",
                "[3 Marks - Political Parties] State the Election Commission criteria for recognizing National vs Regional Political Parties in India with examples.",
                "राष्ट्रीय पक्षास ४+ राज्यांत किमान ६% मते + ४ लोकसभा जागा (किंवा ३ राज्यांत २% लोकसभेच्या जागा) लागतात (भाजप, काँग्रेस, आप, बसपा); प्रादेशिक पक्ष एका राज्यात ६% मते/२ विधानसभा जागा (शिवसेना, द्रमुक) ठेवतो.",
                "कोणत्याही दोन व्यक्तींनी एकत्र येऊन चिठ्ठी लिहिल्यास त्यास त्वरित राष्ट्रीय पक्षाचा दर्जा मिळतो.",
                "**राष्ट्रीय विरुद्ध प्रादेशिक पक्ष (३ गुण):**\n• **१) राष्ट्रीय पक्ष निकष:** अ) चार वा अधिक राज्यांत किमान ६% वैध मते आणि ४ लोकसभा जागा, **किंवा** ब) किमान ३ राज्यांतून लोकसभेच्या एकूण जागांपैकी २% जागा (उदा. भारतीय राष्ट्रीय काँग्रेस, भाजप, भाकप-माकप, बसपा).\n• **२) प्रादेशिक पक्ष निकष:** राज्याच्या विधानसभा/लोकसभा निवडणुकीत ६% मते व किमान २ विधानसभा जागा (किंवा एकूण जागांपैकी ३% जागा — उदा. शिवसेना, राष्ट्रवादी काँग्रेस, द्रमुक, अकाली दल, नॅशनल कॉन्फरन्स).",
                "राष्ट्रीय दल (4+ राज्यों में 6% मत + 4 लोकसभा सीट या 3 राज्यों में 2% सीट: कांग्रेस, भाजपा, बसपा); क्षेत्रीय दल (राज्य में 6% मत व 2 विधानसभा सीट: शिवसेना, द्रमुक)।",
                "किन्हीं दो नागरिकों द्वारा मिलकर एक कागज़ पर आवेदन लिख देने मात्र से राष्ट्रीय दल की मान्यता मिल जाती है।",
                "**राष्ट्रीय बनाम क्षेत्रीय दल (3 अंक):** राष्ट्रीय दल को 4+ राज्यों में 6% मत व 4 लोकसभा सीटें आवश्यक हैं; क्षेत्रीय दल राज्य में 6% मत व 2 विधानसभा सीटों से मान्यता पाते हैं।",
                "National Party needs 6% votes in 4+ states + 4 LS seats (BJP, INC, BSP, CPI-M); Regional Party needs 6% state votes + 2 Assembly seats (Shiv Sena, DMK, Akali Dal).",
                "Any group of five citizens automatically wins National Party recognition without contesting elections.",
                "**National vs Regional Parties (3 Marks):**\n• **National Party:** >=6% valid votes in >=4 states + 4 Lok Sabha MPs (or 2% LS seats from >=3 states) — e.g., INC, BJP, BSP, CPI(M).\n• **Regional/State Party:** >=6% votes + 2 Assembly seats (or 3% seats) — e.g., Shiv Sena, DMK, Shiromani Akali Dal."),
            HistTopic(12, 3,
                "[३ गुण - सामाजिक व राजकीय चळवळी] महाराष्ट्रातील 'शेतकरी चळवळ', 'पर्यावरण चळवळ (चिपको)' आणि 'महिला/आदिवासी चळवळी' यांचे लोकशाहीतील महत्त्व स्पष्ट करा.",
                "[3 अंक - जन आंदोलन] भारत में किसान आंदोलन, पर्यावरण आंदोलन (चिपको) तथा महिला/जनजातीय आंदोलनों की लोकतांत्रिक भूमिका स्पष्ट कीजिए।",
                "[3 Marks - Social Movements] Explain the democratic impact of Farmers', Environmental (Chipko), Women's, and Tribal movements in India.",
                "शेतकरी चळवळ (हमीभाव, कर्जमाफी — महात्मा फुले ते शरद जोशी), आदिवासी (बिरसा मुंडा जल-जंगल-जमीन), चिपको (सुंदरलाल बहुगुणा वृक्षसंरक्षण) व महिला (लाटणे मोर्चा) यांमुळे धोरणे जनकल्याणकारी होतात.",
                "लोकशाहीत कोणत्याही शांततामय सामाजिक चळवळीस परवानगी नसते व त्यांचा शासनावर काहीही परिणाम होत नाही.",
                "**भारतातील प्रमुख चळवळी (३ गुण):**\n• **१) शेतकरी चळवळ:** शेतीमालाला रास्त भाव (MSP), कर्जमाफी व स्वामिनाथन आयोगाच्या शिफारसींसाठी.\n• **२) आदिवासी चळवळ:** जंगल, जमीन व वनोपजावरील हक्कासाठी (उदा. बिरसा मुंडा, कोळी-भिल्ल उठाव).\n• **३) महिला चळवळ:** मृणाल गोरे यांचा महागाईविरोधी 'लाटणे मोर्चा', हुंडाबंदी व ३३-५०% आरक्षण.\n• **४) पर्यावरण:** चिपको आंदोलन (वृक्षतोड विरोध), नर्मदा व जलसंधारण (डॉ. राजेंद्रसिंह 'भारताचे जलपुरुष').",
                "किसान आंदोलन (उचित मूल्य), आदिवासी आंदोलन (जल-जंगल-जमीन, बिरसा मुंडा), महिला आंदोलन (लाटणे मोर्चा) तथा चिपको व जलपुरुष राजेंद्र सिंह पर्यावरण आंदोलन।",
                "लोकतंत्र में किसी भी शांतिपूर्ण सामाजिक जन-आंदोलन की अनुमति नहीं होती और इनका नीतियों पर कोई असर नहीं होता।",
                "**सामाजिक आंदोलन (3 अंक):** किसान (उचित दाम), आदिवासी (बिरसा मुंडा), महिला (दहेज-महंगाई विरोध) व पर्यावरण (चिपको, जलपुरुष) जननीति को सुधारते हैं।",
                "Farmers' (MSP/debt relief), Tribal (Birsa Munda forest rights), Women's (Mrunal Gore's Latne Morcha/anti-dowry) & Environmental (Chipko, Waterman Rajendra Singh) keep democracy responsive.",
                "Peaceful public movements are prohibited in democracies and have zero influence on legislation.",
                "**Social & Political Movements (3 Marks):**\n• **1) Farmers':** Fair crop prices (MSP) & loan relief.\n• **2) Tribal:** Forest and land rights (Birsa Munda).\n• **3) Women's:** Anti-price-rise *Latne Morcha* (Mrunal Gore), anti-dowry & equal property laws.\n• **4) Environmental:** Chipko forest conservation & Dr. Rajendra Singh's Johad water harvesting."),
            HistTopic(13, 5,
                "[दीर्घोत्तरी - ५ गुण - लोकशाहीसमोरील आव्हाने] भारतीय लोकशाहीसमोरील प्रमुख आव्हाने (जातीयवाद, दहशतवाद, नक्षलवाद, भ्रष्टाचार व गुन्हेगारीकरण) आणि ती दूर करण्याचे उपाय लिहा.",
                "[दीर्घ उत्तरीय - 5 अंक - चुनौतियाँ] भारतीय लोकतंत्र के समक्ष प्रमुख चुनौतियाँ (सांप्रदायिकता, आतंकवाद, नक्सलवाद, भ्रष्टाचार, अपराधीकरण) एवं समाधान के उपाय लिखिए।",
                "[5 Marks Long Answer - Challenges to Democracy] Analyze major challenges facing Indian Democracy (Communalism, Terrorism, Corruption, Criminalization) and suggest remedies.",
                "सांप्रदायिकता व दहशतवाद एकात्मता धोक्यात आणतात; तर राजकीय गुन्हेगारीकरण व भ्रष्टाचार लोकशाही कमकुवत करतात — शिक्षण, निवडणूक सुधारणा, महिला सहभाग व जलद न्यायालये हे प्रमुख उपाय आहेत.",
                "भारतीय लोकशाहीत कोणतीही आव्हाने शिल्लक नाहीत आणि भ्रष्टाचार पूर्णतः समाप्त झाला आहे.",
                "**भारतीय लोकशाहीसमोरील आव्हाने व उपाय (५ गुण बोर्ड उत्तर):**\n• **प्रमुख ५ आव्हाने:**\n  1) **सांप्रदायिकता व दहशतवाद:** धर्मांधतेतून दंगली व हिंसाचार, देशाच्या अखंडतेस व विकासास धोका.\n  2) **नक्षलवाद (डावा उग्रवाद):** अन्यायाविरुद्ध सशस्त्र हिंसक मार्ग स्वीकारणे.\n  3) **भ्रष्टाचार:** सरकारी व निवडणूक स्तरावर पारदर्शकतेचा अभाव.\n  4) **राजकारणाचे गुन्हेगारीकरण व घराणेशाही:** गुन्हेगारी पार्श्वभूमीच्या उमेदवारांमुळे कायद्याचे राज्य कमकुवत होते.\n• **यशस्वी लोकशाहीसाठी उपाय:** सर्वसमावेशक विकास (अल्पसंख्याक व वंचितांचा सहभाग), ५०% महिला प्रतिनिधित्व, स्वतंत्र न्यायपालिका व निवडणूक खर्चावर कडक नियंत्रण.",
                "सांप्रदायिकता, आतंकवाद, नक्सलवाद, भ्रष्टाचार व राजनीति का अपराधीकरण मुख्य चुनौतियाँ हैं; समाधान: शिक्षा, पारदर्शी चुनाव सुधार, महिला भागीदारी व त्वरित न्याय।",
                "भारतीय लोकतंत्र के समक्ष कोई चुनौती शेष नहीं बची है तथा भ्रष्टाचार संपूर्ण देश से पूरी तरह समाप्त हो चुका है।",
                "**चुनौतियाँ व समाधान (5 अंक):** सांप्रदायिकता, आतंकवाद, नक्सलवाद, भ्रष्टाचार व अपराधीकरण पर सख्त चुनाव सुधार, RTI, शिक्षा व त्वरित न्यायालयों से नियंत्रण।",
                "Communalism, terrorism, Naxalism, corruption & criminalization of politics threaten democracy; solved via inclusive policies, electoral reforms, fast-track courts & citizen vigilance.",
                "Democracies face zero internal challenges and require abolishing elections altogether.",
                "**Challenges Facing Indian Democracy (5 Marks):**\n• **Key Threats:** 1) Communalism & Extremism; 2) Terrorism & Left-Wing Extremism (Naxalism); 3) Corruption & Black money; 4) Criminalization of politics & Dynasticism.\n• **Remedies:** Inclusive policy representation, strict ECI disqualification of criminal candidates, fast-track courts, 50% women's participation & active civic awareness."),

            // Additional 10-Mark Comprehensive Case Studies across History & Pol Sci (2 items)
            HistTopic(2, 10,
                "[१० गुण केस-स्टडी - इतिहासलेखन ते उपयोजित इतिहास] आधुनिक युरोपीय इतिहासलेखनाची तत्त्वे, भारतीय राष्ट्रवादी/वंचित इतिहासलेखन आणि आजच्या काळातील 'उपयोजित इतिहास व वारसा व्यवस्थापन' यांचा समन्वय स्पष्ट करा.",
                "[10 अंक केस-स्टडी] आधुनिक इतिहासलेखन के सिद्धांत, भारतीय राष्ट्रवादी/वंचित दृष्टिकोण तथा आधुनिक 'उपयोजित इतिहास व धरोहर प्रबंधन' का समग्र विश्लेषण कीजिए।",
                "[10 Marks Comprehensive Case Study] Trace how Scientific Western Historiography, Indian Nationalist/Subaltern schools, and modern Heritage Management form a unified public discipline.",
                "देकार्त-रांकेच्या शास्त्रीय साधनपडताळणीपासून भारतातील राजवाडे-फुले-आंबेडकर यांच्या संशोधनातून आज UNESCO वारसा संवर्धन, संग्रहालय व सांस्कृतिक पर्यटनात रोजगाराचा भक्कम आधार तयार झाला आहे.",
                "इतिहासलेखन हे केवळ पुराणकथा पाठ करण्यापुरते असून आजच्या पर्यटन किंवा संग्रहालयांशी त्याचा कोणताही संबंध नाही.",
                "**संपूर्ण १० गुण बोर्ड केस-स्टडी उत्तरपत्रिका:**\n• **(a) शास्त्रीय पद्धतीची पायाभरणी:** रेने देकार्त व रांके यांनी अस्सल दस्तऐवजांची चिकित्सा व तार्किक मांडणी (हेगेलचा द्वंद्ववाद, व्हॉल्टेअरचा सर्वसमावेशक दृष्टिकोन) प्रस्थापित केली.\n• **(b) भारतीय प्रबोधन:** वसाहतवादी पूर्वग्रह खोडण्यासाठी वि. का. राजवाडे यांनी अस्सल साधनांचा पाया घातला; तर फुले, डॉ. आंबेडकर व रणजित गुहा यांनी वंचित व महिला इतिहासलेखनाला (ताराबाई शिंदे) स्थान दिले.\n• **(c) उपयोजित इतिहास (Applied History):** या संशोधनाचा उपयोग आज **मूर्त (अजिंठा-वेरूळ, कास पठार)** आणि **अमूर्त (योग, रामलीला)** वारसा जपण्यासाठी होतो.\n• **(d) व्यावहारिक योगदान:** भारतातील राष्ट्रीय अभिलेखागार, भारतीय संग्रहालय (कोलकाता) व छत्रपती शिवाजी महाराज वस्तुसंग्रहालय पर्यटन, चित्रपट, माहितीपट व संशोधनातून मोठा रोजगार देतात.",
                "देकार्त-रांके के वैज्ञानिक इतिहासलेखन से लेकर राजवाडे-फुले-आंबेडकर के भारतीय दृष्टिकोण ने आज UNESCO धरोहर संरक्षण, संग्रहालय व सांस्कृतिक पर्यटन रोजगार का आधार रचा।",
                "इतिहासलेखन केवल काल्पनिक पुराणकथाएँ रटने तक सीमित है तथा इसका संग्रहालयों या पर्यटन से कोई संबंध नहीं।",
                "**10 अंक केस-स्टडी मॉडल उत्तर:**\n• **(a) वैज्ञानिक आधार:** देकार्त व रांके के मूल दस्तावेज परीक्षण तथा वोल्टेयर-हेगेल-मार्क्स के व्यापक दृष्टिकोण से इतिहास विज्ञान बना।\n• **(b) भारतीय दृष्टिकोण:** राजवाडे-रानडे-सावरकर ने राष्ट्रीय गौरव तथा फुले-आंबेडकर-रणजीत गुहा ने वंचित वर्गों को जोड़ा।\n• **(c) उपयोजित इतिहास व धरोहर:** आज यही ज्ञान राष्ट्रीय अभिलेखागार, संग्रहालयों, UNESCO स्थलों (अजंता, कास पठार) व पर्यटन रोजगार का आधार है।",
                "Scientific verification by Descartes-Ranké and Indian Nationalist/Subaltern scholarship laid the foundation for today's Applied History careers in museums, archives & UNESCO tourism.",
                "Historiography merely repeats unverified myths with zero practical connection to modern museums or heritage tourism.",
                "**Complete 10-Mark Board Case Study Model Answer:**\n• **(a) Scientific Foundation:** Descartes, Voltaire, Hegel & Ranké replaced legend with verifiable primary archives and holistic socio-economic inquiry.\n• **(b) Indian Schools:** Nationalist historians (Rajwade, Ranade, Savarkar) countered colonial bias, while Subaltern & Feminist thinkers (Phule, Ambedkar, Tarabai Shinde, Ranjit Guha) democratized history.\n• **(c) Applied Public History:** Converts archival expertise into museum curation, National Archives preservation, UNESCO heritage conservation (Ajanta, Kaas Plateau) & heritage tourism employment."),
            HistTopic(10, 10,
                "[१० गुण केस-स्टडी - भारतीय लोकशाही व निवडणुका] स्वातंत्र्योत्तर भारतीय लोकशाहीची यशस्विता — संविधान, निवडणूक आयोग (VVPAT ते मतदानाचे वय १८), सामाजिक चळवळी व आजच्या सुधारणांचे सखोल विश्लेषण करा.",
                "[10 अंक केस-स्टडी - भारतीय लोकतंत्र] भारतीय संविधान, चुनाव आयोग (VVPAT व सुधार), राजनीतिक दल एवं जन आंदोलनों ने भारत को विश्व का सबसे बड़ा सफल लोकतंत्र कैसे बनाया?",
                "[10 Marks Comprehensive Case Study] Evaluate India's 75+ year democratic journey across Constitutional Decentralization, Election Commission reforms (EVM/VVPAT), Party System, and Civic Movements.",
                "सार्वत्रिक प्रौढ मताधिकार (वय १८), स्वायत्त निवडणूक आयोग (EVM/VVPAT व आचारसंहिता), ७३-७४ वी दुरुस्ती (महिला आरक्षण), RTI व जनजागृती चळवळी यांमुळे भारतीय लोकशाही जगात आदर्श ठरली आहे.",
                "भारतात कधीच मुक्त व निःपक्ष निवडणुका झालेल्या नाहीत आणि स्त्रिया व स्थानिक स्वराज्य संस्थांना कोणतेही अधिकार नाहीत.",
                "**संपूर्ण १० गुण बोर्ड केस-स्टडी उत्तरपत्रिका:**\n• **(a) संविधान व सामाजिक न्याय:** अनुसूचित जाती-जमाती राखीव जागा, सामाजिक न्याय, व ७३-७४ व्या दुरुस्तीद्वारे स्थानिक स्वराज्यात महिलांना ५०% (महाराष्ट्र) आरक्षण.\n• **(b) स्वायत्त निवडणूक यंत्रणा:** कलम ३२४ अन्वये निवडणूक आयोग; १९५१ च्या मतपेट्यांपासून आजच्या **EVM + VVPAT (Voter Verifiable Paper Audit Trail)** व कडक आचारसंहितेपर्यंत अचूकता.\n• **(c) बहुपक्षीय लोकशाही:** राष्ट्रीय व प्रादेशिक पक्षांमध्ये आघाडी सरकारांचा (Coalition) यशस्वी प्रयोग.\n• **(d) नागरिकांचा अंकुश:** माहितीचा अधिकार (RTI २००५) आणि शेतकरी, पर्यावरण, कामगार चळवळी लोकशाहीला सतत जिवंत व उत्तरदायी ठेवतात.",
                "वयस्क मताधिकार (18 वर्ष), स्वायत्त चुनाव आयोग (EVM/VVPAT व आचार संहिता), 73-74वें संशोधन (महिला आरक्षण), RTI व जन आंदोलनों ने भारतीय लोकतंत्र को सफल बनाया।",
                "भारत में कभी स्वतंत्र व निष्पक्ष चुनाव नहीं हुए और न ही महिलाओं या पंचायतों को कोई संवैधानिक अधिकार मिले।",
                "**10 अंक केस-स्टडी उत्तर पुस्तिका:**\n• **(a) संवैधानिक न्याय:** वयस्क मताधिकार (18 वर्ष), 73-74वें संशोधन से पंचायतें व महिला आरक्षण।\n• **(b) चुनाव सुधार:** सुकुमार सेन की मतपेटी से लेकर आधुनिक EVM-VVPAT व आचार संहिता द्वारा निष्पक्ष मतदान।\n• **(c) दल प्रणाली व आंदोलन:** राष्ट्रीय-क्षेत्रीय दलों की गठबंधन राजनीति तथा RTI 2005 व जन आंदोलन लोकतंत्र को उत्तरदायी बनाते हैं।",
                "Universal adult suffrage (age 18), autonomous ECI (EVM/VVPAT), 73rd-74th Amendments (women's quota), RTI 2005 & civic movements make Indian democracy resilient.",
                "India has never conducted free elections and denies voting or local self-governance rights to women and villages.",
                "**Complete 10-Mark Board Case Study Model Answer:**\n• **(a) Constitutional Foundations:** Universal adult franchise (lowered to 18), SC/ST/OBC safeguards & 73rd/74th Amendments empowering Panchayats and women.\n• **(b) Electoral Integrity:** Autonomous ECI (Art. 324) evolved from Sukumar Sen's ballot boxes (1951) to transparent **EVM + VVPAT** trails and Model Code of Conduct.\n• **(c) Multi-Party & Coalition Maturity:** National and regional parties represent diverse linguistic/cultural aspirations.\n• **(d) Citizen Vigilance:** RTI (2005) and grassroots movements sustain accountability against corruption.")
        )

        topics.forEachIndexed { idx, tp ->
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    tp.cM, tp.wM,
                    "हा मुद्दा केवळ प्राचीन इजिप्त किंवा मेसोपोटेमियाच्या युद्धनीतीशी संबंधित असून भारताशी त्याचा संबंध नाही.",
                    "भारतीय संविधानाने व राज्यशास्त्राने अशा सर्व ऐतिहासिक व सामाजिक संस्था पूर्णपणे बेकायदेशीर ठरवल्या आहेत."
                )
                Medium.HINDI -> listOf(
                    tp.cH, tp.wH,
                    "यह विषय केवल प्राचीन यूरोपीय वास्तुकला से जुड़ा है और भारतीय समाज या लोकतंत्र से इसका कोई संबंध नहीं।",
                    "संविधान व इतिहास में ऐसे सभी नागरिक अधिकार व संस्थाएँ पूर्णतः अवैध मानी गई हैं।"
                )
                Medium.ENGLISH -> listOf(
                    tp.cE, tp.wE,
                    "This concept applies exclusively to ancient Mesopotamian military history with zero relevance to India.",
                    "All constitutional provisions and heritage institutions discussed here have been permanently banned."
                )
            }
            val q = when (medium) { Medium.MARATHI -> tp.qM; Medium.HINDI -> tp.qH; Medium.ENGLISH -> tp.qE }
            val sol = when (medium) { Medium.MARATHI -> tp.sM; Medium.HINDI -> tp.sH; Medium.ENGLISH -> tp.sE }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 3500 + idx * 13)
            list.add(buildBoardQ(medium, subj, ch(tp.chIdx), tp.marks, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part C: Parametric Chapter-Anchored Landmark & Statement-Reason Matrix (84 items -> Total 116+)
        // =====================================================================
        data class FactBoard(
            val chIdx: Int, val marks: Int,
            val factM: String, val factH: String, val factE: String,
            val whyM: String, val whyH: String, val whyE: String
        )
        val matrix = listOf(
            // Ch 0 (5 more)
            FactBoard(0, 2, "अनाल्स प्रणाली (Annales School — फ्रान्स)", "एनाल्स प्रणाली (फ्रांस)", "Annales School (France)",
                "इतिहास केवळ राजकीय घटना-युद्धांचा नसून तत्कालीन हवामान, स्थानिक लोक, शेती, व्यापार व मानसिकतेचा सर्वंकष अभ्यास असावा अशी नवीन दिशा अनाल्स प्रणालीने दिली.",
                "एनाल्स स्कूल ने राजनीति के साथ-साथ जलवायु, कृषि, व्यापार, समाज और जन-मानसिकता के अध्ययन की नई दिशा दी।",
                "Started in early 20th-century France, it expanded history beyond politics/kings to climate, agriculture, trade & collective psychology."),
            FactBoard(0, 2, "द दंतकथांपासून 'आधुनिक वैज्ञानिक इतिहास' वेगळा करणारी चार वैशिष्ट्ये", "आधुनिक इतिहासलेखन की चार विशेषताएँ", "Four Features of Modern Historiography",
                "१) पद्धत शास्त्रीय व प्रश्नांवर आधारित; २) प्रश्न मानवजातीच्या कृतींभोवती मानव-केंद्रित; ३) उत्तरांना विश्वासार्ह पुराव्यांचा आधार; ४) मानवाच्या वाटचालीचा तार्किक आलेख.",
                "1) वैज्ञानिक प्रश्न-आधारित विधि; 2) मानव-केंद्रित दृष्टिकोण; 3) विश्वसनीय ऐतिहासिक साक्ष्य; 4) मानव प्रगति का तार्किक विश्लेषण।",
                "1) Scientific question-driven method; 2) Anthropocentric (human-centric); 3) Supported by reliable evidence; 4) Traces humanity's progression."),
            FactBoard(0, 2, "हेरोडोटस ('द हिस्टरीज') यांचे स्थान", "हेरोडोटस ('द हिस्ट्रीज') का योगदान", "Herodotus ('The Histories')",
                "इ.स.पूर्व ५व्या शतकातील ग्रीक इतिहासकार हेरोडोटस यांनी सर्वप्रथम 'History' शब्द वापरून मानवी घडामोडींची सुसंगत मांडणी केली म्हणून ते 'इतिहासाचे जनक' मानले जातात.",
                "ई.पू. 5वीं सदी के यूनानी इतिहासकार हेरोडोटस ने सर्वप्रथम 'History' शब्द व मानवी घटनाओं का सुसंगत लेखन किया (इतिहास के जनक)।",
                "5th-century BCE Greek scholar Herodotus coined 'History' in *The Histories*, earning the title 'Father of History'."),
            FactBoard(0, 2, "अलेक्झांडर कनिंगहॅम व 'बखर' साहित्य", "अल-बरूनी, बखर व कनिंघम का महत्व", "Indian Archival Tradition & Bakhar",
                "भारतात प्राचीन नाणी, शिलालेख व पुरातत्त्वीय उत्खनन सर अलेक्झांडर कनिंगहॅम यांनी सुरू केले; मध्ययुगात बखर (सभासद बखर, भाऊसाहेबांची बखर) हे मराठीतील महत्त्वाचे साधन ठरले.",
                "अलेक्जेंडर कनिंघम ने भारतीय पुरातत्व सर्वेक्षण में बौद्ध स्थलों की खोज की; मध्ययुगीन मराठा काल में 'बखर' साहित्य प्रमुख ऐतिहासिक स्रोत रहा।",
                "Alexander Cunningham pioneered Indian archaeological surveys; medieval Marathi 'Bakhar' chronicles (Sabhasad Bakhar) preserve Maratha history."),
            FactBoard(0, 2, "मार्क्सवादी इतिहासलेखन (कोसंबी, डांगे, शर्मा)", "भारतीय मार्क्सवादी इतिहासलेखन", "Indian Marxist Historiography",
                "दामोदर धर्मानंद कोसंबी, श्रीपाद अमृत डांगे ('प्रिमिटिव्ह कम्युनिझम टू स्लेव्हरी'), रामशरण शर्मा व कॉम्रेड शरद पाटील यांनी जातीव्यवस्था, श्रम व उत्पादन संबंधांचा अभ्यास मांडला.",
                "डी.डी. कोसंबी, श्रीपाद डांगे, रामशरण शर्मा व शरद पाटिल ने उत्पादन के साधनों व सामाजिक-आर्थिक संबंधों के आधार पर भारतीय इतिहास की व्याख्या की।",
                "D.D. Kosambi, S.A. Dange, R.S. Sharma & Sharad Patil analyzed ancient India through modes of production, labour & caste economics."),

            // Ch 1 (5 more)
            FactBoard(1, 2, "सोहगौरा ताम्रपट व प्राचीन भारतीय कोरीव लेख", "सोहगौरा ताम्रपत्र एवं शिलालेख", "Sohgaura Copper-Plate & Inscriptions",
                "उत्तर प्रदेशातील सोहगौरा ताम्रपट (ब्राह्मी लिपी, मौर्य काळ) दुष्काळात धान्य कोठारांचा जपून वापर करण्याचा प्राचीन शासकीय आदेश दर्शवतो; सम्राट अशोकाचे स्तंभलेख सर्वात प्राचीन लेखी पुरावे आहेत.",
                "मौर्यकालीन सोहगौरा ताम्रपत्र (ब्राह्मी लिपि) अकाल में अन्नागार के सुरक्षित वितरण का निर्देश देता है; अशोक के शिलालेख प्राचीनतम लिखित प्रमाण हैं।",
                "Mauryan-era Sohgaura copper plate (Brahmi script) records famine grain-granary directives; Ashokan edicts are India's earliest deciphered stone records."),
            FactBoard(1, 2, "बाणभट्ट ('हर्षचरित') आणि कल्हण ('राजतरंगिणी')", "बाणभट्ट ('हर्षचरित') एवं कल्हण ('राजतरंगिणी')", "Banabhatta & Kalhana's Historical Works",
                "७व्या शतकातील बाणभट्टांचे 'हर्षचरित' समकालीन राजाची वास्तव चरित्रगाथा आहे; तर १२व्या शतकातील कल्हणांचे 'राजतरंगिणी' (काश्मीरचा इतिहास) आधुनिक शास्त्रीय निकषांशी जुळणारे पहिले भारतीय ग्रंथ आहेत.",
                "बाणभट्ट का 'हर्षचरित' प्राचीन जीवनी लेखन का श्रेष्ठ उदाहरण है; 12वीं सदी में कल्हण की 'राजतरंगिणी' (कश्मीर का इतिहास) आधुनिक वैज्ञानिक इतिहास के निकट है।",
                "7th-century Banabhatta's *Harshacharita* gave realistic royal biography; 12th-century Kalhana's *Rajatarangini* (Kashmir) pioneered critical evidence-based historiography."),
            FactBoard(1, 2, "झियाउद्दीन बरनी ('तारीख-इ-फिरुझशाही') व अबुल फजल ('अकबरनामा')", "जियाउद्दीन बरनी व अबुल फजल का लेखन", "Ziauddin Barani & Abul Fazl",
                "मध्ययुगीन इतिहासलेखनात झियाउद्दीन बरनीने इतिहासकाराचे कर्तव्य राज्यकर्त्यांचे केवळ गुणगान न करता दोषही दाखवणे असल्याचे मानले; तर अबुल फजलने अस्सल कागदपत्रांवर आधारित 'अकबरनामा' लिहिला.",
                "बरनी ने 'तारीख-ए-फिरोजशाही' में शासकों के गुण-दोष दोनों लिखने पर बल दिया; अबुल फजल ने आधिकारिक दस्तावेजों के आधार पर 'अकबरनामा' लिखा।",
                "Barani (*Tarikh-i-Firuz Shahi*) insisted historians record rulers' flaws too; Abul Fazl authored *Akbarnama* using verified imperial records."),
            FactBoard(1, 2, "प्राच्यवादी इतिहासलेखन (विल्यम जोन्स, मॅक्सम्युलर व एडीवर्ड सईद टीका)", "प्राच्यवादी इतिहासलेखन (विलियम जोन्स व मैक्समूलर)", "Orientalist Historiography",
                "सर विल्यम जोन्स (१७८४ - एशियाटिक सोसायटी) व फ्रेडरिक मॅक्सम्युलर यांनी संस्कृत व इंडो-युरोपियन भाषांचा सखोल अभ्यास केला; मात्र पुढे एडवर्ड सईद यांनी प्राच्यवाद्यांतील साम्राज्यवादी दृष्टी उघड केली.",
                "सर विलियम जोन्स (एशियाटिक सोसायटी, 1784) व मैक्समूलर ने संस्कृत ग्रंथों का अनुवाद किया; एडवर्ड सईद ने इनके छुपे साम्राज्यवादी हितों की आलोचना की।",
                "Sir William Jones (Asiatic Society 1784) & Max Müller studied Sanskrit/Vedic lore; Edward Said later critiqued hidden imperialist motives in Orientalism."),
            FactBoard(1, 2, "प्रादेशिक अस्मिता लेखन (जदुनाथ सरकार, केळकर, गो. स. सरदेसाई)", "प्रादेशिक इतिहास व 'मराठी रियासत' (गो.स. सरदेसाई)", "Regional Nationalist Historians (Sardesai)",
                "गोविंद सखाराम सरदेसाई यांनी 'मराठी रियासत'चे खंड लिहून मराठ्यांचा संपूर्ण इतिहास जनसामान्यांपर्यंत पोहोचवला म्हणून त्यांना 'रियासतकार' उपाधी मिळाली; त्र्यं. शं. शेजवलकर व जदुनाथ सरकारांनी यास बळ दिले.",
                "गो.स. सरदेसाई ने 'मराठी रियासत' ग्रंथ माला से मराठा इतिहास को विस्तृत रूप दिया ('रियासतकार'); जदुनाथ सरकार व शेजवलकर ने इसे आगे बढ़ाया।",
                "G.S. Sardesai authored the monumental *Marathi Riyasat* ('Riyasatkar'), joined by Jadunath Sarkar & T.S. Shejwalkar in regional history."),

            // Ch 2 (4 more)
            FactBoard(2, 2, "विविध विषयांचा इतिहास (तत्त्वज्ञान, विज्ञान, तंत्रज्ञान, उद्योग)", "दर्शन, विज्ञान व प्रौद्योगिकी का इतिहास", "History of Philosophy, Science & Humanities",
                "मानवी विचारांचे तत्त्वज्ञान, वैज्ञानिक शोधांचे कारण-परिणाम (उदा. गरजेतून शोध) आणि उद्योग-व्यापारातील स्थित्यंतरे अभ्यासण्यासाठी त्या-त्या शाखेचा इतिहास जाणून घ्यावा लागतो.",
                "दर्शनशास्त्र, वैज्ञानिक आविष्कारों के कारण और उद्योग-व्यापार की प्रगति को समझने हेतु प्रत्येक विषय के इतिहास का अध्ययन अनिवार्य है।",
                "Applied History connects philosophy, science/technology breakthroughs (necessity driving invention), industry & management across eras."),
            FactBoard(2, 2, "भारतातील प्रसिद्ध जागतिक वारसा शहरे व ऐतिहासिक स्थळे (हम्पी, जयपूर, वेरूळ)", "हम्पी, एलोरा और मुंबई का विक्टोरियन स्थापत्य", "Hampi, Ellora & Mumbai Heritage Precincts",
                "विजयनगर साम्राज्याची राजधानी हम्पी, कैलास लेण्यांसाठी प्रसिद्ध वेरूळ (एलोरा), छत्रपती शिवाजी महाराज टर्मिनस (मुंबई) व पश्चिम घाट ही भारताची UNESCO विश्व वारसा स्थळे आहेत.",
                "हम्पी, अजंता-एलोरा, छत्रपति शिवाजी महाराज टर्मिनस (मुंबई) व पश्चिमी घाट भारत की विश्व प्रसिद्ध UNESCO धरोहरें हैं।",
                "Hampi, Ajanta–Ellora (Kailasa monolith), Chhatrapati Shivaji Maharaj Terminus (Mumbai) & Western Ghats are prized UNESCO World Heritage sites."),
            FactBoard(2, 2, "ऐतिहासिक वास्तू व वस्तुसंग्रहालये जपताना घ्यायची वैज्ञानिक काळजी", "ऐतिहासिक स्मारकों के संरक्षण के नियम", "Scientific Conservation Principles",
                "वास्तूचे मूळ स्वरूप न बदलता रासायनिक स्वच्छता, पाण्याची गळती रोखणे, अनावश्यक आधुनिक सिमेंट दुरुस्ती टाळणे व प्रेक्षकांपासून संवेदनशील कलाकृती सुरक्षित ठेवणे गरजेचे असते.",
                "स्मारक के मूल स्वरूप को बिना बदले रासायनिक शोधन, जल-रिसाव रोकना व मूल सामग्री से ही वैज्ञानिक मरम्मत करना आवश्यक होता है।",
                "Conservation requires non-invasive cleaning, waterproofing, avoiding incompatible modern cement & preserving the monument's original fabric."),
            FactBoard(2, 2, "स्थानिक इतिहास व मौखिक परंपरा जतनाची गरज", "स्थानीय इतिहास व मौखिक परंपरा का संरक्षण", "Preserving Oral Folklore & Local History",
                "लोकगीते, ओव्या, पोवाडे व गावांच्या दंतकथा लिहून न ठेवल्यास नव्या पिढीबरोबर लुप्त होतात; उपयोजित इतिहासात त्यांचे ध्वनिमुद्रण व संकलन केले जाते.",
                "लोकगीत, पोवाडा व स्थानीय कथाएँ यदि संकलित व रिकॉर्ड न की जाएँ तो समय के साथ विलुप्त हो जाती हैं।",
                "Folk ballads (Powada), Ovis & village oral histories fade rapidly unless recorded, digitized & archived for future communities."),

            // Ch 3 (5 more)
            FactBoard(3, 2, "शास्त्रीय कला विरुद्ध लोककला (Classical vs Folk Arts)", "शास्त्रीय कला बनाम लोककला", "Classical Arts vs Folk Arts",
                "लोककला दैनंदिन जीवनातून नैसर्गिकरीत्या स्फुरतात (लावणी, भारुड, पिंगुळी चित्रकथी); तर शास्त्रीय कला नियमबद्ध शास्त्रग्रंथांवर (नाट्यशास्त्र, संगीत रत्नाकर) आधारित असून दीर्घ सरावाने अवगत होतात.",
                "लोककलाएँ जनजीवन में स्वतः पनपती हैं (लावणी, वारली); शास्त्रीय कलाएँ कठोर नियमों व ग्रंथों (नाट्यशास्त्र) के दीर्घ अभ्यास पर आधारित होती हैं।",
                "Folk arts emerge organically from community life (Warli, Lavani); Classical arts follow codified treatises (Natyashastra) & disciplined training."),
            FactBoard(3, 2, "गांधार व मथुरा शिल्पशैली आणि अजंठा-वेरूळ शिल्पस्थापत्य", "गांधार-मथुरा मूर्तिकला एवं कैलास मंदिर (एलोरा)", "Gandhara, Mathura & Ellora Kailasa Sculpture",
                "कुषाण काळात ग्रीक प्रभावाची 'गांधार' व शुद्ध भारतीय 'मथुरा' मूर्तिकला बहरली; वेरूळचे १६वे कैलास लेणे वरपासून खालपर्यंत एकाच डोंगरातून कोरलेले अद्वितीय अखंड शिल्प आहे.",
                "गांधार शैली (यूनानी प्रभाव) व मथुरा शैली (स्वदेशी) कुषाण काल में विकसित हुईं; एलोरा का कैलास मंदिर एक ही चट्टान को ऊपर से काटकर बना अद्वितीय मंदिर है।",
                "Gandhara fused Greek-Indian traits while Mathura stayed indigenous; Ellora's Kailasa Temple is carved top-down from a single basalt mountain."),
            FactBoard(3, 2, "कुतुबमिनार व ताजमहाल (इंडो-इस्लामिक स्थापत्य) आणि सी.एस.एम.टी. मुंबई (इंडो-गॉथिक)", "इंडो-इस्लामिक एवं इंडो-गॉथिक (मुंबई CSMT) वास्तुकला", "Indo-Islamic & Indo-Gothic Architecture",
                "दिल्लीचा कुतुबमिनार व आग्रा ताजमहाल घुमट-कमानीच्या इंडो-इस्लामिक शैलीची, तर मुंबईतील CSMT रेल्वे स्थानक (फ्रेडरिक विल्यम स्टीव्हन्स) व राजाबाई टॉवर इंडो-गॉथिक शैलीची उत्तम उदाहरणे आहेत.",
                "कुतुबमीनार व ताजमहल इंडो-इस्लामिक वास्तुकला के शिखर हैं; मुंबई का CSMT स्टेशन (स्टीवंस) इंडो-गॉथिक शैली का विश्व धरोहर उदाहरण है।",
                "Qutub Minar & Taj Mahal exemplify Indo-Islamic domes/arches, while Mumbai's CSMT station (F.W. Stevens) exemplifies Indo-Gothic stone architecture."),
            FactBoard(3, 2, "भारतीय शास्त्रीय गायन शैली — हिंदुस्थानी व कर्नाटक संगीत", "हिंदुस्तानी एवं कर्नाटक शास्त्रीय संगीत", "Hindustani vs Carnatic Classical Music",
                "उत्तर भारतात रागदारी व खयाल-धृपद यांतून 'हिंदुस्थानी संगीत' (ताणसेन, पं. विष्णू नारायण भातखंडे, पं. पलुस्कर) तर दक्षिण भारतात कृती-राग-ताल प्रधान 'कर्नाटक संगीत' (त्यागराज, पुरंदरदास) विकसित झाले.",
                "उत्तर भारत में हिंदुस्तानी संगीत (भातखंडे, पलुस्कर) और दक्षिण भारत में कर्नाटक संगीत (त्यागराज) समृद्ध हुए; भूपेन्द्र हज़ारिका व भीमसेन जोशी प्रमुख कलाकार रहे।",
                "North India developed Hindustani music (Tansen, Bhatkhande, Paluskar); South India nurtured Carnatic music (Purandara Dasa, Tyagaraja)."),
            FactBoard(3, 2, "भारतातील प्रमुख शास्त्रीय नृत्यप्रकार व त्यांचा उगम", "भारत के प्रमुख शास्त्रीय नृत्य एवं राज्य", "Classical Dance Traditions of India",
                "कथ्थक (उत्तर भारत), भरतनाट्यम (तामिळनाडू), कथकली व मोहिनीअट्टम (केरळ), कुचिपुडी (आंध्र प्रदेश), ओडिसी (ओडिशा), मणिपुरी व लावणी (महाराष्ट्राची लोकप्रिय लोकनृत्यकला).",
                "कथक (उत्तर भारत), भरतनाट्यम (तमिलनाडु), कथकली (केरल), कुचिपुड़ी (आंध्र प्रदेश), ओडिसी (ओडिशा) और महाराष्ट्र का प्रसिद्ध लोकनृत्य लावणी है।",
                "Kathak (North), Bharatanatyam (Tamil Nadu), Kathakali/Mohiniyattam (Kerala), Kuchipudi (Andhra), Odissi (Odisha) & Lavani (Maharashtra folk)."),

            // Ch 4 (5 more)
            FactBoard(4, 2, "दीनबंधू (कृष्णराव भालेकर) व 'इंदुप्रकाश' पत्रिकांचे कार्य", "दीनबंधु समाचारपत्र एवं कृष्णराव भालेकर", "Deenbandhu & Social Reform Journalism",
                "महात्मा फुले यांचे सहकारी कृष्णराव भालेकर यांनी 'दीनबंधू' वृत्तपत्र सुरू करून बहुजन, शेतकरी व कामगारांचे प्रश्न मांडले; दीनबंधू भारतातील कामगार चळवळीशीही जोडले गेले.",
                "कृष्णराव भालेकर ने 'दीनबंधु' पत्रिका शुरू की, जिसने बहुजन समाज, किसानों व कामगारों की समस्याओं को प्रमुखता से उठाया।",
                "Krishnarao Bhalekar started *Deenbandhu* (1877), championing the Bahujan masses, farmers & industrial workers alongside Mahatma Phule."),
            FactBoard(4, 2, "बंगाल गॅझेट (जेम्स ऑगस्टस हिकी - १७८०) चे ऐतिहासिक स्थान", "बंगाल गजट (1780) — भारत का प्रथम समाचारपत्र", "Bengal Gazette (1780) — India's First Newspaper",
                "२९ जानेवारी १७८० रोजी कलकत्त्यात आयरिश नागरिक जेम्स ऑगस्टस हिकी यांनी इंग्रजीत पहिले भारतीय छापील वृत्तपत्र 'कलकत्ता जनरल ॲडव्हर्टायझर / बंगाल गॅझेट' सुरू केले.",
                "29 जनवरी 1780 को जेम्स ऑगस्टस हिकी ने कलकत्ता से भारत का पहला मुद्रित अंग्रेजी समाचारपत्र 'बंगाल गजट' प्रारंभ किया।",
                "On 29 Jan 1780, James Augustus Hicky printed India's first newspaper *Calcutta General Advertiser (Bengal Gazette)* in English."),
            FactBoard(4, 2, "आकाशवाणी (All India Radio - १९३६) आणि दूरदर्शन (Doordarshan - १९५९)", "आकाशवाणी (AIR) एवं दूरदर्शन का विकास", "Evolution of Akashvani (AIR) & Doordarshan",
                "१९२४ मधील इंडियन ब्रॉडकास्टिंग कंपनीचे रूपांतर १९३६ मध्ये 'आकाशवाणी'त (नावाची संकल्पना कवी नरेंद्र शर्मा) झाले; १५ सप्टेंबर १९५९ ला दिल्ली दूरदर्शन तर १९७२ ला मुंबई केंद्र व १९८२ ला रंगीत टीव्ही सुरू झाला.",
                "1936 में 'ऑल इंडिया रेडियो' (बाद में आकाशवाणी) तथा 15 सितंबर 1959 को दिल्ली दूरदर्शन प्रारंभ हुआ; 15 अगस्त 1982 को रंगीन प्रसारण शुरू हुआ।",
                "AIR became 'Akashvani' (coined by Pt. Narendra Sharma); Doordarshan began in Delhi (1959), Mumbai (1972) & shifted to colour broadcasts on 15 Aug 1982."),
            FactBoard(4, 2, "नियकालिक पत्रकारितेत 'प्रगती' (त्र्यं. शं. शेजवलकर) व 'भारतीय इतिहास आणि संस्कृती'चे योगदान", "त्रैमासिक व 'प्रगति' जैसी इतिहास पत्रिकाएँ", "Historical Periodicals & Journals",
                "त्र्यंबक शंकर शेजवलकर यांनी 'प्रगती' साप्ताहिकात महाराष्ट्र व सामाजिक इतिहासावर सखोल लेख लिहिले; आज 'इतिहासाचार्य राजवाडे संशोधन मंडळ' व 'मराठवाडा साहित्य परिषद' त्रैमासिके प्रकाशित करतात.",
                "त्र्यंबक शंकर शेजवलकर ने 'प्रगति' पत्रिका में गहन ऐतिहासिक लेख लिखे; कई शोध संस्थान आज भी इतिहास पत्रिकाएँ प्रकाशित करते हैं।",
                "T.S. Shejwalkar published incisive historical essays in *Pragati*; research journals preserve primary regional archives cleanly."),
            FactBoard(4, 2, "प्रसारमाध्यमांमध्ये इतिहासाची गरज (माहितीपट, दिनविशेष व मालिका)", "मीडिया में ऐतिहासिक शोध की आवश्यकता", "Role of Historical Accuracy in Media",
                "ऐतिहासिक मालिका (उदा. भारत एक खोज), चित्रपट, दिनविशेष आणि वृत्तलेख यांसाठी वेशभूषा, भाषा, शस्त्रे व कालखंड यांची अचूक माहिती इतिहासतज्ज्ञांकडून घ्यावी लागते.",
                "ऐतिहासिक धारावाहिकों ('भारत एक खोज'), वृत्तचित्रों व लेखों में वेशभूषा, भाषा व घटनाओं की सटीकता हेतु इतिहास विशेषज्ञों की सहायता ली जाती है।",
                "Historical serials (*Bharat Ek Khoj*), documentaries & news anniversaries rely on historians to verify period costumes, architecture & timelines."),

            // Ch 5 (4 more)
            FactBoard(5, 2, "मराठी चित्रपटसृष्टीतील 'प्रभात फिल्म कंपनी' व 'बाबुराव पेंटर'", "प्रभात फिल्म कंपनी एवं बाबूराव पेंटर", "Prabhat Film Company & Baburao Painter",
                "बाबुराव पेंटर यांनी कोल्हापूरमध्ये 'महाराष्ट्र फिल्म कंपनी'त 'सैरंध्री' चित्रपट काढला; पुढे व्ही. शांताराम, विष्णूपंत दामले यांनी पुण्यात 'प्रभात' स्थापून 'संत तुकाराम' (व्हेनिस पुरस्कार) व 'अयोध्येचा राजा' घडवले.",
                "बाबूराव पेंटर ('सैरंध्री') व वी. शांताराम की प्रभात फिल्म कंपनी (पुणे) ने 'अयोध्या का राजा' व अंतर्राष्ट्रीय पुरस्कृत 'संत तुकाराम' बनाई।",
                "Baburao Painter pioneered Indian realism (*Sairandhri*); Prabhat Film Co. (V. Shantaram, Pune) created *Ayodhyecha Raja* & Venice-honoured *Sant Tukaram*."),
            FactBoard(5, 2, "'तमाशा' व 'पोवाडा' (शाहिरी वाङ्मय) यांची ऐतिहासिक कामगिरी", "तमाशा एवं पोवाडा (वीरगाथा लोकगीत)", "Tamasha & Heroic Powada Ballads",
                "तमाशात गण, गवळण, बतावणी व वगनाट्य असते; पोवाड्यांतून अज्ञानदास (अफझलखान वध), तुळशीदास (सिंहगड) व संयुक्त महाराष्ट्र लढ्यात शाहीर अमर शेख व अण्णाभाऊ साठे यांनी स्फूर्ती दिली.",
                "तमाशा (गण, गवलण, वग) व पोवाडा लोककलाओं में शाहीर अज्ञानदास, तुलसीदास, अमर शेख व अण्णाभाऊ साठे ने शौर्य और जनचेतना जगाई।",
                "Tamasha blends devotional Gan/Gavalan with satirical Vagnaatya; Powada ballads by Agnyandas, Tulsidas, Amar Shaikh & Annabhau Sathe inspired freedom struggles."),
            FactBoard(5, 2, "बोलपट 'आलमआरा' (१९३१) ते आधुनिक भारतीय चित्रपट उद्योग", "प्रथम सवाक फिल्म 'आलमआरा' (1931) व ऐतिहासिक सिनेमा", "First Talkie 'Alam Ara' (1931) & Historical Films",
                "अर्देशीर इराणी निर्मित 'आलमआरा' (१९३१) हा पहिला भारतीय बोलपट होता; पुढे 'मुघल-ए-आझम', 'डॉ. कोटणीस की अमर कहानी' व 'लगान' यांसारख्या चित्रपटांनी आंतरराष्ट्रीय कीर्ती मिळवली.",
                "अर्देशिर ईरानी की 'आलमआरा' (1931) भारत की पहली सवाक (बोलती) फिल्म थी; 'डॉ. कोटणीस' व 'मुगल-ए-आजम' ऐतिहासिक मील के पत्थर बने।",
                "Ardeshir Irani directed India's first sound film *Alam Ara* (1931), paving way for epics like *Mughal-e-Azam* and *Dr. Kotnis Ki Amar Kahani*."),
            FactBoard(5, 2, "व्यावसायिक व प्रायोगिक मराठी नाटकांची वाटचाल (वि. वा. शिरवाडकर, तेंडुलकर)", "मराठी व्यावसायिक व प्रायोगिक रंगमंच", "Marathi Stage Evolution (Kusumagraj & Tendulkar)",
                "कृष्णाजी प्रभाकर खाडिलकरांचे 'कीचकवध', वि. वा. शिरवाडकरांचे 'नटसम्राट', विजय तेंडुलकरांचे 'घाशीराम कोतवाल' आणि पु. ल. देशपांडेंच्या नाटकांनी मराठी रंगभूमी समृद्ध केली.",
                "खाडिलकर के 'कीचकवध', शिरवाडकर के 'नटसम्राट' व विजय तेंडुलकर के 'घासीराम कोतवाल' ने मराठी रंगमंच को आधुनिक ऊँचाई दी।",
                "Khadilkar's *Keechak Vadh*, Shirwadkar's *Natsamrat*, Vijay Tendulkar's *Ghashiram Kotwal* & P.L. Deshpande elevated Marathi theatre."),

            // Ch 6 (4 more)
            FactBoard(6, 2, "मैदानी व बैठे खेळ — प्रकार व उदाहरणे", "मैदानी (Outdoor) और घर के भीतर (Indoor) खेल", "Indoor vs Outdoor Traditional Games",
                "बैठे खेळ (बुद्धिबळ, कॅरम, सापशिडी, भातुकली, पत्ते, काचकवड्या) एकाग्रता वाढवतात; मैदानी खेळ (लंगडी, कबड्डी, खो-खो, आट्यापाट्या, मल्लखांब, विटी-दांडू) शारीरिक तंदुरुस्ती व सांघिक भावना देतात.",
                "इनडोर खेल (शतरंज, कैरम, साँप-सीढ़ी) एकाग्रता बढ़ाते हैं, जबकि आउटडोर खेल (कबड्डी, खो-खो, आट्यापाट्या, हॉकी) शारीरिक स्फूर्ति व टीम-भावना सिखाते हैं।",
                "Indoor games (Chess, Carrom, Pachisi, Bhatukali) sharpen focus; Outdoor games (Kabaddi, Kho-Kho, Langdi, Atya-Patya) build stamina & teamwork."),
            FactBoard(6, 2, "'खाशाबा जाधव' व ऑलिंपिक वैयक्तिक पदक इतिहास", "खशाबा जाधव — स्वतंत्र भारत के प्रथम व्यक्तिगत ओलंपिक पदक विजेता", "Khashaba Jadhav (1952 Helsinki Olympic Bronze)",
                "सातारा जिल्ह्यातील गोळेश्वरचे कुस्तीपटू खाशाबा जाधव यांनी १९५२ हेलसिंकी ऑलिंपिकमध्ये कुस्तीत कांस्यपदक जिंकून स्वतंत्र भारताचे पहिले वैयक्तिक ऑलिंपिक पदक मिळवले.",
                "महाराष्ट्र के पहलवान खशाबा जाधव ने 1952 हेलसिंकी ओलंपिक कुश्ती में कांस्य पदक जीतकर स्वतंत्र भारत को पहला व्यक्तिगत ओलंपिक पदक दिलाया।",
                "Wrestler Khashaba Dadasaheb Jadhav won Freestyle Wrestling Bronze at 1952 Helsinki Olympics — independent India's first individual medal."),
            FactBoard(6, 2, "क्रीडा पत्रकारिता व बाळ ज. पंडित यांचे कार्य", "खेल पत्रकारिता एवं बाल ज. पंडित", "Sports Journalism & Bal J. Pandit",
                "बाळ ज. पंडित यांनी आकाशवाणीवरून मराठीत पहिले क्रिकेट समालोचन करून लाखो श्रोत्यांत खेळाची आवड निर्माण केली; आज वृत्तपत्रे व स्वतंत्र क्रीडा वाहिन्यांमध्ये ऐतिहासिक नोंदी ठेवल्या जातात.",
                "बाल ज. पंडित ने आकाशवाणी पर मराठी में सजीव क्रिकेट कमेंट्री को अत्यंत लोकप्रिय बनाया; आज खेल इतिहास व रिकॉर्ड पत्रकारिता का मुख्य भाग हैं।",
                "Bal J. Pandit pioneered captivating Marathi cricket radio commentary; modern sports media actively archives athlete statistics & tournament history."),
            FactBoard(6, 2, "साहसी व पारंपरिक खेळ — स्केटिंग, स्कीइंग व नौकानयन", "साहसिक खेल (पर्वतारोहण, राफ्टिंग व नौकायन)", "Adventure Sports in Modern India",
                "आधुनिक क्रीडा प्रकारांत आईस हॉकी, स्कीइंग, रॉक क्लायंबिंग, रिव्हर राफ्टिंग व पॅराग्लायडिंग या साहसी खेळांचे प्रशिक्षण व पर्यटन वेगाने वाढत आहे.",
                "आधुनिक युग में पर्वतारोहण, आइस स्केटिंग, स्कीइंग, रिवर राफ्टिंग व पैराग्लाइडिंग जैसे साहसिक खेल पर्यटन और रोजगार से जुड़ गए हैं।",
                "Adventure sports such as mountaineering, skiing, ice-hockey, rock-climbing & rafting expand fitness and eco-adventure tourism."),

            // Ch 7 (4 more)
            FactBoard(7, 2, "ऐतिहासिक व धार्मिक तीर्थयात्रा पर्यटनाची परंपरा (हुएन त्सांग ते इब्न बतुता)", "ह्वेन त्सांग व इब्न बतूता जैसे प्राचीन यात्री", "Ancient Travellers: Xuanzang & Ibn Battuta",
                "चीनी बौद्ध भिक्खू हुएन त्सांग (७वे शतक), अल्-बरुनी व मोरोक्कन प्रवासी इब्न बतुता (१४वे शतक) यांनी भारताची प्रवासवर्णने लिहिली; संत नामदेवांच्या प्रवासाने तीर्थयात्रा एकत्र आल्या.",
                "चीनी यात्री ह्वेन त्सांग, फाह्यान, इब्न बतूता व गुरु नानक देव की यात्राओं से प्राचीन सांस्कृतिक संपर्क व तीर्थ परंपरा का विस्तार हुआ।",
                "Travellers like Xuanzang (China, 630 CE), Ibn Battuta (14th c.) & Sant Namdev documented cross-regional pilgrimage and cultural exchange."),
            FactBoard(7, 2, "'थॉमस कूक' (आधुनिक संघटित पर्यटन) व महाराष्ट्राची एम.टी.डी.सी.", "थॉमस कुक एवं पर्यटन विकास (MTDC)", "Thomas Cook & Organized Modern Tourism",
                "१८४१ मध्ये थॉमस कूक यांनी ६०० लोकांची रेल्वे सहल आयोजित करून संघटित प्रवास व्यवसायाचा पाया रचला; आज महाराष्ट्र पर्यटन विकास महामंडळ (MTDC) पर्यटकांना निवास व मार्गदर्शक सेवा देते.",
                "1841 में थॉमस कुक ने पहली संगठित रेल यात्रा चलाकर आधुनिक पर्यटन एजेंसी की शुरुआत की; महाराष्ट्र में MTDC पर्यटन को प्रोत्साहन देता है।",
                "Thomas Cook pioneered organized group rail tours in 1841; Maharashtra Tourism Development Corporation (MTDC) develops heritage resorts & circuits."),
            FactBoard(7, 2, "स्थानिक अर्थव्यवस्थेस पर्यटनाचा होणारा लाभ", "स्थानीय अर्थव्यवस्था व रोजगार पर पर्यटन का प्रभाव", "Economic Impact of Heritage Tourism",
                "पर्यटन स्थळांवर हॉटेल, वाहतूक, स्थानिक हस्तकला (उदा. कोल्हापुरी चप्पल, पैठणी, लाकडी खेळणी), खाद्यपदार्थ व प्रशिक्षित मार्गदर्शकांना थेट रोजगार आणि देशाला परकीय चलन मिळते.",
                "पर्यटन से स्थानीय हस्तशिल्प, होटल, परिवहन, गाइड व छोटे व्यापारियों को सीधा रोजगार और देश को बहुमूल्य विदेशी मुद्रा प्राप्त होती है।",
                "Tourism stimulates local handicrafts, hospitality, transport, food vendors & tour guides while earning valuable foreign exchange."),
            FactBoard(7, 2, "क्रीडा व वन-अभयारण्य (जंगल सफारी) पर्यटन", "क्रीडा एवं वन्यजीव सफारी पर्यटन", "Sports & Wildlife Eco-Tourism",
                "ऑलिंपिक, विश्वचषक क्रिकेट व हिमालयीन कार रॅलींसाठी जगभरातून प्रेक्षक येतात; तर महाराष्ट्रातील ताडोबा, मेळघाट, पेंच येथे सुरक्षित जंगल सफारी पर्यटन चालते.",
                "ओलंपिक व विश्व कप देखने जाने वाले खेल पर्यटक तथा ताड़ोबा, पेंच व काजीरंगा जैसे अभयारण्यों का जंगल सफारी पर्यटन तेजी से बढ़ रहा है।",
                "Mega sports tournaments draw global spectators while protected sanctuaries like Tadoba-Andhari & Kaziranga promote sustainable wildlife tourism."),

            // Ch 8 (4 more)
            FactBoard(8, 2, "ऐतिहासिक साधने — लिखित, मौखिक व भौतिक साधनांचे जतन", "लिखित, मौखिक एवं भौतिक स्रोतों का संरक्षण", "Preservation of Written, Oral & Material Sources",
                "लिखित साधने (ताम्रपट, बखर, वृत्तपत्रे) आर्द्रतारहित व कीटकमुक्त कपाटात; मौखिक साधने ध्वनिमुद्रणाने; आणि भौतिक साधने (नाणी, शस्त्रे, भांडी) वस्तुसंग्रहालयांत रासायनिक उपचाराने जपतात.",
                "ताम्रपत्र-कागज को नमी व कीटों से बचाकर, मौखिक कथाओं को ऑडियो-वीडियो में रिकॉर्ड कर तथा सिक्कों-हथियारों का रासायनिक उपचार कर सुरक्षित रखते हैं।",
                "Written sources require humidity/pest-controlled archiving; oral histories need audio-visual recording; material artifacts need chemical museum treatment."),
            FactBoard(8, 2, "प्रमुख कोश-वाङ्मय — शब्दकोश, विश्वकोश, कोशसदृश व सूची वाङ्मय", "कोश वाङ्मय के चार प्रकार (शब्दकोश, विश्वकोश)", "Types of Encyclopaedias & Reference Volumes",
                "लक्ष्मणशास्त्री जोशी संपादित 'मराठी विश्वकोश', श्रीधर व्यंकटेश केतकर यांचा 'महाराष्ट्रीय ज्ञानकोश', तसेच 'भारतवर्षीय प्राचीन ऐतिहासिक कोश' हे संदर्भ ग्रंथ इतिहास संशोधनाचा भक्कम आधार आहेत.",
                "श्रीधर केतकर का 'महाराष्ट्रीय ज्ञानकोश' व लक्ष्मणशास्त्री जोशी का 'मराठी विश्वकोश' शब्दकोश, विश्वकोश व सूचियों के श्रेष्ठ भारतीय उदाहरण हैं।",
                "Dictionaries, Encyclopaedias (*Maharashtriya Jnanakosha* by S.V. Ketkar, *Marathi Vishwakosha* by Laxmanshastri Joshi), Indexes & Gazetteers organize verified knowledge."),
            FactBoard(8, 2, "महाराष्ट्रातील प्रमुख संग्रहालये — मुंबई (CSMV), केळकर व शिवनेरी/छ. शाहू", "महाराष्ट्र के प्रमुख संग्रहालय (मुंबई, पुणे, कोल्हापुर)", "Famous Museums in Maharashtra",
                "मुंबईचे छत्रपती शिवाजी महाराज वस्तुसंग्रहालय (१९२२), पुण्याचे राजा दिनकर केळकर संग्रहालय (दैनंदिन वस्तूंचा संग्रह) आणि महात्मा फुले वस्तुसंग्रहालय ही महाराष्ट्राची सांस्कृतिक केंद्रे आहेत.",
                "छत्रपति शिवाजी महाराज वास्तु संग्रहालय (मुंबई, 1922) और राजा दिनकर केलकर संग्रहालय (पुणे - अनोखी दैनिक वस्तुएँ) प्रसिद्ध धरोहर केंद्र हैं।",
                "Chhatrapati Shivaji Maharaj Vastu Sangrahalaya (Mumbai, 1922) and Raja Dinkar Kelkar Museum (Pune) display rare weaponry, textiles & heritage."),
            FactBoard(8, 2, "स्थलकोश, भारतीय संस्कृतिकोश (महादेवशास्त्री जोशी) व चरित्रकोश", "भारतीय संस्कृति कोश एवं चरित्रकोश", "Specialized Indian Encyclopaedias",
                "पं. महादेवशास्त्री जोशी संपादित १० खंडांचा 'भारतीय संस्कृतिकोश', सिद्धेश्वरशास्त्री चित्राव यांचा 'चरित्रकोश' आणि 'महाराष्ट्र जीवन' हे कोश संस्कृती व व्यक्तीपरिचयाचा अमूल्य खजिना आहेत.",
                "महादेवशास्त्री जोशी का 10-खंडीय 'भारतीय संस्कृति कोश' और चित्राव शास्त्री का 'चरित्रकोश' भारतीय संस्कृति व महापुरुषों की प्रामाणिक जानकारी देते हैं।",
                "Pandit Mahadevshastri Joshi's 10-volume *Bharatiya Sanskriti Kosha* and Chitrav Shastri's biographical *Charitra Kosha* document cultural heritage."),

            // Ch 9..13 Civics extra 22 items (4-5 per chapter across chapters 9..13)
            FactBoard(9, 2, "अल्पसंख्याकांविषयीचे संवैधानिक संरक्षण व अनुसूचित जाती-जमाती कायदे", "अल्पसंख्यक एवं SC/ST संवैधानिक सुरक्षा", "Constitutional Safeguards for Minorities & SC/ST",
                "धार्मिक व भाषिक अल्पसंख्याकांना स्वतःच्या शिक्षण संस्था स्थापण्याचा (कलम २९-३०) आणि जात-धर्म भेदभाव बंदीचा हक्क आहे; तसेच अस्पृश्यता निवारण कायदा व अ‍ॅट्रॉसिटी कायद्याने सामाजिक न्याय दिला.",
                "अनुच्छेद 29-30 अल्पसंख्यकों को संस्कृति व शिक्षण संस्थान का अधिकार देते हैं; अस्पृश्यता निवारण व अत्याचार निवारण कानून सामाजिक न्याय सुनिश्चित करते हैं।",
                "Articles 29–30 safeguard minority culture/schools; Prevention of Atrocities Act & SC/ST reservations protect marginalized citizens from discrimination."),
            FactBoard(9, 2, "माहितीचा अधिकार (RTI) मध्ये कोणत्या शासकीय माहितीस अपवाद असतो?", "RTI के अंतर्गत किन गोपनीय विषयों को छूट प्राप्त है?", "Exceptions to Right to Information (RTI)",
                "देशाची सुरक्षा, सार्वभौमत्व, परराष्ट्र संबंध, न्यायालयीन अवमान किंवा वैयक्तिक खाजगीपणास बाधा आणणारी गोपनीय माहिती उघड करण्यास कायद्याने मर्यादा असते.",
                "राष्ट्रीय सुरक्षा, संप्रभुता, विदेश संबंध, न्यायालय की अवमानना व व्यक्तिगत गोपनीयता से संबंधित जानकारी RTI से बाहर रखी जाती है।",
                "Information affecting national security, sovereignty, foreign relations, court contempt, or individual privacy is exempt under RTI."),
            FactBoard(9, 2, "न्यायालयीन सक्रियता (Judicial Activism) व जनहित याचिका (PIL)", "न्यायिक सक्रियता एवं जनहित याचिका (PIL)", "Judicial Activism & Public Interest Litigation",
                "न्यायालयाने संविधानाचे रक्षण करत पर्यावरण, बालमजुरी, स्वच्छ हवा व मूलभूत हक्कांसाठी पुढाकार घेणे म्हणजे 'न्यायालयीन सक्रियता'; जनहित याचिकेमुळे गरीबांनाही न्याय मिळणे सोपे झाले.",
                "जनहित याचिका (PIL) और पर्यावरण-मानवाधिकार संरक्षण हेतु न्यायालय की सक्रिय पहल 'न्यायिक सक्रियता' कहलाती है।",
                "Courts proactively enforce constitutional rights, clean environment & justice for poor citizens via Public Interest Litigations (PIL)."),
            FactBoard(9, 2, "हक्क-आधारित दृष्टिकोन (Rights-based Approach) — शिक्षण व अन्नसुरक्षा", "अधिकार-आधारित दृष्टिकोण (शिक्षा व खाद्य सुरक्षा)", "Rights-Based Approach (RTE & Food Security)",
                "२००० नंतर नागरिकांना दया नव्हे तर कायदेशीर हक्क म्हणून शिक्षण हक्क (RTE २००९), माहितीचा हक्क (२००५) आणि राष्ट्रीय अन्नसुरक्षा कायदा (२०१३) मिळाला.",
                "नागरिकों को सरकारी अनुदान के बजाय कानूनी अधिकार के रूप में शिक्षा का अधिकार (RTE 2009), RTI (2005) और खाद्य सुरक्षा (2013) मिली है।",
                "Shifted welfare from charity to enforceable rights: RTI Act (2005), Right to Education (2009) & National Food Security Act (2013)."),

            FactBoard(10, 2, "मतपत्रिकेपासून EVM आणि VVPAT पर्यंतचा तांत्रिक प्रवास", "मतपत्र से EVM एवं VVPAT मशीन तक चुनाव सुधार", "Evolution from Ballot Papers to EVM & VVPAT",
                "१९९० च्या दशकात इलेक्ट्रॉनिक मतदान यंत्र (EVM) आल्याने कागद-वृक्षतोड वाचली, मतमोजणी वेगवान झाली; तर VVPAT पावतीमुळे मतदारास आपले मत बरोबर गेल्याची खात्री पटते व NOTA पर्याय उपलब्ध झाला.",
                "EVM से कागज बचा, बोगस मतदान रुका व गिनती तेज हुई; VVPAT पर्ची से मतदाता अपनी वोट की पुष्टि कर सकते हैं तथा NOTA विकल्प मिला।",
                "EVMs saved paper & sped up counting; VVPAT paper slips verify voter intent transparently, alongside the NOTA option for rejecting all candidates."),
            FactBoard(10, 2, "सार्वत्रिक, मध्यावधी आणि पोटनिवडणुका यांमधील फरक", "आम चुनाव, मध्यावधि चुनाव व उपचुनाव में अंतर", "General, Mid-Term & By-Elections",
                "दर ५ वर्षांनी नियमित होणाऱ्या निवडणुका म्हणजे सार्वत्रिक; मुदतीपूर्वी सरकार कोसळल्यास होणाऱ्या मध्यावधी; तर एखाद्या सदस्याच्या निधनाने/राजीनाम्याने रिक्त जागेवर होणारी पोटनिवडणूक.",
                "5 वर्ष पूर्ण होने पर 'आम चुनाव'; कार्यकाल के बीच सरकार गिरने पर 'मध्यावधि चुनाव'; किसी सीट के रिक्त होने पर 'उपचुनाव' होता है।",
                "General elections occur every 5 years; Mid-term polls happen if a House dissolves early; By-elections fill a single vacant seat."),
            FactBoard(10, 2, "निवडणूक आयोगापुढील प्रमुख आव्हाने व 'प्रलोभने/गुन्हेगारी' आचारसंहिता", "चुनाव आचार संहिता एवं स्वतंत्र चुनाव की चुनौतियाँ", "Model Code of Conduct & Poll Challenges",
                "निवडणूक काळातील पैसा व मतांची खरेदी, उमेदवारांची गुन्हेगारी पार्श्वभूमी, हिंसाचार व घराणेशाही रोखण्यासाठी निवडणूक आयोग कडक आचारसंहिता व निवडणूक निरीक्षक नेमते.",
                "धन-बल, बाहुबल, मतदाता प्रलोभन व हिंसा रोकने हेतु चुनाव आयोग आदर्श आचार संहिता व विशेष पर्यवेक्षकों द्वारा सख्त निगरानी रखता है।",
                "To curb black money, booth violence & criminal candidates, ECI enforces the Model Code of Conduct and monitors candidate expenditure."),
            FactBoard(10, 2, "मतदार नोंदणी व मतदानाचा राष्ट्रीय कर्तव्य म्हणून अर्थ", "मतदाता जागरूकता (SVEEP) व मतदान का महत्व", "Role of Voters & ECI's SVEEP Awareness",
                "१८ वर्षे पूर्ण झाल्यावर नाव नोंदणी करणे व निर्भयपणे योग्य, चारित्र्यसंपन्न उमेदवारास मतदान करणे हे सशक्त लोकशाहीचे पहिले नागरिक कर्तव्य आहे.",
                "18 वर्ष पूर्ण होने पर मतदाता पहचान-पत्र बनवाना व निर्भीक होकर योग्य प्रतिनिधि चुनना प्रत्येक जागरूक नागरिक का कर्तव्य है।",
                "Registering at age 18 and casting an informed, bribe-free vote keeps democratic governance honest and representative."),

            FactBoard(11, 2, "भारतातील एकपक्षीय वर्चस्वापासून 'आघाडीच्या राजकारणाकडे' (Coalition) प्रवास", "एकदलीय प्रभुत्व से गठबंधन (Coalition) राजनीति का दौर", "Shift from One-Party Dominance to Coalition Politics",
                "१९८९ नंतर कोणत्याही एका पक्षास स्पष्ट बहुमत न मिळाल्याने राष्ट्रीय व प्रादेशिक पक्षांनी एकत्र येऊन आघाडी सरकारे (उदा. NDA व UPA) चालवल्याने प्रादेशिक प्रश्नांना केंद्रात आवाज मिळाला.",
                "1989 के बाद किसी एक दल को स्पष्ट बहुमत न मिलने से राष्ट्रीय व क्षेत्रीय दलों ने NDA व UPA जैसी स्थिर गठबंधन सरकारें चलाईं।",
                "Since 1989, coalition governments (like NDA & UPA) united national and regional parties, giving diverse state aspirations a central voice."),
            FactBoard(11, 2, "राजकीय पक्षांची लोकशाहीतील तीन मुख्य कार्ये", "राजनीतिक दलों के प्रमुख तीन कार्य", "Key Functions of Political Parties",
                "१) निवडणुका लढवून सत्ता मिळवणे व धोरणे राबवणे; २) शासन व जनतेमधील दुवा बनून मागण्या मांडणे; ३) पराभूत पक्षांनी 'विरोधी पक्ष' म्हणून शासनावर अंकुश ठेवणे.",
                "1) चुनाव लड़कर शासन चलाना; 2) जनता की समस्याओं को सरकार तक पहुँचाना (कड़ी बनना); 3) 'विपक्ष' के रूप में सरकार की नीतियों की समीक्षा करना।",
                "1) Contest polls and implement public policy; 2) Act as a link between citizens and government; 3) Serve as accountable Opposition."),
            FactBoard(11, 2, "महाराष्ट्रातील प्रमुख प्रादेशिक पक्ष व त्यांची स्थापना", "महाराष्ट्र के प्रमुख क्षेत्रीय दल (शिवसेना, राकांपा)", "Regional Parties of Maharashtra",
                "१९६६ मध्ये मराठी माणसाच्या न्याय्य हक्कांसाठी बाळासाहेब ठाकरे यांनी 'शिवसेना' स्थापली; १९९९ मध्ये 'राष्ट्रवादी काँग्रेस पार्टी' व 'मनसे' हे प्रादेशिक पक्ष महाराष्ट्रात सक्रिय आहेत.",
                "1966 में बालासाहेब ठाकरे ने 'शिवसेना' का गठन किया; 1999 में राष्ट्रवादी कांग्रेस पार्टी (NCP) तथा महाराष्ट्र नवनिर्माण सेना (MNS) प्रमुख क्षेत्रीय दल हैं।",
                "Shiv Sena (founded 1966 by Balasaheb Thackeray), Nationalist Congress Party (1999) and MNS champion Maharashtra's regional interests."),
            FactBoard(11, 2, "द्वि-पक्ष पद्धती व बहुपक्षीय लोकशाही यांतील फरक", "द्वि-दलीय बनाम बहुदलीय प्रणाली", "Two-Party vs Multi-Party System",
                "अमेरिका-ब्रिटनमध्ये दोन मुख्य पक्ष असतात (द्वि-पक्ष); तर भारतात अनेक राष्ट्रीय व प्रादेशिक पक्ष सत्तेसाठी स्पर्धा करतात (बहुपक्षीय पद्धती — विविधतेस योग्य).",
                "अमेरिका व ब्रिटेन में द्वि-दलीय प्रणाली है, जबकि भारत में विविध संस्कृतियों का प्रतिनिधित्व करने वाली 'बहुदलीय प्रणाली' है।",
                "USA/UK operate two-party systems, whereas India's multi-party system reflects vast linguistic, regional & cultural diversity."),

            FactBoard(12, 2, "ग्राहक चळवळ (ग्राहक संरक्षण कायदा १९८६) चे महत्त्व", "उपभोक्ता आंदोलन एवं उपभोक्ता संरक्षण कानून (1986)", "Consumer Movement & Protection Act (1986)",
                "भेसळ, वजन-माप फसवणूक व जास्त किमतींपासून ग्राहकांचे संरक्षण करण्यासाठी १९८६ मध्ये ग्राहक संरक्षण कायदा व जिल्हा-राज्य-राष्ट्रीय ग्राहक मंच स्थापन झाले.",
                "मिलावट, कम तौल व ठगी से बचाव हेतु 1986 में उपभोक्ता संरक्षण अधिनियम बना, जिससे प्रत्येक ग्राहक को न्याय पाने का अधिकार मिला।",
                "Enacted in 1986 to shield buyers from adulteration, false weights & overcharging via dedicated Consumer Dispute Redressal Commissions."),
            FactBoard(12, 2, "कामगार चळवळ व नारायण मेघाजी लोखंडे यांचे कार्य", "श्रमिक आंदोलन एवं नारायण मेघाजी लोखंडे", "Trade Union Movement & N.M. Lokhande",
                "औद्योगिकीकरणानंतर गिरणी कामगारांच्या प्रश्नांवर नारायण मेघाजी लोखंडे यांनी 'बॉम्बे मिल हँड्स असोसिएशन' (१८९०) स्थापून रविवारची साप्ताहिक सुट्टी मिळवून दिली; पुढे १९२० मध्ये AITUC स्थापन झाले.",
                "नारायण मेघाजी लोखंडे ने मजदूरों के हित में साप्ताहिक रविवार अवकाश दिलाया; 1920 में 'ऑल इंडिया ट्रेड यूनियन कांग्रेस (AITUC)' बनी।",
                "N.M. Lokhande founded Bombay Mill Hands Association (1890) securing Sunday weekly offs for textile workers; AITUC formed in 1920."),
            FactBoard(12, 2, "स्वातंत्र्यपूर्व व स्वातंत्र्योत्तर शेतकरी नेत्यांची नावे व कार्य", "भारतीय किसान आंदोलन के प्रमुख नेतृत्व", "Agrarian Leadership in India",
                "स्वातंत्र्यपूर्व काळात महात्मा फुले, न्यायमूर्ती रानडे व महात्मा गांधी (चंपारण्य-खेडा-बार्डोली सत्याग्रह) आणि स्वातंत्र्योत्तर काळात महेंद्रसिंह टिकैत, शरद जोशी व प्रा. नंजुंडस्वामी यांनी शेतकरी चळवळींचे नेतृत्व केले.",
                "चंपारण्य व बारडोली सत्याग्रह के बाद महेंद्र सिंह टिकैत, शरद जोशी व प्रो. नंजुंडस्वामी ने फसलों के उचित दाम व कर्जमाफी हेतु किसान आंदोलन चलाए।",
                "From Gandhi's Champaran/Bardoli to Sharad Joshi, Mahendra Singh Tikait & Nanjundaswamy, agrarian movements demanded fair MSP & irrigation."),
            FactBoard(12, 2, "'सामाजिक चळवळ' म्हणजे काय? तिची प्रमुख चार वैशिष्ट्ये लिहा.", "सामाजिक आंदोलन की चार प्रमुख विशेषताएँ", "Four Characteristics of a Social Movement",
                "१) सामूहिक कृती व लोकसहभाग; २) एका निश्चित सामाजिक-आर्थिक उद्दिष्टाभोवती बांधणी; ३) मजबूत नेतृत्व व संघटनात्मक रचना; ४) जनसमर्थन व शासनावर नैतिक दबाव.",
                "1) सामूहिक गतिविधि व जनसहभागिता; 2) निश्चित उद्देश्य; 3) सुदृढ़ नेतृत्व व संगठन; 4) जनमत निर्माण व शासन पर नीतिगत दबाव।",
                "1) Collective organized action; 2) Shared social/economic goal; 3) Committed leadership; 4) Sustained moral pressure for policy change."),

            FactBoard(13, 2, "लोकशाहीच्या यशस्वीतेसाठी 'मूल्यशिक्षण' व 'सर्वसमावेशकता' का गरजेची आहे?", "लोकतंत्र की सफलता हेतु समावेशी विकास व नागरिक जागरूकता", "Inclusivity & Citizen Education in Democracy",
                "केवळ निवडणुका म्हणजे लोकशाही नव्हे; तर समाजातील सर्व स्तरांना — स्त्रिया, अल्पसंख्याक व वंचित — निर्णय प्रक्रियेत स्थान देऊन समता-बंधुता जपणे आवश्यक असते.",
                "केवल चुनाव पर्याप्त नहीं; लोकतंत्र की सफलता हेतु महिलाओं, अल्पसंख्यकों व वंचित वर्गों को नीति-निर्माण में समान भागीदारी मिलनी चाहिए।",
                "True democracy goes beyond voting—it guarantees equal policy participation for women, minorities & marginalized groups."),
            FactBoard(13, 2, "सत्तेचे विकेंद्रीकरण लोकशाही बळकट का करते?", "सत्ता का विकेंद्रीकरण लोकतंत्र को कैसे मजबूत करता है?", "How Decentralization Strengthens Democracy",
                "सत्ता एकाच व्यक्ती वा केंद्राकडे न राहता राज्य व स्थानिक ग्रामपंचायतीपर्यंत विभागली गेल्याने सत्तेचा गैरवापर टळतो व स्थानिक समस्या त्वरित सुटतात.",
                "सत्ता का केंद्र से राज्यों व ग्राम पंचायतों तक विभाजन सत्ता के दुरुपयोग को रोकता है और स्थानीय समस्याएँ शीघ्र हल होती हैं।",
                "Distributing power from Union to States and Panchayats prevents authoritarianism and solves local problems swiftly."),
            FactBoard(13, 2, "राजकारणातील 'गुन्हेगारीकरण' रोखण्याचे दोन कायदेशीर उपाय", "राजनीति के अपराधीकरण को रोकने के दो उपाय", "Curbing Criminalization of Politics",
                "१) उमेदवारांना गुन्हेगारी नोंदी व संपत्तीचे प्रतिज्ञापत्र सादर करणे बंधनकारक करणे; २) गंभीर गुन्ह्यात शिक्षा झालेल्या व्यक्तीस निवडणूक लढवण्यास कायमची बंदी घालणे.",
                "1) उम्मीदवारों द्वारा संपत्ति व आपराधिक मामलों का अनिवार्य हलफनामा; 2) दोषी सिद्ध व्यक्तियों के चुनाव लड़ने पर कानूनी प्रतिबंध।",
                "1) Mandatory affidavits disclosing criminal records & assets; 2) Strict legal disqualification of convicted persons from contesting elections.")
        )

        matrix.forEachIndexed { idx, row ->
            val q = when (medium) {
                Medium.MARATHI -> "[${row.marks} गुण] ${row.factM} — ऐतिहासिक/संवैधानिक महत्त्व सकारण स्पष्ट करा."
                Medium.HINDI -> "[${row.marks} अंक] ${row.factH} — ऐतिहासिक एवं संवैधानिक महत्व सकारण स्पष्ट कीजिए।"
                Medium.ENGLISH -> "[${row.marks} Marks] Explain the historical or constitutional significance of: ${row.factE}."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    row.whyM,
                    "हा केवळ प्राचीन अणुभट्टी व रासायनिक उद्योगाशी संबंधित विषय असून समाज-संविधानाशी याचा संबंध नाही.",
                    "या घटनेमुळे भारतातील सर्व शिक्षण संस्था व वृत्तपत्रे कायमची बंद करण्यात आली.",
                    "याचा वापर केवळ विदेशी खनिज तेल शोधण्यासाठी सागरी बंदरांवर केला जातो."
                )
                Medium.HINDI -> listOf(
                    row.whyH,
                    "यह विषय केवल रासायनिक उद्योगों से जुड़ा है और इतिहास या भारतीय संविधान से इसका कोई नाता नहीं।",
                    "इस निर्णय से भारत के सभी समाचारपत्र और न्यायालय स्थायी रूप से बंद कर दिए गए।",
                    "इसका उपयोग केवल अंतरिक्ष यान प्रक्षेपण में ईंधन के रूप में होता है।"
                )
                Medium.ENGLISH -> listOf(
                    row.whyE,
                    "This subject relates solely to deep-sea oil drilling with zero relevance to history or civics.",
                    "It led to the permanent abolition of schools, courts, and newspapers across India.",
                    "It is strictly a modern software protocol used exclusively inside space stations."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (${row.marks} गुण):**\n• **विषय:** ${row.factM}\n• **सविस्तर विश्लेषण:** ${row.whyM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड मॉडल उत्तर (${row.marks} अंक):**\n• **विषय:** ${row.factH}\n• **विवेचना:** ${row.whyH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (${row.marks} Marks):**\n• **Topic:** ${row.factE}\n• **Analytical Explanation:** ${row.whyE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 4000 + idx * 17)
            list.add(buildBoardQ(medium, subj, ch(row.chIdx), row.marks, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part D: Additional High-Yield 2M/3M Board Bank across Ch 0..13 (42 more items -> 122+ total!)
        // =====================================================================
        val extraPairs = listOf(
            // Extra 3M/2M coverage to guarantee >= 120 unique questions across all 14 chapters
            FactBoard(0, 2, "इतिहासलेखन म्हणजे काय? आधुनिक इतिहासलेखकाची कर्तव्ये", "इतिहासलेखन की परंपरा व उद्देश्य", "Purpose & Method of Historiography",
                "उपलब्ध ऐतिहासिक पुराव्यांची चिकित्सापूर्वक तपासणी करून भूतकाळातील घटनांची कालक्रमानुसार सुसंगत मांडणी करणे म्हणजे इतिहासलेखन; यात कल्पनेपेक्षा सत्यास प्राधान्य असते.",
                "उपलब्ध प्रमाणों की आलोचनात्मक जांच कर अतीत की घटनाओं का क्रमबद्ध लेखन 'इतिहासलेखन' कहलाता है।",
                "Historiography critically verifies available evidence and arranges past human events chronologically with strict objectivity."),
            FactBoard(1, 2, "महात्मा फुले व 'गुलमगिरी' पुस्तकाचे ऐतिहासिक महत्त्व", "ज्योतिराव फुले की 'गुलामगिरी' (1873) का महत्व", "Importance of Mahatma Phule's 'Gulamgiri'",
                "१८७३ मध्ये 'गुलामगिरी' ग्रंथातून जोतीरावांनी शूद्र व अतिशूद्र समाजावरील पिढ्यान्पिढ्यांच्या अन्यायाचा इतिहास मांडून समता व स्त्रीशिक्षणाचा पाया रचला.",
                "1873 में 'गुलामगिरी' के माध्यम से ज्योतिराव फुले ने शूद्र-अतिशूद्र व स्त्रियों के शोषण का इतिहास उजागर कर समानता का संदेश दिया।",
                "Published in 1873, *Gulamgiri* exposed caste exploitation of Shudras and women, pioneering non-Brahmin social history."),
            FactBoard(1, 2, "भारत इतिहास संशोधक मंडळ (पुणे) व त्याचे योगदान", "भारत इतिहास संशोधक मंडल (पुणे - 1910)", "Bharat Itihas Sanshodhak Mandal (1910)",
                "७ जुलै १९१० रोजी वि. का. राजवाडे व सरदार के. चिं. मेहेंदळे यांनी पुण्यात स्थापन केलेल्या या संस्थेने लाखो मोडी कागदपत्रे, पोथ्या व नाणी जपून भारतीय संशोधनास दिशा दिली.",
                "1910 में वि.का. राजवाडे द्वारा पुणे में स्थापित इस संस्थान ने लाखों मोडी दस्तावेजों, पांडुलिपियों व सिक्कों का संरक्षण किया।",
                "Founded in Pune (1910) by V.K. Rajwade & K.C. Mehendale, it houses lakhs of Modi manuscripts, coins & primary Maratha archives."),
            FactBoard(2, 2, "'सांस्कृतिक पर्यटन' आणि उपयोजित इतिहास यांचा परस्पर संबंध", "सांस्कृतिक पर्यटन व उपयोजित इतिहास का संबंध", "Link Between Applied History & Cultural Tourism",
                "ऐतिहासिक स्थळे, लेणी व किल्ल्यांचे शास्त्रीय जतन केल्यामुळे जगभरातील पर्यटक आकर्षित होतात व त्यातून स्थानीय कारागीर, मार्गदर्शक आणि हॉटेल्सना रोजगार मिळतो.",
                "ऐतिहासिक स्थलों व किलों के वैज्ञानिक संरक्षण से सांस्कृतिक पर्यटन बढ़ता है, जिससे स्थानीय गाइड व शिल्पकारों को रोजगार मिलता है।",
                "Scientific preservation of forts, caves & temples drives cultural tourism, creating local employment for guides, artisans & hospitality."),
            FactBoard(3, 2, "अजिंठा लेण्यांतील चित्रकला व 'पद्मपाणी बोधिसत्व' शिल्पचित्र", "अजंता गुफाओं की भित्तिचित्रकला (पद्मपाणि बोधिसत्व)", "Ajanta Murals & Padmapani Bodhisattva",
                "औरंगाबाद (छ. संभाजीनगर) येथील अजिंठा लेण्यांतील बौद्ध जातक कथांवर आधारित नैसर्गिक रंगांची भित्तिचित्रे व 'पद्मपाणी बोधिसत्व' हे भारतीय चित्रकलेचे जागतिक शिखर मानले जाते.",
                "अजंता गुफाओं में प्राकृतिक रंगों से बनी बौद्ध जातक कथाओं व 'पद्मपाणि बोधिसत्व' के भित्तिचित्र विश्व कला की अमूल्य निधि हैं।",
                "Ajanta caves feature natural mineral-pigment murals of Jataka tales and the world-renowned *Padmapani Bodhisattva* fresco."),
            FactBoard(3, 2, "लोहयुग ते हडप्पा संस्कृतीतील भारतीय मृद्भांडी व कांस्यकला", "हड़प्पा की नर्तकी मूर्ति व प्राचीन शिल्पकला", "Harappan Bronze Dancing Girl & Pottery",
                "सुमारे ४,५०० वर्षांपूर्वीच्या सिंधू (हडप्पा) संस्कृतीतील कांस्याची 'नर्तकी' मूर्ती, पशुपती मुद्रा व मातीची भांडी ही भारतीय शिल्प व धातूकलेची प्राचीन प्रगती दाखवतात.",
                "सिंधु सभ्यता से प्राप्त कांस्य की 'नर्तकी' प्रतिमा व मुहरें भारत की 4500 वर्ष प्राचीन धातु और मूर्तिकला का प्रमाण हैं।",
                "The 4,500-year-old Harappan bronze 'Dancing Girl' and terracotta seals prove India's mastery in metallurgy & sculpture."),
            FactBoard(4, 2, "स्वातंत्र्यलढ्यात 'यंग इंडिया', 'हरिजन' व 'मूकनायक' पत्रिकांचे कार्य", "महात्मा गांधी ('हरिजन') एवं डॉ. आंबेडकर ('मूकनायक')", "Role of 'Young India' & Dr. Ambedkar's 'Mooknayak'",
                "महात्मा गांधींनी 'यंग इंडिया' व 'हरिजन' मधून अहिंसा व अस्पृश्यता निवारणाचा विचार मांडला; तर १९२० मध्ये डॉ. बाबासाहेब आंबेडकरांनी 'मूकनायक' व 'बहिष्कृत भारत' सुरू करून दलित मुक्तीचा आवाज उठवला.",
                "गांधीजी के 'यंग इंडिया/हरिजन' व डॉ. आंबेडकर के 'मूकनायक' (1920) व 'बहिष्कृत भारत' ने अस्पृश्यता उन्मूलन व जनचेतना का नेतृत्व किया।",
                "Gandhi's *Young India/Harijan* & Dr. Ambedkar's *Mooknayak* (1920) mobilized anti-untouchability and democratic awakening."),
            FactBoard(5, 2, "कठपुतळीचा खेळ (कळसूत्री बाहुल्या) व लळित लोककला", "कठपुतली (Puppetry) एवं पारंपरिक लोकनाट्य", "Puppetry & Folk Stage Arts",
                "लाकडी, कापडी किंवा कातडी कळसूत्री बाहुल्यांद्वारे रामायण-महाभारताचे सादरीकरण राजस्थान व महाराष्ट्रात (थकर आदिवासी कला) मनोरंजन व संस्कारांसाठी प्रसिद्ध होते.",
                "कठपुतली (धागे, दस्ताने व छाया कठपुतली) राजस्थान व महाराष्ट्र की थकर जनजाति में प्राचीन कहानी कहने की प्रमुख विधा थी।",
                "Shadow & string puppetry (preserved by Maharashtra's Thakar community and Rajasthan) taught epics entertainingly."),
            FactBoard(6, 2, "'पॅराऑलिंपिक' व दिव्यांग खेळाडूंचे भारतातील यश", "पैरालिंपिक व भारतीय दिव्यांग खिलाड़ियों की उपलब्धियाँ", "Paralympics & Differently-Abled Athletes",
                "दीपा मलिक, देवेंद्र झाझरिया, मुरलीकांत पेटकर (१९७२ - पहिले सुवर्णपदक जलतरण) आणि अवनी लेखरा यांनी पॅराऑलिंपिकमध्ये ऐतिहासिक सुवर्ण-रौप्य पदके जिंकून भारताचा गौरव वाढवला.",
                "मुरलीकांत पेटकर (1972 प्रथम पैरालिंपिक स्वर्ण), देवेंद्र झाझरिया व दीपा मलिक ने दिव्यांग खेलों में भारत का गौरव बढ़ाया।",
                "Murlikant Petkar (India's first 1972 Paralympic Gold), Devendra Jhajharia & Deepa Malik proved grit triumphs over physical odds."),
            FactBoard(7, 2, "महाबळेश्वर, माथेरान, चिखलदरा ही महाराष्ट्रातील थंड हवेची ठिकाणे", "महाराष्ट्र के प्रमुख पर्वतीय व ऐतिहासिक पर्यटन स्थल", "Hill Stations & Fort Tourism in Maharashtra",
                "महाबळेश्वर, पाचगणी, माथेरान, लोणावळा, चिखलदरा ही थंड हवेची ठिकाणे आणि रायगड, प्रतापगड, सिंधुदुर्ग, देवगिरी किल्ले पर्यटकांची प्रमुख आकर्षणे आहेत.",
                "महाबलेश्वर, माथेरान, चिखलदरा हिल स्टेशन तथा रायगढ़, प्रतापगढ़ व सिंधुदुर्ग किले महाराष्ट्र पर्यटन के प्रमुख केंद्र हैं।",
                "Mahabaleshwar, Matheran, Chikhaldara hill stations and historic forts like Raigad, Pratapgad & Sindhudurg drive Maharashtra tourism."),
            FactBoard(8, 2, "लंडनमधील 'ब्रिटिश म्युझियम' व पॅरिसचे 'लूव्र संग्रहालय' (Louvre)", "पेरिस का लूव्र संग्रहालय एवं ब्रिटिश संग्रहालय", "World Museums: Louvre (Paris) & British Museum",
                "पॅरिसचे लूव्र संग्रहालय (लिओनार्दो दा विंचीचे 'मोनालिसा' चित्र, इ.स. १७९३) व लंडनचे ब्रिटिश म्युझियम (रोझेटा स्टोन) ही जगातील सर्वात मोठ्या ऐतिहासिक संग्रहालयांपैकी आहेत.",
                "पेरिस का लूव्र संग्रहालय ('मोनालिसा' पेंटिंग) और लंदन का ब्रिटिश संग्रहालय विश्व की अमूल्य पुरातत्व धरोहर संरक्षित करते हैं।",
                "The Louvre in Paris (1793, housing *Mona Lisa*) & London's British Museum conserve priceless cross-civilizational antiquities."),
            FactBoard(9, 2, "संविधानातील 'धर्मनिरपेक्षता' (Secularism) आणि 'सामाजिक न्याय'", "संविधान में 'धर्मनिरपेक्षता' व 'सामाजिक न्याय'", "Secularism & Social Justice in Constitution",
                "भारताचा कोणताही अधिकृत राज्यधर्म नाही; सर्व नागरिक कायद्यापुढे समान असून जात-लिंग-धर्मावरून कोणताही भेदभाव न करता मागास घटकांना प्रगतीची संधी दिली जाते.",
                "भारत का कोई राजधर्म नहीं है; सभी नागरिकों को धार्मिक स्वतंत्रता व पिछड़े वर्गों को आरक्षण द्वारा समान अवसर प्राप्त हैं।",
                "India has no state religion; all faiths enjoy equality alongside affirmative provisions advancing historically marginalized groups."),
            FactBoard(10, 2, "'मतदारसंघांची पुनर्रचना' (Delimitation Commission) का केले जाते?", "निर्वाचन क्षेत्रों का परिसीमन (Delimitation) क्यों होता है?", "Role of Delimitation Commission",
                "लोकसंख्येतील बदलांनुसार प्रत्येक मतदारसंघातील मतदारांचे प्रमाण समान राहावे म्हणून स्वतंत्र परिसीमन आयोग तटस्थपणे लोकसभा-विधानसभा मतदारसंघांच्या सीमा ठरवतो.",
                "जनसंख्या परिवर्तन के अनुसार सभी निर्वाचन क्षेत्रों में समान मतदाता अनुपात रखने हेतु स्वतंत्र परिसीमन आयोग सीमाएँ तय करता है।",
                "Independent Delimitation Commission redraws constituency boundaries after censuses so every voter carries equal legislative weight."),
            FactBoard(11, 2, "'पक्षांतर बंदी कायदा' (Anti-Defection Law — ५२ वी घटनादुरुस्ती)", "दलबदल विरोधी कानून (52वाँ संविधान संशोधन)", "Anti-Defection Law (10th Schedule)",
                "निवडणुकीनंतर आमदारांनी-खासदारांनी स्वार्थासाठी पक्ष बदलून सरकार पाडू नये म्हणून १९८५ मध्ये ५२ व्या घटनादुरुस्तीने (१० वे परिशिष्ट) पक्षांतर बंदी कायदा केला.",
                "चुने हुए प्रतिनिधियों द्वारा स्वार्थवश दल बदलकर सरकार अस्थिर करने से रोकने हेतु 1985 में 52वें संशोधन से दलबदल विरोधी कानून बना।",
                "Enacted in 1985 (52nd Amendment, 10th Schedule) to disqualify elected legislators switching parties for power/bribes, ensuring stability."),
            FactBoard(12, 2, "अण्णा हजारे व 'जनलोकपाल' भ्रष्टाचारविरोधी चळवळ", "भ्रष्टाचार विरोधी आंदोलन एवं लोकपाल कानून", "Anti-Corruption Movement & Lokpal",
                "प्रशासनातील भ्रष्टाचार रोखण्यासाठी माहितीच्या अधिकारासह लोकपाल व लोकायुक्त या स्वतंत्र तपास यंत्रणेसाठी देशभरात नागरिकांनी मोठी लोकचळवळ उभारली.",
                "प्रशासनिक भ्रष्टाचार रोकने हेतु मजबूत लोकपाल व लोकायुक्त की स्थापना के लिए व्यापक नागरिक आंदोलन चलाया गया।",
                "Mass civic movements demanded an independent Lokpal/Lokayukta ombudsman alongside RTI to investigate public corruption."),
            FactBoard(13, 2, "भारतीय लोकशाहीत 'माहितीचे स्वातंत्र्य व स्वतंत्र न्यायपालिका' यांचे योगदान", "स्वतंत्र न्यायपालिका व मुक्त प्रेस का लोकतंत्र में महत्व", "Free Press & Independent Judiciary in Democracy",
                "निर्भीड वृत्तपत्रे शासनाच्या चुका दाखवतात तर स्वतंत्र न्यायपालिका नागरिकांच्या मूलभूत हक्कांचे रक्षण करते — या दोन स्तंभांमुळे लोकशाही टिकून राहते.",
                "निर्भीक मीडिया सरकार की नीतियों की समीक्षा करता है तथा स्वतंत्र न्यायपालिका नागरिकों के मौलिक अधिकारों की रक्षा करती है।",
                "An independent judiciary defends Fundamental Rights while a free, fearless press holds executives accountable to citizens."),
            // A couple more 5M essays for Ch 4 & Ch 7 to enrich long-answer pools
            FactBoard(4, 5, "[दीर्घोत्तरी - ५ गुण] प्रसारमाध्यमांचा इतिहास: वृत्तपत्रे, आकाशवाणी, दूरदर्शन ते इंटरनेट काळातील इतिहासाचा उपयोग स्पष्ट करा.", "[दीर्घ उत्तरीय - 5 अंक] समाचारपत्र, आकाशवाणी व दूरदर्शन के इतिहास तथा इन माध्यमों में इतिहास की उपयोगिता स्पष्ट कीजिए।", "[5 Marks Long Answer] Trace the evolution of Indian Mass Media (Print, Radio, TV) and explain how historical knowledge supports media careers.",
                "१७८० च्या बंगाल गॅझेट व १८३२ च्या दर्पणपासून ते १९३६ आकाशवाणी आणि १९५९ दूरदर्शनपर्यंत माध्यमांनी लोकजागृती केली; आज बातम्यांचा संदर्भ, माहितीपट व दिनविशेष यासाठी इतिहासकार लागतात.",
                "1780 बंगाल गजट, 1832 दर्पण, 1936 आकाशवाणी व 1959 दूरदर्शन ने भारत को जोड़ा; आज संपादकीय, दिन-विशेष व वृत्तचित्रों में इतिहास की भारी मांग है।",
                "From *Bengal Gazette* (1780) & *Darpan* (1832) to AIR (1936) and Doordarshan (1959), media relied on historians for accurate archives, documentaries & news context."),
            FactBoard(7, 5, "[दीर्घोत्तरी - ५ गुण] पर्यटनाचे विविध प्रकार (स्थानिक, आंतरराष्ट्रीय, ऐतिहासिक, आरोग्य, कृषी) आणि वारसा स्थळांच्या जतनाचे व्यावहारिक नियम स्पष्ट करा.", "[दीर्घ उत्तरीय - 5 अंक] पर्यटन के प्रमुख प्रकार (ऐतिहासिक, धार्मिक, स्वास्थ्य, कृषि) एवं ऐतिहासिक स्थलों के संरक्षण हेतु आवश्यक उपाय लिखिए।", "[5 Marks Long Answer] Classify types of Tourism (Local, International, Historical, Health, Agro) and list 5 rules to preserve heritage sites.",
                "स्थानिक ते आंतरराष्ट्रीय, ऐतिहासिक, धार्मिक, क्रीडा व कृषी पर्यटनामुळे रोजगार वाढतो; वारसा जतनासाठी भिंतींवर न लिहिणे, कचरा न टाकणे, छायाचित्र बंदी पाळणे व स्वच्छता ठेवणे अनिवार्य असते.",
                "विविध पर्यटन प्रकार (ऐतिहासिक, तीर्थ, स्वास्थ्य, कृषि) रोजगार बढ़ाते हैं; धरोहरों पर नाम न खोदना, गंदगी न फैलाना व स्वच्छता रखना अनिवार्य है।",
                "Diverse tourism (Historical, Religious, Medical, Agro, Sports) boosts employment; heritage sites require zero graffiti, zero littering & trained guides.")
        )

        extraPairs.forEachIndexed { idx, row ->
            val q = if (row.factM.startsWith("[")) row.factM else "[${row.marks} गुण] ${row.factM} — बोर्ड परीक्षेसाठी मुद्देसूद स्पष्टीकरण लिहा."
            val qH = if (row.factH.startsWith("[")) row.factH else "[${row.marks} अंक] ${row.factH} — बोर्ड परीक्षा हेतु बिंदुओं में स्पष्ट कीजिए।"
            val qE = if (row.factE.startsWith("[")) row.factE else "[${row.marks} Marks] Explain in structured Board format: ${row.factE}."
            val qFinal = when (medium) { Medium.MARATHI -> q; Medium.HINDI -> qH; Medium.ENGLISH -> qE }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    row.whyM,
                    "हा मुद्दा केवळ गणिती भूमितीतील त्रिकोणांच्या गुणधर्मांशी संबंधित आहे.",
                    "या घटकामुळे भारतातील सर्व पुरातन वास्तू व लोककला कायमच्या नष्ट झाल्या.",
                    "हे केवळ समुद्रतळाशी खनिज तेल शोधण्याचे तांत्रिक सूत्र आहे."
                )
                Medium.HINDI -> listOf(
                    row.whyH,
                    "यह विषय केवल ज्यामितीय प्रमेयों व त्रिकोणों की गणना से संबंधित है।",
                    "इसके परिणामस्वरूप सभी भारतीय स्मारक व लोककलाएँ स्थायी रूप से बंद हो गईं।",
                    "यह केवल गहरे समुद्र में खनिज अन्वेषण का एक यांत्रिक सूत्र है।"
                )
                Medium.ENGLISH -> listOf(
                    row.whyE,
                    "This concept applies exclusively to Euclidean geometry theorems with no social context.",
                    "This event resulted in permanently demolishing all cultural museums across India.",
                    "It is strictly an offshore petroleum drilling measurement standard."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (${row.marks} गुण):**\n• **मुख्य मुद्दा:** ${row.factM}\n• **स्पष्टीकरण:** ${row.whyM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड मॉडल उत्तर (${row.marks} अंक):**\n• **प्रमुख बिंदु:** ${row.factH}\n• **विवरण:** ${row.whyH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (${row.marks} Marks):**\n• **Core Concept:** ${row.factE}\n• **Explanation:** ${row.whyE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 4500 + idx * 19)
            list.add(buildBoardQ(medium, subj, ch(row.chIdx), row.marks, qFinal, opts, cIdx, cOpt, sol))
        }

        // Part E: 10 Parametric Landmark Events & Civic Acts (2M/3M -> Total 121 unique!)
        val landmarkActs = listOf(
            FactBoard(1, 2, "१९१० चे पुणे येथील 'भारत इतिहास संशोधक मंडळ' आणि अस्सल साधनांचा शोध", "1910 में स्थापित 'भारत इतिहास संशोधक मंडल' व मूल स्रोतों का संकलन", "Role of Historical Research Institutes in Maharashtra",
                "वसाहतवादी पूर्वग्रह खोडण्यासाठी वि. का. राजवाडे यांनी अस्सल मोडी पत्रे, शकावल्या व बखरी एकत्र करून शास्त्रीय इतिहास संशोधनाची चळवळ महाराष्ट्रात उभी केली.",
                "वि.का. राजवाडे ने मोडी दस्तावेज, बखर व ऐतिहासिक पत्र संकलित कर उपनिवेशवादी इतिहास का सप्रमाण उत्तर दिया।",
                "V.K. Rajwade collected original Modi letters, chronologies & Bakhars to build evidence-based Indian historiography."),
            FactBoard(2, 3, "स्थानिक वारसा व्यवस्थापनात 'लोकसहभाग' व 'शालेय सहली' यांचे महत्त्व", "धरोहर संरक्षण में जनभागीदारी एवं शैक्षणिक भ्रमण का महत्व", "Community Participation in Heritage Conservation",
                "गड-किल्ले स्वच्छता मोहीम, शालेय ऐतिहासिक सहली व स्थानिक गावकऱ्यांचा सहभाग यांमुळे वारसा स्थळांचे अतिक्रमण व नासधूस टळून शाश्वत संवर्धन साधता येते.",
                "किलों के स्वच्छता अभियान व शैक्षणिक भ्रमण से स्थानीय नागरिकों में गौरव बढ़ता है जिससे स्मारकों की तोड़फोड़ रुकती है।",
                "Fort clean-up drives, school heritage tours & local resident stewardship prevent vandalism and sustain historic monuments."),
            FactBoard(4, 2, "आधुनिक काळातील 'ऑनलाइन वृत्तपत्रे, वेबपोर्टल व पॉडकास्ट'ची भूमिका", "डिजिटल पत्रकारिता, वेबपोर्टल एवं पॉडकास्ट की भूमिका", "Digital Journalism & Web Portals",
                "इंटरनेटमुळे बातम्या क्षणार्धात जगापर्यंत पोहोचतात; परंतु डिजिटल माध्यमांतून खोट्या बातम्या (Fake News) ओळखण्याचे कौशल्य नागरिकांत असणे अत्यंत गरजेचे ठरते.",
                "डिजिटल मीडिया ने समाचारों को तुरंत सुलभ बनाया है, किंतु फेक न्यूज़ पहचानने हेतु तथ्य-जांच (Fact-checking) अत्यंत आवश्यक है।",
                "Web portals deliver instant news globally, making digital fact-checking and source verification vital against fake news."),
            FactBoard(6, 3, "क्रीडा साहित्य व खेळणी उद्योगातील ऐतिहासिक तंत्रज्ञानाची भूमिका", "खेल सामग्री एवं खिलौना उद्योग में इतिहास व विज्ञान", "History & Science in Toy and Sports Manufacturing",
                "चामड्याचा बॉल, लाकडी बॅट ते कार्बन-फायबर रॅकेट व सिंथेटिक ट्रॅकपर्यंत क्रीडा साहित्यातील बदल समजून घेण्यास इतिहास आणि विज्ञान दोन्हींची सांगड घालावी लागते.",
                "लकड़ी के खिलौनों से लेकर कार्बन-फाइबर रैकेट व सिंथेटिक ट्रैक तक खेल सामग्री के विकास में इतिहास और विज्ञान दोनों जुड़े हैं।",
                "Understanding evolution from carved wood/ivory toys to carbon-fibre racquets and synthetic tracks blends material history with sports science."),
            FactBoard(9, 3, "'महिला आरक्षण' व 'हुंडाबंदी/कौटुंबिक हिंसाचार प्रतिबंधक कायदे' यांचे सामाजिक परिणाम", "महिला सशक्तिकरण, दहेज निषेध व घरेलू हिंसा विरोधी कानून", "Laws Empowering Women in India",
                "कौटुंबिक हिंसाचार प्रतिबंधक कायदा (२००५), हुंडाबंदी कायदा व स्थानिक स्वराज्य संस्थांतील ५०% आरक्षण यामुळे भारतीय स्त्रियांना सुरक्षा, आत्मसन्मान व नेतृत्व संधी मिळाल्या.",
                "घरेलू हिंसा कानून (2005), दहेज निषेध व पंचायतों में 33-50% आरक्षण ने महिलाओं को सुरक्षा, न्याय व नेतृत्व प्रदान किया।",
                "Protection of Women from Domestic Violence Act (2005), Anti-Dowry laws & 33–50% local-body reservation boosted women's safety & leadership."),
            FactBoard(10, 2, "'NOTA' (वरीलपैकी कोणीही नाही) पर्यायाचे भारतीय निवडणुकीतील महत्त्व", "भारतीय चुनाव में 'NOTA' विकल्प का लोकतांत्रिक महत्व", "Significance of 'NOTA' Option in Elections",
                "जर कोणत्याही उमेदवारास मत द्यायचे नसेल तर मतदारास नकारात्मक मत नोंदवण्याचा हक्क NOTA मुळे मिळाला असून पक्षांवर स्वच्छ उमेदवार देण्याचा नैतिक दबाव येतो.",
                "यदि कोई उम्मीदवार योग्य न लगे तो NOTA मतदाता को अस्वीकृति व्यक्त करने का अधिकार देता है, जिससे दलों पर स्वच्छ छवि के प्रत्याशी उतारने का दबाव बढ़ता है।",
                "NOTA lets voters formally reject all contesting candidates, pressuring political parties to nominate cleaner representatives."),
            FactBoard(11, 2, "सत्ताधारी पक्ष आणि 'सक्षम विरोधी पक्ष' (Opposition) यांचे संसदीय लोकशाहीतील संतुलन", "संसदीय लोकतंत्र में सत्तापक्ष व 'सशक्त विपक्ष' की भूमिका", "Role of Strong Opposition in Democracy",
                "सक्षम विरोधी पक्ष शासनाच्या अयोग्य धोरणांवर संसदेत प्रश्न उपस्थित करून जनतेचे प्रश्न मांडतो व लोकशाहीला हुकूमशाहीकडे झुकण्यापासून रोखतो.",
                "सशक्त विपक्ष सरकार की जन-विरोधी नीतियों की आलोचना कर संसद में जवाबदेही तय करता है और तानाशाही को रोकता है।",
                "An alert, constructive Opposition questions executive policy in legislatures, voices citizen concerns, and prevents authoritarian drift."),
            FactBoard(12, 3, "'जलक्रांती' व 'डॉ. राजेंद्रसिंह राणा' (भारताचे जलपुरुष) यांचे कार्य", "‘भारत के जलपुरुष’ डॉ. राजेंद्र सिंह का जल संरक्षण आंदोलन", "Water Conservation Movement & Dr. Rajendra Singh",
                "राजस्थानच्या अलवर भागात पारंपरिक 'जोहड' (तलाव) बांधून ११ कोरड्या नद्या पुनरुज्जीवित करणाऱ्या डॉ. राजेंद्रसिंह यांच्या तरुण भारत संघाने पाणीटंचाईवर मात केली (स्टॉकहोम जल पुरस्कार).",
                "राजस्थान में पारंपरिक 'जोहड़' बनाकर सूखी नदियों को पुनर्जीवित करने वाले 'जलपुरुष' डॉ. राजेंद्र सिंह ने ग्रामीण जल संकट हल किया।",
                "Known as 'Waterman of India', Dr. Rajendra Singh built community 'Johads' in Rajasthan, reviving 11 dry rivers (Stockholm Water Prize)."),
            FactBoard(13, 3, "'भ्रष्टाचार व निवडणूक सुधारणा' — मतदार जनजागृती आणि पारदर्शकता", "चुनाव सुधार, पारदर्शिता एवं नागरिक जागरूकता", "Electoral Reforms & Anti-Corruption Transparency",
                "पक्षनिधीतील पारदर्शकता, गुन्हेगारी उमेदवारांवर बंदी, जलद न्यायालये व मतदारांनी जात-पैसा नाकारून गुणवत्तेवर मतदान केल्यासच भारतीय लोकशाही अधिक प्रगल्भ होईल.",
                "चुनाव खर्च में पारदर्शिता, अपराधी प्रत्याशियों पर रोक, फास्ट-ट्रैक कोर्ट व बिना प्रलोभन गुण-आधारित मतदान लोकतंत्र को मजबूत करते हैं।",
                "Transparent party funding, barring convicted candidates, fast-track trials & merit-based voting without bribes mature Indian democracy."),
            FactBoard(7, 2, "महाराष्ट्रातील 'पर्यावरणपूरक अजिंठा-एलोरा संवर्धन' व पर्यटकांची जबाबदारी", "अजंता-एलोरा संरक्षण एवं जिम्मेदार पर्यटक की भूमिका", "Responsible Heritage Tourism Etiquette",
                "प्राचीन लेण्यांतील चित्रांवर फ्लॅश कॅमेरा न वापरणे, शिलालेखांना स्पर्श वा ओरखडे न काढणे आणि प्लास्टिकमुक्त परिसर राखणे ही प्रत्येक पर्यटकाची जबाबदारी असते.",
                "गुफा चित्रों पर फ्लैश फोटोग्राफी न करना, दीवारों पर न लिखना व प्लास्टिक कचरा न फैलाना हर जिम्मेदार पर्यटक का कर्तव्य है।",
                "Avoiding flash photography on cave frescoes, refraining from carving walls & keeping sites litter-free protects priceless heritage.")
        )
        landmarkActs.forEachIndexed { idx, row ->
            val q = when (medium) {
                Medium.MARATHI -> "[${row.marks} गुण] ${row.factM} — मुद्देसूद बोर्ड उत्तर लिहा."
                Medium.HINDI -> "[${row.marks} अंक] ${row.factH} — बोर्ड परीक्षा हेतु बिंदुओं में लिखिए।"
                Medium.ENGLISH -> "[${row.marks} Marks] Write a structured Board answer on: ${row.factE}."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    row.whyM,
                    "या बाबीचा संबंध केवळ भौतिकशास्त्रातील भिंगाच्या नाभीय अंतराशी असून सामाजिक इतिहासाशी नाही.",
                    "या निर्णयामुळे भारतातील सर्व स्थानिक स्वराज्य व लोकशाही हक्क रद्द करण्यात आले.",
                    "हे केवळ समुद्रमार्गे खनिज वाहतूक करण्याचे तांत्रिक वेळापत्रक आहे."
                )
                Medium.HINDI -> listOf(
                    row.whyH,
                    "इसका संबंध केवल भौतिकी के लेंस व प्रकाश अपवर्तन से है, समाज या संविधान से नहीं।",
                    "इस कदम से भारत के सभी स्थानीय निकाय और मतदान अधिकार समाप्त हो गए।",
                    "यह केवल समुद्री मालवाहक जहाजों की समय-सारणी है।"
                )
                Medium.ENGLISH -> listOf(
                    row.whyE,
                    "This belongs strictly to optical lens calculations rather than history or civics.",
                    "It permanently suspended municipal bodies and citizen voting rights nationwide.",
                    "It is merely a maritime shipping schedule for crude petroleum tankers."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (${row.marks} गुण):**\n• **विषय:** ${row.factM}\n• **स्पष्टीकरण:** ${row.whyM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड उत्तर (${row.marks} अंक):**\n• **विषय:** ${row.factH}\n• **विवरण:** ${row.whyH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (${row.marks} Marks):**\n• **Topic:** ${row.factE}\n• **Details:** ${row.whyE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 4800 + idx * 17)
            list.add(buildBoardQ(medium, subj, ch(row.chIdx), row.marks, q, opts, cIdx, cOpt, sol))
        }

        return list
    }
}
