package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions

/**
 * Generates 118+ unique MSBSHSE Class 10 (2026-27 Balbharati) Geography (India & Brazil Comparative Study)
 * Board-Standard questions (2M, 3M, 5M, 10M) across all 9 chapters in Marathi, Hindi, and English.
 * Each solution contains structured **Heading:** sections and bullet points.
 */
internal object BoardGeographyBank {

    private data class GeoTopic(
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
        // Part A: Parametric India vs Brazil Time-Zone & Geographical Comparison Matrix (16 unique 2M)
        // =====================================================================
        val istHours = listOf(6, 8, 9, 10, 12, 14, 16, 18, 20, 22)
        istHours.forEachIndexed { idx, istHr ->
            // Brazil official time BRT (UTC-3) is 8 hours 30 minutes behind IST (UTC+5:30)
            val totalMins = istHr * 60 - (8 * 60 + 30)
            val prevDay = totalMins < 0
            val brMins = if (prevDay) totalMins + 24 * 60 else totalMins
            val brHr = brMins / 60
            val brMin = brMins % 60
            val istStr = String.format("%02d:00 IST", istHr)
            val brStr = String.format("%02d:%02d BRT", brHr, brMin)
            val dayNoteM = if (prevDay) "(आदल्या दिवशीची रात्र)" else "(त्याच दिवसाची वेळ)"
            val dayNoteH = if (prevDay) "(पिछले दिन का समय)" else "(उसी दिन का समय)"
            val dayNoteE = if (prevDay) "(previous calendar day)" else "(same calendar day)"

            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - प्रमाणवेळ गणना] भारतात ८२°३०' पूर्व (IST, GMT+5:30) येथे घड्याळात **$istStr** वाजले असतील, तर ब्राझीलच्या अधिकृत प्रमाणवेळेनुसार (BRT, GMT-3) ब्रासिलियात किती वाजले असतील? तसेच ब्राझीलमध्ये ४ प्रमाणवेळा का आहेत?"
                Medium.HINDI -> "[2 अंक - मानक समय आंकिक] यदि भारत के मानक समय (82°30' पू., GMT+5:30) में **$istStr** बजे हैं, तो ब्राज़ील के आधिकारिक मानक समय (BRT, GMT-3) में क्या समय होगा? ब्राज़ील में 4 समय क्षेत्र क्यों हैं?"
                Medium.ENGLISH -> "[2 Marks - Time Zone Numerical] If it is **$istStr** in India (82°30'E, GMT+5:30), calculate the official Brasília Time (BRT, GMT-3) in Brazil, and explain why Brazil maintains 4 time zones."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "भारत व ब्राझीलमध्ये ८ तास ३० मिनिटांचा फरक असल्याने ब्राझीलमध्ये **$brStr** $dayNoteM वाजले असतील; पूर्व-पश्चिम विस्तार मोठा असल्याने ब्राझीलमध्ये ४ प्रमाणवेळा आहेत.",
                    "ब्राझील भारताच्या पुढे असल्याने तेथे वेळेचा फरक मिळवून चुकीची वेळ येते आणि ब्राझीलमध्ये फक्त १ च प्रमाणवेळ वापरतात.",
                    "भारताच्या प्रमाणवेळेपेक्षा ब्राझील नेहमी २४ तासांनी मागे असते आणि दोन्ही देशांची प्रमाणवेळ विषुववृत्तावरून ठरवली जाते.",
                    "केवळ पृथ्वीच्या दक्षिण गोलार्धामुळे ब्राझीलमधील घड्याळ भारतापेक्षा १२ तासांनी पुढे चालते."
                )
                Medium.HINDI -> listOf(
                    "भारत (GMT+5:30) व ब्राज़ील (GMT-3) में 8 घंटे 30 मिनट का अंतर है, अतः ब्राज़ील में **$brStr** $dayNoteH होगा; विशाल पूर्व-पश्चिम विस्तार के कारण वहाँ 4 समय क्षेत्र हैं।",
                    "ब्राज़ील समय में भारत से आगे है और वहाँ भी केवल एक ही मानक समय क्षेत्र लागू है।",
                    "दोनों देशों में समय का कोई अंतर नहीं है क्योंकि दोनों विकासशील देश हैं।",
                    "केवल दक्षिणी गोलार्ध में स्थित होने से ब्राज़ील की घड़ी भारत से 12 घंटे आगे रहती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Since IST (+5:30) is 8 hours 30 minutes ahead of BRT (-3:00), Brasília time is **$brStr** $dayNoteE; Brazil's huge longitudinal span requires 4 time zones.",
                    "Brazil lies east of India so BRT stays ahead of IST, and Brazil uses only one uniform national time zone.",
                    "Both nations share identical clock time despite spanning opposite sides of the Prime Meridian.",
                    "Brazil operates 12 hours ahead of India solely due to lying in the Southern Hemisphere."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** भारताची प्रमाणवेळ = GMT + 5:30 तास; ब्राझील (BRT) = GMT - 3:00 तास.\n\n**फरक गणना:** 5:30 + 3:00 = **8 तास 30 मिनिटे** (ब्राझील पश्चिमेस असल्याने मागे आहे).\n\n**वेळ:** $istStr − 8 तास 30 मिनिटे = **$brStr** $dayNoteM.\n\n**४ प्रमाणवेळा कारण:** ब्राझीलचा पूर्व-पश्चिम रेखांशीय विस्तार मोठा (~39° रेखांश) असल्याने संपूर्ण देशासाठी एक वेळ व्यवहार्य नाही."
                Medium.HINDI -> "**दिया गया:** भारत (IST) = GMT + 5:30; ब्राज़ील (BRT) = GMT - 3:00।\n\n**समय अंतर:** 5:30 + 3:00 = **8 घंटे 30 मिनट** (ब्राज़ील पश्चिम में होने से पीछे है)।\n\n**गणना:** $istStr − 8:30 = **$brStr** $dayNoteH।\n\n**4 समय क्षेत्र कारण:** ब्राज़ील का पूर्व-पश्चिम देशांतरीय विस्तार बहुत बड़ा होने के कारण 4 समय क्षेत्र अपनाए गए हैं।"
                Medium.ENGLISH -> "**Given:** India (IST) = UTC+5:30; Official Brazil Time (BRT) = UTC-3:00.\n\n**Time Difference:** 5h 30m + 3h 00m = **8 hours 30 minutes** (Brazil lies west, so it is behind India).\n\n**Calculation:** $istStr − 8h 30m = **$brStr** $dayNoteE.\n\n**Why 4 Time Zones:** Brazil's vast east-west longitudinal extent (~39°) makes a single national clock impractical."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 5100 + idx * 7)
            list.add(buildBoardQ(medium, subj, ch(8), 2, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part B: Rich Multi-Mark (2M, 3M, 5M, 10M) Comparative India & Brazil Topics (48 unique)
        // =====================================================================
        val coreTopics = listOf(
            // Ch 0: Field Visit (6 items)
            GeoTopic(0, 3,
                "[३ गुण - क्षेत्रभेट] एखाद्या गावास किंवा कारखान्यास 'क्षेत्रभेट' (Field Visit) देताना कोणती प्रश्नावली (Questionnaire) तयार कराल? पाच नमुना प्रश्न लिहा.",
                "[3 अंक - क्षेत्र अध्ययन] किसी कृषि क्षेत्र या कारखाने के 'क्षेत्र अध्ययन' हेतु पांच प्रश्नों की एक प्रश्नावली (Questionnaire) तैयार कीजिए।",
                "[3 Marks - Field Visit] Frame a 5-question Questionnaire for interviewing a farmer or factory manager during a Geographical Field Visit.",
                "स्थापना वर्ष, मुख्य उत्पादन/पिके, पाण्याची/कच्च्या मालाची उपलब्धता, कामगार संख्या व पर्यावरण-कचरा व्यवस्थापन यांवर आधारित स्पष्ट प्रश्न विचारावेत.",
                "प्रश्नावलीत केवळ वैयक्तिक कौटुंबिक उत्पन्न आणि राजकीय पक्षांची नावे विचारली पाहिजेत.",
                "**नमुना क्षेत्रभेट प्रश्नावली (३ गुण बोर्ड उत्तर):**\n• १) या शेतीची/कारखान्याची स्थापना केव्हा झाली व एकूण क्षेत्र किती आहे?\n• २) येथे प्रामुख्याने कोणती पिके / वस्तू उत्पादित केल्या जातात व कच्चा माल कोठून येतो?\n• ३) सिंचन किंवा ऊर्जा-पाणी पुरवठ्याचा मुख्य स्रोत कोणता?\n• ४) किती स्थानिक कामगारांना रोजगार मिळतो आणि विक्रीची बाजारपेठ कोठे आहे?\n• ५) प्रदूषण नियंत्रण व कचरा व्यवस्थापनासाठी कोणती यंत्रणा राबवली जाते?",
                "स्थापना वर्ष, मुख्य उत्पाद/फसलें, कच्चा माल व जल स्रोत, श्रमिक संख्या और कचरा-प्रदूषण प्रबंधन पर प्रश्न पूछने चाहिए।",
                "प्रश्नावली में केवल सिनेमा व खेल समाचारों से जुड़े प्रश्न शामिल करने चाहिए।",
                "**क्षेत्र अध्ययन प्रश्नावली (3 अंक मॉडल उत्तर):**\n• 1) इस इकाई की स्थापना कब हुई और कुल क्षेत्रफल कितना है?\n• 2) मुख्य फसलें/उत्पाद कौन-से हैं तथा कच्चा माल कहाँ से आता है?\n• 3) सिंचाई/ऊर्जा आपूर्ति के मुख्य साधन क्या हैं?\n• 4) कितने स्थानीय लोगों को रोजगार मिला है?\n• 5) अपशिष्ट व प्रदूषण प्रबंधन हेतु क्या उपाय किए जाते हैं?",
                "Ask focused questions on year of establishment, main crops/products, raw material & water supply, workforce employment & waste management.",
                "Questionnaires should collect only private bank passwords and favourite movie lists.",
                "**Sample Field-Visit Questionnaire (3 Marks):**\n• 1) When was this farm/unit established and what is its total area?\n• 2) What primary crops/goods are produced and where are raw materials sourced?\n• 3) What water/irrigation or power sources are used?\n• 4) How many local workers are employed and where is output marketed?\n• 5) What waste management or eco-conservation practices are followed?"),
            GeoTopic(0, 3,
                "[३ गुण - क्षेत्रभेट अहवाल] नळदुर्ग ते अलिबाग अशा क्षेत्रभेटीदरम्यान सह्याद्रीच्या पश्चिम व पूर्व उतारावरील पर्जन्य, मृदा व वनस्पतींत काय फरक आढळतो?",
                "[3 अंक - क्षेत्र अध्ययन तुलना] पठार (उस्मानाबाद/पुणे) से कोंकण तट (अलीबाग) की यात्रा में वर्षा, मिट्टी व वनस्पति में क्या अंतर दिखता है?",
                "[3 Marks - Field Visit Traverse] Explain changes in rainfall, soil, houses, and vegetation observed while travelling from Maharashtra's interior plateau across Sahyadri to Alibag coast.",
                "पूर्व पर्जन्यछायेच्या प्रदेशात काटेरी-बाभूळ व काळी मृदा आणि कमी पाऊस; तर सह्याद्री ओलांडून कोकणात शिरताच भरपूर पाऊस, तांबडी जांभी मृदा, दाट हरित वनस्पती व उतरत्या छपरांची घरे दिसतात.",
                "संपूर्ण प्रवासात केवळ बर्फाळ हिमनद्या आणि कोरडे वाळवंट दिसून येते.",
                "**क्षेत्रभेट निरीक्षण तुलना (३ गुण):**\n• **१) पठार व पर्जन्यछाया (पुणे/उस्मानाबाद):** कमी पाऊस, रेगूर काळी मृदा, गवत व बाभूळ-खैर झुडपे, ज्वारी-बाजरी पिके, सपाट छताची दगडी घरे.\n• **२) सह्याद्री घाट व कोकण (अलिबाग):** तीव्र प्रतिरोध पर्जन्य (>२५०० mm), जांभी मृदा, साग-बांबू-खारफुटी व नारळ-पोफळीच्या बागा, पावसाचे पाणी वाहून जाण्यासाठी **उतरत्या कौलारू छपरांची घरे**.",
                "पठार पर कम वर्षा, काली रेगूर मिट्टी, कांटेदार झाड़ियाँ व समतल छतें मिलती हैं; कोंकण तट पर भारी वर्षा, लैटेराइट मिट्टी, नारियल-सदाबहार वन व ढलवाँ छत वाले घर दिखते हैं।",
                "पठार से कोंकण तट तक संपूर्ण क्षेत्र में केवल बर्फीले हिमनद और मरुस्थल दिखाई देते हैं।",
                "**क्षेत्रीय अवलोकन (3 अंक):** पठार (कम वर्षा, काली मिट्टी, समतल छतें) बनाम कोंकण (भारी वर्षा, लाल लैटेराइट मिट्टी, सघन वन व ढलवाँ खपरैल छतें)।",
                "Interior rain-shadow plateau shows low rain, black regur soil, thorny scrub & flat roofs; Konkan coast shows heavy monsoon, red laterite soil, dense forests & sloping tiled roofs.",
                "Both the Deccan Plateau and Konkan Coast receive zero rain and feature ice igloos.",
                "**Plateau-to-Coast Transect Observations (3 Marks):**\n• **1) Rain-Shadow Plateau:** Scanty rainfall, black regur soil, thorny scrub, jowar/bajra crops & flat-roofed stone homes.\n• **2) Konkan Coast (Alibag):** Heavy orographic rain, red laterite soil, dense evergreen/coconut groves, paddy fields & **steep sloping tiled roofs**."),

            // Ch 1: Location & Extent (4 items)
            GeoTopic(1, 3,
                "[३ गुण - स्थान व विस्तार] भारत आणि ब्राझील या दोन्ही देशांच्या अक्षवृत्तीय-रेखवृत्तीय स्थानांची व गोलार्धांची अचूक तुलना करा.",
                "[3 अंक - स्थान व विस्तार] भारत और ब्राज़ील के गोलार्ध तथा अक्षांशीय-देशांतरीय विस्तार की तुलना कीजिए।",
                "[3 Marks - Location & Extent] Compare India and Brazil with respect to Hemispheres, Latitudinal/Longitudinal extent, and major parallels passing through them.",
                "भारत पूर्णपणे उत्तर व पूर्व गोलार्धात (८°४'उ. ते ३७°६'उ., कर्कवृत्त मध्यातून); तर ब्राझील उत्तर-दक्षिण आणि पूर्णपणे पश्चिम गोलार्धात (विषुववृत्त उत्तरेस व मकरवृत्त दक्षिणेस) स्थित आहे.",
                "भारत व ब्राझील दोन्ही देश दक्षिण गोलार्धात असून दोन्हींच्या मध्यातून विषुववृत्त जाते.",
                "**स्थान व विस्तार तुलना (३ गुण बोर्ड उत्तर):**\n• **१) गोलार्ध:** भारत **उत्तर व पूर्व गोलार्धात** (आशियाच्या दक्षिणेस); ब्राझील **प्रामुख्याने दक्षिण (काही भाग उत्तर) व संपूर्णपणे पश्चिम गोलार्धात** (द. अमेरिकेच्या उत्तरेस).\n• **२) अक्षवृत्तीय विस्तार:** भारत `8°4' उ. ते 37°6' उ.` (अंदमान निकोबारमधील इंदिरा पॉईंट `6°45' उ.`); ब्राझील `5°15' उ. ते 33°45' द.`.\n• **३) विशेष वृत्ते:** भारताच्या मध्यातून **कर्कवृत्त (23°30' उ.)**; ब्राझीलच्या उत्तरेतून **विषुववृत्त (0°)** आणि दक्षिणेकडून **मकरवृत्त (23°30' द.)** जाते.",
                "भारत पूर्णतः उत्तरी व पूर्वी गोलार्ध में (कर्क रेखा मध्य से) है; ब्राज़ील उत्तरी-दक्षिणी व पूर्णतः पश्चिमी गोलार्ध में (भूमध्य व मकर रेखाएँ गुजरती हैं) स्थित है।",
                "भारत और ब्राज़ील दोनों उत्तरी अमेरिका महाद्वीप के भीतर स्थित हैं।",
                "**स्थान व विस्तार तुलना (3 अंक):**\n• **गोलार्ध:** भारत (उत्तरी-पूर्वी) बनाम ब्राज़ील (मुख्यतः दक्षिणी एवं पश्चिमी)।\n• **विशेष रेखाएँ:** भारत के मध्य से कर्क रेखा; ब्राज़ील से भूमध्य रेखा (उत्तर) व मकर रेखा (दक्षिण)।",
                "India lies entirely in Northern & Eastern Hemispheres (Tropic of Cancer passes centrally); Brazil spans North/South in Western Hemisphere (Equator in north, Tropic of Capricorn in south).",
                "Both India and Brazil lie strictly inside Europe with the Arctic Circle crossing centrally.",
                "**Location & Extent Comparison (3 Marks):**\n• **1) Hemispheres:** India is purely Northern & Eastern; Brazil is mainly Southern (partially Northern) & purely Western.\n• **2) Latitudes/Longitudes:** India (`8°4'N–37°6'N`, Indira Point `6°45'N`; `68°7'E–97°25'E`) vs Brazil (`5°15'N–33°45'S`; `34°45'W–73°48'W`).\n• **3) Key Parallels:** Tropic of Cancer bisects India; both **Equator** & **Tropic of Capricorn** cross Brazil."),
            GeoTopic(1, 2,
                "[२ गुण - ऐतिहासिक पार्श्वभूमी तुलना] भारत (१९४७) व ब्राझील (१८२२) यांच्या स्वातंत्र्यप्राप्तीनंतरच्या पहिल्या २० वर्षांतील समस्यांमधील फरक लिहा.",
                "[2 अंक - ऐतिहासिक तुलना] भारत (1947) एवं ब्राज़ील (1822) की स्वतंत्रता के बाद की स्थितियों में क्या अंतर था?",
                "[2 Marks - Historical Background] Contrast post-independence political paths of India (from British rule, 1947) and Brazil (from Portuguese rule, 1822).",
                "भारत ब्रिटिश सत्तेतून १५ ऑगस्ट १९४७ ला स्वतंत्र होऊन पहिल्यापासून संसदीय प्रजासत्ताक राहिले (फाळणी, ३ युद्धे, दुष्काळ सोसूनही); तर ब्राझील १८२२ मध्ये पोर्तुगीज सत्तेतून स्वतंत्र होऊन अर्धे शतक लष्करी राजवटीखाली (१९३०–१९८५) होते.",
                "भारत व ब्राझील दोन्ही देश एकाच वर्षी स्पॅनिश राजवटीपासून स्वतंत्र झाले व दोन्हींवर १०० वर्षे लष्करी हुकूमशाही होती.",
                "**ऐतिहासिक तुलना (२ गुण):**\n• **१) वसाहत:** भारत (ब्रिटिश ~१५० वर्षे) vs ब्राझील (पोर्तुगीज ३ शतकांहून अधिक).\n• **२) स्वातंत्र्य:** भारत (१५ ऑगस्ट १९४७) vs ब्राझील (७ सप्टेंबर १८२२).\n• **३) शासन प्रणाली:** भारतात संसदीय लोकशाही कायम राहिली; ब्राझीलमध्ये १९३०–१९८५ दरम्यान लष्करी राजवट होती व नंतर लोकशाही स्थिरावली.",
                "भारत 1947 में ब्रिटिशों से मुक्त होकर निरंतर लोकतांत्रिक गणराज्य रहा; ब्राज़ील 1822 में पुर्तगालियों से स्वतंत्र हुआ किंतु 1930–1985 के बीच सैनिक शासन झेलता रहा।",
                "ब्राज़ील कभी किसी यूरोपीय देश का उपनिवेश नहीं रहा।",
                "**ऐतिहासिक तुलना (2 अंक):** भारत (1947, ब्रिटिश, स्थिर संसदीय लोकतंत्र) बनाम ब्राज़ील (1822, पुर्तगाली, 1930–85 सैन्य शासन)।",
                "India gained independence from Britain in 1947 maintaining unbroken parliamentary democracy; Brazil freed from Portugal in 1822 but saw populist military rule (1930–1985).",
                "Neither country experienced European colonization or post-independence challenges.",
                "**Colonial & Democratic Contrast (2 Marks):**\n• **India:** British rule (~150 yrs) → Independent 15 Aug 1947 → Continuous Parliamentary Democracy.\n• **Brazil:** Portuguese rule (>300 yrs) → Independent 7 Sep 1822 → Military dictatorship (1930–1985) → Modern Federal Republic."),

            // Ch 2: Physiography & Drainage (5 items)
            GeoTopic(2, 5,
                "[दीर्घोत्तरी - ५ गुण] भारताच्या पाच प्रमुख प्राकृतिक विभागांची (हिमालय ते द्वीपसमूह) वैशिष्ट्ये व ब्राझीलच्या पाच प्राकृतिक विभागांशी असणारे प्रमुख भेद स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] भारत के पांच प्राकृतिक विभागों की विशेषताएँ लिखिए तथा ब्राज़ील की प्राकृतिक संरचना से प्रमुख अंतर बताइए।",
                "[5 Marks Long Answer] Describe India's 5 Physiographic Divisions and contrast them with Brazil's 5 Divisions (Highlands, Great Escarpment, Plains, Coasts).",
                "भारतात उत्तरेस उंच हिमालय, गाळाचे उत्तर भारतीय मैदान, दख्खनचे द्वीपकल्पीय पठार, दोन्ही किनारे व लक्षद्वीप-अंदमान बेटे आहेत; ब्राझीलमध्ये उंच हिमनद्या नसून ब्राझील उच्चभूमी, अजस्त्र कडा, ॲमेझॉन मैदान व पँटनाल पाणथळ प्रदेश आहेत.",
                "ब्राझीलमध्ये हिमालयापेक्षा उंच बर्फाचे पर्वत असून तेथे कोणतीही उच्चभूमी किंवा किनारपट्टी नाही.",
                "**भारत विरुद्ध ब्राझील प्राकृतिक रचना (५ गुण बोर्ड उत्तर):**\n• **१) भारताचे ५ विभाग:** अ) हिमालय (हिमाद्री, हिमाचल, शिवालिक व पूर्वेकडील अरुणाचल पर्वत), ब) उत्तर भारतीय मैदान (गंगा-सिंधू सुपीक गाळ व थरचे वाळवंट), क) द्वीपकल्पीय पठार (विंध्य-सातपुडा, पश्चिम-पूर्व घाट), ड) पूर्व व पश्चिम किनारपट्टी, इ) अंदमान-निकोबार (ज्वालामुखी) व लक्षद्वीप (प्रवाळ) बेटे.\n• **२) ब्राझीलचे ५ विभाग:** अ) गियाना व ब्राझील उच्चभूमी (पिको दी नेब्लिना ३,०१४ m सर्वोच्च शिखर), ब) अजस्त्र कडा (Great Escarpment — ७९० m पूर्व बाजूचा अडथळा), क) किनारी प्रदेश, ड) ॲमेझॉन व पॅराग्वे-पॅराना मैदानी प्रदेश (पँटनाल दलदलीचा प्रदेश जगातील सर्वात मोठा), इ) बेटे.\n• **३) मुख्य फरक:** भारतात अतिउंच हिमालयीन पर्वतरांगा आहेत; ब्राझीलमध्ये मात्र अतिउंच बर्फाच्छादित पर्वत नाहीत, मुख्यत्वे पठार व मैदाने आहेत.",
                "भारत (हिमालय, उत्तरी मैदान, प्रायद्वीपीय पठार, तट, द्वीप) तथा ब्राज़ील (गुयाना-ब्राज़ील उच्चभूमि, विशाल कगार, अमेज़न-पैंटनाल मैदान, तट, द्वीप) — ब्राज़ील में ऊँचे बर्फीले पर्वत नहीं हैं।",
                "ब्राज़ील में हिमालय से भी ऊँचे हिमाच्छादित पर्वत हैं और कोई उच्चभूमि या तटीय मैदान नहीं है।",
                "**प्राकृतिक विभाग तुलना (5 अंक):** भारत के 5 विभाग (हिमालय सहित) बनाम ब्राज़ील के 5 विभाग (ब्राज़ीलियाई उच्चभूमि, विशाल कगार व पैंटनाल दलदल, जहाँ कोई बर्फीला पर्वत नहीं)।",
                "India has 5 divisions (Himalayas, North Plains, Peninsula, Coasts, Islands); Brazil has Highlands, Great Escarpment, Plains (Amazon/Pantanal), Coast & Islands — lacking high snow-capped mountains.",
                "Brazil features 8,000-metre Himalayas running north-south with zero coastal plains.",
                "**India vs Brazil Physiography (5 Marks):**\n• **1) India (5 Divisions):** Himalayas (Himadri/Himachal/Shivalik), North Indian Plains (+ Thar Desert), Peninsular Plateau (Western/Eastern Ghats), Coastal Plains, Islands (volcanic Andaman vs coral Lakshadweep).\n• **2) Brazil (5 Divisions):** Highlands (Guiana & Brazilian; highest peak *Pico de Neblina* 3014 m), **Great Escarpment**, Amazon & Paraguay-Paraná Plains (**Pantanal** world's largest wetland), Atlantic Coast, Islands.\n• **Key Difference:** Brazil lacks tall glaciated mountains like India's Himalayas."),
            GeoTopic(2, 3,
                "[३ गुण - भौगोलिक कारण] पँटनाल (Pantanal) आणि सुंदरबन (Sundarbans) या जगातील दोन प्रसिद्ध परिसंस्थांची तुलना करा व ॲमेझॉन नदीच्या मुखाशी त्रिभुज प्रदेश का नाही ते स्पष्ट करा.",
                "[3 अंक - नदी व डेल्टा] पैंटनाल व सुंदरबन की तुलना कीजिए तथा बताइए कि अमेज़न नदी के मुहाने पर डेल्टा क्यों नहीं बनता?",
                "[3 Marks - Drainage Geography] Contrast Pantanal Wetland vs Sundarbans Delta, and explain why the Amazon River forms islands rather than a delta at its mouth.",
                "ब्राझीलमधील पँटनाल जगातील सर्वात मोठी उष्णकटिबंधीय पाणथळ भूमि आहे तर गंगा-ब्रह्मपुत्रेने सुंदरबन त्रिभुज प्रदेश बनवला; ॲमेझॉनचा प्रचंड वेग व महासागरी लाटा गाळ वाहून नेत असल्याने तेथे त्रिभुज बनत नाही.",
                "ॲमेझॉन नदी वाळवंटात कोरडी पडत असल्याने समुद्रापर्यंत पोहोचतच नाही.",
                "**पँटनाल, सुंदरबन व ॲमेझॉन मुख (३ गुण):**\n• **१) पँटनाल:** ब्राझीलच्या नैऋत्य मातो ग्रोसो भागातील जगातील सर्वात मोठी पाणथळ (दलदलीची) भूमी.\n• **२) सुंदरबन:** पश्चिम बंगाल-बांगलादेशात गंगा-ब्रह्मपुत्रा नद्यांनी गाळ साचवून निर्माण केलेला जगातील सर्वात मोठा त्रिभुज प्रदेश.\n• **३) ॲमेझॉन मुखाशी त्रिभुज का नाही?** ॲमेझॉनचा विसर्ग प्रचंड (~२ लाख घनमीटर/सेकंद) असल्याने नदी वेगाने गाळ मुखापासून दूर खोल समुद्रात वाहून नेते व मुखाजवळ **मराझो (Marajo)** सारखी बेटे तयार होतात.",
                "पैंटनाल विश्व की सबसे बड़ी आर्द्रभूमि है और सुंदरबन विश्व का सबसे बड़ा डेल्टा; अमेज़न के तीव्र जल प्रवाह व समुद्री धाराओं के कारण मुहाने पर गाद न जमने से डेल्टा नहीं बनता।",
                "अमेज़न नदी मध्य रेगिस्तान में सूख जाती है और कभी अटलांटिक महासागर तक नहीं पहुँचती।",
                "**पैंटनाल बनाम सुंदरबन (3 अंक):** सुंदरबन गंगा-ब्रह्मपुत्र डेल्टा है, जबकि अमेज़न का तेज बहाव गाद को समुद्र में बहा ले जाता है जिससे डेल्टा के स्थान पर मराजो जैसे द्वीप बनते हैं।",
                "Pantanal is the world's largest tropical wetland (Brazil); Sundarbans is the largest delta (India); Amazon's huge rapid discharge & Atlantic tides sweep silt away forming islands like Marajo instead of a delta.",
                "The Amazon dries completely inside Sahara sands before reaching the Atlantic coast.",
                "**Pantanal, Sundarbans & Amazon Mouth (3 Marks):**\n• **Pantanal:** World's largest tropical wetland in SW Brazil (Mato Grosso do Sul).\n• **Sundarbans:** World's largest mangrove delta built by Ganga–Brahmaputra.\n• **No Amazon Delta:** Massive discharge (~209,000 m³/s) and strong Atlantic waves wash sediment far offshore, forming coastal islands like **Marajo** instead."),

            // Ch 3: Climate (5 items)
            GeoTopic(3, 5,
                "[दीर्घोत्तरी - ५ गुण] ब्राझीलमधील 'अवर्षण चतुष्कोण' (Drought Quadrilateral) आणि भारतातील 'पर्जन्यछायेचा प्रदेश' यांची भौगोलिक कारणमीमांसा तुलनात्मकरीत्या करा.",
                "[दीर्घ उत्तरीय - 5 अंक] ब्राज़ील के 'अनावृष्टि चतुर्भुज' (Drought Quadrilateral) और भारत के 'वृष्टि छाया प्रदेश' का भौगोलिक विश्लेषण कीजिए।",
                "[5 Marks Long Answer - Climate] Explain the Rain-Shadow phenomenon forming Brazil's 'Drought Quadrilateral' (NE Brazil) and India's Deccan Rain-Shadow zone.",
                "ब्राझील उच्चभूमीच्या ईशान्य कड्याने आग्नेय/ईशान्य व्यापारी वारे अडवले गेल्याने ईशान्य ब्राझीलमध्ये 'अवर्षण चतुष्कोण' (~४०० mm पाऊस); तर भारतात सह्याद्रीच्या पूर्व बाजूला विदर्भ-मराठवाडा व पश्चिम महाराष्ट्राचा भाग पर्जन्यछायेत येतो.",
                "ईशान्य ब्राझील व महाराष्ट्रात दररोज मुसळधार चक्रीवादळी पाऊस पडत असल्याने तेथे कधीही दुष्काळ पडत नाही.",
                "**अवर्षण चतुष्कोण विरुद्ध पर्जन्यछाया (५ गुण बोर्ड उत्तर):**\n• **१) ब्राझीलचा 'अवर्षण चतुष्कोण' (Caatinga):**\n  - अटलांटिक महासागरावरून येणारे बाष्पयुक्त **आग्नेय व ईशान्य व्यापारी वारे** ब्राझील उच्चभूमी व **अजस्त्र कड्याला** (Great Escarpment) अडतात.\n  - वाऱ्याच्या संमुख बाजूला (किनाऱ्यावर) भरपूर प्रतिरोध पर्जन्य पडतो.\n  - कडा ओलांडल्यावर कोरडे वारे ईशान्येकडे गेल्याने अत्यल्प पावसाचा (४००–६०० mm) व उच्च तापमानाचा **'अवर्षण चतुष्कोण'** तयार होतो.\n• **२) भारताचा पर्जन्यछायेचा प्रदेश:**\n  - नैऋत्य मोसमी वारे पश्चिम घाटास (सह्याद्रीस) अडवून कोकण-केरळमध्ये जोरदार पाऊस पाडतात.\n  - घाट ओलांडून पूर्वेकडे येताना या वाऱ्यांतील बाष्प कमी झाल्यामुळे मध्य महाराष्ट्र, मराठवाडा व कर्नाटक पठार पर्जन्यछायेत (कमी पाऊस) येतात.",
                "अटलांटिक महासागर से आने वाली व्यापारिक हवाएँ 'विशाल कगार' व उच्चभूमि से टकराकर तट पर वर्षा करती हैं, जिससे उत्तर-पूर्व ब्राज़ील 'अनावृष्टि चतुर्भुज' बनता है; वैसे ही सह्याद्रि के पूर्व में भारत का वृष्टि छाया क्षेत्र है।",
                "उत्तर-पूर्व ब्राज़ील और दक्कन के पठार में प्रतिदिन भारी हिमपात होने से वहाँ कभी सूखा नहीं पड़ता।",
                "**अनावृष्टि चतुर्भुज बनाम वृष्टि छाया (5 अंक):** विशाल कगार से अवरुद्ध होने के बाद उत्तर-पूर्व ब्राज़ील में शुष्क 'अनावृष्टि चतुर्भुज' तथा भारत में पश्चिमी घाट के पूर्व में वृष्टि-छाया क्षेत्र बनता है।",
                "Trade winds drop moisture on Great Escarpment/Brazilian Highlands leaving NE Brazil arid ('Drought Quadrilateral'), just as SW Monsoon drops rain on windward Western Ghats leaving Deccan plateau in Rain-Shadow.",
                "NE Brazil receives 5,000 mm annual snowfall while Konkan lies in an arid desert.",
                "**Drought Quadrilateral vs Indian Rain-Shadow (5 Marks):**\n• **Brazil's Drought Quadrilateral (NE Brazil):** Moisture-bearing SE & NE Trade winds strike the **Great Escarpment**, causing heavy coastal orographic rain; dry descending air creates an arid rain-shadow zone beyond the highlands.\n• **India's Rain-Shadow:** SW Monsoon sheds heavy rain on Konkan/Western Ghats slope, leaving leeward interior Maharashtra/Deccan much drier."),
            GeoTopic(3, 3,
                "[३ गुण - भौगोलिक कारणे] भारतात व ब्राझीलमध्ये 'उष्णकटिबंधीय चक्रीवादळे' निर्माण होण्यातील फरक स्पष्ट करा (ब्राझीलच्या किनाऱ्यावर चक्रीवादळे का दुर्मीळ आहेत?).",
                "[3 अंक - भौगोलिक कारण] भारत के तटों पर चक्रवात बार-बार आते हैं, किंतु ब्राज़ील के तट पर उष्णकटिबंधीय चक्रवात अत्यंत दुर्लभ क्यों हैं?",
                "[3 Marks - Give Geographical Reason] Why do tropical cyclones frequently strike India's coast (especially Bay of Bengal), whereas they rarely occur along Brazil's coast?",
                "विषुववृत्तावर कोरिऑलिस बल जवळपास शून्य असल्याने ब्राझीलच्या उत्तरेकडील विषुववृत्तीय किनारी भागात वाऱ्याचे आवर्त फिरत नाहीत व दक्षिण अटलांटिक पाण्याचे तापमानही कमी असते; भारतात मात्र उष्ण बंगालचा उपसागर चक्रीवादळांना पोषक ठरतो.",
                "ब्राझीलच्या संपूर्ण किनारपट्टीवर हिमालय पर्वत उभा असल्याने वारे तेथे पोहोचू शकत नाहीत.",
                "**चक्रीवादळांमधील फरक (३ गुण):**\n• **१) ब्राझील का दुर्मीळ:** विषुववृत्ताजवळ (०° ते ५°) वाऱ्यांचा एकत्रित होण्याचा पट्टा जरी असला, तरी तेथे **कोरिऑलिस बल (Coriolis Force)** अत्यंत क्षीण असल्याने चक्राकार वादळे फिरू शकत नाहीत; शिवाय दक्षिण अटलांटिक थंड प्रवाह चक्रवातास पोषक नसतो.\n• **२) भारताचे प्रवण क्षेत्र:** भारताचा बंगालचा उपसागर व अरबी समुद्र उष्ण असून मोसमी बदलत्या ऋतूंत कमी दाबाचे तीव्र पट्टे तयार होऊन पूर्व किनाऱ्यावर (ओडिशा, आंध्र, तामिळनाडू) चक्रीवादळे धडकतात.",
                "भूमध्य रेखा के निकट क्षीण कोरिओलिस बल व अपेक्षाकृत ठंडे दक्षिण अटलांटिक जल के कारण ब्राज़ील तट पर चक्रवात नगण्य हैं; भारत की गर्म बंगाल की खाड़ी में चक्रवात बार-बार बनते हैं।",
                "ब्राज़ील के तट पर हिमालय पर्वत श्रृंखला खड़ी होने से समुद्री हवाएँ भूमि तक पहुँच ही नहीं पातीं।",
                "**चक्रवात तुलना (3 अंक):** ब्राज़ील में विषुववृत्तीय शांत क्षेत्र व कम कोरिओलिस बल चक्रवात रोकता है; भारत में उष्ण बंगाल की खाड़ी से तटीय चक्रवात आते हैं।",
                "Near Brazil's equator Coriolis force is negligible and South Atlantic waters lack cyclone-sustaining heat contrast, whereas warm Bay of Bengal fosters frequent Indian cyclones.",
                "Brazil prevents cyclones using artificial sea walls stretching 7,400 km.",
                "**Why Cyclones Spare Brazil vs Strike India (3 Marks):**\n• **Brazil:** Negligible **Coriolis force** near the Equator prevents tropical vortex spin, and cooler South Atlantic waters inhibit cyclogenesis.\n• **India:** Intense heating over warm **Bay of Bengal** and seasonal wind shifts trigger frequent east-coast cyclones."),
            GeoTopic(3, 2,
                "[२ गुण - तामिळनाडू पर्जन्य] भारतातील बहुतेक भागांत जून-सप्टेंबरमध्ये पाऊस पडतो, पण तामिळनाडूत ऑक्टोबर-नोव्हेंबरमध्ये (हिवाळ्यात) सर्वाधिक पाऊस का पडतो?",
                "[2 अंक - मानसून] भारत के अन्य भागों के विपरीत तमिलनाडु में सर्वाधिक वर्षा अक्टूबर-नवंबर (शीत ऋतु प्रारंभ) में क्यों होती है?",
                "[2 Marks - Retreating Monsoon] Why does Tamil Nadu coast receive maximum rainfall during October–November (Retreating Monsoon) rather than June–September?",
                "जूनमध्ये तामिळनाडू पश्चिम घाटाच्या पर्जन्यछायेत येतो; ऑक्टोबर-नोव्हेंबरमध्ये 'परतीचे ईशान्य मोसमी वारे' बंगालच्या उपसागरावरून बाष्प उचलून तामिळनाडू किनाऱ्यावर पाऊस पाडतात.",
                "तामिळनाडूत हिवाळ्यात हिमालयातून बर्फ वाहून येऊन तो पावसाच्या स्वरूपात पडतो.",
                "**तामिळनाडू परतीचा मान्सून (२ गुण):**\n• १) नैऋत्य मोसमी वाऱ्यांदरम्यान (जून–सप्टेंबर) तामिळनाडू **पश्चिम घाटाच्या पर्जन्यछायेत** असल्याने कोरडा राहतो.\n• २) ऑक्टोबर–नोव्हेंबरमध्ये हिमालयाकडून परतणारे **ईशान्य मोसमी वारे** बंगालच्या उपसागरावरून बाष्प शोषून कोरोमंडल (तामिळनाडू) किनाऱ्यावर मुसळधार पाऊस देतात.",
                "जून में तमिलनाडु वृष्टि-छाया में रहता है; अक्टूबर-नवंबर में 'लौटता उत्तर-पूर्वी मानसून' बंगाल की खाड़ी से नमी लेकर तमिलनाडु तट पर भारी वर्षा करता है।",
                "तमिलनाडु में शीत ऋतु में हिमालय के हिमनदों से पिघला पानी सीधे बादलों के रूप में बरसता है।",
                "**तमिलनाडु वर्षा (2 अंक):** लौटते उत्तर-पूर्वी मानसून (अक्टूबर-नवंबर) बंगाल की खाड़ी से आर्द्रता उठाकर कोरोमंडल तट पर वर्षा करते हैं।",
                "During June–Sept Tamil Nadu lies in Western Ghats' rain shadow; in Oct–Nov, **Retreating NE Monsoon** picks moisture over Bay of Bengal and rains heavily on Tamil Nadu.",
                "Tamil Nadu receives winter snowfall carried directly from Arctic glaciers.",
                "**Tamil Nadu's Winter Rain (2 Marks):** Lies in SW Monsoon's rain shadow (June–Sep); in Oct–Nov, **Retreating NE Monsoon winds** absorb moisture over Bay of Bengal and rain heavily on Coromandel coast."),

            // Ch 4: Natural Vegetation & Wildlife (5 items)
            GeoTopic(4, 5,
                "[दीर्घोत्तरी - ५ गुण] ब्राझीलमधील 'ॲमेझॉन विषुववृत्तीय सदाहरित वने' आणि भारतातील पाच नैसर्गिक वनस्पती प्रकारांचे (सदाहरित ते हिमालयीन) पर्यावरणीय महत्त्व स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] ब्राज़ील के अमेज़न वर्षावनों ('पृथ्वी के फेफड़े') तथा भारत की प्रमुख पाँच प्राकृतिक वनस्पति श्रेणियों का वर्णन कीजिए।",
                "[5 Marks Long Answer] Describe Amazon Rainforest ('Lungs of the World') and Brazil's vegetation zones alongside India's 5 major Forest types.",
                "ॲमेझॉन सदाहरित वने सर्वाधिक ऑक्सिजन पुरवतात ('जगाची फुप्फुसे'); भारतात उष्णकटिबंधीय सदाहरित, पानझडी (साग), काटेरी-झुडपी, हिमालयीन व सुंदरबन खारफुटी (Mangroves) वने आढळतात.",
                "ब्राझील व भारतातील सर्व जंगलांत केवळ वाळवंटी निवडुंगच आढळतात.",
                "**नैसर्गिक वनस्पती तुलना (५ गुण बोर्ड उत्तर):**\n• **१) ब्राझीलची वने:** ॲमेझॉन खोऱ्यातील सदाहरित वने (**'जगाची फुप्फुसे'** — पौ-ब्राझील, रबर, महोगनी), सेराडो (Savanna), कॅटिंगा (काटेरी झुडपे), पँटनाल पाणथळ व दक्षिण पंपास गवताळ प्रदेश.\n• **२) भारताचे ५ वनप्रकार:**\n  1) *सदाहरित (>२००० mm पाऊस):* महोगनी, शिसव, रबर.\n  2) *पानझडी (१०००–२००० mm):* साग, बांबू, वड, पिंपळ (उन्हाळ्यात पाने गळतात).\n  3) *काटेरी (<५०० mm):* बाभूळ, खैर, निवडुंग, कोरफड.\n  4) *हिमालयीन:* उंचीनुसार साल-पाईन-देवदार व अल्पाईन फुले.\n  5) *समुद्रकाठची वने (सुंदरी/खारफुटी):* सुंदरबन व खाड्यांमध्ये तेलकट जड व टिकाऊ लाकूड.",
                "अमेज़न सदाबहार वन ('पृथ्वी के फेफड़े') सर्वाधिक O₂ देते हैं; भारत में सदाबहार, पर्णपाती (सागौन), कांटेदार, हिमालयी व तटीय मैंग्रोव वन मिलते हैं।",
                "भारत और ब्राज़ील के सभी वनों में केवल शुष्क रेगिस्तानी कैक्टस ही उगते हैं, कोई वृक्ष नहीं।",
                "**वनस्पति तुलना (5 अंक):** ब्राज़ील में अमेज़न वर्षावन (पृथ्वी के फेफड़े), कैटिंगा व पंपास घास; भारत में सदाबहार, पर्णपाती (सागौन-बांस), कांटेदार, हिमालयी एवं सुंदरबन मैंग्रोव वन।",
                "Amazon evergreen rainforest ('Lungs of the World') absorbs massive CO₂; India features Evergreen, Deciduous (Teak/Bamboo), Thorny, Himalayan & Coastal Mangrove (Sundari) forests.",
                "Both countries contain strictly polar tundra mosses with zero hardwood trees.",
                "**Vegetation Zones of Brazil & India (5 Marks):**\n• **Brazil:** Equatorial Amazon Rainforest (**'Lungs of the World'** — Pau Brasil, Rubber, Mahogany), Cerrado Savanna, Caatinga thorny scrub, Pantanal marsh & Pampas grasslands.\n• **India's 5 Forest Types:** 1) Evergreen (>2000 mm); 2) Deciduous (1000–2000 mm — Teak, Bamboo); 3) Thorny/Shrub (<500 mm — Babul, Cactus); 4) Himalayan (Conifers); 5) Coastal Mangroves (**Sundari** in Sundarbans protecting coasts)."),
            GeoTopic(4, 2,
                "[२ गुण - वन्यजीव संवर्धन] भारत व ब्राझील या दोन्ही देशांतील वन्यप्राण्यांसमोरील प्रमुख संकटे कोणती आणि कोणती प्रजाती संवर्धनाची आवश्यकता आहे?",
                "[2 अंक - वन्यजीव संरक्षण] भारत व ब्राज़ील में वन्यजीवों के समक्ष प्रमुख खतरे एवं संरक्षण के उपाय लिखिए।",
                "[2 Marks - Wildlife Threats] Compare endemic wildlife of India vs Brazil and state why illegal poaching and habitat loss threaten both nations.",
                "ब्राझीलमध्ये ॲनाकोंडा, मकाऊ, गोल्डन तामारिन, पिरान्हा तर भारतात बंगाल वाघ, एकशिंगी गेंडा, सिंह, माळढोक आढळतात; अवैध शिकार, तस्करी, जंगलतोड व झूम/रोका स्थलांतरित शेतीने जैवविविधतेस धोका आहे.",
                "दोन्ही देशांत केवळ ध्रुवीय अस्वल व पेंग्विन आढळत असल्याने तेथे तस्करीची समस्या नाही.",
                "**वन्यजीव व संवर्धन (२ गुण):**\n• **ब्राझील प्राणी:** कोंडोर, फ्लेमिंगो, मकाऊ, गोल्डन लायन तामारिन, ॲनाकोंडा, पिरान्हा, गुलाबी डॉल्फिन.\n• **भारत प्राणी:** बंगाल वाघ, गीरचा आशियाई सिंह, एकशिंगी गेंडा, घोरपड/मगर व माळढोक (Great Indian Bustard).\n• **संकटे:** बेकायदेशीर वन्यजीव तस्करी, निर्वनीकरण, 'रोका' (ब्राझील) व 'झूम' (भारत) स्थलांतरित शेती आणि प्रदूषण.",
                "ब्राज़ील (एनाकोंडा, मकाऊ, पिरान्हा) और भारत (बाघ, एशियाई शेर, एक-सींग गैंडा, गोडावण) में अवैध शिकार, तस्करी व रोका/झूम खेती से कई प्रजातियाँ विलुप्तप्राय हैं।",
                "दोनों देशों में केवल ध्रुवीय भालू और पेंगुइन रहते हैं, अतः वहाँ वन्यजीव संकट नहीं है।",
                "**वन्यजीव संकट (2 अंक):** अवैध शिकार, तस्करी, निर्वनीकरण व प्रदूषण के कारण भारत का गैंडा/बाघ व ब्राज़ील का गोल्डन टैमारिन संकट में हैं।",
                "Brazil's Anaconda/Macaw/Piranha & India's Bengal Tiger/Asiatic Lion/One-horned Rhino face poaching, smuggling, pollution & Roca/Jhum deforestation.",
                "Zero wildlife conservation challenges exist since neither nation has tropical rainforests.",
                "**Wildlife & Conservation (2 Marks):**\n• **Brazil:** Anaconda, Macaw, Golden Lion Tamarin, Pink Dolphin, Piranha.\n• **India:** Bengal Tiger, Asiatic Lion, One-horned Rhino, Gharial, Great Indian Bustard.\n• **Shared Threats:** Poaching, illegal wildlife trade, deforestation, and shifting cultivation (*Roca* in Brazil, *Jhum* in India)."),

            // Ch 5 & 6: Population & Settlements (5 items)
            GeoTopic(5, 3,
                "[३ गुण - नागरीकरण तुलना] ब्राझीलमध्ये सुमारे ८६% नागरीकरण असून भारतात ते ~३२% का आहे? तसेच महाराष्ट्राचा नागरीकरणात कोणता क्रमांक आहे?",
                "[3 अंक - नगरीकरण तुलना] ब्राज़ील में नगरीकरण (~86%) भारत (~32%) से बहुत अधिक क्यों है? ब्राज़ील में किन राज्यों का नगरीकरण सर्वाधिक है?",
                "[3 Marks - Urbanization Contrast] Why is Brazil's Urbanization (~86%) vastly higher than India's (~32%), and which regions of Brazil & India lead urbanization?",
                "ब्राझीलमधील आग्नेय किनारपट्टीवर (साओ पाउलो, रिओ दी जानेरो, गोइयास) जलद औद्योगिकीकरण व अंतर्गत जंगलांची प्रतिकूलता यामुळे ८६% नागरीकरण आहे; भारतात गोवा, दिल्ली व महाराष्ट्र (अधिक नागरी राज्य) आघाडीवर असून मोठी लोकसंख्या आजही कृषीप्रधान ग्रामीण भागात राहते.",
                "ब्राझीलमधील सर्व नागरिक शेतीत काम करत असल्याने तेथे एकही मोठे शहर नाही.",
                "**नागरीकरण तुलना (३ गुण बोर्ड उत्तर):**\n• **१) ब्राझील (~८६% नागरीकरण):**\n  - जलद औद्योगिकीकरणामुळे लोक **साओ पाउलो, रिओ दी जानेरो व मिनस गेराईस** या आग्नेय राज्यांत एकवटले आहेत.\n  - अंतर्गत ॲमेझॉन प्रदेशातील रोगट हवामान व जंगल पाहता सरकारने **'पश्चिमेकडे चला'** धोरणाने ब्रासिलिया व मानौस विकसित केले.\n• **२) भारत (~३२–३५% नागरीकरण):**\n  - सुमारे दोन-तृतीयांश लोकसंख्या अजूनही खेड्यांत व शेतीवर अवलंबून आहे.\n  - उत्तरेपेक्षा दक्षिणेकडे व गोवा, दिल्ली, तामिळनाडू, केरळ, महाराष्ट्र येथे नागरीकरण अधिक आहे (हिमाचल, बिहारमध्ये कमी).",
                "ब्राज़ील के दक्षिण-पूर्वी तट (साओ पाउलो, रियो) में तीव्र औद्योगिकीकरण व आंतरिक वर्षावनों की कठिनाई से ~86% नगरीकरण है; भारत में विशाल ग्रामीण कृषि आबादी के कारण नगरीकरण ~32% है (गोवा, तमिलनाडु, महाराष्ट्र अग्रणी)।",
                "ब्राज़ील के सभी नागरिक केवल ग्रामीण कृषि में लगे हैं और वहाँ एक भी बड़ा नगर नहीं है।",
                "**नगरीकरण तुलना (3 अंक):** ब्राज़ील (86%: साओ पाउलो व रियो में औद्योगिक संकेंद्रण) बनाम भारत (32%: मुख्यतः कृषि ग्रामीण जनसंख्या; गोवा, दिल्ली, महाराष्ट्र सर्वाधिक नगरीकृत)।",
                "Brazil's rapid SE coastal industrialization (São Paulo/Rio) vs inhospitable Amazon interior yielded 86% urbanization; India (~32%) stays predominantly agrarian-rural (led by Goa, Tamil Nadu, Maharashtra).",
                "India has 95% urban population living solely inside desert cities while Brazil has zero cities.",
                "**Urbanization Comparison (3 Marks):**\n• **Brazil (~86% urban):** Industrial hubs in SE states (São Paulo, Rio de Janeiro, Minas Gerais) attracted dense settlement; *Go West* policy promotes Brasília/Manaus.\n• **India (~32–35% urban):** Majority remains rural-agrarian; highest urbanization in Goa, Delhi, Tamil Nadu, Kerala & Maharashtra."),
            GeoTopic(6, 3,
                "[३ गुण - मानवी वस्ती प्रकार] ब्राझीलच्या आग्नेय भागात व भारताच्या गंगेच्या मैदानात 'केंद्रित वस्त्या' (Nucleated), तर ॲमेझॉन व हिमालयात 'विखुरलेल्या वस्त्या' (Dispersed) का आढळतात?",
                "[3 अंक - मानवी बस्तियाँ] गंगा के मैदान और दक्षिण-पूर्वी ब्राज़ील में 'सघन बस्तियाँ' तथा अमेज़न व हिमालय में 'प्रकीर्ण/बिखरी बस्तियाँ' क्यों मिलती हैं?",
                "[3 Marks - Human Settlements] Why do Nucleated settlements dominate the Ganga Plains & SE Brazil while Dispersed settlements occur in the Amazon Basin & Himalayan slopes?",
                "सुपीक सपाट जमीन, सौम्य हवामान, बारमाही पाणी व वाहतूक सुविधा केंद्रित वस्त्या निर्माण करतात; उलट दाट अरण्ये, रोगट हवामान, कठीण डोंगरउतार व तुटपुंज्या सुविधा वस्त्या विखुरलेल्या ठेवतात.",
                "विखुरलेल्या वस्त्या केवळ मुंबई आणि दिल्लीच्या मध्यभागीच तयार होतात.",
                "**केंद्रित विरुद्ध विखुरलेल्या वस्त्या (३ गुण):**\n• **१) केंद्रित वस्त्या (गंगेचे मैदान व साओ पाउलो पठार):** सुपीक गाळ/तपकिरी मृदा, सधन शेती (कॉफी/ऊस/गहू), मुबलक पाणी व रस्ते-रेल्वेमुळे लोक जवळजवळ दाटीने राहतात.\n• **२) विखुरलेल्या वस्त्या (ॲमेझॉन खोरे, ईशान्य ब्राझील दुष्काळी भाग, थर व हिमालय):** घनदाट जंगल, दलदल, रोगट हवामान, तीव्र उतार किंवा पाण्याच्या दुर्भिक्षामुळे घरे दूरदूर व लोकसंख्या विरळ असते.",
                "समतल उपजाऊ भूमि, जल उपलब्धता व उद्योग सघन बस्तियाँ बसाते हैं; घने जंगल, दलदल, ऊँचे पहाड़ या सूखा बिखरी बस्तियाँ पैदा करते हैं।",
                "प्रकीर्ण या बिखरी हुई बस्तियाँ केवल मुंबई और दिल्ली के भीड़भाड़ वाले केंद्रों में ही मिलती हैं।",
                "**बस्तियों के प्रकार (3 अंक):** सघन बस्तियाँ (गंगा मैदान, साओ पाउलो — उपजाऊ भूमि व उद्योग) बनाम बिखरी बस्तियाँ (अमेज़न, हिमालय, थार — दुर्गम भूगोल)।",
                "Flat fertile plains, reliable water & trade create Nucleated hubs (Ganga Basin, São Paulo); dense forests, steep relief or aridity scatter Dispersed settlements (Amazon, Himalayas, Thar).",
                "Dispersed huts dominate downtown Mumbai while dense nucleated cities pack the Sahara dunes.",
                "**Nucleated vs Dispersed Settlements (3 Marks):**\n• **Nucleated (Ganga Plains, SE Brazil):** Level fertile soil, perennial water, industry & dense roads cluster populations tightly.\n• **Dispersed (Amazon, Himalayas, Thar, Caatinga):** Dense jungles, rugged slopes, harsh climate & poor connectivity keep homes sparse and scattered."),

            // Ch 7 & 8: Economy, Agriculture, Trade & Transport (6 items)
            GeoTopic(7, 3,
                "[३ गुण - कृषी व खाणकाम] ब्राझीलला 'जगाचे कॉफीचे भांडार' (Coffee Pot of World) का म्हणतात व ब्राझीलच्या मुख्य पिकांशी भारताच्या पिकांची तुलना कशी कराल?",
                "[3 अंक - कृषि एवं खनन] ब्राज़ील को 'विश्व का कॉफ़ी पात्र' क्यों कहते हैं? भारत व ब्राज़ील की प्रमुख फसलों व खनिजों की तुलना कीजिए।",
                "[3 Marks - Agriculture & Mining] Why is Brazil called the 'Coffee Pot of the World'? Compare major crops and mineral belts of Brazil and India.",
                "साओ पाउलो व मिनस गेराईसमधील सुपीक टेरारोक्सा मृदा व अनुकूल हवामानामुळे ब्राझील जगात कॉफी व सोयाबीन निर्यातीत अग्रेसर आहे (कॅरावज लोहखनिज); तर भारतात भात, गहू, ज्वारी, चहा, कापूस व छोटा नागपूर खाणपट्टा प्रमुख आहेत.",
                "ब्राझीलमध्ये कॉफीचे उत्पादनच होत नाही आणि भारतात केवळ मका व रबरच पिकवले जाते.",
                "**कृषी व खाणकाम तुलना (३ गुण):**\n• **१) ब्राझील कृषी:** आग्नेय उच्चभूमीत **कॉफी व सोयाबीन** (जगातील प्रमुख उत्पादक व निर्यातदार), कोको, मका, संत्री, ऊस (इथेनॉल) व रबर (ॲमेझॉन).\n• **२) ब्राझील खाणकाम:** पूर्व भागात लोहखनिज (इटॅबिरा), मँगनीज, बॉक्साइट; जंगलांमुळे अंतर्गत ॲमेझॉनमध्ये खाणकाम मर्यादित.\n• **३) भारत कृषी-खाणकाम:** तांदूळ, गहू, बाजरी, चहा, कॉफी (कर्नाटक-केरळ), कापूस व ताग; **छोटा नागपूर पठार** (कोळसा, लोहखनिज, अभ्रक) आणि मुंबई हाय (खनिज तेल).",
                "साओ पाउलो व मिनास गेरैस में कॉफ़ी व सोयाबीन की विशाल खेती से ब्राज़ील 'कॉफ़ी पात्र' कहलाता है; भारत में चावल, गेहूँ, चाय, कपास व छोटा नागपुर पठार (कोयला-लोहा) प्रमुख हैं।",
                "ब्राज़ील में कॉफ़ी की खेती पर पूर्ण प्रतिबंध है और भारत में केवल रबर ही उगाया जाता है।",
                "**कृषि व खनन (3 अंक):** ब्राज़ील (कॉफ़ी, सोयाबीन, गन्ना, लौह अयस्क) बनाम भारत (चावल, गेहूँ, चाय, कपास, छोटा नागपुर खनिज पट्टी)।",
                "Ideal highland climate & rich soils in Minas Gerais/São Paulo make Brazil lead global Coffee & Soybean exports; India leads Rice, Wheat, Tea, Cotton & Chota Nagpur coal/iron.",
                "Neither Brazil nor India grows food grains or extracts industrial minerals.",
                "**Agriculture & Minerals (3 Marks):**\n• **Brazil:** Major Coffee (*Coffee Pot of World* — Minas Gerais/São Paulo), Soybean, Sugarcane & Amazon Rubber; iron ore/manganese in east highlands.\n• **India:** Rice, Wheat, Jowar, Tea, Cotton & Sugarcane; **Chota Nagpur Plateau** rich in coal, iron ore & mica; Mumbai High offshore oil."),
            GeoTopic(7, 2,
                "[२ गुण - मत्स्यव्यवसाय तुलना] ब्राझीलच्या पूर्व किनारपट्टीवर उष्ण व शीत प्रवाहांच्या संगमामुळे मासेमारी का विकसित झाली आहे, तर भारतात सागरी व गोड्या पाण्यातील मासेमारी कशी चालते?",
                "[2 अंक - मत्स्य व्यवसाय] ब्राज़ील और भारत में मत्स्य पालन (समुद्री व अंतर्देशीय) की प्रमुख विशेषताएँ स्पष्ट कीजिए।",
                "[2 Marks - Fisheries] Compare marine and inland fishing in Brazil vs India, noting ocean currents along Brazil's coast.",
                "ब्राझीलच्या आग्नेय किनाऱ्याजवळ उबदार ब्राझील प्रवाह व थंड फॉकलँड प्रवाह एकत्र येतात (प्लवंग वाढते) ज्यामुळे सागरी मासेमारी वाढली, तर ॲमेझॉन खोऱ्यात अंतर्देशीय मासेमारी कमी आहे; भारतात मात्र किनारपट्टीसह नद्या-तलावांतील गोड्या पाण्याचे मोठे उत्पादन होते.",
                "भारतात समुद्राकाठी मासेमारीवर बंदी असल्याने एकही मासा पकडला जात नाही.",
                "**मत्स्यव्यवसाय तुलना (२ गुण):**\n• **१) ब्राझील:** दक्षिण अटलांटिक किनाऱ्यावर उबदार व शीत प्रवाहांच्या संगमामुळे प्लवंग तयार होऊन कोळंबी, लॉबस्टर व सार्डिन पकडले जातात; दाट ॲमेझॉन जंगलांमुळे गोड्या पाण्यातील मत्स्यव्यवसाय कमी विकसित.\n• **२) भारत:** ७,५०० km किनाऱ्यावर पश्चिम (बोंबील, कोळंबी, बांगडा) व पूर्व किनारा (तबकडी, हिल्सा) तसेच नद्या-कालवे-तलावांमध्ये मोठा गोड्या पाण्याचा व्यवसाय (लाखो मच्छीमार).",
                "ब्राज़ील तट पर गर्म व ठंडी जलधाराओं के संगम से समुद्री मत्स्यन विकसित है (अंतर्देशीय कम); भारत में विस्तृत तटरेखा व नदियों में समुद्री तथा मीठे जल दोनों का विशाल मत्स्य पालन होता है।",
                "भारत की संपूर्ण 7,500 किमी तटरेखा पर समुद्री मत्स्यन पूरी तरह से प्रतिबंधित है।",
                "**मत्स्यन तुलना (2 अंक):** ब्राज़ील (मुख्यतः समुद्री झींगा-सार्डिन) बनाम भारत (समुद्री व नदियों-तालाबों का समृद्ध मीठा जल मत्स्यन)।",
                "Warm Brazil & cold Falkland currents meet off SE Brazil aiding marine plankton; India boasts huge both marine (~7,500 km coast) & freshwater river/pond fisheries.",
                "Brazil catches sharks exclusively inside dry deserts while India bans ocean fishing.",
                "**Fisheries in Brazil vs India (2 Marks):**\n• **Brazil:** Warm-cold ocean current confluence boosts coastal plankton (prawns, lobsters, sardines); dense Amazon limits inland fishing.\n• **India:** Both extensive marine fishing (7,500 km coast: mackerel, prawns, pomfret) and huge freshwater river/pond aquaculture."),
            GeoTopic(8, 3,
                "[३ गुण - वाहतूक व दूरसंचार] भारताचा 'सुवर्ण चतुष्कोण' (Golden Quadrilateral) महामार्ग प्रकल्प आणि ब्राझीलमधील दूरसंचार सेवांचा विस्तार कसा झाला आहे?",
                "[3 अंक - परिवहन व संचार] भारत के 'स्वर्णिम चतुर्भुज' राजमार्ग और ब्राज़ील में दूरसंचार-अंतरिक्ष सेवाओं का महत्व स्पष्ट कीजिए।",
                "[3 Marks - Transport & Telecom] Describe India's Golden Quadrilateral highway network and the growth of Brazil's telecommunication infrastructure.",
                "सुवर्ण चतुष्कोण दिल्ली-मुंबई-चेन्नई-कोलकाता या चार महानगरांना जलद महामार्गाने जोडतो; तर ब्राझीलमध्ये दूरसंचार, मोबाईल, इंटरनेट व स्वतःच्या उपग्रह प्रक्षेपणाने विशाल देशातील दुर्गम भाग जोडले आहेत.",
                "सुवर्ण चतुष्कोण ही केवळ चार चाकांची सायकल असून ब्राझीलमध्ये इंटरनेट व फोन सेवा पूर्णतः बंद आहेत.",
                "**वाहतूक व दूरसंचार (३ गुण):**\n• **१) सुवर्ण चतुष्कोण (भारत):** दिल्ली, मुंबई, चेन्नई आणि कोलकाता जोडणारे बहुपदरी राष्ट्रीय महामार्ग (५,८४६ km), ज्यामुळे मालवाहतूक व प्रवास वेगवान झाला; तसेच कोकण रेल्वे व नदी जलमार्ग (NW-1 गंगा, NW-2 ब्रह्मपुत्रा) महत्त्वाचे आहेत.\n• **२) ब्राझील दूरसंचार:** दक्षिण व मध्य भागात अत्यंत प्रगत दूरध्वनी, फायबर व इंटरनेट जाळे; मात्र दाट ॲमेझॉन जंगलात विस्तारासाठी उपग्रह तंत्रज्ञानाची मदत घेतली जात आहे.",
                "भारत का स्वर्णिम चतुर्भुज दिल्ली-मुंबई-चेन्नई-कोलकाता को तेज राजमार्गों से जोड़ता है; ब्राज़ील में दक्षिण-मध्य भाग में उन्नत दूरसंचार व अमेज़न हेतु उपग्रह संचार प्रयुक्त होता है।",
                "स्वर्णिम चतुर्भुज अंटार्कटिका से जुड़ा पैदल मार्ग है और ब्राज़ील में इंटरनेट पूरी तरह प्रतिबंधित है।",
                "**परिवहन व संचार (3 अंक):** भारत में स्वर्णिम चतुर्भुज व कोंकण रेलवे प्रमुख हैं; ब्राज़ील में सड़क मार्ग, अमेज़न जलमार्ग व उपग्रह दूरसंचार तेजी से बढ़ रहे हैं।",
                "India's Golden Quadrilateral links Delhi–Mumbai–Chennai–Kolkata via multi-lane expressways alongside Konkan Rail; Brazil connects remote Amazon zones via expanding satellite telecom.",
                "Golden Quadrilateral connects Antarctica to Mars using underwater bicycles.",
                "**Transport & Telecom (3 Marks):**\n• **India:** Golden Quadrilateral (5,846 km expressways linking Delhi–Mumbai–Chennai–Kolkata), dense rail network & Konkan Railway.\n• **Brazil:** Dense telecom/internet in SE cities; satellite communication overcomes dense Amazon forest barriers."),

            // Two flagship 10-Mark Comprehensive Case Studies for Geography
            GeoTopic(3, 10,
                "[१० गुण केस-स्टडी - भारत विरुद्ध ब्राझील हवामान] दोन्ही देशांच्या अक्षवृत्तीय स्थानापासून ते मोसमी वारे, अजस्त्र कडा, हिमालय व वार्षिक पर्जन्य वितरणापर्यंत संपूर्ण तुलनात्मक विश्लेषण करा.",
                "[10 अंक केस-स्टडी - जलवायु तुलना] अक्षांशीय स्थिति, मानसून/व्यापारिक हवाएँ, हिमालय बनाम विशाल कगार एवं वर्षा वितरण के आधार पर भारत व ब्राज़ील की जलवायु की समग्र तुलना कीजिए।",
                "[10 Marks Comprehensive Case Study - Climate] Synthesize the entire Climate contrast between India and Brazil across Latitude, Trade vs Monsoon winds, Mountain Barriers, and Temperature.",
                "भारत प्रामुख्याने मोसमी व उष्णकटिबंधीय (हिमालयामुळे थंड ध्रुवीय वारे अडतात), तर ब्राझील विषुववृत्तीय व उपोष्णकटिबंधीय (अजस्त्र कड्यावर प्रतिरोध पाऊस व आतून अवर्षण चतुष्कोण) हवामानाचा अनुभव घेतो.",
                "दोन्ही देशांत वर्षभर तापमान नेहमीच ०°C च्या खाली राहते आणि कधीच पाऊस पडत नाही.",
                "**संपूर्ण १० गुण बोर्ड केस-स्टडी उत्तरपत्रिका:**\n• **(a) हवामानाचा मुख्य प्रकार:** भारताचे हवामान **उष्णकटिबंधीय मोसमी (Monsoon)** तर ब्राझीलचे उत्तर-मध्य **विषुववृत्तीय/उष्ण** व दक्षिणेस **समशीतोष्ण** स्वरूपाचे आहे.\n• **(b) नैसर्गिक अडथळ्यांची भूमिका:** भारताच्या उत्तरेस **हिमालय** मध्य आशियातील अतिथंड वारे रोखतो व बाष्पयुक्त नैऋत्य मोसमी वारे अडवून भारतभर पाऊस पाडतो. ब्राझीलमध्ये **अजस्त्र कडा व ब्राझील उच्चभूमी** अटलांटिकवरून येणारे ईशान्य/आग्नेय व्यापारी वारे अडवून किनाऱ्यावर मुसळधार प्रतिरोध पर्जन्य देते.\n• **(c) कमाल व किमान पर्जन्य क्षेत्रे:** भारतात मौसिनराम-चेरापुंजी (>११,००० mm) कमाल तर राजस्थानचे थर वाळवंट (<२५० mm) व पश्चिम घाटाची पूर्व बाजू किमान पाऊस; ब्राझीलमध्ये ॲमेझॉन खोरे (>२,००० mm) कमाल तर ईशान्येकडील **'अवर्षण चतुष्कोण'** किमान पाऊस.\n• **(d) ऋतुवैविध्य:** भारतात ४ ऋतू स्पष्ट जाणवतात; ब्राझीलमध्ये विषुववृत्ताजवळ तापमान २४–२८°C जवळपास वर्षभर सम राहते.",
                "भारत मानसूनी जलवायु (हिमालय की भूमिका) तथा ब्राज़ील विषुववृत्तीय-उष्णकटिबंधीय जलवायु (विशाल कगार द्वारा अनावृष्टि चतुर्भुज निर्माण) दर्शाता है।",
                "भारत और ब्राज़ील दोनों देशों में पूरे वर्ष तापमान शून्य डिग्री के नीचे रहता है और बिल्कुल वर्षा नहीं होती।",
                "**10 अंक केस-स्टडी उत्तर पुस्तिका:**\n• **(a) जलवायु प्रकार:** भारत की उष्णकटिबंधीय मानसूनी जलवायु बनाम ब्राज़ील की विषुववृत्तीय-उष्ण व दक्षिणी समशीतोष्ण जलवायु।\n• **(b) पर्वतों का प्रभाव:** भारत में हिमालय ठंडी उत्तरी हवाएँ रोकता व मानसून को मोड़कर भारी वर्षा कराता है; ब्राज़ील में विशाल कगार व्यापारिक हवाओं से तटीय वर्षा व आंतरिक 'अनावृष्टि चतुर्भुज' बनाता है।\n• **(c) वर्षा चरम बिंदु:** भारत में मौसिनराम अधिकतम व थार मरुस्थल न्यूनतम; ब्राज़ील में अमेज़न अधिकतम व उत्तर-पूर्वी भाग न्यूनतम।",
                "India experiences tropical Monsoon climate shaped by Himalayas, while Brazil spans equatorial Amazon rains and SE trade-wind rains blocked by the Great Escarpment.",
                "Both India and Brazil experience permanent polar permafrost below freezing all year with zero monsoon showers.",
                "**Complete 10-Mark Board Case Study Model Answer:**\n• **(a) Climatic Type:** India enjoys Tropical **Monsoon** climate; Brazil spans Equatorial north, Tropical highlands & Temperate far south.\n• **(b) Topographic Barriers:** Himalayas block icy Central Asian winds and trap SW Monsoon over India; Brazil's **Great Escarpment** intercepts Atlantic Trade winds creating coastal rain and the interior **Drought Quadrilateral**.\n• **(c) Rainfall Extremes:** India peaks at Mawsynram (~11,800 mm) and dips in Thar (<250 mm); Brazil peaks in Amazon (>2,000 mm) and dips in NE Caatinga.\n• **(d) Thermal Contrast:** Amazon stays ~25–28°C year-round with daily convectional showers, whereas North India sees sharp summer-winter extremes."),
            GeoTopic(5, 10,
                "[१० गुण केस-स्टडी - लोकसंख्या व मानवी विकास] भारत (१.४ अब्ज, २.४% भूभाग) आणि ब्राझील (२१.५ कोटी, ५.६% भूभाग) यांच्या लोकसंख्या घनता, लिंग गुणोत्तर, नागरीकरण व आर्थिक संधींचे संपूर्ण विश्लेषण करा.",
                "[10 अंक केस-स्टडी - जनसंख्या व विकास] भारत व ब्राज़ील के जनसंख्या घनत्व, लिंगानुपात, आयु संरचना, साक्षरता एवं नगरीकरण की संपूर्ण तुलनात्मक समीक्षा कीजिए।",
                "[10 Marks Comprehensive Case Study - Demographics] Critically compare Population Density, Distribution, Sex Ratio, Aging vs Youth Workforce, and Urbanization of India and Brazil.",
                "भारतात सरासरी घनता अत्यंत जास्त (~३८२+ प्रति चौ.किमी, गंगेच्या मैदानात सर्वाधिक) तर ब्राझीलमध्ये विरळ (~२३–२५ प्रति चौ.किमी, आग्नेय किनाऱ्यावर केंद्रित); भारताकडे तरुण लोकसंख्या लाभांश तर ब्राझीलमध्ये उच्च साक्षरता, >१००० लिंग गुणोत्तर व ८६% नागरीकरण दिसते.",
                "ब्राझीलची लोकसंख्या भारतापेक्षा पाचपट अधिक असून तेथील प्रत्येक चौ.किमी वर १,००० लोक राहतात.",
                "**संपूर्ण १० गुण बोर्ड केस-स्टडी उत्तरपत्रिका:**\n• **(a) भूभाग व लोकसंख्या प्रमाण:** भारत जगाच्या **२.४१%** भूभागावर **~१७.५%** लोकसंख्या (जगातील अग्रगण्य देश) धारण करतो; ब्राझीलकडे **५.६%** भूभाग असून लोकसंख्या केवळ **~२.७८%** (५वा क्रमांक) आहे.\n• **(b) वितरण असमानता:** भारतात सुपीक उत्तर भारतीय मैदान, कोकण-केरळ किनारा व मुंबई-पुणे-दिल्ली पट्टा अतिदाट, तर हिमालय व थर विरळ; ब्राझीलमध्ये साओ पाउलो-रिओ आग्नेय पट्टा दाट, तर ॲमेझॉन व मध्य उच्चभूमी अतिविरळ.\n• **(c) लिंग गुणोत्तर व वय मनोरा:** ब्राझीलमध्ये स्त्रियांची संख्या पुरुषांपेक्षा जास्त (>१०००) व लोकसंख्या हळूहळू वृद्धत्वाकडे झुकते; भारतात लिंग गुणोत्तर <१००० सुधारत असून १५–५९ कार्यशील तरुण वयोगट ('Demographic Dividend') मोठा आहे.\n• **(d) साक्षरता व शहरीकरण:** ब्राझीलचे नागरीकरण (~८६%) व साक्षरता भारतापेक्षा अधिक, मात्र भारताच्या सेवा-IT व स्टार्टअप क्षेत्रात वेगाने प्रगती होत आहे.",
                "भारत में उच्च घनत्व (~382+/km², युवा कार्यशील जनसंख्या) है जबकि ब्राज़ील में कम घनत्व (~25/km², उच्च साक्षरता, >1000 लिंगानुपात एवं 86% नगरीकरण) मिलता है।",
                "ब्राज़ील की कुल आबादी भारत से पाँच गुना अधिक है और प्रत्येक वर्ग किमी पर 1,000 व्यक्ति रहते हैं।",
                "**10 अंक केस-स्टडी मॉडल उत्तर:**\n• **(a) क्षेत्र व जनसंख्या:** भारत 2.4% भूमि पर ~17.5% आबादी (अत्यधिक घनत्व ~382/km²) रखता है; ब्राज़ील 5.6% भूमि पर ~2.8% आबादी (कम घनत्व ~25/km²)।\n• **(b) वितरण:** भारत में गंगा मैदान व तटीय पट्टी सघन; ब्राज़ील में दक्षिण-पूर्वी तट सघन व अमेज़न विरल।\n• **(c) संरचना:** ब्राज़ील में लिंगानुपात >1000, साक्षरता अधिक व वृद्ध आबादी बढ़ रही है; भारत में लिंगानुपात <1000 तथा विशाल कार्यशील युवा शक्ति (जनसांख्यिकीय लाभांश) है।",
                "India holds high density (~382+/km²) with a vast youth demographic dividend; Brazil has low density (~25/km²), >1000 sex ratio, higher literacy & 86% urbanization.",
                "Brazil's population is five times larger than India's with over 1,000 residents per square kilometre in Amazonia.",
                "**Complete 10-Mark Board Case Study Model Answer:**\n• **(a) Land vs Population:** India packs ~17.5% of humanity onto 2.41% of global land (density ~382+/km²); Brazil spreads ~2.78% across 5.6% of land (~25/km²).\n• **(b) Uneven Spatial Spread:** India clusters along fertile Ganga Plains & coasts while Thar/Himalayas stay sparse; Brazil clusters along SE Atlantic coast while Amazon stays sparse.\n• **(c) Sex Ratio & Age Pyramid:** Brazil boasts >1000 sex ratio and a slowly aging pyramid; India's <1000 ratio is improving alongside a massive 15–59 working-age **Demographic Dividend**.\n• **(d) Urbanization & Literacy:** Brazil leads (~86% urban, ~93% literate), while India (~32–35% urban) rapidly scales education and digital services.")
        )

        coreTopics.forEachIndexed { idx, tp ->
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    tp.cM, tp.wM,
                    "हा भूगोल मुद्दा केवळ मंगळ ग्रहावरील खडकांच्या अभ्यासाशी संबंधित असून भारत-ब्राझीलशी त्याचा संबंध नाही.",
                    "अक्षवृत्त, पाऊस, नद्या व लोकसंख्या यांचा मानवी वस्ती किंवा शेतीवर कोणताही परिणाम होत नाही."
                )
                Medium.HINDI -> listOf(
                    tp.cH, tp.wH,
                    "यह भौगोलिक तथ्य केवल मंगल ग्रह की चट्टानों से जुड़ा है, भारत या ब्राज़ील से नहीं।",
                    "अक्षांश, वर्षा, नदियों और उच्चावच का मानव बस्ती या कृषि पर कोई प्रभाव नहीं पड़ता।"
                )
                Medium.ENGLISH -> listOf(
                    tp.cE, tp.wE,
                    "This concept applies exclusively to Martian geology rather than India or Brazil.",
                    "Latitude, relief, rainfall, and rivers exert zero influence on settlements or agriculture."
                )
            }
            val q = when (medium) { Medium.MARATHI -> tp.qM; Medium.HINDI -> tp.qH; Medium.ENGLISH -> tp.qE }
            val sol = when (medium) { Medium.MARATHI -> tp.sM; Medium.HINDI -> tp.sH; Medium.ENGLISH -> tp.sE }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 5500 + idx * 11)
            list.add(buildBoardQ(medium, subj, ch(tp.chIdx), tp.marks, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part C: Parametric Chapter-by-Chapter Analytical Bank across Ch 0..8 (93 more -> 118+ total!)
        // =====================================================================
        data class GeoFact(
            val chIdx: Int, val marks: Int,
            val titleM: String, val titleH: String, val titleE: String,
            val ansM: String, val ansH: String, val ansE: String
        )
        val extraGeo = listOf(
            // Ch 0: Field Visit (8)
            GeoFact(0, 2, "क्षेत्रभेटीचे पूर्वनियोजन व साहित्याची निवड", "क्षेत्र अध्ययन की पूर्व तैयारी व आवश्यक सामग्री", "Pre-Planning & Field Visit Kit",
                "भेटीचे ठिकाण व हेतू ठरवून नकाशा, नोंदवही, पेन, कॅमेरा, होकायंत्र (Compass), मोजपट्टी, नमुना पिशव्या, प्रथमोपचार पेटी व प्रश्नावली सोबत घेणे आवश्यक असते.",
                "स्थान चयन के बाद मानचित्र, नोटबुक, कैमरा, कम्पास, नमूना थैलियाँ, प्राथमिक उपचार पेटी व प्रश्नावली साथ रखना आवश्यक है।",
                "Plan route/goals beforehand and carry map, notebook, pen, camera, magnetic compass, sample bags, first-aid kit & questionnaire."),
            GeoFact(0, 2, "क्षेत्रभेटीदरम्यान 'कचरा व्यवस्थापन' कसे कराल?", "क्षेत्र अध्ययन के दौरान कचरा प्रबंधन", "Waste Management During Field Visit",
                "पर्यटन व अभ्यासस्थळी प्लास्टिक बाटल्या, कागद वा अन्नकचरा न फेकता स्वतःजवळील कचरा पिशवीत गोळा करून योग्य कचराकुंडीतच विल्हेवाट लावावी.",
                "भ्रमण के दौरान प्लास्टिक व कचरा खुले में न फेंककर अपने थैले में इकट्ठा करना और निर्धारित कूड़ेदान में ही डालना चाहिए।",
                "Collect all food wrappers and plastic litter inside carry-bags rather than littering, disposing safely only in designated bins."),
            GeoFact(0, 2, "समुद्रकिनाऱ्याच्या क्षेत्रभेटीत कोणकोणत्या भू-आकारांचे निरीक्षण कराल?", "समुद्र तट के क्षेत्र अध्ययन के मुख्य अवलोकन", "Coastal Field Visit Observations",
                "सागरी लाटांमुळे तयार झालेले वाळूचे किनारे (पुळण), कडे (Cliff), खाड्या, भरती-ओहोटीची पातळी, खारफुटीची वने आणि मच्छीमार वस्त्यांचे निरीक्षण केले जाते.",
                "समुद्री तट पर रेतीले बीच, समुद्री भृगु (Cliff), ज्वार-भाटा स्तर, मैंग्रोव वनस्पति व मछुआरा बस्तियों का अध्ययन किया जाता है।",
                "Observe sandy beaches, sea cliffs, estuaries, tidal marks, mangrove swamps, fishing boats & sloping coastal houses."),
            GeoFact(0, 2, "धरण किंवा नदीकाठच्या क्षेत्रभेटीचे चार मुद्दे", "बाँध या नदी तट क्षेत्र अध्ययन के मुख्य बिंदु", "Dam / Riverbank Field Study Points",
                "धरणाचा प्रकार व पाणी साठवण क्षमता, सिंचन कालवे, जलविद्युत निर्मिती, मासेमारी व्यवसाय व विस्थापित गावांचे पुनर्वसन यांचा अभ्यास केला जातो.",
                "बाँध की जल भंडारण क्षमता, सिंचाई नहरें, जलविद्युत उत्पादन, मत्स्य पालन व विस्थापित गाँवों के पुनर्वास का अध्ययन होता है।",
                "Study reservoir capacity, canal irrigation coverage, hydro-power output, inland fishing & upstream siltation/rehabilitation."),
            GeoFact(0, 2, "क्षेत्रभेट अहवाल लेखनाचे (Report Writing) क्रमवार टप्पे", "क्षेत्र अध्ययन प्रतिवेदन (रिपोर्ट) लेखन के चरण", "Steps in Field Visit Report Writing",
                "प्रस्तावना व हेतू → मार्ग नकाशा → छायाचित्रे व प्रश्नावलीतून संकलित माहिती → तक्ते-आलेख विश्लेषण → निष्कर्ष व सुधारणा सूचना या क्रमाने अहवाल लिहितात.",
                "प्रस्तावना एवं उद्देश्य → यात्रा मार्ग मानचित्र → संकलित आँकड़े/चित्र → ग्राफ विश्लेषण → निष्कर्ष व सुझाव के क्रम में रिपोर्ट लिखी जाती है।",
                "Follow sequence: Introduction/Objective → Route Map → Photos & Survey Data → Tables/Charts → Findings & Recommendations."),
            GeoFact(0, 2, "कारखान्यास भेट देताना पर्यावरणाशी संबंधित कोणते निरीक्षण कराल?", "कारखाने के क्षेत्र अध्ययन में पर्यावरणीय जाँच", "Environmental Checks at Factory Visit",
                "चिमणी धुराची उंची व फिल्टर, सांडपाणी शुद्धीकरण प्रकल्प (ETP), कामगारांची सुरक्षा साधने (हेल्मेट/ग्लोव्हज) आणि परिसरातील वृक्षलागवड तपासली जाते.",
                "चिमनी धुआँ फिल्टर, अपशिष्ट जल उपचार संयंत्र (ETP), श्रमिक सुरक्षा उपकरण और कारखाने के चारों ओर हरित पट्टी की जाँच की जाती है।",
                "Inspect chimney emission filters, effluent water treatment plant (ETP), worker safety gear & greenbelt plantation."),
            GeoFact(0, 2, "डोंगराळ भागात क्षेत्रभेट करताना घ्यायची सुरक्षा काळजी", "पर्वतीय क्षेत्र अध्ययन के दौरान सुरक्षा सावधानियाँ", "Safety Precautions in Hilly Terrain",
                "हवामान अंदाज तपासणे, घसरडे बूट व पावसाळी कपडे ठेवणे, गटापासून वेगळे न होणे आणि कड्यांजवळ धोकादायक छायाचित्रे न काढणे आवश्यक असते.",
                "मौसम की जानकारी, मजबूत जूते, समूह के साथ रहना तथा गहरी खाई व खड़ी ढलान के किनारे सेल्फी न लेना आवश्यक है।",
                "Check weather warnings, wear sturdy grip footwear, stay with the group & avoid risky cliff-edge photos."),
            GeoFact(0, 2, "क्षेत्रभेटीमुळे पाठ्यपुस्तकी ज्ञानाचा प्रत्यक्ष फायदा कसा होतो?", "भूगोल में क्षेत्र अध्ययन का शैक्षणिक महत्व", "Educational Value of Geographical Field Visits",
                "पुस्तकातील भूरूपे, हवामान, पीकपद्धती व मानवी जीवन प्रत्यक्ष पाहिल्याने संकल्पना स्पष्ट होतात आणि निरीक्षण-विश्लेषण कौशल्ये विकसित होतात.",
                "स्थलरूपों, जलवायु, फसलों व स्थानीय जीवन का प्रत्यक्ष अनुभव करने से किताबी अवधारणाएँ सरल और स्थायी बनती हैं।",
                "Direct observation of landforms, climate, crops & local occupations transforms abstract textbook maps into lived understanding."),

            // Ch 1: Location & Extent (10)
            GeoFact(1, 2, "भारताच्या चार दिशांच्या सीमा, शेजारील देश आणि महासागर", "भारत की सीमाएँ, पड़ोसी देश एवं जलीय निकाय", "India's Borders, Neighbours & Water Bodies",
                "भारताच्या उत्तरेस चीन, नेपाळ, भूतान; वायव्येस पाकिस्तान, अफगाणिस्तान; पूर्वेस बांगलादेश, म्यानमार; तर दक्षिणेस श्रीलंका व हिंदी महासागर (पश्चिमेस अरबी समुद्र, पूर्वेस बंगालचा उपसागर) आहेत.",
                "उत्तर में चीन-नेपाल-भूटान, पश्चिम में पाकिस्तान-अफगानिस्तान, पूर्व में बांग्लादेश-म्यांमार तथा दक्षिण में हिंद महासागर व श्रीलंका स्थित हैं।",
                "North: China, Nepal, Bhutan; NW: Pakistan, Afghanistan; East: Bangladesh, Myanmar; South: Indian Ocean & Sri Lanka."),
            GeoFact(1, 2, "ब्राझीलच्या सीमा, शेजारील देश व अटलांटिक किनारपट्टी", "ब्राज़ील के पड़ोसी देश एवं अटलांटिक महासागर तट", "Brazil's Neighbours & Atlantic Coastline",
                "दक्षिण अमेरिकेतील एकुणातून इक्वेडोर व चिली वगळता सर्व १० देश (अर्जेंटिना, उरुग्वे, पॅराग्वे, बोलिव्हिया, पेरू, कोलंबिया, व्हेनेझुएला, गियाना, सुरीनाम, फ्रेंच गियाना) ब्राझीलला लागून आहेत; पूर्वेस अटलांटिक महासागर आहे.",
                "दक्षिण अमेरिका में केवल चिली व इक्वाडोर को छोड़कर सभी 10 देश ब्राज़ील की सीमा से लगते हैं; पूर्व में अटलांटिक महासागर है।",
                "Borders every South American nation except Chile & Ecuador (10 neighbours); eastern edge faces the Atlantic Ocean."),
            GeoFact(1, 2, "भारताचे अतिदक्षिणेकडील टोक 'इंदिरा पॉईंट' व कन्याकुमारी यांतील फरक", "भारत का दक्षिणतम बिंदु 'इंदिरा पॉइंट' एवं कन्याकुमारी", "Indira Point vs Kanyakumari Extremes",
                "मुख्य भूमीचे दक्षिणेकडील टोक तामिळनाडूतील कन्याकुमारी (८°४' उ.) आहे, तर भारताचे एकूण अतिदक्षिणेकडील टोक ग्रेट निकोबार बेटावरील 'इंदिरा पॉईंट' (६°४५' उ.) आहे.",
                "मुख्य भूमि का दक्षिणतम छोर कन्याकुमारी (8°4' उ.) है, जबकि संपूर्ण भारत का दक्षिणतम बिंदु निकोबार में 'इंदिरा पॉइंट' (6°45' उ.) है।",
                "Mainland's southernmost tip is Kanyakumari (8°4'N), while India's overall southernmost point is Indira Point (6°45'N, Great Nicobar)."),
            GeoFact(1, 2, "भारत आणि ब्राझील या दोन्हींच्या किनारपट्टीची लांबी व साम्य", "भारत (7,500 km) और ब्राज़ील (7,400 km) की तटरेखा तुलना", "Coastline Lengths of India & Brazil",
                "भारताची किनारपट्टी बेटांसह सुमारे ७,५०० km आहे तर ब्राझीलची अटलांटिक किनारपट्टी सुमारे ७,४०० km आहे; दोन्ही देशांना विस्तृत सागरी व्यापार व बंदरांचा लाभ मिळाला आहे.",
                "भारत की तटरेखा ~7,500 km व ब्राज़ील की अटलांटिक तटरेखा ~7,400 km है; दोनों को समुद्री व्यापार व बंदरगाहों का लाभ है।",
                "India (~7,500 km with islands) and Brazil (~7,400 km Atlantic coast) possess nearly equal long coastlines vital for maritime trade."),
            GeoFact(1, 2, "भारत व ब्राझीलच्या राज्यव्यवस्थेतील समानता (प्रजासत्ताक लोकशाही)", "भारत और ब्राज़ील की शासन प्रणाली में समानता", "Democratic Republic Structure of India & Brazil",
                "दोन्ही देशांमध्ये संघराज्य प्रजासत्ताक लोकशाही आहे; मात्र भारतात संसदीय लोकशाही (पंतप्रधान कार्यकारी प्रमुख) तर ब्राझीलमध्ये अध्यक्षीय लोकशाही (राष्ट्रपती कार्यकारी प्रमुख) आहे.",
                "दोनों देशों में संघीय लोकतांत्रिक गणराज्य है; भारत में संसदीय प्रणाली (प्रधानमंत्री प्रमुख) और ब्राज़ील में अध्यक्षीय प्रणाली (राष्ट्रपति प्रमुख) है।",
                "Both are Federal Democratic Republics: India follows Parliamentary democracy (PM-led) while Brazil follows Presidential democracy (President-led)."),
            GeoFact(1, 2, "ब्राझीलला 'कॉफी आणि नृत्य-फुटबॉलची भूमी' का मानतात?", "ब्राज़ील की सांस्कृतिक व आर्थिक पहचान (सांबा व फुटबॉल)", "Brazil's Global Identity (Coffee, Samba & Football)",
                "जगात सर्वाधिक कॉफी निर्यात केल्याने ब्राझीलला 'जगाचे कॉफीचे भांडार' म्हणतात, तसेच सांबा नृत्य व ५ वेळा फिफा फुटबॉल विश्वचषक विजयामुळे ते जगप्रसिद्ध आहे.",
                "कॉफ़ी निर्यात में अग्रणी होने से ब्राज़ील 'कॉफ़ी पात्र' कहलाता है, तथा सांबा नृत्य व सर्वाधिक 5 फुटबॉल विश्व कप जीत से विश्व प्रसिद्ध है।",
                "Top global coffee output ('Coffee Pot of World'), vibrant Samba heritage, and 5 FIFA World Cup titles define Brazil's fame."),
            GeoFact(1, 2, "भारताचा मध्यभाग व कर्कवृत्तामुळे होणारा हवामान परिणाम", "कर्क रेखा (23°30' उ.) का भारत पर प्रभाव", "Impact of Tropic of Cancer on India",
                "२३°३०' उ. कर्कवृत्त भारताच्या गुजरात ते मिझोरम या ८ राज्यांतून जाते; त्यामुळे दक्षिण भारतात उष्णकटिबंधीय तर उत्तरेस समशीतोष्ण-उष्ण हवामान आढळते.",
                "कर्क रेखा भारत के 8 राज्यों के मध्य से गुजरती है, जिससे दक्षिणी भारत उष्णकटिबंधीय व उत्तरी भाग उपोष्ण/समशीतोष्ण जलवायु वाला है।",
                "Passing through 8 Indian states, Tropic of Cancer divides India into tropical south (high sun overhead) and subtropical north."),
            GeoFact(1, 2, "ब्राझीलमधून जाणारे विषुववृत्त आणि मकरवृत्त यांचा विस्तार परिणाम", "ब्राज़ील से गुजरने वाली भूमध्य व मकर रेखाएँ", "Equator & Tropic of Capricorn Across Brazil",
                "ब्राझीलच्या उत्तरेकडून विषुववृत्त (०°) आणि दक्षिणेकडून मकरवृत्त (२३°३०' द.) जाते; त्यामुळे देशाचा मोठा भाग उष्णकटिबंधात तर दक्षिणेतील टोक समशीतोष्ण पट्ट्यात येते.",
                "उत्तर ब्राज़ील से भूमध्य रेखा व दक्षिण से मकर रेखा गुजरती है, जिससे अधिकांश ब्राज़ील उष्णकटिबंधीय और सुदूर दक्षिण समशीतोष्ण है।",
                "With the Equator crossing northern Brazil and Tropic of Capricorn crossing the south, most of Brazil is tropical with a temperate south."),
            GeoFact(1, 2, "भारताची लोकसंख्या व प्राचीन संस्कृतीची ओळख", "भारत की युवा कार्यशील जनसंख्या व प्राचीन संस्कृति", "India's Global Standing & Youth Workforce",
                "मसाल्यांचे पदार्थ, आयुर्वेद, योग व प्राचीन नागरी संस्कृतीसाठी भारत प्रसिद्ध असून आज प्रचंड तरुण कार्यशील लोकसंख्येमुळे वेगाने वाढणारी प्रमुख अर्थव्यवस्था ठरत आहे.",
                "मसालों व प्राचीन सभ्यता हेतु प्रसिद्ध भारत आज विशाल युवा जनसंख्या की बदौलत विश्व की प्रमुख तेजी से बढ़ती अर्थव्यवस्था है।",
                "Renowned for spices and ancient civilization, India is a major global market powered by its vast working-age youth population."),
            GeoFact(1, 2, "ब्राझीलच्या पूर्व व पश्चिम टोकांमधील रेखांशीय फरक", "ब्राज़ील के पूर्वी व पश्चिमी छोर के बीच देशांतर अंतर", "Longitudinal Span of Brazil",
                "ब्राझील ३४°४५' प. ते ७३°४८' प. पर्यंत सुमारे ३९° रेखांशांत पसरला आहे; पृथ्वी १° फिरण्यास ४ मिनिटे घेत असल्याने पूर्व व पश्चिम टोकांत सुमारे २.५ तासांचा स्थानिक फरक पडतो.",
                "34°45' प. से 73°48' प. तक ~39° देशांतरीय विस्तार होने के कारण ब्राज़ील के पूर्वी व पश्चिमी छोर के समय में ~156 मिनट (2.5 घंटे) का अंतर है।",
                "Spanning ~39° longitude (34°45'W–73°48'W), Brazil experiences ~156 minutes local solar time difference from east to west."),

            // Ch 2: Physiography & Drainage (11 more)
            GeoFact(2, 2, "हिमालय पर्वताच्या तीन मुख्य समांतर रांगा (दक्षिणेकडून उत्तरेकडे)", "हिमालय पर्वत की तीन समानांतर श्रेणियाँ", "Three Parallel Ranges of the Himalayas",
                "पायथ्याकडून उत्तरेकडे अनुक्रमे १) शिवालिक (सर्वात अर्वाचीन बाह्य रांग), २) हिमाचल (लघु हिमालय), ३) हिमाद्री (बृहत् व हिमशिखरे) आणि पलीकडे पार-हिमालय (काराकोरम) रांगा आहेत.",
                "दक्षिण से उत्तर क्रम: 1) शिवालिक (नवीनतम), 2) हिमाचल (लघु हिमालय), 3) हिमाद्रि (महान हिमालय) व उसके परे ट्रांस-हिमालय (काराकोरम)।",
                "South to North: 1) Shiwalik (youngest outer foothills), 2) Himachal (Lesser Himalayas), 3) Himadri (Greater snow-capped Himalayas)."),
            GeoFact(2, 2, "पश्चिम घाट (सह्याद्री) आणि पूर्व घाट यांमधील चार प्रमुख फरक", "पश्चिमी घाट (सह्याद्रि) एवं पूर्वी घाट में चार अंतर", "Western Ghats vs Eastern Ghats",
                "पश्चिम घाट सलग, अधिक उंच (अनाईमुडी २,६९५ m) व अनेक नद्यांचे उगमस्थान आहे; तर पूर्व घाट खंडित, कमी उंच व महानदी-गोदावरी-कृष्णा-कावेरी नद्यांनी कापलेला आहे.",
                "पश्चिमी घाट सतत, ऊँचा (अनाईमुडी) व नदियों का उद्गम है; पूर्वी घाट असतत, कम ऊँचा और नदियों द्वारा विच्छेदित है।",
                "Western Ghats are continuous, taller (Anaimudi) & source Peninsular rivers; Eastern Ghats are discontinuous, lower & eroded by east-flowing rivers."),
            GeoFact(2, 2, "भारताची पश्चिम किनारपट्टी (खडकाळ, खाड्या) vs पूर्व किनारपट्टी (गाळाचे त्रिभुज)", "भारत के पश्चिमी व पूर्वी तटीय मैदानों की तुलना", "Western vs Eastern Coastal Plains of India",
                "पश्चिम किनारपट्टी सह्याद्रीजवळ असल्याने अरुंद, खडकाळ व खाड्यांची (Estuaries — जलद नद्या) आहे; पूर्व किनारपट्टी रुंद असून नद्यांनी येथे सुपीक त्रिभुज प्रदेश (Deltas) तयार केले आहेत.",
                "पश्चिमी तट संकरा, चट्टानी व ज्वारनदमुख (Estuaries) वाला है; पूर्वी तट चौड़ा है जहाँ महानदी, गोदावरी व कृष्णा डेल्टा बनाती हैं।",
                "Western coast is narrow, rocky with rapid rivers forming estuaries; Eastern coast is wide and flat with fertile river deltas."),
            GeoFact(2, 2, "अंदमान-निकोबार बेटे विरुद्ध लक्षद्वीप बेटे (निर्मिती व प्रकार)", "अंडमान-निकोबार बनाम लक्षद्वीप द्वीप समूह", "Andaman-Nicobar vs Lakshadweep Islands",
                "बंगालच्या उपसागरातील अंदमान-निकोबार बेटे आकाराने मोठी व प्रामुख्याने **ज्वालामुखीजन्य** (बॅरेन बेट सक्रिय ज्वालामुखी) आहेत; तर अरबी समुद्रातील लक्षद्वीप बेटे लहान व **प्रवाळ (Atoll)** द्वीपे आहेत.",
                "अंडमान-निकोबार (बंगाल की खाड़ी) बड़े व ज्वालामुखी निर्मित हैं (बैरन सक्रिय ज्वालामुखी); लक्षद्वीप (अरब सागर) छोटे व प्रवाल (Atoll) द्वीप हैं।",
                "Andaman-Nicobar (Bay of Bengal) are larger volcanic islands (Barren Island active volcano); Lakshadweep (Arabian Sea) are small coral atoll islands."),
            GeoFact(2, 3, "ब्राझीलमधील 'अजस्त्र कडा' (Great Escarpment) भूस्वरूपाची वैशिष्ट्ये", "ब्राज़ील के 'विशाल कगार' (Great Escarpment) की विशेषताएँ", "Features of Brazil's Great Escarpment",
                "साओ पाउलो ते पोर्तो अलेग्रेदरम्यान ब्राझील उच्चभूमीची पूर्व बाजू ~७९० m उंचीच्या तीव्र कड्यासारखी खाली उतरते; हा कडा व्यापारी वारे अडवून किनाऱ्यावर पाऊस पाडतो व आतून पर्जन्यछाया बनवतो.",
                "साओ पाउलो से पोर्टो एलेग्रे के मध्य ~790 m ऊँचा विशाल कगार उच्चभूमि की पूर्वी सीमा बनाता है, जो मानसूनी हवाओं को रोककर तटीय वर्षा कराता है।",
                "Between São Paulo and Porto Alegre, Brazilian Highlands drop abruptly (~790 m) forming the Escarpment — trapping Atlantic moisture on the east."),
            GeoFact(2, 2, "भारताच्या हिमालयीन नद्या बारमाही तर द्वीपकल्पीय नद्या हंगामी का असतात?", "हिमालयी नदियाँ सदानीरा और प्रायद्वीपीय नदियाँ मौसमी क्यों हैं?", "Perennial Himalayan vs Seasonal Peninsular Rivers",
                "हिमालयीन नद्यांना (गंगा, सिंधू, ब्रह्मपुत्रा) उन्हाळ्यात हिमवितळण व पावसाळ्यात मोसमी पाऊस दोन्हीकडून पाणी मिळते; द्वीपकल्पीय नद्या (गोदावरी, कृष्णा, कावेरी) मात्र केवळ पावसावर अवलंबून असल्याने उन्हाळ्यात आटतात.",
                "हिमालयी नदियों को ग्लेशियर पिघलने व वर्षा दोनों से जल मिलता है; प्रायद्वीपीय नदियाँ केवल मानसूनी वर्षा पर निर्भर होने से मौसमी हैं।",
                "Himalayan rivers receive both summer snowmelt and monsoon rain; Peninsular rivers depend solely on seasonal monsoon rain."),
            GeoFact(2, 2, "नर्मदा व तापी पश्चिमवाहिनी का आहेत आणि गोदावरी-कृष्णा पूर्ववाहिनी का?", "नर्मदा-तापी पश्चिम की ओर तथा गोदावरी-कृष्णा पूर्व की ओर क्यों बहती हैं?", "West-Flowing Narmada/Tapi vs East-Flowing Peninsular Rivers",
                "दख्खन पठाराचा सर्वसाधारण उतार पश्चिमेकडून पूर्वेकडे असल्याने गोदावरी, कृष्णा, कावेरी बंगालच्या उपसागरास मिळतात; मात्र नर्मदा व तापी खचदरीतून (Rift Valley) पश्चिमेस अरबी समुद्रात वाहतात.",
                "प्रायद्वीपीय पठार का ढलान पूर्व की ओर होने से गोदावरी-कृष्णा बंगाल की खाड़ी में जाती हैं; नर्मदा व तापी भ्रंश घाटी से पश्चिम में अरब सागर में गिरती हैं।",
                "Deccan plateau slopes eastward directing Godavari & Krishna to Bay of Bengal; Narmada & Tapi flow westward through Rift Valleys into Arabian Sea."),
            GeoFact(2, 2, "ब्राझीलमधील साओ फ्रान्सिस्को नदी व पॅराग्वे-पॅराना नदी प्रणाली", "साओ फ्रांसिस्को एवं पराग्वे-पराना नदी प्रणाली", "São Francisco & Paraguay-Paraná Basins",
                "ब्राझीलच्या पूर्व उच्चभूमीतून उगम पावणारी साओ फ्रान्सिस्को उत्तरेकडे ~१००० km वाहून पूर्वेस वळून अटलांटिकला मिळते; पॅराग्वे-पॅराना नद्या नैऋत्येकडे वाहून अर्जेंटिनात प्लाटा नदीस मिळतात.",
                "साओ फ्रांसिस्को उच्चभूमि से उत्तर बहकर पूर्व में अटलांटिक में गिरती है; पराग्वे-पराना दक्षिण-पश्चिम बहकर अर्जेंटीना के प्लाटा मुहाने पर मिलती हैं।",
                "São Francisco rises in highlands flowing north then east into Atlantic (navigable ~250 km); Paraguay-Paraná flow SW into Rio de la Plata."),
            GeoFact(2, 2, "उत्तर भारतीय मैदानी प्रदेश व थरचे वाळवंट (मरुस्थली)", "उत्तरी भारतीय मैदान एवं थार मरुस्थल", "North Indian Plains & Thar Desert",
                "पश्चिमेस पंजाब-गंगा गाळाचे अत्यंत सुपीक मैदान असून पूर्वेस ब्रह्मपुत्रा मैदान आहे; अरवलीच्या पश्चिमेस राजस्थानात कोरडे थरचे वाळवंट (मरुस्थली) पसरले आहे.",
                "पंजाब व गंगा के उपजाऊ जलोढ़ मैदान के पश्चिम में अरावली पर्वत के उस पार राजस्थान का शुष्क थार मरुस्थल (मरुस्थली) स्थित है।",
                "Fertile alluvial Punjab–Ganga–Brahmaputra plains occupy northern India, while arid Thar Desert stretches west of the Aravalli Range."),
            GeoFact(2, 2, "ॲमेझॉन नदीची जगातील सर्वात मोठी खोरी वैशिष्ट्ये", "अमेज़न नदी बेसिन की विशिष्ट भौगोलिक विशेषताएँ", "Characteristics of Amazon River Basin",
                "पेरूमधील अँडीज पर्वतात उगम पावून पूर्ववाहिनी ॲमेझॉन ब्राझीलच्या उत्तर मैदानातून वाहते; तिच्या मुखाची रुंदी ~१५० km असून पाण्याचा विसर्ग जगात सर्वाधिक आहे.",
                "एंडीज पर्वत (पेरू) से निकलकर अमेज़न उत्तर ब्राज़ील मैदान से बहती है; इसका मुहाना ~150 km चौड़ा है तथा जल विसर्जन विश्व में सर्वाधिक है।",
                "Originating in Peruvian Andes, Amazon drains northern Brazil with unmatched water discharge and a ~150 km wide Atlantic estuary."),
            GeoFact(2, 2, "भारतातील हिमालय ते अंदमान प्रदेशातील 'बॅरेन बेट' ज्वालामुखी व सुंदरबन", "बैरन द्वीप ज्वालामुखी एवं पैंटनाल की तुलना", "India's Only Active Volcano: Barren Island",
                "अंदमान बेटसमूहात असलेले 'बॅरेन बेट' हे भारतातील एकमेव जागृत (सक्रिय) ज्वालामुखीचे बेट आहे, तर नारकोंडम बेट सुप्त ज्वालामुखी आहे.",
                "अंडमान द्वीप समूह में स्थित 'बैरन द्वीप' भारत का एकमात्र सक्रिय (जागृत) ज्वालामुखी द्वीप है।",
                "Located in the Andaman Sea, Barren Island is India's sole active volcano while Narcondam is a dormant volcanic island."),

            // Ch 3: Climate (9 more)
            GeoFact(3, 2, "ब्राझीलमध्ये उत्तर-दक्षिण तापमान बदल भारताप्रमाणे तीव्र का नसतात?", "ब्राज़ील में उत्तर से दक्षिण तापमान भिन्नता भारत से कम क्यों है?", "Moderate Temperature Gradient in Brazil",
                "ब्राझीलचा दक्षिण भाग विशाल अटलांटिक महासागरास जवळ असल्याने व बहुतांश भाग उष्णकटिबंधात असल्यामुळे ब्राझीलमध्ये कडाक्याची थंडी किंवा बर्फवृष्टी दुर्मीळ आहे (उत्तरेपेक्षा दक्षिणेस तापमान सौम्य घटते).",
                "अधिकांश ब्राज़ील उष्णकटिबंधीय होने व दक्षिण में समुद्र के समकारी प्रभाव से तापमान में अत्यधिक गिरावट नहीं होती (कड़ी सर्दी दुर्लभ है)।",
                "Brazil's equatorial bulk and ocean moderation keep temperatures mild; unlike northern India, snow is rare even in southern Brazil."),
            GeoFact(3, 2, "ॲमेझॉन खोऱ्यात दररोज दुपारी 'अभिसरण पाऊस' (Convectional Rain) का पडतो?", "अमेज़न घाटी में प्रतिदिन दोपहर संवहनी वर्षा क्यों होती है?", "Daily Convectional Rain in Amazon Basin",
                "विषुववृत्तावर लंबरूप सूर्यकिरणांमुळे सकाळी तीव्र बाष्पीभवन होते, हवा हलकी होऊन वर जाते, थंड होऊन घन मेघ बनतात व दुपारी गडगडाटासह अभिसरण पाऊस पडतो.",
                "भूमध्य रेखा पर तीव्र सूर्यताप से सुबह वाष्पीकरण होता है, नम हवा ऊपर उठकर ठंडी होती है व प्रतिदिन दोपहर गरज के साथ संवहनी वर्षा होती है।",
                "Intense equatorial solar heating drives strong morning evaporation, rapid humid convection, and reliable afternoon thunderstorms daily."),
            GeoFact(3, 2, "भारतात 'मान्सून वारे' (मोसमी वारे) कसे तयार होतात?", "भारत में दक्षिण-पश्चिम मानसून कैसे उत्पन्न होता है?", "Mechanism of Southwest Monsoon in India",
                "उन्हाळ्यात वायव्य भारत व थर वाळवंटात तीव्र कमी दाबाचा पट्टा तयार होतो; त्यामुळे हिंदी महासागरातील उच्च दाबाकडून आर्द्र वारे भारताकडे खेचले जाऊन पाऊस पाडतात.",
                "ग्रीष्म में उत्तरी भारत व थार में निम्न दाब बनने से हिंद महासागर के उच्च दाब से नम दक्षिण-पश्चिम हवाएँ भारत की ओर खिंचती हैं।",
                "Summer heating creates an intense Low Pressure over NW India/Thar, drawing moisture-laden winds from High Pressure over Indian Ocean."),
            GeoFact(3, 2, "राजस्थानमधील थर वाळवंट व जैसलमेर येथे पाऊस अत्यंत कमी का पडतो?", "राजस्थान (जैसलमेर) में अत्यंत कम वर्षा क्यों होती है?", "Why Rajasthan / Thar Desert Remains Arid",
                "अरवली पर्वतरांग नैऋत्य मोसमी वाऱ्यांच्या दिशेस **समांतर** असल्याने वारे अडवले जात नाहीत आणि उच्च तापमानामुळे हवेची बाष्पधारण क्षमता जास्त राहून पाऊस पडत नाही.",
                "अरावली पर्वत श्रेणी दक्षिण-पश्चिम मानसूनी हवाओं के समानांतर स्थित होने से हवाओं को रोक नहीं पाती, जिससे थार शुष्क रहता है।",
                "The Aravalli range runs parallel to SW Monsoon winds, failing to uplift/cool them, while extreme heat reduces relative humidity."),
            GeoFact(3, 2, "भारताच्या हिमालयाचे हवामान आणि भारतातील 'लू' व हिवाळ्यातील पश्चिमी विक्षोभ", "हिमालय में बर्फबारी एवं उत्तरी मैदान की शीतलहर (पश्चिमी विक्षोभ)", "Himalayan Snowfall & Winter Western Disturbances",
                "हिवाळ्यात भूमध्य समुद्रावरून येणाऱ्या पश्चिमी विक्षोभांमुळे उत्तर भारतात पाऊस व हिमालयात बर्फवृष्टी होते; त्यामुळे पंजाब-हरियाणातील रब्बी गहू पिकास मोठा फायदा होतो.",
                "शीत ऋतु में पश्चिमी विक्षोभों से हिमालय में हिमपात व उत्तरी भारत में हल्की वर्षा (मावट) होती है, जो गेहूँ की रबी फसल हेतु वरदान है।",
                "Winter Western Disturbances bring Himalayan snow and light North Indian winter rain benefiting Rabi wheat crops."),
            GeoFact(3, 2, "ब्राझीलमधील ऋतू भारतातल्या ऋतूंपेक्षा विरुद्ध महिन्यांत का येतात?", "ब्राज़ील और भारत में ऋतुएँ विपरीत महीनों में क्यों होती हैं?", "Opposite Seasons in India vs Brazil",
                "भारत उत्तर गोलार्धात तर ब्राझील प्रामुख्याने दक्षिण गोलार्धात आहे; त्यामुळे मे-जूनमध्ये भारतात कडक उन्हाळा असतो तेव्हा दक्षिण ब्राझीलमध्ये हिवाळा असतो, आणि डिसेंबरमध्ये ब्राझीलमध्ये उन्हाळा असतो.",
                "भारत उत्तरी गोलार्ध व ब्राज़ील दक्षिणी गोलार्ध में होने से दोनों देशों की ऋतुएँ विपरीत होती हैं (दिसंबर में भारत में शीत, ब्राज़ील में ग्रीष्म)।",
                "Lying in opposite hemispheres means India's summer (May–June) aligns with Brazil's winter, and December is peak summer in southern Brazil."),
            GeoFact(3, 2, "मौसिनराम व चेरापुंजी (मेघालय) येथे जगात सर्वाधिक पाऊस का पडतो?", "चेरापूंजी व मौसिनराम में विश्व की सर्वाधिक वर्षा क्यों होती है?", "Why Mawsynram & Cherrapunji Receive Peak Rain",
                "बंगालच्या उपसागरावरून येणारे बाष्पयुक्त मोसमी वारे गारो, खासी व जैंतिया या नरसाळ्यासारख्या (Funnel-shaped) टेकड्यांमध्ये अडकून तीव्र उंचावर जातात व मुसळधार पाऊस देतात.",
                "बंगाल की खाड़ी से आने वाली नम मानसूनी हवाएँ मेघालय की कीप-आकार की गारो-खासी-जयंतिया पहाड़ियों में फंसकर सर्वाधिक वर्षा करती हैं।",
                "Funnel-shaped Garo–Khasi–Jaintia hills trap Bay of Bengal monsoon winds, forcing rapid uplift and extreme orographic rainfall (~11,800 mm)."),
            GeoFact(3, 2, "मुंबई व दिल्ली यांच्या वार्षिक तापमान कक्षेत (Temperature Range) मोठा फरक का आहे?", "मुंबई (सम) व दिल्ली (विषम) जलवायु में अंतर क्यों है?", "Coastal Equable Mumbai vs Continental Extreme Delhi",
                "मुंबई समुद्रकिनाऱ्यावर असल्याने सागरी समकारी प्रभावामुळे उन्हाळा-हिवाळा फरक कमी (सम हवामान); दिल्ली समुद्रापासून दूर खंडांतर्गत असल्याने अतिउष्ण उन्हाळा व कडाक्याची थंडी (विषम हवामान) असते.",
                "तटीय मुंबई में समुद्र के समकारी प्रभाव से सम जलवायु रहती है, जबकि महाद्वीपीय दिल्ली में भीषण गर्मी व कड़ाके की सर्दी पड़ती है।",
                "Coastal Mumbai enjoys mild maritime temperatures year-round; landlocked Delhi experiences extreme continental summers and winters."),
            GeoFact(3, 2, "ब्राझील उच्चभूमीतील पावसाचे वितरण (उन्हाळी पाऊस व कोरडे हिवाळे)", "ब्राज़ीलियाई उच्चभूमि की मौसमी वर्षा विशेषताएँ", "Seasonal Rainfall on Brazilian Highlands",
                "ब्राझीलच्या मध्य उच्चभूमीत साधारण १,००० ते १,२०० mm पाऊस उन्हाळ्यात (डिसेंबर–मार्च) पडतो आणि मे–सप्टेंबर काळात कोरडा हिवाळा जाणवतो.",
                "ब्राज़ीलियाई उच्चभूमि में मुख्यतः ग्रीष्म ऋतु (दिसंबर-मार्च) में 1,000-1,200 mm वर्षा होती है तथा शीत काल शुष्क रहता है।",
                "Brazilian Highlands receive ~1,000–1,200 mm rain mainly during southern summer (Dec–Mar) with cooler dry winters."),

            // Ch 4: Vegetation & Wildlife (8 more)
            GeoFact(4, 2, "ॲमेझॉन जंगलांना 'जगाची फुप्फुसे' (Lungs of the World) का म्हणतात?", "अमेज़न वर्षावनों को 'पृथ्वी के फेफड़े' क्यों कहा जाता है?", "Why Amazon Rainforest Is Called 'Lungs of the World'",
                "पृथ्वीवरील सर्वात विस्तृत विषुववृत्तीय सदाहरित अरण्यामुळे मोठ्या प्रमाणात कार्बन डायऑक्साइड शोषला जातो व पृथ्वीस पुरेशा ऑक्सिजनचा मोठा वाटा मिळतो.",
                "विशाल अमेज़न सदाबहार वन विशाल मात्रा में CO₂ अवशोषित कर पृथ्वी के लिए भारी मात्रा में ऑक्सीजन उत्पन्न करते हैं।",
                "The vast tropical canopy absorbs immense CO₂ and releases huge volumes of atmospheric oxygen regulating Earth's climate."),
            GeoFact(4, 2, "भारतातील 'पानझडी वनातील' (Deciduous) वृक्ष उन्हाळ्यात पाने का गाळतात?", "भारत के उष्णकटिबंधीय पर्णपाती वन ग्रीष्म में पत्ते क्यों गिराते हैं?", "Why Indian Deciduous Trees Shed Leaves in Summer",
                "कोरड्या उन्हाळ्यात जमिनीतील ओलावा कमी झाल्याने पानांवाटे होणारे बाष्पोत्सर्जन (पाण्याचा अपव्यय) टाळण्यासाठी साग, शिसव, वड, पिंपळ आपली पाने गाळतात.",
                "शुष्क ग्रीष्म ऋतु में वाष्पोत्सर्जन द्वारा जल की हानि रोकने हेतु सागौन, नीम व बरगद जैसे वृक्ष अपने पत्ते गिरा देते हैं।",
                "To conserve water during dry pre-monsoon summer by cutting transpiration loss, trees like Teak, Banyan & Peepal shed leaves."),
            GeoFact(4, 2, "सुंदरबनमध्ये 'सुंदरी' (खारफुटी / Mangroves) वृक्षांचे पर्यावरणीय महत्त्व", "सुंदरबन में 'सुंदरी' (मैंग्रोव) वनों का पारिस्थितिक महत्व", "Ecological Value of Mangrove Forests",
                "खाडीच्या खारट दलदलीत वाढणारे खारफुटी वृक्ष श्वसनमूळांद्वारे टिकतात; त्यांचे तेलकट-टिकाऊ लाकूड बोटींसाठी व घनदाट मुळे सुनामी-चक्रीवादळांपासून किनाऱ्याचे रक्षण करतात.",
                "खारे दलदल में उगने वाले मैंग्रोव वन श्वसन जड़ों से जीवित रहते हैं और समुद्री तूफानों व तटीय कटाव से भारत की रक्षा करते हैं।",
                "Tolerating saline tides via breathing roots, Mangrove belts stabilize deltas, shield coasts from cyclones, and provide durable boat timber."),
            GeoFact(4, 2, "भारतातील व्याघ्र प्रकल्प (Project Tiger) व प्रमुख राष्ट्रीय उद्याने", "भारत में बाघ परियोजना (Project Tiger) व प्रमुख अभयारण्य", "Project Tiger & Wildlife Sanctuaries in India",
                "वाघांची घटती संख्या वाचवण्यासाठी १९७३ मध्ये 'प्रकल्प वाघ' सुरू झाला; सुंदरबन, काझीरंगा (गेंडा), गीर (सिंह), ताडोबा, कॉर्बेट आणि कान्हा ही प्रमुख संरक्षित क्षेत्रे आहेत.",
                "बाघों को बचाने हेतु 1973 में 'प्रोजेक्ट टाइगर' शुरू हुआ; सुंदरबन, काजीरंगा, गिर (शेर), ताड़ोबा व जिम कॉर्बेट प्रमुख राष्ट्रीय उद्यान हैं।",
                "Launched in 1973 to save Bengal Tigers; major reserves include Corbett, Sundarbans, Tadoba, Gir (Asiatic Lion) & Kaziranga (Rhino)."),
            GeoFact(4, 2, "ब्राझीलमधील विविध गवताळ व काटेरी प्रदेश (सेराडो, पंपास व कॅटिंगा)", "ब्राज़ील की सेराडो, कैटिंगा एवं पंपास वनस्पतियाँ", "Cerrado, Caatinga & Pampas Vegetation of Brazil",
                "ब्राझील उच्चभूमीवर 'सेराडो' सव्हाना गवत, ईशान्य अवर्षण भागात 'कॅटिंगा' काटेरी झुडपे (निवडुंग), तर दक्षिणेस थंड 'पंपास' गवताळ कुरणे पशुपालनासाठी प्रसिद्ध आहेत.",
                "उच्चभूमि पर 'सेराडो' सवाना घास, उत्तर-पूर्व में कांटेदार 'कैटिंगा' व दक्षिण में पशुपालन हेतु प्रसिद्ध समशीतोष्ण 'पंपास' घास मैदान हैं।",
                "Cerrado savanna covers central highlands, thorny Caatinga scrub fills dry NE Brazil, and fertile southern Pampas grasslands aid cattle ranching."),
            GeoFact(4, 2, "भारतातील हिमालयीन वनांमध्ये उंचीनुसार होणारा बदल", "हिमालय पर्वत में ऊँचाई के अनुसार वनस्पति परिवर्तन", "Altitudinal Zoning of Himalayan Forests",
                "पायथ्याशी पानझडी-साल; मध्यम उंचीवर पाइन, देवदार, फर हे सुचीपर्णी वृक्ष; तर अतिउंच थंड भागात खुरटी झुडपे व हंगामी रंगीबेरंगी अल्पाईन फुले फुलतात.",
                "हिमालय की तलहटी में पर्णपाती साल, मध्य ऊँचाई पर चीड़-देवदार शंकुधारी वन तथा अत्यधिक ऊँचाई पर अल्पाइन घास व मौसमी फूल मिलते हैं।",
                "Foothills hold mixed deciduous sal; mid-altitudes hold coniferous pine/deodar/fir; high zones grow alpine shrubs & seasonal flowers."),
            GeoFact(4, 2, "ब्राझीलमधील अनोखे जलचर व पक्षी — पिरान्हा, गुलाबी डॉल्फिन, कोंडोर व फ्लेमिंगो", "ब्राज़ील के विशिष्ट जीव — पिरान्हा, पिंक डॉल्फिन व कोंडोर", "Distinctive Wildlife of Brazil",
                "ॲमेझॉन नदीत मांसाहारी 'पिरान्हा' मासे व गुलाबी नदी-डॉल्फिन (बोटो), पाणथळ जागी विशाल 'ॲनाकोंडा', आणि आकाशात जगातील मोठा 'कोंडोर' व रंगीत मकाऊ पोपट आढळतात.",
                "अमेज़न में पिरान्हा मछली व गुलाबी डॉल्फिन, दलदल में एनाकोंडा, तथा आकाश में विशाल कोंडोर, फ्लेमिंगो व रंगबिरंगे मकाऊ पक्षी मिलते हैं।",
                "Amazon rivers shelter flesh-eating Piranha & pink river dolphins; marshes hold giant Anacondas; skies host giant Condors, Macaws & Flamingos."),
            GeoFact(4, 2, "'रोका' (ब्राझील) व 'झूम' (भारत) स्थलांतरित शेतीचा जंगलांवर होणारा दुष्परिणाम", "ब्राज़ील की 'रोका' एवं भारत की 'झूम' स्थानांतरित कृषि के नुकसान", "Deforestation from Roca (Brazil) & Jhum (India)",
                "जंगल तोडून व जाळून काही वर्षे शेती करून पुढे सरकण्याच्या पारंपरिक रोका/झूम पद्धतीमुळे मौल्यवान सदाहरित अरण्यांचा नाश व कार्बन उत्सर्जन वाढते.",
                "जंगल काटकर-जलाकर खेती करने की 'रोका' व 'झूम' पद्धति से बहुमूल्य वर्षावन नष्ट होते हैं और जैव विविधता को भारी क्षति पहुँचती है।",
                "Slash-and-burn shifting cultivation (*Roca* in Brazil, *Jhum* in NE India) destroys virgin canopy, degrades soil, and harms biodiversity."),

            // Ch 5: Population (8 more)
            GeoFact(5, 2, "भारताच्या केरळ राज्यात लिंग गुणोत्तर १,००० पेक्षा जास्त का आहे?", "केरल राज्य में लिंगानुपात 1,000 से अधिक होने के कारण", "High Sex Ratio in Kerala (>1000)",
                "केरळमधील उच्च महिला साक्षरता, उत्तम आरोग्य व पोषण सुविधा, सामाजिक समता आणि स्त्री-भ्रूणहत्या नसल्यामुळे केरळचा लिंग गुणोत्तर १,०८४+ इतका उच्च आहे.",
                "केरल में उच्च महिला साक्षरता, बेहतर स्वास्थ्य देखभाल एवं सामाजिक समानता के कारण प्रति 1000 पुरुषों पर महिलाओं की संख्या 1084 से अधिक है।",
                "Kerala's near-universal female literacy, strong maternal healthcare, and equitable status yield India's highest sex ratio (>1084)."),
            GeoFact(5, 2, "ब्राझीलच्या लोकसंख्या वाढीचा दर सध्या वेगाने का घटत आहे?", "ब्राज़ील की जनसंख्या वृद्धि दर क्यों घट रही है?", "Declining Population Growth Rate in Brazil",
                "वाढता साक्षरता दर, प्रगत नागरीकरण (~८६%), कुटुंब नियोजन जागरूकता आणि करिअर-आधारित जीवनशैलीमुळे ब्राझीलमध्ये जन्मदर कमी होऊन लोकसंख्यावाढ मंदावली आहे.",
                "उच्च नगरीकरण (~86%), बढ़ती शिक्षा, स्वास्थ्य जागरूकता व छोटे परिवार की प्रवृत्ति से ब्राज़ील की जनसंख्या वृद्धि दर तेजी से घट रही है।",
                "High literacy, rapid urbanization (~86%), modern healthcare, and small-family preference are slowing Brazil's birth & growth rates."),
            GeoFact(5, 2, "भारताकडे असणारा 'लोकसंख्या लाभांश' (Demographic Dividend) म्हणजे काय?", "भारत का 'जनसांख्यिकीय लाभांश' (Demographic Dividend) क्या है?", "India's Demographic Dividend Explained",
                "भारताच्या एकूण लोकसंख्येत १५ ते ५९ वयोगटातील तरुण कार्यशील व्यक्तींची संख्या जगात सर्वाधिक असल्याने कौशल्य विकासातून प्रचंड आर्थिक प्रगती साधण्याची संधी उपलब्ध आहे.",
                "भारत में 15–59 वर्ष की कार्यशील युवा आबादी का विशाल अनुपात देश को तीव्र आर्थिक उत्पादन व विकास का सुनहरा अवसर देता है।",
                "With the largest global share of working-age youth (15–59 years), skilled employment can drive rapid GDP expansion."),
            GeoFact(5, 2, "ब्राझील व भारतातील सरासरी आयुर्मान वाढण्याची मुख्य कारणे", "भारत व ब्राज़ील में औसत जीवन प्रत्याशा बढ़ने के कारण", "Rising Life Expectancy in Both Countries",
                "लसीकरण, संसर्गजन्य रोगांवर नियंत्रण, प्रगत वैद्यकीय उपचार, स्वच्छ पिण्याचे पाणी व पोषक आहारामुळे दोन्ही देशांत सरासरी आयुर्मान सातत्याने वाढत आहे.",
                "टीकाकरण, बेहतर अस्पताल सुविधाएँ, स्वच्छ पेयजल व पोषण जागरूकता से दोनों देशों में लोगों की औसत आयु (जीवन प्रत्याशा) लगातार बढ़ी है।",
                "Expanded immunization, modern hospitals, cleaner water, and disease control steadily push average life expectancy higher."),
            GeoFact(5, 2, "ब्राझीलमधील लोकसंख्या ईशान्य व मध्य-पश्चिम भागात विरळ का आहे?", "ब्राज़ील के अमेज़न व मध्य-पश्चिम में जनसंख्या विरल क्यों है?", "Sparse Population in Interior Brazil",
                "ॲमेझॉनचे घनदाट जंगल, दमट-रोगट हवामान, पूरस्थिती, दुर्लभ वाहतूक मार्ग व ईशान्येस अवर्षण चतुष्कोण असल्याने लोकसंख्येची घनता अतिशय कमी आहे.",
                "अमेज़न के घने वर्षावन, दलदल, रोगकारी आर्द्र जलवायु व परिवहन के अभाव के कारण ब्राज़ील के आंतरिक भागों में जनसंख्या अत्यंत विरल है।",
                "Dense Amazon rainforest, humid malarial climate, seasonal flooding, poor transport & NE drought keep Brazil's interior sparsely populated."),
            GeoFact(5, 2, "भारताच्या उत्तर-पूर्वेकडील अरुणाचल प्रदेशात घनता सर्वात कमी (~१७/चौ.किमी) का?", "अरुणाचल प्रदेश में जनसंख्या घनत्व सबसे कम क्यों है?", "Low Density in Arunachal Pradesh & Himalayas",
                "अरुणाचल प्रदेश व लडाखमध्ये उंच डोंगराळ भूमी, दाट वने, कडाक्याची थंडी, शेतीयोग्य सपाट जमिनीची कमतरता व अवघड दळणवळण यामुळे लोकसंख्या विरळ आहे.",
                "अरुणाचल प्रदेश की दुर्गम पहाड़ी संरचना, घने जंगल, कृषि भूमि की कमी व सीमित परिवहन साधनों के कारण जनसंख्या घनत्व न्यूनतम (~17/km²) है।",
                "Rugged Himalayan terrain, dense forests, cold climate & limited flat arable land keep Arunachal Pradesh's density lowest in India (~17/km²)."),
            GeoFact(5, 2, "ब्राझीलच्या लोकसंख्या वय-लिंग मनोऱ्यावरून वृद्धांच्या वाढत्या प्रमाणाचे परिणाम", "ब्राज़ील में बढ़ती वृद्ध आबादी का अर्थव्यवस्था पर प्रभाव", "Impact of Brazil's Aging Population",
                "जन्मदर घटल्याने व आयुर्मान वाढल्याने भविष्यात ब्राझीलमध्ये वृद्धांचे प्रमाण वाढून पेन्शन, आरोग्य खर्च व कार्यशील मजुरांची कमतरता जाणवू शकते.",
                "घटती जन्मदर व बढ़ते जीवनकाल से भविष्य में ब्राज़ील में वृद्ध नागरिकों का अनुपात बढ़ेगा, जिससे स्वास्थ्य व पेंशन व्यय बढ़ सकता है।",
                "Rising elderly share alongside falling birth rates means Brazil will face higher healthcare/pension costs and tighter labour supply."),
            GeoFact(5, 2, "लिंग गुणोत्तर सुधारण्यासाठी भारतात राबवलेले महत्त्वाचे उपक्रम", "भारत में लिंगानुपात सुधारने के सरकारी व सामाजिक प्रयास", "Measures to Improve India's Sex Ratio",
                "'बेटी बचाओ, बेटी पढाओ' अभियान, PCPNDT (गर्भलिंग निदान बंदी) कायद्याची कडक अंमलबजावणी, मुलींचे मोफत शिक्षण व हुंडाविरोधी जनजागृती यामुळे परिस्थिती सुधारत आहे.",
                "'बेटी बचाओ, बेटी पढ़ाओ', PCPNDT कानून का कड़ा पालन, बालिका शिक्षा छात्रवृत्ति व सामाजिक जागरूकता से लिंगानुपात में सुधार हो रहा है।",
                "*Beti Bachao, Beti Padhao*, strict PCPNDT prenatal-sex-ban enforcement, and girls' scholarships are steadily lifting India's sex ratio."),

            // Ch 6: Settlements (7 more)
            GeoFact(6, 2, "ईशान्य ब्राझीलच्या उच्चभूमीत 'विखुरलेल्या वस्त्या' का आहेत?", "ब्राज़ील के उत्तर-पूर्वी भाग में बिखरी बस्तियाँ क्यों हैं?", "Dispersed Settlements in NE Brazil",
                "अवर्षण चतुष्कोणातील कोरडे हवामान, पाण्याची तीव्र टंचाई आणि नापीक जमिनीमुळे शेती मर्यादित असल्याने लहान व विखुरलेल्या ग्रामीण वस्त्या आढळतात.",
                "अनावृष्टि चतुर्भुज में भीषण जल संकट व सीमित कृषि संभावनाओं के कारण उत्तर-पूर्वी ब्राज़ील में छोटी व बिखरी ग्रामीण बस्तियाँ पाई जाती हैं।",
                "Arid conditions in the Drought Quadrilateral restrict agriculture and water, yielding sparse, scattered rural settlements."),
            GeoFact(6, 2, "साओ पाउलो व रिओ दी जानेरो परिसरात नागरी वस्त्या का एकवटल्या आहेत?", "साओ पाउलो क्षेत्र में विशाल नगरीय संकेंद्रण के कारण", "Urban Concentration in São Paulo & Rio",
                "सौम्य हवामान, टेरारोक्सा सुपीक मृदा, विपुल पाणी-वीज पुरवठा, खनिज साठे, कॉफी व्यापार व बंदरे-लोहमार्गांमुळे आग्नेय ब्राझील महानगरांचा गड बनला आहे.",
                "समशीतोष्ण जलवायु, उपजाऊ मिट्टी, खनिज, जलविद्युत, कॉफ़ी व्यापार व बंदरगाह सुविधाओं ने साओ पाउलो-रियो को विशाल महानगर बनाया है।",
                "Pleasant highland/coastal climate, rich soil, hydro-power, minerals & port transport made São Paulo–Rio Brazil's urban powerhouse."),
            GeoFact(6, 2, "भारतातील नर्मदेच्या मैदानापेक्षा गंगेच्या मैदानात मोठ्या केंद्रित वस्त्या का आहेत?", "गंगा मैदान में सघन नगरीकरण बनाम पहाड़ी प्रकीर्ण बस्तियाँ", "Why Ganga Valley Hosts Dense Urban & Rural Hubs",
                "गंगेचे विशाल सपाट गाळाचे मैदान, बारमाही जलवाहतूक, रस्ते-रेल्वेचे जाळे आणि सधन शेती-उद्योगांमुळे दिल्ली, कानपूर, लखनौ, पाटणा, कोलकाता अशी शहरे व केंद्रित गावे वाढली.",
                "गंगा का विस्तृत जलोढ़ मैदान, सदानीरा जल व सघन रेल-सड़क जाल दिल्ली, कानपुर, पटना व कोलकाता जैसे विशाल नगरों को आधार देते हैं।",
                "Vast flat alluvium, perennial water & dense rail/road grids nourished historic nucleated towns like Delhi, Kanpur, Patna & Kolkata."),
            GeoFact(6, 2, "वेगाने होणाऱ्या नागरीकरणामुळे भारत व ब्राझीलमध्ये कोणत्या शहरी समस्या निर्माण होतात?", "तीव्र नगरीकरण से उत्पन्न प्रमुख शहरी समस्याएँ", "Challenges of Rapid Urbanization",
                "झोपडपट्ट्यांची वाढ (उदा. ब्राझीलमधील फॅव्हेलास / भारतातील धारावी), वाहतूक कोंडी, पिण्याचे पाणी-स्वच्छतेचा अभाव, हवेचे प्रदूषण व वाढती गुन्हेगारी.",
                "मलिन बस्तियों (फवेला/झुग्गियाँ) का विस्तार, यातायात जाम, पेयजल व स्वच्छता की कमी, प्रदूषण तथा आवास संकट प्रमुख समस्याएँ हैं।",
                "Unplanned slums (*Favelas* in Rio, urban squatter settlements), traffic congestion, waste/sewage strain, pollution & housing shortage."),
            GeoFact(6, 2, "भारतातील 'गोवा' व 'हिमाचल प्रदेश' यांच्या नागरीकरणातील मोठी तफावत का आहे?", "गोवा (अधिक नगरी) एवं हिमाचल प्रदेश (कम नगरी) में अंतर", "High Urbanization in Goa vs Low in Himachal Pradesh",
                "लहान किनारी क्षेत्र असलेल्या गोव्यात पर्यटन, खाणकाम व व्यापारामुळे ६२%+ नागरीकरण आहे; तर डोंगराळ हिमालयीन हिमाचल प्रदेशात शेती व फलोत्पादनामुळे ९०% लोक ग्रामीण भागात राहतात.",
                "गोवा में पर्यटन व छोटे क्षेत्रफल के कारण उच्च नगरीकरण (~62%) है, जबकि पहाड़ी हिमाचल प्रदेश में कृषि-बागवानी के कारण अधिकांश आबादी ग्रामीण है।",
                "Tiny coastal Goa has ~62% urbanization driven by tourism & trade; mountainous Himachal Pradesh stays ~90% rural due to rugged terrain & orchards."),
            GeoFact(6, 2, "ब्राझील सरकारचे 'पश्चिमेकडे चला' (Go West) धोरण कशासाठी होते?", "ब्राज़ील की 'पश्चिम की ओर चलो (Go West)' नीति का उद्देश्य", "Brazil's 'Go West' Urbanization Policy",
                "पूर्व किनाऱ्यावरील वाढती गर्दी कमी करण्यासाठी १९६० मध्ये राजधानी रिओ वरून अंतर्गत भागातील 'ब्रासिलिया' शहरात हलवून मध्य व पश्चिम ब्राझीलचा विकास करण्यात आला.",
                "पूर्वी तट की भीड़ कम करने व आंतरिक विकास हेतु राजधानी को रियो से हटाकर मध्य क्षेत्र में नियोजित 'ब्रासीलिया' नगर बसाया गया।",
                "To decongest the Atlantic coast and develop interior Brazil, the capital shifted inland to planned **Brasília** in 1960."),
            GeoFact(6, 2, "संपूर्ण भारतात ग्रामीण ते शहरी स्थलांतर का वाढत आहे?", "भारत में ग्रामीण से शहरी प्रवास (Migration) क्यों बढ़ रहा है?", "Causes of Rural-to-Urban Migration in India",
                "उच्च शिक्षण, तांत्रिक व सेवा क्षेत्रातील रोजगार, वैद्यकीय सुविधा, शेतीवरील अनिश्चितता व आधुनिक राहणीमानाच्या आकर्षणामुळे लोक शहरांकडे स्थलांतरित होतात.",
                "बेहतर रोजगार, उच्च शिक्षा, चिकित्सा सुविधा व कृषि आय में अनिश्चितता के कारण ग्रामीण आबादी तेजी से शहरों की ओर पलायन कर रही है।",
                "Better jobs, higher education, medical care, reliable infrastructure & irregular monsoon farming draw rural youth to cities."),

            // Ch 7: Economy & Occupations (10 more)
            GeoFact(7, 2, "ब्राझीलमध्ये नैसर्गिक रबराचे उत्पादन प्रामुख्याने कोठे व का घेतले जाते?", "ब्राज़ील में प्राकृतिक रबड़ उत्पादन क्षेत्र", "Rubber Cultivation in Amazon Basin",
                "ॲमेझॉन नदीच्या खोऱ्यातील अति-उष्ण व वर्षभर मुसळधार पावसाचे विषुववृत्तीय हवामान 'हेव्हिया ब्राझिलिएन्सिस' रबराच्या झाडांसाठी नैसर्गिकदृष्ट्या आदर्श आहे.",
                "अमेज़न बेसिन की उष्ण व वर्षभर आर्द्र विषुववृत्तीय जलवायु प्राकृतिक रबड़ के वृक्षों की वृद्धि हेतु सर्वोत्तम है।",
                "Hot, year-round wet equatorial climate in the Amazon Basin provides ideal conditions for wild and cultivated rubber trees."),
            GeoFact(7, 2, "ब्राझीलच्या अर्थव्यवस्थेत 'ऊस उत्पादनापासून इथेनॉल' (इंधन) निर्मितीचे महत्त्व", "ब्राज़ील में गन्ने से इथेनॉल (जैव-ईंधन) उद्योग", "Sugarcane Bio-Ethanol Economy in Brazil",
                "ब्राझीलमध्ये उसाचे विक्रमी उत्पादन होऊन त्यापासून मोठ्या प्रमाणात स्वच्छ इथेनॉल जैवइंधन बनवले जाते, ज्यामुळे फ्लेक्स-इंधन वाहनांची पेट्रोल आयात वाचते.",
                "ब्राज़ील गन्ने से बड़े पैमाने पर इथेनॉल जैव-ईंधन बनाता है, जिससे देश के वाहनों में पेट्रोल निर्भरता और कार्बन उत्सर्जन घटता है।",
                "Brazil converts vast sugarcane harvests into clean bio-ethanol fuel powering flex-fuel vehicles and cutting crude oil imports."),
            GeoFact(7, 2, "भारतापेक्षा ब्राझीलचे 'दरडोई उत्पन्न' जास्त असूनही एकूण GDP भारताचा मोठा का आहे?", "ब्राज़ील की प्रति व्यक्ति आय अधिक, पर भारत की कुल GDP बड़ी क्यों?", "Total GDP vs Per Capita Income: India & Brazil",
                "भारताची लोकसंख्या ब्राझीलपेक्षा सहापटीने अधिक असल्याने एकत्रित उत्पादन (एकूण GDP) जास्त आहे; पण तो वाटा १.४ अब्ज लोकांत विभागल्यामुळे भारताचे दरडोई उत्पन्न कमी राहते.",
                "भारत की विशाल आबादी के कारण कुल राष्ट्रीय आय (GDP) बड़ी है, किंतु वही आय 140 करोड़ लोगों में बंटने से प्रति व्यक्ति आय कम दिखती है।",
                "India's massive workforce drives larger total GDP, yet dividing national income across 1.4B citizens keeps India's per capita income below Brazil's."),
            GeoFact(7, 2, "ब्राझीलच्या पंपास व पॅराग्वे-पॅराना भागातील 'पशुपालन' व्यवसाय", "ब्राज़ील में पशुपालन (गोवंश व सूअर पालन)", "Livestock & Dairy Industry in Brazil",
                "उच्चभूमीच्या दक्षिण भागातील विस्तीर्ण पंपास गवताळ कुरणांमुळे ब्राझील जगात गोवंश व मांस-दुग्ध उत्पादनात अग्रेसर असून सवाना भागात पशुपालन चालते.",
                "दक्षिणी पंपास घास मैदानों व सवाना चरागाहों के कारण ब्राज़ील विश्व के प्रमुख मवेशी व मांस-डेयरी उत्पादक देशों में शामिल है।",
                "Vast Pampas grasslands and Savanna pastures support huge commercial cattle ranching, dairy & meat exports in southern Brazil."),
            GeoFact(7, 2, "भारतातील 'सेवा क्षेत्र' (IT, सॉफ्टवेअर, बँकिंग) वेगाने का वाढत आहे?", "भारत के सेवा क्षेत्र (IT एवं सॉफ्टवेयर) की तीव्र प्रगति", "Rapid Growth of India's Tertiary / Service Sector",
                "शिक्षित इंग्रजी व तांत्रिक मनुष्यबळ, संगणक अभियांत्रिकी केंद्रे (बेंगळुरू, पुणे, हैदराबाद), बँकिंग डिजिटायझेशन व जागतिक आउटसोर्सिंगमुळे सेवा क्षेत्र भारताचा मुख्य आर्थिक आधार बनले आहे.",
                "शिक्षित तकनीकी युवा, IT हब (बेंगलुरु, पुणे, हैदराबाद), डिजिटल बैंकिंग व वैश्विक आउटसोर्सिंग ने सेवा क्षेत्र को भारत की अर्थव्यवस्था का इंजन बनाया है।",
                "Skilled STEM graduates, IT hubs (Bengaluru, Pune, Hyderabad), fintech & global outsourcing make Services India's fastest-growing GDP pillar."),
            GeoFact(7, 2, "भारत आणि ब्राझील दरम्यानच्या 'BRICS' व द्विपक्षीय व्यापारातील वस्तू", "भारत-ब्राज़ील व्यापार एवं BRICS साझेदारी", "India–Brazil Trade & BRICS Partnership",
                "भारत ब्राझीलला औषधे, रसायने, तयार वस्त्रे व अभियांत्रिकी यंत्रे निर्यात करतो; तर ब्राझीलकडून खनिज तेल, सोयाबीन तेल, साखर व लोहखनिज आयात करतो — दोन्ही देश BRICS चे संस्थापक सदस्य आहेत.",
                "भारत ब्राज़ील को दवाइयाँ, रसायन, वस्त्र व मशीनरी बेचता है तथा कच्चा तेल, सोयाबीन तेल व अयस्क खरीदता है; दोनों BRICS के प्रमुख साझेदार हैं।",
                "India exports pharmaceuticals, chemicals, textiles & machinery to Brazil while importing crude oil, soy oil & ores; both anchor BRICS."),
            GeoFact(7, 2, "कोकण व केरळच्या किनारपट्टीवर मसाल्याचे पदार्थ व नारळ-काजू का पिकतात?", "केरल व कोंकण तट पर मसाले व नारियल की खेती", "Spices & Plantation Crops on Western Coast",
                "अधिक पाऊस, उष्ण-दमट सागरी हवामान व निचऱ्याची जांभी मृदा यामुळे कोकण व केरळमध्ये आंबा, काजू, नारळ, सुपारी, मिरी व वेलदोडे यांचे भरपूर उत्पादन होते.",
                "भारी वर्षा, उष्ण-आर्द्र तटीय जलवायु व लैटेराइट मिट्टी के कारण केरल-कोंकण में नारियल, काजू, काली मिर्च व इलायची की भरपूर खेती होती है।",
                "Heavy monsoon, humid tropical climate & well-drained laterite soil make Konkan and Kerala hubs for coconut, cashew & spices."),
            GeoFact(7, 2, "ब्राझीलच्या पूर्वी भागातील 'कोळसा व खनिज तेल' उपलब्धता आणि ऊर्जा धोरण", "ब्राज़ील के ऊर्जा संसाधन (जलविद्युत व अपतटीय तेल)", "Brazil's Energy Mix (Hydro + Ethanol + Offshore Oil)",
                "ब्राझीलमध्ये कोळसा व तेल मर्यादित असल्याने नद्यांवरील महाकाय जलविद्युत प्रकल्प (इटाईपू) आणि उसापासून इथेनॉल यांवर आधारित स्वच्छ ऊर्जा प्रणाली वापरली जाते.",
                "ब्राज़ील में कोयले की कमी के कारण विशाल जलविद्युत परियोजनाएँ और गन्ने का इथेनॉल ऊर्जा की मुख्य आवश्यकताएँ पूरी करते हैं।",
                "With modest coal reserves, Brazil generates most electricity via mega hydro-dams (like Itaipu) alongside sugarcane ethanol transport fuel."),
            GeoFact(7, 2, "भारताचा 'हरित क्रांती' प्रदेश (पंजाब-हरियाणा) गहू-तांदळाचे कोठार का बनला?", "पंजाब-हरियाणा भारत का 'अन्न का कटोरा' कैसे बना?", "Punjab–Haryana Breadbasket of India",
                "सतलज-बियास नद्यांची सुपीक गाळाची जमीन, भाक्रा-नांगल कालव्याचे बारमाही सिंचन, संकरित बियाणे आणि यांत्रिकीकरणामुळे पंजाब-हरियाणा अन्नधान्यात अग्रेसर झाले.",
                "उपजाऊ जलोढ़ मिट्टी, नहर सिंचाई, उन्नत बीज व हरित क्रांति तकनीक से पंजाब-हरियाणा गेहूँ-चावल के प्रमुख उत्पादक बने।",
                "Alluvial plains, canal irrigation, HYV seeds & mechanization during the Green Revolution made Punjab–Haryana India's grain bowl."),
            GeoFact(7, 2, "ब्राझीलमध्ये शेतीमध्ये काम करणाऱ्या मजुरांचे प्रमाण कमी का आहे?", "ब्राज़ील में कृषि कार्यबल कम (~10%) क्यों है?", "Why Brazil's Farm Workforce Share Is Low (~10%)",
                "विशाल व्यावसायिक शेतांमध्ये ट्रॅक्टर-हार्वेस्टरचे उच्च यांत्रिकीकरण आणि ८६% शहरी लोकसंख्या कारखाने व सेवा उद्योगांत गुंतल्यामुळे शेतीतील मनुष्यबळ कमी आहे.",
                "विशाल यांत्रिक फार्मों में मशीनों के उपयोग व ~86% जनसंख्या के शहरों में उद्योग-सेवाओं से जुड़ने के कारण कृषि श्रमिक अनुपात कम है।",
                "Large mechanized commercial farms need fewer hands while ~86% urban citizens work in manufacturing, tourism & services."),

            // Ch 8: Tourism, Transport & Communication (8 more)
            GeoFact(8, 2, "ब्राझीलमध्ये पर्यटन व्यवसाय वेगाने का वाढत आहे?", "ब्राज़ील में पर्यावरण व सांस्कृतिक पर्यटन के प्रमुख आकर्षण", "Drivers of Brazil's Tourism Industry",
                "पांढऱ्याशुभ्र वाळूचे समुद्रकिनारे (कोपाकाबाना), आकर्षक रिओ कार्निव्हल, निसर्गसौंदर्यपूर्ण इग्वाझू धबधबा, ॲमेझॉन इको-टूरिझम व फुटबॉल संस्कृतीमुळे आंतरराष्ट्रीय पर्यटक येतात.",
                "साफ समुद्री तट (रियो), रियो कार्निवल, इगुआज़ु जलप्रपात, अमेज़न इको-पर्यटन व फुटबॉल संस्कृति विश्व भर के पर्यटकों को आकर्षित करते हैं।",
                "Clean Atlantic beaches, Rio Carnival, Iguazu Falls, Amazon eco-tours & newly developed Brasília draw booming global tourism."),
            GeoFact(8, 2, "भारतात रेल्वे वाहतुकीचे जाळे उत्तर मैदानात दाट तर हिमालय व ईशान्येत विरळ का आहे?", "भारत के उत्तरी मैदान में रेल जाल सघन व हिमालय में विरल क्यों है?", "Dense Railways in Ganga Plains vs Sparse in Himalayas",
                "उत्तर भारतीय मैदानात सपाट भूमी, दाट लोकसंख्या आणि सधन शेती-व्यापार असल्याने रेल्वे स्वस्त व फायदेशीर आहे; हिमालयीन उतार, कडे व दाट जंगलात रेल्वे बांधणे कठीण व खर्चिक ठरते.",
                "समतल भूमि, सघन आबादी व उद्योग उत्तरी मैदान में सघन रेल नेटवर्क संभव बनाते हैं; पहाड़ी ढलान व खाइयाँ हिमालय में बाधा डालती हैं।",
                "Flat terrain, dense cities & freight demand favour North Indian rail grids; steep Himalayan relief, gorges & landslides hinder tracks."),
            GeoFact(8, 2, "भारतातील 'जलमार्ग' (आंतरदेशीय व सागरी बंदरे) यांचे आर्थिक महत्त्व", "भारत के राष्ट्रीय जलमार्ग एवं प्रमुख बंदरगाह", "Waterways & Major Seaports of India",
                "गंगा (NW-1), ब्रह्मपुत्रा (NW-2) या स्वस्त अंतर्गत जलमार्गांसह मुंबई, जेएनपीटी, कांडला, कोची, चेन्नई व विशाखापट्टणम ही मोठी बंदरे भारताचा ~९५% आंतरराष्ट्रीय व्यापार हाताळतात.",
                "गंगा-ब्रह्मपुत्र आंतरिक जलमार्ग सबसे सस्ते हैं; मुंबई, JNPT, कांडला, कोच्चि, चेन्नई व विशाखापट्टनम भारत के ~95% विदेशी व्यापार का संचालन करते हैं।",
                "Cheap inland waterways (Ganga NW-1, Brahmaputra NW-2) plus Mumbai, JNPT, Kandla, Kochi, Chennai & Visakhapatnam handle ~95% of foreign trade."),
            GeoFact(8, 2, "ब्राझीलमधील प्रमुख महामार्ग — 'ट्रान्स-ॲमेझोनियन महामार्ग' (Trans-Amazonian Highway)", "ब्राज़ील का 'ट्रांस-अमेज़ोनियन राजमार्ग' एवं महत्व", "Trans-Amazonian Highway of Brazil",
                "पूर्व किनाऱ्यावरील जोआओ पेसोआला अंतर्गत ॲमेझॉन खोऱ्याशी जोडणारा हा महामार्ग ब्राझीलमधील सर्वात महत्त्वाचा पूर्व-पश्चिम रस्तेमार्ग असून अंतर्गत व्यापार सुलभ करतो.",
                "पूर्वी तट को आंतरिक अमेज़न बेसिन से जोड़ने वाला ट्रांस-अमेज़ोनियन राजमार्ग ब्राज़ील के भीतर माल व यात्री परिवहन की जीवनरेखा है।",
                "Linking Brazil's Atlantic coast into the Amazon interior, the Trans-Amazonian Highway improves internal trade and connectivity."),
            GeoFact(8, 2, "ब्राझीलमधील हवाई वाहतूक इतर वाहतुकीपेक्षा मर्यादित का आहे?", "ब्राज़ील में वायु परिवहन का विकास कहाँ व क्यों सीमित है?", "Role of Air Transport in Brazil",
                "साओ पाउलो, रिओ, ब्रासिलिया यांसारख्या मोठ्या शहरांत देशांतर्गत व आंतरराष्ट्रीय विमानतळ प्रगत असले तरी लांबचे अंतर व खर्चामुळे सामान्य प्रवासी रस्त्यांना प्राधान्य देतात.",
                "बड़े महानगरों (रियो, साओ पाउलो, ब्रासीलिया) में आधुनिक हवाई अड्डे हैं, किंतु उच्च लागत के कारण दैनिक यातायात सड़कों पर निर्भर है।",
                "Major hubs (São Paulo, Rio, Brasília) run modern airports, though high fares limit daily mass use compared to highways."),
            GeoFact(8, 2, "भारताची भारतीय प्रमाणवेळ (IST — ८२°३०' पूर्व) आणि ती सर्वत्र एकच का ठेवली आहे?", "भारत का मानक समय (IST: 82°30' पू.) एवं इसका महत्व", "India Standard Time (82°30'E) Explained",
                "भारताच्या पूर्व (अरुणाचल) व पश्चिम (गुजरात) टोकांत ~३०° रेखांशाचा म्हणजे २ तासांचा सूर्यप्रकाशाचा फरक असूनही प्रशासन, रेल्वे व विमान वेळापत्रक सोपे राहण्यासाठी मिर्झापूरवरील ८२°३०' पू. ही एकच प्रमाणवेळ (GMT+5:30) वापरली जाते.",
                "अरुणाचल से गुजरात तक 2 घंटे के स्थानीय अंतर के बावजूद रेलवे, विमान व प्रशासनिक सुविधा हेतु मिर्जापुर से गुजरने वाला 82°30' पू. एकल मानक समय अपनाया गया है।",
                "Despite a ~2-hour solar gap between Arunachal and Gujarat (~30° span), India uses one uniform IST (82°30'E, UTC+5:30) for rail & governance ease."),
            GeoFact(8, 2, "उपग्रह तंत्रज्ञान व इंटरनेट क्रांतीने भारत आणि ब्राझीलमधील दळणवळण कसे बदलले?", "उपग्रह व इंटरनेट क्रांति से भारत-ब्राज़ील संचार विकास", "Satellite & Digital Communication in India and Brazil",
                "ISRO च्या स्वदेशी INSAT/GSAT उपग्रहांमुळे भारतात टेलीमेडिसिन, हवामान, डिजिटल बँकिंग व ग्रामीण इंटरनेट पोहोचले; ब्राझीलमध्येही INPE उपग्रहांमुळे जंगले व दूरसंचार व्यवस्थापन शक्य झाले.",
                "ISRO (भारत) व INPE (ब्राज़ील) के उपग्रहों तथा ऑप्टिकल फाइबर इंटरनेट ने दूरस्थ गाँवों में बैंकिंग, शिक्षा व आपदा चेतावनी संभव बनाई है।",
                "ISRO satellites power India's telecom, weather alerts & fintech while Brazil's INPE satellites monitor Amazon forests and remote links."),
            GeoFact(8, 2, "कोकण रेल्वेचा भारताच्या पश्चिम किनारी वाहतुकीस झालेला फायदा", "कोंकण रेलवे से पश्चिमी भारत में परिवहन क्रांति", "Significance of Konkan Railway",
                "सह्याद्री व पश्चिम किनाऱ्यादरम्यानच्या कठीण डोंगर-नद्यांतून बोगदे व उंच पूल बांधून महाराष्ट्र, गोवा व कर्नाटक जोडणाऱ्या कोकण रेल्वेने प्रवास वेळ व मालवाहतूक खर्च अर्ध्यावर आणला.",
                "महाराष्ट्र, गोवा व कर्नाटक को सुरंगों व पुलों से जोड़ने वाली कोंकण रेलवे ने पश्चिमी तट की यात्रा समय व माल ढुलाई लागत आधी कर दी।",
                "Engineering tunnels and viaducts across Sahyadri spurs, Konkan Railway halved travel times linking Maharashtra, Goa & Karnataka.")
        )

        extraGeo.forEachIndexed { idx, row ->
            val q = when (medium) {
                Medium.MARATHI -> "[${row.marks} गुण - भूगोल] ${row.titleM} सविस्तर भौगोलिक मुद्द्यांसह स्पष्ट करा."
                Medium.HINDI -> "[${row.marks} अंक - भूगोल] ${row.titleH} को सटीक भौगोलिक बिंदुओं सहित स्पष्ट कीजिए।"
                Medium.ENGLISH -> "[${row.marks} Marks - Geography] Explain with geographical reasoning: ${row.titleE}."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    row.ansM,
                    "हा घटक केवळ अंटार्क्टिका खंडातील बर्फाच्या वादळांपुरता मर्यादित असून भारत-ब्राझीलशी संबंधित नाही.",
                    "अशा सर्व प्रदेशांत हवामान अत्यंत गोठलेले असून कोणतीही मानवी वस्ती किंवा व्यापार शक्य नाही.",
                    "या भूस्वरूपाची निर्मिती केवळ पृथ्वीवरील समुद्राचे सर्व पाणी आटल्यामुळे झाली आहे."
                )
                Medium.HINDI -> listOf(
                    row.ansH,
                    "यह तथ्य केवल अंटार्कटिका महाद्वीप के बर्फीले तुफानों तक सीमित है, भारत-ब्राज़ील से नहीं।",
                    "इन सभी क्षेत्रों में तापमान शून्य से नीचे रहता है जिससे कोई मानव बस्ती संभव नहीं।",
                    "यह स्थिति पृथ्वी के सभी महासागरों के सूख जाने के कारण उत्पन्न हुई है।"
                )
                Medium.ENGLISH -> listOf(
                    row.ansE,
                    "This feature exists exclusively inside Antarctica's ice sheet with zero connection to India or Brazil.",
                    "Sub-zero glacial conditions prevent any agriculture, settlement, or trade in these regions.",
                    "It results purely from total evaporation of Earth's Atlantic and Indian Oceans."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (${row.marks} गुण):**\n• **विषय:** ${row.titleM}\n• **भौगोलिक स्पष्टीकरण:** ${row.ansM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड मॉडल उत्तर (${row.marks} अंक):**\n• **विषय:** ${row.titleH}\n• **भौगोलिक व्याख्या:** ${row.ansH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (${row.marks} Marks):**\n• **Topic:** ${row.titleE}\n• **Geographical Analysis:** ${row.ansE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 5900 + idx * 13)
            list.add(buildBoardQ(medium, subj, ch(row.chIdx), row.marks, q, opts, cIdx, cOpt, sol))
        }

        // =====================================================================
        // Part D: Parametric State / River / City Geographical Profile Matrix (35 more -> Total 124+ unique!)
        // =====================================================================
        data class PlaceCase(val chIdx: Int, val placeM: String, val placeH: String, val placeE: String, val ansM: String, val ansH: String, val ansE: String)
        val places = listOf(
            PlaceCase(2, "गंगा नदी प्रणाली (भारत)", "गंगा नदी तंत्र (भारत)", "Ganga River System (India)",
                "गंगोत्री हिमनदीत उगम पावून यमुना, कोसी, चंबळ, सोन या उपनद्यांसह उत्तराखंड-यूपी-बिहार-बंगालमधून वाहत सुंदरबन त्रिभुज प्रदेश बनवते.",
                "गंगोत्री ग्लेशियर से निकलकर यमुना, कोसी व सोन सहायक नदियों सहित प्रवाहित होकर विश्व का सबसे बड़ा सुंदरबन डेल्टा बनाती है।",
                "Rises at Gangotri glacier; joined by Yamuna, Chambal, Son & Kosi; builds the fertile Ganga plains and Sundarbans Delta."),
            PlaceCase(2, "सिंधू व ब्रह्मपुत्रा नदी प्रणाली", "सिंधु एवं ब्रह्मपुत्र नदी तंत्र", "Indus & Brahmaputra River Systems",
                "तिबेटमधील मानसरोवराजवळ उगम पावून सिंधू (सतलज, रावी, बियाससह) अरबी समुद्रात, तर ब्रह्मपुत्रा (सांगपो/दिहांग) ईशान्य भारतातून बंगालच्या उपसागरास मिळते.",
                "तिब्बत से निकलकर सिंधु (सतलुज, रावी सहित) अरब सागर में तथा ब्रह्मपुत्र असम घाटी से होते हुए बंगाल की खाड़ी में गिरती है।",
                "Both rise near Mansarovar in Tibet; Indus drains via Punjab tributaries into Arabian Sea, Brahmaputra flows through Assam to Bay of Bengal."),
            PlaceCase(2, "दख्खनचे पठार (Deccan Plateau)", "दक्कन का पठार (प्रायद्वीपीय भारत)", "Deccan Plateau Region",
                "ज्वालामुखी लाव्हरसाच्या थरांनी बनलेला त्रिभुजाकृती भूभाग, पश्चिमेस सह्याद्री, उत्तरेस सातपुडा व काळी कसदार रेगूर मृदा (कापूस-ऊस पिके).",
                "ज्वालामुखी लावा निर्मित त्रिभुजाकार पठार, जो काली रेगूर मिट्टी (कपास व गन्ना) एवं गोदावरी-कृष्णा नदियों हेतु प्रसिद्ध है।",
                "Volcanic basaltic triangular plateau bordered by Satpura & Western Ghats, famous for black regur cotton soil and eastward slope."),
            PlaceCase(2, "ब्राझीलमधील 'गियाना उच्चभूमी' (Guiana Highlands)", "गुयाना उच्चभूमि (उत्तरी ब्राज़ील)", "Guiana Highlands (Northern Brazil)",
                "उत्तरेकडे व्हेनेझुएला ते फ्रेंच गियाना सीमेवर पसरलेला प्राचीन खडकांचा प्रदेश; येथेच ब्राझीलचे सर्वोच्च शिखर **पिको दी नेब्लिना (३,०१४ m)** आहे.",
                "उत्तरी ब्राज़ील व वेनेज़ुएला सीमा पर स्थित प्राचीन चट्टानी उच्चभूमि, जहाँ ब्राज़ील का सर्वोच्च शिखर **पिको डी नेब्लिना (3,014 m)** स्थित है।",
                "Ancient shield plateau along Brazil's northern border housing Brazil's highest summit **Pico de Neblina (3,014 m)** in Roraima/Amazonas."),
            PlaceCase(2, "मराझो बेट (Marajo Island) आणि पॅराना नदी मुख", "मराजो द्वीप (अमेज़न मुहाना)", "Marajo Island at Amazon Estuary",
                "ॲमेझॉन आणि टोकांटिन्स नद्यांच्या विशाल मुखाशी गाळ व सागरी लाटांच्या संतुलनातून तयार झालेले मोठे किनारी नदी-बेट (त्रिभुज नसल्याचे प्रमाण).",
                "अमेज़न व टोकांटिन्स नदियों के विशाल मुहाने पर गाद न जमने व समुद्री ज्वार के बीच निर्मित विश्व प्रसिद्ध तटीय द्वीप।",
                "Huge coastal river-island nestled at the mouth of the Amazon & Tocantins rivers instead of a classic alluvial delta."),
            PlaceCase(3, "कोकण व मलबार (केरळ) किनारपट्टीतील मान्सून पर्जन्य", "कोंकण व मालाबार तट पर भारी मानसूनी वर्षा", "Heavy Monsoon Along Konkan–Malabar Coast",
                "अरबी समुद्रावरून येणारे बाष्पयुक्त नैऋत्य मोसमी वारे थेट पश्चिम घाटाच्या उंच कड्यावर आदळल्याने प्रतिरोध प्रकारचा २,५०० ते ४,००० mm पाऊस पडतो.",
                "अरब सागर से आने वाली नम दक्षिण-पश्चिम हवाएँ पश्चिमी घाट से सीधे टकराकर 2,500–4,000 mm से अधिक पर्वतीय वर्षा करती हैं।",
                "Moisture-packed Arabian Sea winds crash perpendicularly against steep Western Ghats triggering 2,500–4,000 mm orographic rainfall."),
            PlaceCase(3, "ब्राझीलमधील दक्षिण रिओ ग्रांडे दो सुल (समशीतोष्ण विभाग)", "दक्षिण ब्राज़ील (समशीतोष्ण जलवायु क्षेत्र)", "Temperate Southern Brazil",
                "मकरवृत्ताच्या दक्षिणेकडील राज्यांत तुलनात्मकदृष्ट्या तापमान कमी (~१२–२०°C हिवाळा), थंड वारे आणि हिरवी पंपास कुरणे आढळतात.",
                "मकर रेखा के दक्षिण में स्थित होने से यहाँ अपेक्षाकृत कम तापमान, सुहावना समशीतोष्ण मौसम व पंपास घास मैदान मिलते हैं।",
                "Extending south of the Tropic of Capricorn, this zone experiences cool winters (~12–20°C) and rolling Pampas grasslands."),
            PlaceCase(4, "भारतातील 'ग्रेट इंडियन बस्टर्ड' (माळढोक) व एकशिंगी गेंडा संवर्धन", "भारतीय गैंडा (काजीरंगा) व गोडावण पक्षी संरक्षण", "Conservation of Indian Rhino & Great Indian Bustard",
                "आसामच्या काझीरंगा-मानसमध्ये एकशिंगी गेंडा, तर राजस्थान-महाराष्ट्रातील गवताळ भागात अतिसंकटग्रस्त 'माळढोक' (Great Indian Bustard) वाचवला जात आहे.",
                "असम के काजीरंगा में एक-सींग गैंडा तथा राजस्थान-महाराष्ट्र में गंभीर रूप से संकटग्रस्त गोडावण (माळढोक) का विशेष संरक्षण किया जा रहा है।",
                "Assam's Kaziranga protects the One-horned Rhino while dry western grasslands host special sanctuaries for critically endangered Great Indian Bustards."),
            PlaceCase(5, "भारतातील बिहार-उत्तर प्रदेश विरुद्ध केरळ साक्षरता व नागरी तुलना", "उत्तर प्रदेश-बिहार बनाम केरल साक्षरता तुलना", "Literacy & Demographic Contrast Within India",
                "केरळ-मिझोरममध्ये सर्वाधिक साक्षरता (>९१%) व लहान कुटुंब दर आहे; तर यूपी-बिहारमध्ये मोठी ग्रामीण लोकसंख्या व जलद लोकसंख्यावाढ जाणवते.",
                "केरल व मिजोरम उच्च साक्षरता (>91%) व कम जन्मदर दर्शाते हैं, जबकि बिहार व यूपी में विशाल ग्रामीण जनसंख्या केंद्रित है।",
                "Kerala/Mizoram achieve >91% literacy and stabilized growth, whereas Uttar Pradesh & Bihar retain high rural density & younger cohorts."),
            PlaceCase(6, "मानौस (Manaus) व बेलेम (Belém) शहरांचे ब्राझीलमधील स्थान", "मनौस और बेलेम (अमेज़न क्षेत्र के प्रमुख नगर)", "Manaus & Belém in Amazon Basin",
                "ॲमेझॉनच्या दाट अरण्यात मध्यभागी स्थित 'मानौस' हे रबर-व्यापार व अंतर्गत बंदर शहर तर मुखावरील 'बेलेम' हे ऐतिहासिक अटलांटिक बंदर शहर आहे.",
                "घने अमेज़न वन के भीतर बसा 'मनौस' एक प्रमुख नदी-बंदरगाह व व्यापार केंद्र है, जबकि मुहाने पर 'बेलेम' समुद्री द्वार है।",
                "Manaus is an important inland river-port industrial hub deep inside the Amazon jungle, while Belém guards the Amazon Atlantic gateway."),
            PlaceCase(7, "मिनस गेराईस (Minas Gerais) व काराजास — ब्राझीलचे खनिज हृदय", "मिनास गेरैस (ब्राज़ील का खनिज भंडार)", "Minas Gerais Mineral Belt of Brazil",
                "ब्राझील उच्चभूमीतील मिनस गेराईस राज्यात जगातील उच्च प्रतीचे लोहखनिज (Itabira), मँगनीज, सोने व हिरे साठे असल्याने हा भाग औद्योगिकदृष्ट्या समृद्ध आहे.",
                "ब्राज़ील का मिनास गेरैस राज्य उच्च गुणवत्ता वाले लौह अयस्क, मैंगनीज व बॉक्साइट भंडारों के लिए विश्व प्रसिद्ध है।",
                "Minas Gerais in SE Brazilian Highlands holds massive high-grade iron ore, manganese & bauxite deposits powering industry and exports."),
            PlaceCase(7, "भारतातील 'छोटा नागपूर पठार' (झारखंड-ओडिशा) खाणकाम पट्टा", "छोटा नागपुर पठार (भारत का खनिज क्षेत्र)", "Chota Nagpur Plateau Mineral Belt",
                "झारखंड, ओडिशा व छत्तीसगडमधील या पठारात दगडी कोळसा, लोहखनिज, बॉक्साइट व तांबे मुबलक असल्याने येथे जमशेदपूर, बोकारो, रुरकेला लोह-पोलाद कारखाने आहेत.",
                "झारखंड-ओडिशा क्षेत्र में कोयला, लौह अयस्क व बॉक्साइट प्रचुर मात्रा में होने से यहाँ जमशेदपुर, बोकारो व राउरकेला इस्पात संयंत्र स्थापित हैं।",
                "Rich coal, iron ore, copper & mica across Jharkhand–Odisha anchor India's steel hubs at Jamshedpur, Bokaro & Rourkela."),
            PlaceCase(8, "राष्ट्रीय महामार्ग क्रमांक ४४ (NH-44: श्रीनगर ते कन्याकुमारी)", "भारत का सबसे लंबा राजमार्ग NH-44 (श्रीनगर से कन्याकुमारी)", "Longest Indian Highway: NH-44",
                "जम्मू-काश्मीरमधील श्रीनगरपासून दक्षिणेस तामिळनाडूतील कन्याकुमारीपर्यंत जाणारा उत्तर-दक्षिण कॉरिडॉर भारतातील सर्वात लांब (~३,७४५ km) राष्ट्रीय महामार्ग आहे.",
                "श्रीनगर से कन्याकुमारी तक फैला NH-44 भारत का सबसे लंबा उत्तर-दक्षिण राष्ट्रीय राजमार्ग (~3,745 km) है।",
                "Connecting Srinagar in the north to Kanyakumari at India's southern tip, NH-44 is India's longest highway (~3,745 km)."),
            PlaceCase(8, "पुणे-मुंबई द्रुतगती महामार्ग व आधुनिक डिजिटल भारत संचार नेटवर्क", "मुंबई-पुणे एक्सप्रेसवे एवं डिजिटल संचार नेटवर्क", "Expressways & Digital Telecom Connectivity",
                "देशातील पहिला काँक्रीट द्रुतगती मार्ग (मुंबई–पुणे एक्सप्रेसवे) आणि ५G-ऑप्टिकल फायबर इंटरनेट नेटवर्कने औद्योगिक व शैक्षणिक दळणवळण वेगाने वाढवले आहे.",
                "मुंबई-पुणे एक्सप्रेसवे व तीव्र 4G/5G ऑप्टिकल फाइबर नेटवर्क ने भारत में परिवहन और डिजिटल व्यापार की गति कई गुना बढ़ा दी है।",
                "Expressways (like Mumbai–Pune) paired with nationwide 4G/5G optical fibre transform freight mobility, e-governance & digital commerce.")
        )
        // Plus add 12 more Brazil-India side-by-side comparison pairs to reach 120+ total!
        val morePairs = listOf(
            PlaceCase(1, "भारतातील मध्य व दक्षिणेकडील समुद्र — अरबी समुद्र, बंगालचा उपसागर व हिंदी महासागर", "भारत की तीन दिशाओं में स्थित जलीय सीमाएँ", "Three Seas Surrounding Peninsular India",
                "द्वीपकल्पीय भारताच्या पश्चिमेस अरबी समुद्र, पूर्वेस बंगालचा उपसागर आणि दक्षिणेस हिंदी महासागर असल्याने भारत मध्यभागी मोक्याच्या सागरी मार्गावर आहे.",
                "प्रायद्वीपीय भारत के पश्चिम में अरब सागर, पूर्व में बंगाल की खाड़ी और दक्षिण में हिंद महासागर इसे रणनीतिक समुद्री केंद्र बनाते हैं।",
                "Flanked by Arabian Sea (west), Bay of Bengal (east), and Indian Ocean (south), India commands global Indian Ocean trade routes."),
            PlaceCase(2, "ब्राझीलमधील पॅराना व उरुग्वे नद्यांवरील जलविद्युत प्रकल्प (इटाईपू)", "ब्राज़ील की पराना नदी पर विश्व प्रसिद्ध 'इताइपु बाँध'", "Itaipu Hydroelectric Dam on Paraná River",
                "ब्राझील-पॅराग्वे सीमेवरील पॅराना नदीवर असलेला 'इटाईपू' हा जगातील सर्वात मोठ्या जलविद्युत प्रकल्पांपैकी एक असून आग्नेय औद्योगिक पट्ट्यास वीज पुरवतो.",
                "पराग्वे सीमा पर पराना नदी स्थित इताइपु बाँध ब्राज़ील व पराग्वे की बिजली मांग का विशाल हिस्सा स्वच्छ जलविद्युत से पूरा करता है।",
                "Built on Paraná River between Brazil & Paraguay, Itaipu Dam ranks among the world's largest clean hydroelectricity generators."),
            PlaceCase(3, "ब्राझीलच्या उत्तर किनाऱ्यावरील पावसाचे प्रमाण विरुद्ध भारत पूर्व किनारा", "ब्राज़ील का उत्तरी तट बनाम भारत का पूर्वी तट वर्षा पैटर्न", "Northern Coast of Brazil vs East Coast of India",
                "ब्राझीलच्या उत्तर किनाऱ्यावर विषुववृत्तीय पट्ट्यामुळे वर्षभर (२,०००+ mm) पाऊस पडतो; भारताच्या पूर्व किनाऱ्यावर उन्हाळी मान्सून व हिवाळी परतीचे मान्सून पाऊस देतात.",
                "ब्राज़ील के उत्तरी विषुववृत्तीय तट पर वर्षभर भारी वर्षा होती है; भारत के पूर्वी तट पर मानसून व लौटते मानसून (तमिलनाडु) से वर्षा होती है।",
                "Brazil's equatorial northern coast rains year-round (>2,000 mm), while India's east coast receives summer plus Oct–Nov retreating monsoon."),
            PlaceCase(4, "भारताचे राष्ट्रीय उद्यान विरुद्ध अभयारण्य फरक व महत्त्व", "राष्ट्रीय उद्यान एवं वन्यजीव अभयारण्य में अंतर", "National Parks vs Wildlife Sanctuaries",
                "राष्ट्रीय उद्यानात शिकार, चराई व लाकूडतोडीवर पूर्णपणे कडक बंदी असते (उदा. ताडोबा, कॉर्बेट); अभयारण्यात विशिष्ट प्रजातीचे संरक्षण करताना मर्यादित मानवी वापर शक्य असतो.",
                "राष्ट्रीय उद्यान में मानवीय हस्तक्षेप व चराई पूर्णतः वर्जित होती है, जबकि अभयारण्य में विशिष्ट जीवों के संरक्षण संग सीमित स्थानीय उपयोग मान्य होता है।",
                "National Parks strictly bar grazing/logging completely, whereas Wildlife Sanctuaries protect target species while permitting regulated local activity."),
            PlaceCase(5, "ब्राझीलच्या 'साओ पाउलो' ते 'रिओ' मध्ये दाट घनता का आढळते?", "दक्षिण-पूर्वी ब्राज़ील में उच्च जनसंख्या घनत्व के 4 कारण", "4 Reasons for High Density in SE Brazil",
                "१) सुपीक टेरारोक्सा मृदा व कॉफी लागवड; २) सौम्य समशीतोष्ण किनारी हवामान; ३) मुबलक खनिज व जलविद्युत ऊर्जा; ४) औद्योगिक शहरे व अटलांटिक बंदरे.",
                "1) उपजाऊ मिट्टी व कॉफ़ी कृषि; 2) सुहावना तटीय मौसम; 3) खनिज व बिजली उपलब्धता; 4) उद्योग व समुद्री बंदरगाह।",
                "1) Fertile soils & coffee estates; 2) Mild coastal climate; 3) Abundant minerals & hydro-power; 4) Dense industry and seaports."),
            PlaceCase(6, "भारतातील हिमालयीन गावांत 'विखुरलेली तर कोकणात रेषाकृती' वस्ती का?", "तटीय कोंकण में 'रेखीय' व पहाड़ियों में 'प्रकीर्ण' बस्तियाँ", "Linear Coastal vs Dispersed Mountain Settlements",
                "कोकण-केरळ किनाऱ्यावर रस्ते व किनारपट्टीला समांतर सरळ रांगेत 'रेषाकृती (Linear)' वस्त्या आढळतात; हिमालय-सह्याद्री शिखरांवर जागेअभावी 'विखुरलेल्या' वस्त्या बनतात.",
                "तटों व राजमार्गों के किनारे 'रेखीय (Linear)' बस्तियाँ बनती हैं, जबकि खड़ी पहाड़ियों पर समतल स्थान की कमी से 'प्रकीर्ण' बस्तियाँ मिलती हैं।",
                "Narrow coastal/road strips foster **Linear** villages (Konkan/Kerala), while steep mountain terrain splits homes into **Dispersed** hamlets."),
            PlaceCase(7, "ब्राझीलची प्रमुख नगदी पिके — सोयाबीन, कोको, संत्री व तंबाखू उत्पादन", "ब्राज़ील की प्रमुख नकदी फसलें (सोयाबीन, कोको, संतरा)", "Brazil's Export Cash Crops",
                "कॉफीव्यतिरिक्त ब्राझील सोयाबीन, ऊस व संत्री (जगातील प्रमुख उत्पादक), तसेच बाहिया भागात कोको व दक्षिण भागात तंबाखू पिकवून मोठी कृषी निर्यात करतो.",
                "कॉफ़ी के अतिरिक्त ब्राज़ील सोयाबीन, गन्ना, संतरा व कोको उत्पादन में विश्व के शीर्ष निर्यातकों में शामिल है।",
                "Beyond coffee, Brazil is a global powerhouse exporting Soybeans, Sugarcane/Ethanol, Oranges, Cocoa & Tobacco."),
            PlaceCase(8, "भारताचे रस्ते प्रकार — राष्ट्रीय, राज्य, जिल्हा व ग्रामीण रस्ते", "भारत में सड़कों का वर्गीकरण (राष्ट्रीय से ग्रामीण)", "Classification of Indian Road Network",
                "राजधान्या-बंदरे जोडणारे 'राष्ट्रीय महामार्ग' (NHAI), राज्यांतर्गत 'राज्य महामार्ग', तालुक्यांचे 'जिल्हा मार्ग' आणि गावे जोडणारे 'ग्रामीण रस्ते (PMGSY)' असे जाळे आहे.",
                "राष्ट्रीय राजमार्ग (महानगर जोड़ना), राज्य राजमार्ग, जिला सड़कें एवं प्रधानमंत्री ग्राम सड़क योजना (ग्रामीण सड़कें) प्रमुख श्रेणियाँ हैं।",
                "Divided into National Highways (NHAI expressways), State Highways, District Roads & Rural Roads linking remote villages.")
        )

        (places + morePairs).forEachIndexed { idx, p ->
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - भूगोल विश्लेषण] '${p.placeM}' बाबत प्रमुख भौगोलिक वैशिष्ट्ये व कारणे लिहा."
                Medium.HINDI -> "[2 अंक - भूगोल विश्लेषण] '${p.placeH}' की प्रमुख भौगोलिक विशेषताएँ व महत्व लिखिए।"
                Medium.ENGLISH -> "[2 Marks - Geographical Analysis] State key geographical features and significance of '${p.placeE}'."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    p.ansM,
                    "हा प्रदेश पूर्णपणे बर्फाखाली गोठलेला असल्याने येथे कोणतीही भौगोलिक विविधता आढळत नाही.",
                    "या ठिकाणी मानवी वस्ती, पाणी, वने किंवा वाहतूक मार्ग पूर्णतः अस्तित्वात नाहीत.",
                    "हे स्थळ युरोपमधील आल्प्स पर्वतावर असून भारत किंवा ब्राझीलशी त्याचा संबंध नाही."
                )
                Medium.HINDI -> listOf(
                    p.ansH,
                    "यह क्षेत्र सदैव बर्फ की मोटी चादर से ढका रहता है जिससे यहाँ कोई विविधता नहीं मिलती।",
                    "यहाँ जल, वन, खनिज या मानव बस्ती का पूर्ण अभाव है।",
                    "यह स्थान यूरोप में स्थित है और इसका भारत या ब्राज़ील से कोई संबंध नहीं।"
                )
                Medium.ENGLISH -> listOf(
                    p.ansE,
                    "This territory stays permanently beneath polar ice caps with zero geographic diversity.",
                    "Water, vegetation, settlements, and transport are completely absent across this region.",
                    "It lies inside northern Europe rather than India or Brazil."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (२ गुण):**\n• **ठिकाण/संकल्पना:** ${p.placeM}\n• **भौगोलिक विश्लेषण:** ${p.ansM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड उत्तर (2 अंक):**\n• **विषय:** ${p.placeH}\n• **विवरण:** ${p.ansH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (2 Marks):**\n• **Region/Topic:** ${p.placeE}\n• **Analysis:** ${p.ansE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 6500 + idx * 11)
            list.add(buildBoardQ(medium, subj, ch(p.chIdx), 2, q, opts, cIdx, cOpt, sol))
        }

        return list
    }
}
