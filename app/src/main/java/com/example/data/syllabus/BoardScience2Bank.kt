package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions

/**
 * Generates 118+ unique MSBSHSE Class 10 (2026-27 Balbharati) Science & Technology Part - 2
 * Board-Standard questions (2M, 3M, 5M, 10M) across all 10 chapters in Marathi, Hindi, and English.
 * Every question includes 4 multi-line descriptive options and a structured Board Model Answer Sheet.
 */
internal object BoardScience2Bank {

    fun generate(medium: Medium, subject: SubjectDef): List<McqQuestion> {
        val subj = subject.name.get(medium)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i], medium)
        val list = mutableListOf<McqQuestion>()

        fun addQ(
            chIdx: Int, marks: Int, seed: Int,
            qM: String, qH: String, qE: String,
            cM: String, wM: List<String>, sM: String,
            cH: String, wH: List<String>, sH: String,
            cE: String, wE: List<String>, sE: String
        ) {
            val q = when (medium) { Medium.MARATHI -> qM; Medium.HINDI -> qH; Medium.ENGLISH -> qE }
            val (correct, wrongs, sol) = when (medium) {
                Medium.MARATHI -> Triple(cM, wM, sM)
                Medium.HINDI -> Triple(cH, wH, sH)
                Medium.ENGLISH -> Triple(cE, wE, sE)
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(correct, wrongs, seed)
            list.add(buildBoardQ(medium, subj, ch(chIdx), marks, q, opts, cIdx, correct, sol))
        }

        // =====================================================================
        // 1. Ch 2: Parametric Nutrient Energy Calculation (10 unique 2M)
        // =====================================================================
        data class MealCase(val carbG: Int, val protG: Int, val lipidG: Int)
        val mealCases = listOf(
            MealCase(20, 10, 5), MealCase(30, 15, 10), MealCase(40, 20, 5), MealCase(25, 10, 8),
            MealCase(50, 15, 10), MealCase(35, 20, 6), MealCase(45, 10, 12), MealCase(60, 20, 10),
            MealCase(15, 25, 10), MealCase(30, 30, 5)
        )
        mealCases.forEachIndexed { idx, m ->
            val eCarb = m.carbG * 4
            val eProt = m.protG * 4
            val eLipid = m.lipidG * 9
            val total = eCarb + eProt + eLipid
            val wrong1 = m.carbG * 9 + m.protG * 4 + m.lipidG * 4
            val wrong2 = (m.carbG + m.protG + m.lipidG) * 4
            addQ(
                1, 2, 1100 + idx * 7,
                "[२ गुण - पोषण ऊर्जा गणना] एका आहारात ${m.carbG} g कर्बोदके, ${m.protG} g प्रथिने आणि ${m.lipidG} g स्निग्ध पदार्थ (Lipids) आहेत. यापासून शरीराला एकूण किती ऊर्जा (kcal) मिळेल ते पायरी-पायरीने काढा.",
                "[2 अंक - पोषण ऊर्जा आंकिक] एक भोजन में ${m.carbG} g कार्बोहाइड्रेट, ${m.protG} g प्रोटीन तथा ${m.lipidG} g वसा (Lipids) हैं। इससे प्राप्त कुल ऊर्जा (kcal) की गणना कीजिए।",
                "[2 Marks - Nutrition Numerical] A balanced meal provides ${m.carbG} g Carbohydrates, ${m.protG} g Proteins, and ${m.lipidG} g Lipids. Calculate total energy (kcal) released step-by-step.",
                "कर्बोदके व प्रथिने = 4 kcal/g तर स्निग्ध पदार्थ = 9 kcal/g असल्याने एकूण ऊर्जा = $eCarb + $eProt + $eLipid = $total kcal मिळते.",
                listOf(
                    "कर्बोदके 9 kcal/g आणि स्निग्ध पदार्थ 4 kcal/g मानल्याने एकूण ऊर्जा $wrong1 kcal येते.",
                    "सर्व पोषकतत्त्वांपासून समान 4 kcal/g ऊर्जा मिळते असे धरल्यास $wrong2 kcal इतकी कमी ऊर्जा निघते.",
                    "आहारातील प्रथिने व स्निग्ध पदार्थ केवळ हाडांच्या निर्मितीसाठी वापरले जातात, त्यापासून कोणतीही ऊर्जा मिळत नाही."
                ),
                "**दिलेले प्रमाण:** 1 g कर्बोदके = 4 kcal, 1 g प्रथिने = 4 kcal, 1 g स्निग्ध पदार्थ = 9 kcal.\n\n**गणना:**\n• कर्बोदके ऊर्जा = ${m.carbG} × 4 = $eCarb kcal.\n• प्रथिने ऊर्जा = ${m.protG} × 4 = $eProt kcal.\n• स्निग्ध पदार्थ ऊर्जा = ${m.lipidG} × 9 = $eLipid kcal.\n\n**एकूण ऊर्जा:** $eCarb + $eProt + $eLipid = **$total kcal**.",
                "कार्बोहाइड्रेट व प्रोटीन से 4 kcal/g तथा वसा से 9 kcal/g ऊर्जा मिलती है; अतः कुल ऊर्जा = $eCarb + $eProt + $eLipid = $total kcal होगी।",
                listOf(
                    "कार्बोहाइड्रेट से 9 kcal/g और वसा से 4 kcal/g लेने पर गलत उत्तर $wrong1 kcal प्राप्त होता है।",
                    "सभी पोषक तत्वों को केवल 4 kcal/g मानने से कुल ऊर्जा $wrong2 kcal आती है।",
                    "प्रोटीन व वसा केवल कोशिका मरम्मत में खर्च होते हैं, इनसे कोई kcal ऊर्जा नहीं मिलती।"
                ),
                "**मानक कैलोरी मान:** 1 g कार्बोहाइड्रेट = 4 kcal | 1 g प्रोटीन = 4 kcal | 1 g वसा = 9 kcal।\n\n**चरणबद्ध गणना:**\n• कार्बोहाइड्रेट = ${m.carbG} × 4 = $eCarb kcal\n• प्रोटीन = ${m.protG} × 4 = $eProt kcal\n• वसा = ${m.lipidG} × 9 = $eLipid kcal\n\n**कुल ऊर्जा:** **$total kcal**।",
                "Using standard calorific values (4 kcal/g for Carbs & Proteins, 9 kcal/g for Lipids), total energy equals $eCarb + $eProt + $eLipid = $total kcal.",
                listOf(
                    "Swapping lipid and carbohydrate factors wrongly evaluates to $wrong1 kcal.",
                    "Treating every macronutrient uniformly at 4 kcal/g underestimates energy as $wrong2 kcal.",
                    "Proteins and lipids strictly serve structural roles and release zero cellular ATP energy."
                ),
                "**Standard Energy Factors:** Carbohydrates = 4 kcal/g, Proteins = 4 kcal/g, Lipids = 9 kcal/g.\n\n**Calculation:**\n• Carbohydrates: ${m.carbG} × 4 = $eCarb kcal\n• Proteins: ${m.protG} × 4 = $eProt kcal\n• Lipids: ${m.lipidG} × 9 = $eLipid kcal\n\n**Final Answer:** Total energy = **$total kcal**."
            )
        }

        // =====================================================================
        // 2. Ch 4: Parametric 10% Law Ecological Trophic Energy Pyramid (8 unique 2M)
        // =====================================================================
        val producerEnergies = listOf(10000, 20000, 30000, 40000, 50000, 60000, 80000, 100000)
        producerEnergies.forEachIndexed { idx, pJ ->
            val primaryJ = pJ / 10
            val secondaryJ = pJ / 100
            val tertiaryJ = pJ / 1000
            addQ(
                3, 2, 1200 + idx * 11,
                "[२ गुण - अन्नसाखळी ऊर्जा पिरॅमिड] एका परिसंस्थेतील उत्पादक (हिरव्या वनस्पती) पातळीवर $pJ kJ सौर ऊर्जा रासायनिक ऊर्जेत साठवली जाते. लिंडेमनच्या १०% नियमानुसार प्राथमिक, द्वितीयक व तृतीयक भक्षकांपर्यंत किती ऊर्जा पोहोचेल?",
                "[2 अंक - ऊर्जा पिरामिड] एक पारिस्थितिकी तंत्र में उत्पादक (हरे पौधे) स्तर पर $pJ kJ ऊर्जा संचित है। 10% ऊर्जा नियम के अनुसार प्राथमिक, द्वितीयक व तृतीयक उपभोक्ताओं को कितनी ऊर्जा मिलेगी?",
                "[2 Marks - Ecological Pyramid] Producers in a grassland ecosystem trap $pJ kJ energy. Applying the 10% energy transfer law, calculate energy available to Primary, Secondary, and Tertiary consumers.",
                "प्रत्येक पोषण पातळीवर केवळ १०% ऊर्जा पुढे जाते (९०% उष्णतेत खर्च): प्राथमिक भक्षक = $primaryJ kJ, द्वितीयक = $secondaryJ kJ, तृतीयक (सर्वोच्च) = $tertiaryJ kJ.",
                listOf(
                    "अन्नसाखळीत ९०% ऊर्जा पुढे हस्तांतरित होत असल्याने तृतीयक भक्षकास ${pJ * 9 / 10} kJ ऊर्जा मिळते.",
                    "सर्व पोषण पातळ्यांवर समान $pJ kJ ऊर्जा टिकून राहते, कारण ऊर्जेचा कधीच ऱ्हास होत नाही.",
                    "अन्नसाखळीच्या वरच्या दिशेने जाताना ऊर्जा प्रत्येक टप्प्यावर १० पटीने वाढत जाते."
                ),
                "**१०% ऊर्जा नियम (लिंडेमन नियम):**\n• एका पोषण पातळीवरून पुढील पातळीवर जाताना सुमारे **९०% ऊर्जा** जीवित प्रक्रिया व उष्णतेच्या रूपात व्यय होते; केवळ **१०% ऊर्जा** पुढील स्तरास मिळते.\n\n**पोषण स्तरांनुसार ऊर्जा:**\n• १) उत्पादक (वनस्पती) = $pJ kJ\n• २) प्राथमिक भक्षक (शाकाहारी) = $primaryJ kJ\n• ३) द्वितीयक भक्षक (मांसाहारी) = $secondaryJ kJ\n• ४) तृतीयक भक्षक (सर्वोच्च) = **$tertiaryJ kJ** (ऊर्जा प्रवाह नेहमी **एकदिशा** असतो).",
                "प्रत्येक पोषण स्तर पर केवल 10% ऊर्जा आगे बढ़ती है: प्राथमिक उपभोक्ता = $primaryJ kJ, द्वितीयक = $secondaryJ kJ और तृतीयक उपभोक्ता = $tertiaryJ kJ।",
                listOf(
                    "90% ऊर्जा आगे जाने से सर्वोच्च उपभोक्ता को ${pJ * 9 / 10} kJ ऊर्जा प्राप्त होती है।",
                    "सभी पोषण स्तरों पर समान $pJ kJ ऊर्जा बनी रहती है, बिल्कुल क्षय नहीं होता।",
                    "आहार श्रृंखला में ऊपर की ओर बढ़ने पर ऊर्जा 10 गुना बढ़ती जाती है।"
                ),
                "**10% ऊर्जा प्रवाह नियम:**\n• एक पोषण स्तर से अगले स्तर तक केवल **10% ऊर्जा** स्थानांतरित होती है तथा 90% श्वसन व ऊष्मा में व्यय होती है।\n• प्राथमिक उपभोक्ता = **$primaryJ kJ** → द्वितीयक = **$secondaryJ kJ** → तृतीयक = **$tertiaryJ kJ** (ऊर्जा प्रवाह सदैव एकदिशिक होता है)।",
                "By the 10% rule (90% dissipated as metabolic heat per level): Primary consumers get $primaryJ kJ, Secondary get $secondaryJ kJ, and Tertiary get $tertiaryJ kJ.",
                listOf(
                    "Passing 90% energy upward concentrates ${pJ * 9 / 10} kJ in tertiary apex predators.",
                    "Every trophic tier retains equal $pJ kJ energy because biomass cycles closed-loop like nutrients.",
                    "Energy pyramid is always inverted, multiplying 10-fold toward apex consumers."
                ),
                "**Trophic Energy Pyramid (2 Marks):**\n• Only **~10%** of energy passes to the next trophic level while 90% dissipates during respiration/heat.\n• Producers ($pJ kJ) → Primary ($primaryJ kJ) → Secondary ($secondaryJ kJ) → **Tertiary Consumers ($tertiaryJ kJ)**.\n• Energy flow in an ecosystem is strictly **unidirectional**."
            )
        }

        // =====================================================================
        // 3. Ch 5: Parametric Green & Conventional Power Plants (8 unique 3M)
        // =====================================================================
        data class PlantCase(val nameM: String, val nameH: String, val nameE: String, val chainM: String, val chainH: String, val chainE: String, val prosConsM: String, val prosConsH: String, val prosConsE: String)
        val plantCases = listOf(
            PlantCase("औष्णिक विद्युत निर्मिती केंद्र (Thermal Power)", "तापीय विद्युत उत्पादन केंद्र", "Thermal Energy Power Plant",
                "कोळशातील रासायनिक ऊर्जा → औष्णिक ऊर्जा → वाफेची गतिज ऊर्जा → टर्बाईनची गतिज ऊर्जा → विद्युत ऊर्जा",
                "कोयले की रासायनिक ऊर्जा → तापीय ऊर्जा → भाप की गतिज ऊर्जा → टरबाइन गतिज ऊर्जा → विद्युत ऊर्जा",
                "Chemical energy in coal → Thermal energy → Kinetic energy in steam → Kinetic energy in turbine → Electrical energy",
                "वायू प्रदूषण (CO₂, SO₂, NOx, काजळी) व कोळसा साठे मर्यादित असल्याने हरित ऊर्जा नाही.",
                "कोयला दहन से वायु प्रदूषण (CO₂, SO₂) तथा सीमित कोयला भंडार इसकी बड़ी समस्याएँ हैं।",
                "Air pollution (CO₂, SO₂, soot particles) and rapid depletion of finite coal reserves."),
            PlantCase("अणुऊर्जा विद्युत प्रकल्प (Nuclear Power Plant)", "नाभिकीय विद्युत उत्पादन केंद्र", "Nuclear Energy Power Plant",
                "अणुकेंद्रकातील ऊर्जा (U-235 विखंडन) → औष्णिक ऊर्जा → वाफेची गतिज ऊर्जा → टर्बाईन गतिज ऊर्जा → विद्युत ऊर्जा",
                "परमाणु ऊर्जा (U-235 विखंडन) → तापीय ऊर्जा → भाप गतिज ऊर्जा → टरबाइन → विद्युत ऊर्जा",
                "Nuclear energy (U-235 fission) → Thermal energy → Steam kinetic energy → Turbine kinetic energy → Electrical energy",
                "प्रचंड ऊर्जा मिळते पण किरणोत्सारी कचरा विल्हेवाट व अपघाताचा गंभीर धोका असतो (चेर्नोबिल/फुकुशिमा).",
                "अत्यधिक ऊर्जा प्राप्त होती है, पर रेडियोधर्मी कचरे के निपटान और दुर्घटना का गंभीर जोखिम रहता है।",
                "No fossil fuel needed, yet hazardous radioactive waste disposal and fatal radiation leaks remain severe risks."),
            PlantCase("नैसर्गिक वायूवर आधारित केंद्र (Natural Gas)", "प्राकृतिक गैस आधारित विद्युत केंद्र", "Natural Gas Power Plant",
                "नैसर्गिक वायूतील रासायनिक ऊर्जा → ज्वलनातून गतिज ऊर्जा → गॅस टर्बाईन गतिज ऊर्जा → विद्युत ऊर्जा",
                "प्राकृतिक गैस की रासायनिक ऊर्जा → दहन गतिज ऊर्जा → गैस टरबाइन → विद्युत ऊर्जा",
                "Chemical energy in natural gas → Kinetic energy of combustion gases → Gas turbine kinetic energy → Electrical energy",
                "कोळशापेक्षा अधिक कार्यक्षम व कमी प्रदूषण (सल्फर नाही), पण तरीही जीवाश्म इंधनावर अवलंबून.",
                "कोयले की तुलना में अधिक दक्ष व कम प्रदूषणकारी (सल्फर-रहित), परंतु जीवाश्म ईंधन आधारित है।",
                "Higher efficiency and sulfur-free cleaner combustion than coal, yet remains a non-renewable fossil fuel."),
            PlantCase("जलविद्युत केंद्र (Hydroelectric Power)", "जलविद्युत उत्पादन केंद्र", "Hydroelectric Power Plant",
                "धरणातील पाण्याची स्थितिज ऊर्जा → वाहत्या पाण्याची गतिज ऊर्जा → टर्बाईन गतिज ऊर्जा → विद्युत ऊर्जा",
                "बाँध के जल की स्थितिज ऊर्जा → प्रवाहित जल गतिज ऊर्जा → टरबाइन → विद्युत ऊर्जा",
                "Potential energy in stored reservoir water → Kinetic energy of flowing water → Turbine kinetic energy → Electrical energy",
                "प्रदूषणरहित हरित ऊर्जा; मात्र सुपीक जमीन, जंगले व गावांचे पुनर्वसन ही पर्यावरणीय समस्या असते.",
                "प्रदूषण-मुक्त हरित ऊर्जा; किंतु बाँध निर्माण से वन, कृषि भूमि डूबने व विस्थापन की समस्या आती है।",
                "Zero-emission green renewable energy, though dams submerge fertile forests/villages and alter river ecosystems."),
            PlantCase("पवन ऊर्जा विद्युत प्रकल्प (Wind Energy)", "पवन ऊर्जा विद्युत केंद्र", "Wind Energy Power Plant",
                "वाहत्या वाऱ्याची गतिज ऊर्जा → पात्यांची व टर्बाईनची गतिज ऊर्जा → जनित्राद्वारे विद्युत ऊर्जा",
                "बहती हवा की गतिज ऊर्जा → पवनचक्की ब्लेड व टरबाइन गतिज ऊर्जा → विद्युत ऊर्जा",
                "Kinetic energy of blowing wind → Kinetic energy of turbine blades/shaft → Electrical energy via generator",
                "स्वच्छ व अक्षय हरित ऊर्जा (१ kW ते ७ MW क्षमता); मात्र वाऱ्याचा वेग सर्वत्र व सतत समान नसतो.",
                "पूर्णतः स्वच्छ व नवीकरणीय ऊर्जा, किंतु पवन की गति सदैव और हर स्थान पर समान नहीं रहती।",
                "100% clean and inexhaustible green energy; however, wind availability varies geographically and seasonally."),
            PlantCase("सौर विद्युत घट (Solar Photovoltaic Cell)", "सौर फोटोवोल्टाइक सेल", "Solar Photovoltaic (PV) Power Plant",
                "सूर्यप्रकाशातील सौर ऊर्जा → (फोटोव्होल्टाइक परिणाम, सिलिकॉन अर्धवाहक) → थेट DC विद्युत ऊर्जा → इन्व्हर्टरद्वारे AC विद्युत",
                "सौर विकिरण ऊर्जा → (सिलिकॉन अर्धचालक फोटोवोल्टाइक प्रभाव) → दिष्ट धारा (DC) → प्रत्यावर्ती धारा (AC)",
                "Solar light energy → (Photovoltaic effect in Silicon p-n junction) → Direct DC electricity → AC via Inverter",
                "टर्बाईन किंवा विद्युतचुंबकीय प्रवर्तनाशिवाय थेट वीज; रात्री व ढगाळ हवामानात बॅटरी साठवण आवश्यक.",
                "बिना टरबाइन सीधे विद्युत निर्माण; परंतु रात व बादल में उत्पादन रुकने से बैटरी भंडारण आवश्यक।",
                "Generates DC electricity directly without turbines or pollution; depends on daylight/clear sky and needs inverter/batteries."),
            PlantCase("सौर औष्णिक प्रकल्प (Solar Thermal Power)", "सौर तापीय विद्युत केंद्र", "Solar Thermal Concentrator Plant",
                "परावर्तकांद्वारे केंद्रित सौर ऊर्जा → शोषकात औष्णिक ऊर्जा → वाफेची गतिज ऊर्जा → टर्बाईन → विद्युत ऊर्जा",
                "केंद्रित सौर ऊर्जा → तापीय ऊर्जा → भाप गतिज ऊर्जा → टरबाइन गतिज ऊर्जा → विद्युत ऊर्जा",
                "Concentrated solar radiation → Thermal energy in absorber → Steam kinetic energy → Steam turbine → Electrical energy",
                "ज्वलनाशिवाय वाफ टर्बाईन चालवून वीज निर्माण होते; मोठी सपाट जमीन व स्वच्छ सूर्यप्रकाश आवश्यक.",
                "बिना ईंधन जलाए भाप टरबाइन चलाकर बिजली बनती है; विशाल क्षेत्र और तेज धूप आवश्यक होती है।",
                "Drives conventional steam turbines using zero fuel; requires huge reflector area and bright sunshine."),
            PlantCase("तैलीय / अणु-भट्टी नियंत्रण यंत्रणा (Moderator & Control Rods)", "नाभिकीय रिएक्टर मंदक व नियंत्रक छड़ें", "Nuclear Reactor Chain Reaction Control",
                "अणू विखंडन शृंखला अभिक्रिया (१ U-235 → Ba + Kr + ३ न्यूट्रॉन) → बोरोन/कॅडमियम कांड्यांनी अतिरिक्त न्यूट्रॉन शोषून नियंत्रण",
                "U-235 विखंडन श्रृंखला → ग्रेफाइट/भारी जल मंदक व बोरॉन/कैडमियम नियंत्रक छड़ों से सुरक्षित तापीय नियंत्रण",
                "U-235 fission chain reaction (releasing 3 neutrons + 200 MeV) → Controlled thermal energy using moderator & Boron/Cadmium rods",
                "अनियंत्रित अभिक्रिया रोखण्यासाठी कॅडमियम कांड्या व ग्रेफाईट/जड पाणी मंदक वापरतात.",
                "अनियंत्रित विस्फोट रोकने हेतु मंदक (ग्रेफाइट) व नियंत्रक छड़ें (बोरॉन/कैडमियम) अनिवार्य हैं।",
                "Moderators (heavy water/graphite) slow neutrons while Cadmium/Boron control rods absorb excess neutrons safely.")
        )
        plantCases.forEachIndexed { idx, p ->
            addQ(
                4, 3, 1300 + idx * 13,
                "[३ गुण - ऊर्जा रूपांतरण] ${p.nameM} मधील ऊर्जा रूपांतरण साखळी (Energy Transformation Flow) क्रमाने लिहा व त्या प्रकल्पाचे पर्यावरणीय फायदे/मर्यादा स्पष्ट करा.",
                "[3 अंक - ऊर्जा रूपांतरण] ${p.nameH} में होने वाले क्रमिक ऊर्जा रूपांतरण को लिखिए तथा इसके पर्यावरणीय प्रभाव एवं सीमाएँ स्पष्ट कीजिए।",
                "[3 Marks - Energy Conversion] Trace the step-by-step energy transformation chain in a ${p.nameE} and evaluate its environmental advantages/limitations.",
                "ऊर्जा साखळी: ${p.chainM}; तसेच ${p.prosConsM}",
                listOf(
                    "यात विद्युत ऊर्जेचे थेट कोळसा किंवा युरेनियममध्ये रूपांतर केले जाते आणि कोणत्याही टर्बाईनची आवश्यकता नसते.",
                    "हे ऊर्जा केंद्र केवळ समुद्राखालील ज्वालामुखीच्या लाव्हापासून अमर्याद वीज फुकट निर्माण करते.",
                    "या प्रकल्पात रासायनिक ऊर्जा अजिबात बदलत नाही, फक्त पाण्याचे बाष्पीभवन केले जाते."
                ),
                "**${p.nameM} (३ गुण बोर्ड उत्तर):**\n• **ऊर्जा रूपांतरण साखळी:** ${p.chainM}.\n• **महत्त्वाचे वैशिष्ट्य व मर्यादा:** ${p.prosConsM}",
                "क्रमिक ऊर्जा रूपांतरण: ${p.chainH}। साथ ही ${p.prosConsH}",
                listOf(
                    "इसमें विद्युत ऊर्जा को वापस कोयले या यूरेनियम में बदला जाता है और जनित्र उपयोग नहीं होता।",
                    "यह संयंत्र बिना किसी स्रोत के असीमित निःशुल्क विद्युत उत्पन्न करता है।",
                    "इस प्रक्रिया में ऊर्जा का कोई रूपांतरण नहीं होता।"
                ),
                "**${p.nameH} (3 अंक मॉडल उत्तर):**\n• **ऊर्जा रूपांतरण श्रृंखला:** ${p.chainH}।\n• **पर्यावरणीय मूल्यांकन एवं सीमाएँ:** ${p.prosConsH}",
                "Transformation chain: ${p.chainE}. Key consideration: ${p.prosConsE}",
                listOf(
                    "Electrical energy is converted backward into raw coal/uranium without needing any generator.",
                    "It operates as a perpetual motion machine generating free electricity without input energy.",
                    "No energy conversion occurs inside the plant; energy enters directly as household AC voltage."
                ),
                "**${p.nameE} (3 Marks Board Answer):**\n• **Energy Transformation Flow:** ${p.chainE}.\n• **Environmental Evaluation:** ${p.prosConsE}"
            )
        }

        // =====================================================================
        // 4. Ch 6: Parametric Animal Classification Phyla & Chordate Classes (15 unique 2M/3M)
        // =====================================================================
        data class PhylumRow(val nameM: String, val nameH: String, val nameE: String, val traitsM: String, val traitsH: String, val traitsE: String, val exStr: String)
        val phyla = listOf(
            PhylumRow("रंध्रीय (Porifera)", "पोरिफेरा (रंध्री)", "Phylum Porifera",
                "असममित शरीर, ऑस्टिया व ऑस्क्युलम छिद्रे, कॅल्शियम/सिलिका कंटिका सांगाडा आणि उत्तम पुनरुद्भवन क्षमता",
                "असममित शरीर, ऑस्टिया व ऑस्कुलम छिद्र, स्पंजिन/कंटिका कंकाल व जल-संवहन नलिका तंत्र",
                "Asymmetrical porous marine sponges with Ostia & Osculum pores, collar cells, and spicules/spongin skeleton",
                "Sycon, Euspongia (Bath sponge), Euplectella"),
            PhylumRow("सिलेंटराटा / निडारिया (Cnidaria)", "सीलेन्टरेटा / निडारिया", "Phylum Coelenterata (Cnidaria)",
                "अरीय सममिती, द्विस्तरीय देहभित्ती व भक्ष पकडण्यासाठी स्पर्शकांवर दंशपेशी (Cnidoblasts)",
                "अरीय सममिति, द्विस्तरीय शरीर और शिकार पकड़ने हेतु स्पर्शकों पर दंशकोशिकाएँ (Cnidoblasts)",
                "Radially symmetrical diploblastic animals featuring stinging Cnidoblast cells on tentacles around mouth",
                "Hydra, Aurelia (Jellyfish), Physalia, Sea-anemone"),
            PhylumRow("चपटे कृमी (Platyhelminthes)", "चपटे कृमि (प्लैटीहेल्मिन्थीस)", "Phylum Platyhelminthes",
                "द्विपार्श्व सममिती, त्रिस्तरीय देहगुहाहीन (Acoelomate) चपटे शरीर, बहुतांश अंतःपरजीवी व उभयलिंगी",
                "द्विपार्श्व सममिति, त्रिस्तरीय देहगुहाहीन (Acoelomate) चपटा शरीर, अधिकांशतः अंतःपरजीवी व उभयलिंगी",
                "Bilaterally symmetrical, triploblastic acoelomate dorsoventrally flat body; mostly hermaphrodite endoparasites",
                "Planaria, Liver fluke, Tapeworm (Taenia)"),
            PhylumRow("गोल कृमी (Aschelminthes)", "गोल कृमि (एस्केल्मिन्थीस)", "Phylum Aschelminthes",
                "लांब दंडगोलाकार शरीर, आभासी देहगुहा (Pseudocoelomate), कठीण उपचर्म (Cuticle) व एकलिंगी",
                "बेलनाकार शरीर, आभासी देहगुहा (Pseudocoelomate), मोटा उपचर्म और एकलिंगी",
                "Cylindrical unsegmented thread-like body with Pseudocoelom, tough cuticle, and distinct unisexual forms",
                "Ascaris (intestinal roundworm), Filarial worm, Loa loa"),
            PhylumRow("वलयी प्राणी (Annelida)", "एनेलिडा (खंडित कृमि)", "Phylum Annelida",
                "खरी देहगुहा (Eucoelomate), खंडीभूत शरीर (Metameric segmentation), प्रचलनासाठी दृढरोम (Setae) किंवा परापाद",
                "वास्तविक देहगुहा, खंडीभूत (वलययुक्त) शरीर तथा प्रचलन हेतु सीटी (Setae) या चूसक",
                "True Eucoelomate triploblastic segmented body moving via Setae, Parapodia, or Suckers",
                "Earthworm (Pheretima), Leech (Hirudinaria), Nereis"),
            PhylumRow("संधिपाद प्राणी (Arthropoda)", "आर्थ्रोपोडा (संधिपाद)", "Phylum Arthropoda",
                "प्राणीसृष्टीतील सर्वात मोठा संघ; जोडलेली उपांगे (Jointed appendages), कायटिनयुक्त बाह्यकंकाल",
                "जंतु जगत का सबसे विशाल संघ; संधिपाद (जुड़े उपांग) एवं काइटिन का बाह्य कंकाल",
                "Largest animal phylum featuring jointed appendages and a protective Chitinous exoskeleton",
                "Cockroach, Butterfly, Crab, Scorpion, Honeybee"),
            PhylumRow("मृदुकाय प्राणी (Mollusca)", "मोलस्का (कोमल शरीर)", "Phylum Mollusca",
                "दुसरा सर्वात मोठा संघ; मऊ व बुळबुळीत शरीर, प्रावार (Mantle) ज्यातून कॅल्शियमयुक्त शंख/कवच स्रवते",
                "दूसरा विशाल संघ; कोमल बिना खंड का शरीर व मैंटल (Mantle) से निर्मित कैल्शियम कार्बोनेट कवच",
                "Second largest phylum with soft unsegmented body divided into head, foot & visceral mass inside calcareous Mantle shell",
                "Octopus, Snail (Pila), Bivalve (Unio), Sepia"),
            PhylumRow("कंटकचर्मी प्राणी (Echinodermata)", "इकाइनोडर्मेटा (कंटकत्वची)", "Phylum Echinodermata",
                "केवळ समुद्री प्राणी; त्वचेवर कॅल्शियम कार्बोनेटचे काटे, पंच-अरीय सममिती व जलवाहिनी नलिकापाद",
                "पूर्णतः समुद्री जीव; त्वचा पर कैल्शियम युक्त काँटे, पञ्च-अरीय सममिति और नाल-पाद (Tube feet)",
                "Exclusively marine spiny-skinned animals with Penta-radial symmetry and Tube feet for locomotion",
                "Starfish (Asterias), Sea-urchin, Brittle star, Sea-cucumber"),
            PhylumRow("अर्धसमपृष्ठरज्जू (Hemichordata)", "हेमीकॉर्डेटा", "Phylum Hemichordata",
                "शुंड (Proboscis), गळपट्टी (Collar) व धड; शुंडेतच मर्यादित पृष्ठरज्जू — असमपृष्ठरज्जू व समपृष्ठरज्जूंमधील दुवा",
                "शुंड, कॉलर व धड़ में विभाजित; केवल शुंड में पृष्ठरज्जु — अकशेरुकी व कशेरुकी के बीच संयोजक कड़ी",
                "Body divided into Proboscis, Collar, and Trunk; Notochord confined to proboscis — link between Non-chordates & Chordates",
                "Balanoglossus, Saccoglossus"),
            PhylumRow("मत्स्य वर्ग (Pisces)", "मत्स्य वर्ग (Pisces)", "Class Pisces",
                "शीतरक्ती जलचर कशेरुकी, दोन्ही टोकांना निमुळते शरीर, कल्ल्यांद्वारे (Gills) श्वसन व द्वि-कप्पी हृदय",
                "शीतरक्त जलीय कशेरुकी, धारारेखीय शरीर, गलफड़ों (Gills) से श्वसन एवं द्विकक्षीय हृदय",
                "Cold-blooded aquatic vertebrates with streamlined spindle body, paired fins, Gill respiration & 2-chambered heart",
                "Rohu, Pomfret, Shark (Scoliodon), Sting ray, Electric ray"),
            PhylumRow("उभयचर वर्ग (Amphibia)", "उभयचर वर्ग (Amphibia)", "Class Amphibia",
                "पाणी व जमीन दोन्हीवर राहणारे शीतरक्ती प्राणी; ओलसर श्लेष्मयुक्त त्वचा, बाह्य कर्णपटल व तीन-कप्पी हृदय",
                "जल व थल दोनों में वास, नग्न व नम त्वचा (त्वचीय/फुफ्फुसीय श्वसन) तथा तीन कक्षीय हृदय",
                "Cold-blooded dual-habitat vertebrates with moist scaleless glandular skin, tympanum & 3-chambered heart",
                "Frog (Rana), Toad, Salamander"),
            PhylumRow("सरीसृप वर्ग (Reptilia)", "सरीसृप वर्ग (Reptilia)", "Class Reptilia",
                "भूचर सरपटणारे पहिले खरे शीतरक्ती प्राणी; कोरडी खवलेयुक्त त्वचा, पायांना नखे व अपूर्ण ४-कप्पी हृदय",
                "रेंगकर चलने वाले शीतरक्त प्राणी; शुष्क शल्कमय त्वचा, नाखूनयुक्त पंजे व सामान्यतः 3-कक्षीय (मगर में 4) हृदय",
                "Cold-blooded creeping vertebrates with dry scaly skin, clawed digits, and lungs (3-chambered heart, 4 in crocodile)",
                "Tortoise, Wall Lizard, Cobra, Crocodile"),
            PhylumRow("पक्षी वर्ग (Aves)", "पक्षी वर्ग (Aves)", "Class Aves",
                "उष्णरक्ती (Warm-blooded) प्राणी; हवेत उडण्यासाठी पंखांमध्ये रूपांतरित अग्रपाद, पोकळ हाडे व ४-कप्पी हृदय",
                "समतापी (उष्णरक्त) कशेरुकी; पंखों में रूपांतरित अग्रपाद, हल्की खोखली हड्डियाँ, चोंच व 4-कक्षीय हृदय",
                "Warm-blooded aerial vertebrates with feathers, forelimbs modified into wings, pneumatic hollow bones & 4-chambered heart",
                "Peacock, Pigeon, Penguin, Ostrich, Eagle"),
            PhylumRow("सस्तन वर्ग (Mammalia)", "स्तनधारी वर्ग (Mammalia)", "Class Mammalia",
                "सर्वात प्रगत उष्णरक्ती प्राणी; दुग्धग्रंथी (Mammary glands) व त्वचेवर केस, बाह्य कर्णपाली आणि ४-कप्पी हृदय",
                "सर्वाधिक विकसित समतापी वर्ग; दुग्धग्रंथियाँ, शरीर पर बाल, बाह्य कर्ण पल्लव व 4-कक्षीय हृदय",
                "Warm-blooded vertebrates distinguished by Mammary glands, hair/fur on skin, external Pinna, diaphragm & 4-chambered heart",
                "Human, Bat, Whale, Elephant, Kangaroo"),
            PhylumRow("चक्रमुखी / सायक्लोस्टोमाटा (Cyclostomata)", "साइक्लोस्टोमेटा", "Class Cyclostomata",
                "हनुविरहित (Jawless) चूषकी गोलाकार तोंड असलेले कशेरुकी, खवलेरहित मृदू त्वचा व बाह्यपरजीवी जीवन",
                "जबड़े-रहित (Jawless) चूसक गोल मुख वाले आदिम कशेरुकी, शल्कहीन कोमल त्वचा व अस्थिरहित अंतःकंकाल",
                "Jawless primitive vertebrates featuring suctorial circular mouth, scaleless soft skin & cartilaginous skeleton",
                "Petromyzon (Lamprey), Myxine (Hagfish)")
        )
        phyla.forEachIndexed { idx, ph ->
            val marks = if (idx % 3 == 0) 3 else 2
            addQ(
                5, marks, 1400 + idx * 9,
                "[$marks गुण - प्राणी वर्गीकरण] ${ph.nameM} या गटाची चार प्रमुख शारीरिक वैशिष्ट्ये व दोन उदाहरणे सविस्तर लिहा.",
                "[$marks अंक - प्राणी वर्गीकरण] ${ph.nameH} संघ/वर्ग की चार प्रमुख विशेषताएँ एवं दो उदाहरण लिखिए।",
                "[$marks Marks - Animal Classification] State four characteristic features and two textbook examples of ${ph.nameE}.",
                "${ph.traitsM}. उदाहरणे: ${ph.exStr}.",
                listOf(
                    "सर्व सदस्यांमध्ये पृष्ठरज्जू, उडण्यासाठी पोकळ हाडे व दुग्धग्रंथी एकत्रितपणे आढळतात.",
                    "या गटातील प्राणी प्रकाशसंश्लेषण करून स्वतःचे अन्न स्वतः पानांप्रमाणे तयार करतात.",
                    "हे सर्व एकपेशीय आदिकेंद्रकी जीवाणू असून त्यांच्यात कोणत्याही ऊती नसतात."
                ),
                "**${ph.nameM} ($marks गुण बोर्ड उत्तर):**\n• **१) प्रमुख शारीरिक लक्षणे:** ${ph.traitsM}.\n• **२) पाठ्यपुस्तक उदाहरणे:** ${ph.exStr}.",
                "${ph.traitsH}। प्रमुख उदाहरण: ${ph.exStr}।",
                listOf(
                    "इन सभी में दूध पिलाने वाली ग्रंथियाँ, खोखली हड्डियाँ और जबड़े रहित चूसक एक साथ पाए जाते हैं।",
                    "ये सभी जीव हरितलवक द्वारा प्रकाश संश्लेषण से अपना भोजन स्वयं बनाते हैं।",
                    "ये सूक्ष्म एककोशिकीय प्रोकैरियोटिक जीवाणु हैं जिनमें कोशिका झिल्ली अनुपस्थित होती है।"
                ),
                "**${ph.nameH} ($marks अंक मॉडल उत्तर):**\n• **1) प्रमुख लक्षण:** ${ph.traitsH}।\n• **2) उदाहरण:** ${ph.exStr}।",
                "Key traits: ${ph.traitsE}. Examples: ${ph.exStr}.",
                listOf(
                    "Members possess hollow pneumatic wings, mammary glands, and chlorophyll chloroplasts simultaneously.",
                    "They are strictly unicellular prokaryotic bacteria lacking nuclear membranes or tissues.",
                    "Every species in this taxon lives exclusively inside terrestrial volcanic lava craters."
                ),
                "**${ph.nameE} ($marks Marks Board Answer):**\n• **1) Characteristic Features:** ${ph.traitsE}.\n• **2) Examples:** ${ph.exStr}."
            )
        }

        // =====================================================================
        // 5. Ch 7: Parametric Applied Microbiology Matrix (12 unique 2M)
        // =====================================================================
        data class MicrobeRow(val microbe: String, val roleM: String, val roleH: String, val roleE: String)
        val microbes = listOf(
            MicrobeRow("Lactobacillus (लॅक्टोबॅसिलस)", "दुधाचे दह्यात रूपांतर (लॅक्टोजचे लॅक्टिक आम्लात किण्वन) व प्रोबायोटिक्स निर्मिती", "दूध से दही जमाना (लैक्टोज का लैक्टिक अम्ल में किण्वन) एवं प्रोबायोटिक्स", "Ferments lactose into lactic acid coagulating milk proteins for yoghurt, curd & probiotics"),
            MicrobeRow("Saccharomyces cerevisiae (बेकर यीस्ट)", "मका/बार्ली/ऊसमळीपासून इथेनॉल जैवइंधन व पाव-केक स्पंजी बनवण्यासाठी CO₂ किण्वन", "चीनी/शीरे से इथेनॉल जैव-ईंधन तथा ब्रेड स्पंजी बनाने हेतु किण्वन", "Alcoholic fermentation making bread spongy via CO₂ & producing bio-ethanol fuel from molasses"),
            MicrobeRow("Acetobacter (ॲसिटोबॅक्टर)", "इथेनॉलचे सूक्ष्मजैविक ऑक्सिडीकरण करून खाद्य व्हिनेगर (४% ॲसेटिक आम्ल) तयार करणे", "इथेनॉल के सूक्ष्मजैविक ऑक्सीकरण से सिरका (एसिटिक अम्ल) निर्माण", "Microbial oxidation of ethanol yielding vinegar (4% acetic acid) used in pickles & sauces"),
            MicrobeRow("Xanthomonas (झँथोमोनास)", "खडबडीतपणा व दाटपणा आणणारे 'झँथन गम' (Xanthan Gum) आईस्क्रीम, टूथपेस्ट व रंगात वापर", "आइसक्रीम, टूथपेस्ट व चाकलेट में गाढ़ापन लाने हेतु 'ज़ैंथन गम' उत्पादन", "Ferments starch/molasses into Xanthan gum imparting thickness to ice-creams, toothpaste & pigments"),
            MicrobeRow("Aspergillus niger", "जांभळ्या बुरशीद्वारे 'सायट्रिक आम्ल', ग्लुकोनिक आम्ल व शीतपेये-कँडी उद्योगात स्वाद निर्माण", "शीतल पेय व मिठाइयों में प्रयुक्त 'सिट्रिक अम्ल' तथा ग्लूकोनिक अम्ल उत्पादन", "Industrial production of Citric Acid and Gluconic Acid used in beverages, toffees & pharma"),
            MicrobeRow("Alcanivorax borkumensis & Pseudomonas", "समुद्रातील तेलगळती स्वच्छ करण्यासाठी हायड्रोकार्बनोक्लास्टिक (HCB) जिवाणूंद्वारे तेलाचे CO₂ व पाण्यात विघटन", "समुद्री तेल रिसाव (Oil Spill) स्वच्छ करने हेतु हाइड्रोकार्बन का CO₂ व जल में अपघटन", "Hydrocarbonoclastic bacteria degrading marine oil spills rapidly into harmless CO₂ and water"),
            MicrobeRow("Acidobacillus ferrooxidans", "तांबे, लोह व युरेनियम खाणींच्या द्रावणातून (Leaching) पर्यावरणास अनुकूल धातू निष्कर्षण व सल्फ्युरिक आम्ल नियंत्रण", "ताँबा-यूरेनियम खनिज निक्षालन व अम्लीय खान जल शोधन (Bio-mining)", "Bio-leaching converts metal sulphides in low-grade copper/uranium ores into extractable soluble salts"),
            MicrobeRow("Geobacter", "जमिनीतील विषारी युरेनियम क्षारांचे अविद्राव्य युरेनियम क्षारांत रूपांतर करून भूजल प्रदूषण रोखणे", "भूजल से घुलनशील विषैले यूरेनियम को अविलेय लवण में बदलकर स्वच्छ करना", "Converts soluble toxic Uranium compounds in contaminated groundwater into insoluble harmless precipitates"),
            MicrobeRow("Phanerochaete chrysosporium", "लाकडाचा लगदा व कागद उद्योगातील रंगीत व विषारी 'लिग्निन' प्रदूषकांचे जैवविघटन करणे", "कागज उद्योग के कचरे में मौजूद विषैले लिग्निन रंजकों का जैव-अपघटन", "White-rot fungus breaking down toxic lignin dyes in paper/pulp industrial effluent"),
            MicrobeRow("Rhizobium व Azotobacter", "हवेतील मुक्त नायट्रोजनचे जमिनीत स्थिरीकरण करून रासायनिक खतांशिवाय पिकांची सुपीकता वाढवणे", "रासायनिक खाद के बिना वायुमंडलीय नाइट्रोजन स्थिरीकरण से मृदा उर्वरता बढ़ाना (जैव-उर्वरक)", "Biofertilizers fixing atmospheric N₂ symbiotically (Rhizobium) or free-living (Azotobacter) into nitrates"),
            MicrobeRow("Spinosad (स्पायनोसॅड - Saccharopolyspora spinosa)", "रासायनिक कीटकनाशकांऐवजी सुरक्षित जैविक कीटकनाशक म्हणून शेतीतील अळ्यांचे नियंत्रण", "रासायनिक कीटनाशक के सुरक्षित विकल्प के रूप में जैविक कीटनाशक (Bio-pesticide)", "Biodegradable microbial bio-pesticide produced by fermentation to eliminate crop pests without soil toxicity"),
            MicrobeRow("Ideonella sakaiensis", "समुद्राकाठी व कचऱ्यातील न कुजणाऱ्या PET प्लास्टिक बाटल्यांचे विघटन करण्याची क्षमता असलेला जिवाणू", "PET प्लास्टिक बोतलों का जैविक अपघटन करने में सक्षम सूक्ष्मजीव", "Bacteria secreting PETase enzymes capable of breaking down stubborn PET plastic polymers")
        )
        microbes.forEachIndexed { idx, m ->
            addQ(
                6, 2, 1500 + idx * 7,
                "[२ गुण - उपयोजित सूक्ष्मजीवशास्त्र] '${m.microbe}' या सूक्ष्मजीवाचे औद्योगिक, कृषी किंवा पर्यावरणीय महत्त्व सोदाहरण स्पष्ट करा.",
                "[2 अंक - अनुप्रयुक्त सूक्ष्मजीवविज्ञान] '${m.microbe}' सूक्ष्मजीव की औद्योगिक, कृषि अथवा पर्यावरणीय उपयोगिता स्पष्ट कीजिए।",
                "[2 Marks - Applied Microbiology] Explain the specific industrial, agricultural, or environmental application of '${m.microbe}'.",
                m.roleM,
                listOf(
                    "या सूक्ष्मजीवाचा वापर केवळ मानवी मेंदूत क्षयरोग व कॉलरा पसरवण्यासाठीच होतो.",
                    "हा सूक्ष्मजीव केवळ अंतराळातील उपग्रहांना सौर ऊर्जा पुरवण्याचे कार्य करतो.",
                    "याचा वापर औद्योगिक दृष्ट्या कोणतीही उप-उत्पादने न बनता प्लास्टिक तयार करण्यापुरता मर्यादित आहे."
                ),
                "**${m.microbe} (२ गुण बोर्ड उत्तर):**\n• **उपयोग व कार्य:** ${m.roleM}.\n• **महत्त्व:** सूक्ष्मजीवांच्या किण्वन व जैवरासायनिक गुणधर्मांमुळे पर्यावरणपूरक व कमी खर्चाचे उत्पादन शक्य होते.",
                m.roleH,
                listOf(
                    "इसका उपयोग केवल मनुष्यों में संक्रामक रोग फैलाने के लिए किया जाता है।",
                    "यह सूक्ष्मजीव केवल अंतरिक्ष उपग्रहों में सौर बैटरी चार्ज करने हेतु होता है।",
                    "यह कृषि और पर्यावरण में हमेशा विषैले प्लास्टिक कचरे का निर्माण करता है।"
                ),
                "**${m.microbe} (2 अंक मॉडल उत्तर):**\n• **अनुप्रयोग:** ${m.roleH}।\n• **लाभ:** रासायनिक प्रक्रियाओं की तुलना में स्वच्छ व कम तापमान पर प्रभावी।",
                m.roleE,
                listOf(
                    "This microbe serves exclusively as an untreatable hospital pathogen causing cholera outbreaks.",
                    "It functions strictly inside nuclear power cores as a metallic neutron moderator.",
                    "Its biological role is limited to hardening ocean oil spills into permanent plastic sheets."
                ),
                "**${m.microbe} (2 Marks Board Answer):**\n• **Specific Application:** ${m.roleE}.\n• **Significance:** Eco-friendly microbial catalysis minimizes toxic chemical waste and lowers energy costs."
            )
        }

        // =====================================================================
        // 6. Ch 8: Parametric Cell Biology & Biotechnology Crops/Applications (10 unique 3M)
        // =====================================================================
        data class BiotechCase(val titleM: String, val titleH: String, val titleE: String, val ansM: String, val ansH: String, val ansE: String)
        val biotechs = listOf(
            BiotechCase("बीटी कापूस (Bt Cotton)", "बीटी कपास (Bt Cotton)", "Bt Cotton (GM Crop)",
                "Bacillus thuringiensis चे जनुक कापसात टाकल्याने बोंडअळीच्या (Bollworm) आतड्यात विषारी प्रथिन सक्रिय होऊन अळी मरते व रासायनिक फवारणी टळते.",
                "बैसिलस थुरिंजिएंसिस का जीन डालने से कपास पौधे में बना विषैला प्रोटीन बॉलवर्म इल्ली को नष्ट करता है।",
                "Cry toxin gene from Bacillus thuringiensis inserted into cotton fatally paralyzes Bollworm larvae gut, slashing chemical pesticide sprays."),
            BiotechCase("सुवर्ण तांदूळ (Golden Rice)", "गोल्डन राइस (Golden Rice)", "Golden Rice (Biofortified Crop)",
                "तांदळात बीटा-कॅरोटीन (जीवनसत्त्व A पूर्वगामी) तयार करणारे जनुक घालून सर्वसामान्य भातापेक्षा २३ पट जास्त जीवनसत्त्व A मिळवून रातांधळेपणा रोखला जातो.",
                "चावल में बीटा-कैरोटीन (विटामिन A) बनाने वाला जीन डालकर 23 गुना अधिक विटामिन A युक्त किस्म बनाई गई।",
                "Genetically engineered rice synthesizing Beta-carotene (Pro-Vitamin A) at 23x normal levels to combat childhood blindness."),
            BiotechCase("मूलपेशी (Stem Cells) व अवयव पुनरुज्जीवन", "मूल कोशिकाएँ (Stem Cells) एवं प्रत्यारोपण", "Stem Cells & Regenerative Therapy",
                "भ्रूणातील (Embryonic) व प्रौढ अस्थिमज्जा/नाळतील मूलपेशी कोणत्याही ऊती-अवयांत रूपांतरित होऊ शकतात; पार्किन्सन, मधुमेह, यकृत-हृदय उपचार व अवयव निर्मितीसाठी उपयुक्त.",
                "भ्रूणीय व वयस्क अस्थिमज्जा की मूल कोशिकाएँ शरीर के किसी भी अंग की कोशिका में बदल सकती हैं; मधुमेह, पार्किंसन व अंग प्रत्यारोपण में सहायक।",
                "Pluripotent embryonic & adult bone-marrow/umbilical stem cells differentiate into specialized tissues, treating diabetes, Parkinson's & organ failure."),
            BiotechCase("डीएनए फिंगरप्रिंटिंग (DNA Fingerprinting)", "डीएनए फिंगरप्रिंटिंग", "DNA Fingerprinting",
                "प्रत्येक व्यक्तीच्या DNA चा नमुना ठशासारखा अद्वितीय असतो; गुन्हे अन्वेषण, ओळख पटवणे व पितृत्व/मातृत्व वादाचा निर्णायक पुरावा ठरतो.",
                "प्रत्येक व्यक्ति का DNA अनुक्रम विशिष्ट होता है; अपराध जांच, लापता व्यक्ति पहचान व पैतृकता विवाद सुलझाने में उपयोगी।",
                "Unique individual DNA nucleotide sequences enable forensic crime investigation, victim identification & biological parentage verification."),
            BiotechCase("पशुसंवर्धन व क्लोनिंग (Dolly Sheep Cloning)", "क्लोनिंग (डॉली भेड़) एवं पशुसंवर्धन", "Animal Cloning (Dolly) & Hybridization",
                "कायिक पेशीतील केंद्रक केंद्रकविरहित अंडपेशीत रोपण करून मूळ प्राण्याची हुबेहूब आनुवंशिक प्रतिकृती (Clone) तयार करता येते (१९९६ - डॉली मेंढी).",
                "कायिक कोशिका के केंद्रक को केंद्रकरहित अंडाणु में डालकर आनुवंशिक प्रतिरूप तैयार किया गया (1996 में डॉली भेड़)।",
                "Somatic cell nuclear transfer into an enucleated ovum yields a genetically identical organism clone (first mammal: Dolly the sheep, 1996)."),
            BiotechCase("खाद्य लसी (Edible Vaccines)", "खाद्य टीके (Edible Vaccines)", "Edible Vaccines (Transgenic Potatoes)",
                "रोगजंतूंचे प्रतिजन तयार करणारे जनुक बटाटा/केळ्यांत टाकल्यास कच्चे अन्न खाल्ल्यावर रोगप्रतिकारक शक्ती निर्माण होते — थंड साखळी व सुईची गरज नसते.",
                "रोगजनक एंटीजन बनाने वाले जीन को आलू आदि में डालकर तैयार खाद्य टीके बिना सुई व कोल्ड-स्टोरेज के प्रतिरक्षा देते हैं।",
                "Transgenic potatoes expressing pathogen antigens immunize consumers orally without cold-chain refrigeration or painful injections."),
            BiotechCase("ह्युम्युलिन (मानवी इन्सुलिन निर्मिती)", "मानव इंसुलिन (Humulin) उत्पादन", "Recombinant Human Insulin",
                "इन्सुलिन तयार करणारे मानवी जनुक E. coli जिवाणूत सोडून मधुमेही रुग्णांसाठी सुरक्षित व मुबलक मानवी इन्सुलिन स्वस्तात तयार केले जाते.",
                "मानव इंसुलिन जीन को E. coli जीवाणु में प्रविष्ट कर मधुमेह रोगियों हेतु शुद्ध व सस्ता इंसुलिन निर्मित किया जाता है।",
                "Human insulin gene cloned inside E. coli bacteria mass-produces safe, affordable recombinant insulin for diabetes management."),
            BiotechCase("हरित क्रांती व श्वेत क्रांती (Dr. Swaminathan & Dr. Kurien)", "हरित क्रांति एवं श्वेत क्रांति", "Green Revolution & White Revolution",
                "डॉ. एम. एस. स्वामीनाथन यांनी संकरित उच्च-उत्पादन बियाण्यांनी अन्नधान्य क्रांती आणली, तर डॉ. वर्गीस कुरियन यांनी आनंद (Amul) सहकाराने दूध उत्पादन विक्रमी केले.",
                "डॉ. एम. एस. स्वामीनाथन ने उच्च उपज बीजों से हरित क्रांति तथा डॉ. वर्गीज कुरियन ने सहकारिता से श्वेत (दुग्ध) क्रांति की।",
                "Dr. M.S. Swaminathan pioneered Green Revolution using dwarf high-yield crops; Dr. Verghese Kurien led Operation Flood (White Revolution)."),
            BiotechCase("फायटोरेमेडीएशन (Phytoremediation)", "पादप-उपचार (Phytoremediation)", "Phytoremediation of Toxic Soils",
                "मोहरी, सूर्यफूल व टेरिस व्हिटाटा यांसारख्या वनस्पती जमिनीतील आर्सेनिक, सेलेनियम व जड धातू विष शोषून जमीन व पाणी नैसर्गिकरीत्या स्वच्छ करतात.",
                "सूरजमुखी, सरसों व टेरिस विटाटा जैसे पौधे मिट्टी से आर्सेनिक, सेलेनियम व भारी धातु विष सोखकर पर्यावरण शुद्ध करते हैं।",
                "Plants like Pteris vittata, Sunflower & Mustard absorb Arsenic, Uranium & heavy metals from polluted soil and industrial sites."),
            BiotechCase("अवयव व देहदान (Organ & Body Donation)", "अंगदान एवं देहदान", "Organ & Body Donation Ethics",
                "ब्रेन-डेड दात्याकडून हृदय, यकृत, मूत्रपिंड, नेत्रपटल दान केल्यास अनेक रुग्णांना नवे जीवन मिळते आणि देहदानाने वैद्यकीय शिक्षण समृद्ध होते.",
                "मस्तिष्क-मृत (Brain-dead) व्यक्ति के हृदय, यकृत, गुर्दे व नेत्रदान से अनेक जीवन बचते हैं तथा देहदान चिकित्सा शोध में सहायक है।",
                "Posthumous/Brain-dead donation of kidneys, liver, heart & corneas saves multiple lives while body donation advances anatomical medical training.")
        )
        biotechs.forEachIndexed { idx, b ->
            addQ(
                7, 3, 1600 + idx * 11,
                "[३ गुण - जैवतंत्रज्ञान] ${b.titleM} या उपक्रमाचे वैज्ञानिक तत्त्व व समाजोपयोगी फायदे सविस्तर लिहा.",
                "[3 अंक - जैव प्रौद्योगिकी] ${b.titleH} का वैज्ञानिक सिद्धांत एवं मानवीय लाभ विस्तार से स्पष्ट कीजिए।",
                "[3 Marks - Biotechnology] Explain the scientific mechanism and societal benefits of ${b.titleE}.",
                b.ansM,
                listOf(
                    "या तंत्रात जनुके पूर्णपणे नष्ट करून सजीवांचे रूपांतर निर्जीव खनिजांमध्ये केले जाते.",
                    "हे केवळ प्रयोगशाळेतील काचेच्या नळीत बंद असून मानवी शेती वा आरोग्याशी त्याचा संबंध नाही.",
                    "यामुळे सर्व पिके दोन दिवसांत सुकून जातात आणि जमिनीची नापीक क्षमता वाढते."
                ),
                "**${b.titleM} (३ गुण बोर्ड उत्तर):**\n• **वैज्ञानिक तत्त्व व फायदा:** ${b.ansM}\n• **निष्कर्ष:** जैवतंत्रज्ञानामुळे रोगनिदान, अन्नसुरक्षा व शाश्वत पर्यावरण संरक्षण वेगाने शक्य होते.",
                b.ansH,
                listOf(
                    "इसमें सभी जीन नष्ट कर जीवों को निर्जीव खनिजों में बदल दिया जाता है।",
                    "यह केवल सैद्धांतिक नियम है जिसका कृषि या चिकित्सा से कोई व्यावहारिक संबंध नहीं।",
                    "इसके उपयोग से मृदा प्रदूषण सौ गुना बढ़ जाता है।"
                ),
                "**${b.titleH} (3 अंक मॉडल उत्तर):**\n• **तंत्र व लाभ:** ${b.ansH}।",
                b.ansE,
                listOf(
                    "It destroys cellular DNA completely to turn living crops into inert mineral deposits.",
                    "It exists purely as a mathematical model with zero agricultural or medical application.",
                    "It accelerates chemical soil poisoning and eliminates beneficial pollinators worldwide."
                ),
                "**${b.titleE} (3 Marks Board Answer):**\n• **Mechanism & Benefit:** ${b.ansE}\n• **Impact:** Advances sustainable agriculture, clean remediation, and life-saving therapeutics."
            )
        }

        // =====================================================================
        // 7. Rich Curated 2M/3M/5M/10M Board Matrix Across Remaining Chapters (55 items -> total 118!)
        // =====================================================================
        data class BioBoardItem(
            val chIdx: Int, val marks: Int,
            val qM: String, val qH: String, val qE: String,
            val cM: String, val sM: String,
            val cH: String, val sH: String,
            val cE: String, val sE: String
        )
        val curated = listOf(
            // Ch 1: Heredity & Evolution (8 items)
            BioBoardItem(0, 3,
                "[३ गुण - आनुवंशिकता] प्रथिन संश्लेषणातील 'प्रतिलेखन' (Transcription), 'भाषांतरण' (Translation) व 'स्थानांतरण' (Translocation) हे तीनही टप्पे स्पष्ट करा.",
                "[3 अंक - आनुवंशिकता] प्रोटीन संश्लेषण के तीन चरण — प्रतिलेखन, भाषांतरण एवं स्थानांतरण स्पष्ट कीजिए।",
                "[3 Marks - Central Dogma] Explain Transcription, Translation, and Translocation in protein synthesis.",
                "DNA पासून mRNA बनणे (प्रतिलेखन), tRNA ने अमिनो आम्ले आणून mRNA कोडॉनशी जुळवणे (भाषांतरण) व रायबोसोम पुढे सरकणे (स्थानांतरण).",
                "**प्रथिन संश्लेषण (३ गुण):**\n• **१) प्रतिलेखन (Transcription):** केंद्रकातील DNA धाग्यावरील संदेशानुसार RNA पॉलिमरेजच्या साहाय्याने पूरक **mRNA** तयार होतो (T ऐवजी U).\n• **२) भाषांतरण (Translation):** पेशीद्रव्यातील रायबोसोमवर mRNA च्या त्रिकूट कोडॉनला पूरक अँटीकोडॉन असलेला **tRNA** अमिनो आम्ले आणून पेप्टाइड बंधाने जोडतो.\n• **३) स्थानांतरण (Translocation):** रायबोसोम एका कोडॉनच्या अंतराने सरकत राहून संपूर्ण प्रथिन साखळी पूर्ण करतो.",
                "DNA से mRNA बनना (प्रतिलेखन), tRNA द्वारा कोडॉन अनुसार अमीनो अम्ल जोड़ना (भाषांतरण) व राइबोसोम का आगे खिसकना (स्थानांतरण)।",
                "**प्रोटीन संश्लेषण (3 अंक):**\n• **1) प्रतिलेखन:** DNA से पूरक mRNA का निर्माण (थाइमिन की जगह यूरेसिल)।\n• **2) भाषांतरण:** tRNA पूरक एंटीकोडॉन से अमीनो अम्ल लाकर पेप्टाइड बंध बनाता है।\n• **3) स्थानांतरण:** राइबोसोम mRNA पर एक-एक कोडॉन आगे सरकता जाता है।",
                "DNA→mRNA (Transcription in nucleus), tRNA matching anticodon to mRNA codons to link amino acids (Translation), and ribosome shifting codon-by-codon (Translocation).",
                "**Central Dogma Protein Synthesis (3 Marks):**\n• **1) Transcription:** Synthesis of complementary **mRNA** strand from DNA template in nucleus (Uracil replaces Thymine).\n• **2) Translation:** In cytoplasm, **tRNA** brings specific amino acids matching mRNA triplet codons onto ribosomes.\n• **3) Translocation:** Ribosome slides along mRNA one triplet codon at a time while amino acids link via peptide bonds."),
            BioBoardItem(0, 5,
                "[दीर्घोत्तरी - ५ गुण] उत्क्रांतीचे कोणतेही चार महत्त्वाचे पुरावे (Evidences of Evolution) सोदाहरण स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] विकास (Evolution) के चार प्रमुख प्रमाण उदाहरण सहित स्पष्ट कीजिए।",
                "[5 Marks Long Answer] Describe four major Evidences of Evolution (Morphological, Anatomical, Vestigial, Palaeontological / Embryological) with examples.",
                "बाह्यरूपी व शरीररचना पुरावे (समजात अवयव), अवशेषांग (आंत्रपुच्छ), जीवाश्म व कार्बन-१४ वयमापन, तसेच प्रारंभिक गर्भसाम्य सर्वांचे पूर्वज एक असल्याचे सिद्ध करतात.",
                "**उत्क्रांतीचे पुरावे (५ गुण संपूर्ण उत्तर):**\n• **१) बाह्यरूपी पुरावे:** विविध प्राण्यांचे तोंड, डोळे, नाक व वनस्पतींच्या पानांची रचना यांत समानता दिसते.\n• **२) शरीररचना पुरावे:** मानवाचा हात, बैलाचा पाय, वटवाघळाचा पंख व देवमाशाचा पर यांच्या हाडांच्या सांध्यांत मूलभूत साम्य आहे.\n• **३) अवशेषांग (Vestigial):** निरुपयोगी अवयव उदा. आंत्रपुच्छ, अक्कलदाढ, कानाचे स्नायू व माकडहाड.\n• **४) पुराजीवविज्ञान व C-14:** गाडलेले जीवाश्म व आर्किओप्टेरिक्ससारखे जोडणारे दुवे; C-14 किरणोत्सर्गाने वय ठरवतात.\n• **५) भ्रूणविज्ञान:** मासा, ससा व मानवाचे प्रारंभिक गर्भ जवळपास सारखेच दिसतात.",
                "बाह्यरूपी समानता, अस्थि-संरचना समानता (हाथ/पंख/मीनपक्ष), अवशेषी अंग (अपेंडिक्स), C-14 जीवाश्म व आर्कियोप्टेरिक्स तथा भ्रूणीय समानता।",
                "**विकास के प्रमाण (5 अंक):**\n• **1) आकारिकीय प्रमाण:** पत्ती व चेहरे की संरचना में साम्यता।\n• **2) शारीरीय प्रमाण:** मानव हाथ, बैल पैर, चमगादड़ पंख व व्हेल मीनपक्ष की हड्डियों की समान संरचना।\n• **3) अवशेषी अंग:** अपेंडिक्स, अक्लदाढ़, पुच्छास्थि।\n• **4) जीवाश्म व C-14:** जीवाश्म परतें व आर्कियोप्टेरिक्स (सरीसृप-पक्षी कड़ी)।\n• **5) भ्रौणिकीय:** प्रारंभिक भ्रूण अवस्थाओं में समानता।",
                "Morphological similarity, Anatomical homologous bone plan (human arm/bat wing/whale flipper), Vestigial organs (appendix), Fossils & C-14 dating + connecting links (Archaeopteryx), and Embryological similarity.",
                "**Evidences of Evolution (5 Marks):**\n• **1) Morphological:** Similar mouth, eyes, ear positioning and leaf venation suggest common ancestry.\n• **2) Anatomical:** Identical bone architecture in human hand, cat foreleg, bat patagium & whale flipper despite different functions.\n• **3) Vestigial Organs:** Degenerated non-functional organs (Appendix, wisdom teeth, ear muscles, coccyx).\n• **4) Palaeontological:** Fossil strata + C-14 dating + connecting links (Peripatus, Duck-billed Platypus, Archaeopteryx).\n• **5) Embryological:** Striking similarity among early vertebrate embryos."),
            BioBoardItem(0, 3,
                "[३ गुण - उत्क्रांती सिद्धांत] डार्विनचा 'नैसर्गिक निवडीचा सिद्धांत' स्पष्ट करा व त्यावर घेण्यात आलेले तीन प्रमुख आक्षेप कोणते?",
                "[3 अंक - डार्विनवाद] डार्विन के प्राकृतिक चयन सिद्धांत की मुख्य बातें तथा उस पर उठाई गई तीन आपत्तियाँ लिखिए।",
                "[3 Marks - Darwinism] Explain Darwin's Theory of Natural Selection and state three major objections raised against it.",
                "'सक्षम तो जगतो' (Survival of the Fittest) तत्त्वानुसार निसर्ग उपयुक्त बदल निवडतो; मात्र डार्विनने उपयुक्त-निरुपयोगी बदलांचे कारण, मंद बदल व मधले टप्पे स्पष्ट केले नाहीत.",
                "**डार्विनचा सिद्धांत व आक्षेप (३ गुण):**\n• **सिद्धांत:** सर्व सजीव विपुल प्रजोत्पादन करतात व स्पर्धेत उपयुक्त बदल टिकणारेच जिवंत राहून ('सक्षम तो जगतो') नवीन प्रजाती घडवतात.\n• **तीन आक्षेप:** १) केवळ नैसर्गिक निवडीनेच उत्क्रांती होत नाही; २) उपयुक्त व निरुपयोगी बदलांचे स्पष्टीकरण नाही; ३) सावकाश व अचानक होणाऱ्या बदलांचा उल्लेख नाही.",
                "सक्षम की उत्तरजीविता सिद्धांत — प्रकृति लाभदायक लक्षण चुनती है; आपत्तियाँ: केवल प्राकृतिक चयन पर्याप्त नहीं, उपयोगी-अनुपयोगी भेद का अभाव व धीमे/अचानक परिवर्तन का अस्पष्ट कारण।",
                "**डार्विनवाद व सीमाएँ (3 अंक):**\n• **मुख्य बात:** अत्यधिक प्रजनन, जीवन संघर्ष व **'योग्यतम की उत्तरजीविता'**।\n• **3 आपत्तियाँ:** 1) केवल प्राकृतिक चयन एकमात्र कारण नहीं; 2) उपयोगी व अनुपयोगी परिवर्तनों की व्याख्या नहीं; 3) धीमे व आकस्मिक उत्परिवर्तनों का उल्लेख नहीं।",
                "Overproduction + struggle for existence → Survival of the fittest; Objections: natural selection isn't sole factor, didn't explain useful vs useless variations or sudden mutations.",
                "**Darwin's Theory & Objections (3 Marks):**\n• **Core Principle:** Organisms reproduce prolifically, compete, and beneficial traits persist (**Survival of the Fittest**).\n• **Three Objections:** 1) Natural selection is not the sole driver of evolution; 2) Failed to explain genetics behind useful vs useless modifications; 3) No distinction between slow & abrupt mutations."),
            BioBoardItem(0, 2,
                "[२ गुण - लॅमार्कवाद] लॅमार्कचा 'उपार्जित लक्षणांच्या संक्रमणाचा सिद्धांत' जिराफाच्या उदाहरणावरून स्पष्ट करा व तो का नाकारला गेला?",
                "[2 अंक - लैमार्कवाद] जिराफ के उदाहरण से लैमार्क का उपार्जित लक्षण सिद्धांत स्पष्ट करें; यह अमान्य क्यों हुआ?",
                "[2 Marks - Lamarckism] Explain Lamarck's theory using the giraffe's neck example and why it was later disproved.",
                "अवयवांचा जास्त वापर केल्यास ते विकसित होतात (उदा. उंच पाने खाताना जिराफाची मान लांब होणे); परंतु शरीरातील असे बदल पुढच्या पिढीत जनुकीयदृष्ट्या जात नाहीत.",
                "**लॅमार्कवाद (२ गुण):**\n• **तत्त्व:** सजीवांच्या इच्छेनुसार अवयवांच्या वापराने बदल घडतात (उदा. जिराफाची लांब मान, लोहाराचे मजबूत खांदे).\n• **त्रूटी:** शारीरिक बदलांचे संक्रमण होत नाही हे प्रयोगान्ती सिद्ध झाल्याने सिद्धांत अमान्य ठरला.",
                "अंगों के अधिक उपयोग से विकास (जिराफ की लंबी गर्दन); पर कायिक उपार्जित लक्षण अगली पीढ़ी में वंशागत नहीं होते अतः अमान्य।",
                "**लैमार्कवाद (2 अंक):**\n• जीवनकाल में अर्जित गुण (उपयोग-अनुपयोग) संतानों में जाने की धारणा (जिराफ की गर्दन) आनुवंशिक परीक्षणों में असत्य सिद्ध हुई।",
                "Use/disuse of organs modifies traits (giraffe stretching neck), yet somatic acquired traits aren't inherited genetically.",
                "**Lamarckism (2 Marks):**\n• **Claim:** Use/disuse of organs causes heritable changes (e.g., giraffe's elongated neck, blacksmith's arms).\n• **Rejection:** Experiments proved somatic acquired traits do not alter germ-cell DNA and aren't inherited."),
            BioBoardItem(0, 2,
                "[२ गुण - जातिउद्भव व मानव] 'जाती' (Species) व 'जातिउद्भव' (Speciation) म्हणजे काय? कोणते घटक त्यास कारणीभूत ठरतात?",
                "[2 अंक - जाति उद्भव] 'जाति (Species)' और 'जाति उद्भवन (Speciation)' क्या है? इसके प्रमुख कारक लिखिए।",
                "[2 Marks - Speciation] Define 'Species' and 'Speciation', stating three isolating factors responsible for new species.",
                "नैसर्गिक फलनाद्वारे प्रजननक्षम संतती देणाऱ्या सजीवांचा गट म्हणजे 'जाती'; भौगोलिक व प्रजननीय अलगीकरण तसेच जनुकीय बदलांमुळे नवीन जाती निर्माण होतात.",
                "**जातिउद्भव (२ गुण):**\n• **व्याख्या:** समान लक्षणांच्या प्रजननक्षम सजीवांचा गट = जाती.\n• **कारणे:** अन्न-अधिवास भिन्नता, **भौगोलिक अलगीकरण** (डोंगर/नद्या), **प्रजननीय अलगीकरण** व जनुकीय विचलन.",
                "समान प्रजननक्षम जीवों का समूह 'जाति' है; भौगोलिक पृथक्करण, जनन अलगाव व आनुवंशिक परिवर्तन से नई जाति बनती है।",
                "**जाति उद्भवन (2 अंक):** आहार, भौगोलिक अवरोध व जनन पृथक्करण से पूर्वजों से नई प्रजातियों का निर्माण होता है।",
                "Species = group interbreeding to produce fertile offspring; Geographic isolation, Reproductive isolation & Genetic variation drive Speciation.",
                "**Speciation (2 Marks):**\n• **Species:** Group of organisms mating naturally to produce fertile offspring.\n• **Drivers:** Food/habitat shifts, **Geographical isolation** (rivers/mountains), **Reproductive isolation** & genetic drift."),

            // Ch 2: Life Processes Part 1 (8 items)
            BioBoardItem(1, 3,
                "[३ गुण - श्वसन] ऑक्सिश्वसन (Aerobic) आणि विनॉक्सिश्वसन (Anaerobic Respiration) यांतील प्रमुख चार फरक व उदाहरणे लिहा.",
                "[3 अंक - श्वसन] ऑक्सी श्वसन एवं अनॉक्सी श्वसन में चार प्रमुख अंतर व उदाहरण लिखिए।",
                "[3 Marks - Cellular Respiration] Distinguish between Aerobic and Anaerobic Respiration with ATP yield and examples.",
                "ऑक्सिश्वसनात O₂ लागतो (पूर्ण ऑक्सिडीकरण → CO₂+H₂O + ३८ ATP), तर विनॉक्सिश्वसनात O₂ शिवाय अपूर्ण विघटन होऊन अल्कोहोल/लॅक्टिक आम्ल व फक्त २ ATP मिळतात.",
                "**ऑक्सि विरुद्ध विनॉक्सिश्वसन (३ गुण):**\n• १) **ऑक्सिजन:** आवश्यक vs अनावश्यक.\n• २) **उत्पादे:** CO₂ + पाणी vs इथाईल अल्कोहोल (यीस्ट) किंवा लॅक्टिक आम्ल (स्नायू).\n• ३) **ऊर्जा:** **३८ ATP** vs केवळ **२ ATP**.\n• ४) **स्थळ:** पेशीद्रव्य + तंतुकणिका vs केवळ पेशीद्रव्य.",
                "ऑक्सी श्वसन में O₂ आवश्यक (38 ATP, CO₂+H₂O); अनॉक्सी में O₂ रहित अपूर्ण विघटन (2 ATP, अल्कोहल या लैक्टिक अम्ल)।",
                "**ऑक्सी बनाम अनॉक्सी श्वसन (3 अंक):**\n• 1) O₂ आवश्यक vs अनुपस्थित।\n• 2) 38 ATP vs 2 ATP।\n• 3) अंतिम उत्पाद CO₂+जल vs इथेनॉल (यीस्ट) / लैक्टिक अम्ल (पेशियाँ)।",
                "Aerobic uses O₂ yielding 38 ATP + CO₂ + H₂O across cytoplasm & mitochondria; Anaerobic lacks O₂ yielding 2 ATP + Ethanol/Lactic acid in cytoplasm.",
                "**Aerobic vs Anaerobic Respiration (3 Marks):**\n• **1) Oxygen:** Required vs Not required.\n• **2) ATP Yield:** **38 ATP** (complete oxidation) vs **2 ATP** (incomplete breakdown).\n• **3) End Products:** CO₂ + H₂O vs Ethyl alcohol (Yeast) / Lactic acid (exercising muscles).\n• **4) Location:** Cytoplasm + Mitochondria vs Cytoplasm only."),
            BioBoardItem(1, 5,
                "[दीर्घोत्तरी - ५ गुण] सूत्री विभाजन (Mitosis) आणि अर्धसूत्री विभाजन (Meiosis) यांची तुलना करून प्रकलविभाजनाच्या चार अवस्था स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] समसूत्री (Mitosis) व अर्धसूत्री (Meiosis) विभाजन की तुलना करें तथा सूत्री विभाजन की चारों प्रावस्थाएँ लिखिए।",
                "[5 Marks Long Answer] Compare Mitosis vs Meiosis and describe the four phases of Karyokinesis (PMAT) in Mitosis.",
                "कायिक पेशींत सूत्री विभाजनाने दोन द्विगुणित (2n) जन्यपेशी (पूर्वावस्था, मध्यावस्था, पश्चावस्था, अंत्यावस्था), तर जनन पेशींत अर्धसूत्री विभाजनाने चार एकगुणित (n) युग्मक तयार होतात.",
                "**सूत्री विरुद्ध अर्धसूत्री विभाजन (५ गुण):**\n• **१) सूत्री विभाजन (Mitosis - कायिक पेशी, वाढ व जखमा भरणे):** एका द्विगुणित (2n) पेशीपासून **२ समान (2n)** पेशी तयार होतात:\n  - *पूर्वावस्था:* गुणसूत्रे जाड, केंद्रकावरण अदृश्य.\n  - *मध्यावस्था:* गुणसूत्रे विषुववृत्तीय प्रतलात.\n  - *पश्चावस्था:* अर्धगुणसूत्रे विरुद्ध ध्रुवांवर खेचली जातात.\n  - *अंत्यावस्था:* दोन नवीन जन्य केंद्रके व नंतर पेशीद्रव्य विभाजन.\n• **२) अर्धसूत्री (Meiosis - जनन पेशी):** पारगतीसह (Crossing over) **४ एकगुणित (n)** युग्मके तयार होतात, ज्यामुळे जनुकीय विविधता टिकते.",
                "समसूत्री (कायिक कोशिका: 2 समान 2n कोशिकाएँ; PMAT चरण) बनाम अर्धसूत्री (जनन कोशिका: क्रॉसिंग-ओवर सहित 4 अगुणित n युग्मक)।",
                "**समसूत्री बनाम अर्धसूत्री विभाजन (5 अंक):**\n• **समसूत्री (Mitosis):** कायिक कोशिकाओं में वृद्धि व मरम्मत हेतु; **PMAT** (पूर्वावस्था, मध्यावस्था, पश्चावस्था, अंत्यावस्था) द्वारा 2 समान 2n कोशिकाएँ।\n• **अर्धसूत्री (Meiosis):** जनन कोशिकाओं में 2 चरणों में क्रॉसिंग-ओवर सहित 4 अगुणित (n) युग्मक बनते हैं।",
                "Mitosis (somatic growth/repair: 2 identical 2n cells via Prophase-Metaphase-Anaphase-Telophase) vs Meiosis (germ cells: crossing-over forming 4 haploid n gametes).",
                "**Mitosis vs Meiosis & Karyokinesis (5 Marks):**\n• **Mitosis (Somatic Cells):** Growth & wound healing producing **2 identical diploid (2n)** daughter cells across 4 stages: **Prophase** (chromosomes condense), **Metaphase** (equatorial alignment), **Anaphase** (chromatids pulled to poles), **Telophase** (2 nuclei reform) + Cytokinesis.\n• **Meiosis (Germ Cells):** Meiosis I (genetic crossing-over) & II yield **4 haploid (n) gametes**, maintaining chromosome number and variation."),
            BioBoardItem(1, 2,
                "[शास्त्रीय कारणे द्या - २ गुण] अवघड व्यायाम केल्यानंतर आपल्या पायांचे व हातांचे स्नायू का दुखतात किंवा गोळे का येतात?",
                "[वैज्ञानिक कारण - 2 अंक] अत्यधिक व्यायाम के बाद हमारी मांसपेशियों में थकान व दर्द क्यों महसूस होता है?",
                "[Give Scientific Reason - 2 Marks] Why do we feel exhausted and experience muscle cramps after strenuous exercise?",
                "अपुरे ऑक्सिजन पुरवठ्यामुळे स्नायू पेशी विनॉक्सिश्वसन करतात, ज्यात अतिशय कमी (२ ATP) ऊर्जा व 'लॅक्टिक आम्ल' साचल्याने स्नायू दुखतात.",
                "**शास्त्रीय कारण (२ गुण):**\n• १) धावणे/व्यायामावेळी स्नायूंना जलद ऊर्जेची गरज असते, पण ऑक्सिजन अपुरा पडतो.\n• २) तेव्हा स्नायूपेशी **विनॉक्सिश्वसन** करतात.\n• ३) त्यात अत्यल्प ऊर्जा (२ ATP) मिळते व उपउत्पादन म्हणून **लॅक्टिक आम्ल** साचून थकवा/गोळे येतात.",
                "ऑक्सीजन की कमी से पेशियाँ अनॉक्सी श्वसन करती हैं जिससे कम ऊर्जा (2 ATP) व लैक्टिक अम्ल जमा होने से दर्द/थकान होती है।",
                "**वैज्ञानिक कारण (2 अंक):**\n• कठिन व्यायाम में O₂ अपर्याप्त होने पर पेशियाँ अनॉक्सी श्वसन करती हैं, जिससे बहुत कम ऊर्जा व **लैक्टिक अम्ल** संचित होकर दर्द पैदा करता है।",
                "Oxygen deficit triggers anaerobic respiration in muscle cells producing very little ATP and accumulating Lactic Acid.",
                "**Scientific Reason (2 Marks):**\n• During vigorous exercise, oxygen demand outstrips supply.\n• Muscle cells switch to **anaerobic respiration**, generating minimal ATP while accumulating **Lactic Acid**, causing fatigue and cramps."),

            // Ch 3: Life Processes Part 2 (8 items)
            BioBoardItem(2, 5,
                "[दीर्घोत्तरी - ५ गुण] सपुष्प वनस्पतींमधील 'दुहेरी फलन' (Double Fertilization) प्रक्रिया आणि स्त्रीकेसराचे कार्य सविस्तर स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] आवृतबीजी पौधों में 'दोहरा निषेचन (Double Fertilization)' प्रक्रिया का सचित्र वर्णन कीजिए।",
                "[5 Marks Long Answer] Explain Sexual Reproduction in Flowering Plants, detailing Pollination and Double Fertilization.",
                "एका पुंयुग्मकाचे अंडपेशीशी संयोग (फलन → युग्मनज/भ्रूण) व दुसऱ्या पुंयुग्मकाचे दोन ध्रुवीय केंद्रकांशी संयोग (त्रिगुणित भ्रूणपोष/Endosperm) — यास दुहेरी फलन म्हणतात.",
                "**सपुष्प वनस्पतींतील दुहेरी फलन (५ गुण):**\n• १) परागकण कुक्षीवर पडल्यावर परागनलिका अंडाशयातील बीजांडापर्यंत वाढते व दोन **पुंयुग्मके** सोडते.\n• २) **पहिला संयोग (फलन):** एक पुंयुग्मक (n) अंडपेशीशी (n) संयोग पावून **युग्मनज (2n)** तयार होतो → पुढे भ्रूण बनतो.\n• **३) दुसरा संयोग (त्रिगुणित संयोग):** दुसरे पुंयुग्मक (n) दोन ध्रुवीय केंद्रकांशी (2n) संयोग पावून **भ्रूणपोष (Endosperm - 3n)** बनतो जो वाढणाऱ्या भ्रूणाचे पोषण करतो.\n• दोन युग्मकांचा एकाच वेळी संयोग होत असल्याने यास **दुहेरी फलन** म्हणतात.",
                "दो नर युग्मकों में से एक अंडकोशिका से (युग्मनज) व दूसरा दो ध्रुवीय केंद्रकों से (त्रिगुणित भ्रूणपोष) मिलता है — इसे दोहरा निषेचन कहते हैं।",
                "**दोहरा निषेचन (5 अंक):**\n• 1) परागनलिका बीजांड में दो नर युग्मक लाती है।\n• 2) पहला नर युग्मक अंडकोशिका से जुड़कर **युग्मनज (2n)** बनाता है।\n• 3) दूसरा दो ध्रुवीय केंद्रकों से मिलकर **भ्रूणपोष (3n)** बनाता है, जो भ्रूण को पोषण देता है।",
                "One male gamete fuses with egg cell (Zygote → Embryo); second male gamete fuses with 2 polar nuclei (Triploid Endosperm → nutritive tissue).",
                "**Double Fertilization in Plants (5 Marks):**\n• 1) After pollination, pollen tube carries **two haploid male gametes** down the style into the ovule.\n• **2) Syngamy (1st Fertilization):** One male gamete (n) fuses with egg cell (n) forming diploid **Zygote (2n)** → develops into embryo.\n• **3) Triple Fusion (2nd):** Second male gamete (n) fuses with two polar nuclei forming triploid **Endosperm (3n)**, which nourishes the developing embryo."),
            BioBoardItem(2, 3,
                "[३ गुण - आधुनिक प्रजनन तंत्र] अपत्यहीन जोडप्यांसाठी 'काचनलिका फलन' (IVF), 'भाडेतत्त्वावरील मातृत्व' (Surrogacy) आणि 'वीर्यपेढी' (Sperm Bank) हे तीन पर्याय स्पष्ट करा.",
                "[3 अंक - आधुनिक जनन तकनीक] निःसंतान दंपतियों हेतु IVF (परखनली शिशु), सरोगेसी एवं शुक्राणु बैंक (Sperm Bank) स्पष्ट कीजिए।",
                "[3 Marks - Assisted Reproduction] Explain IVF (In Vitro Fertilization), Surrogacy, and Sperm Bank techniques for childless couples.",
                "IVF मध्ये काचनलिकेत फलित भ्रूण गर्भाशयात रोपतात; सरोगेसीत दुसऱ्या स्त्रीच्या गर्भाशयात भ्रूण वाढतो; वीर्यपेढीत निरोगी दात्यांचे शुक्राणू साठवले जातात.",
                "**आधुनिक प्रजनन तंत्रज्ञान (३ गुण):**\n• **१) IVF:** शुक्राणूंची अल्प संख्या किंवा अंडनलिका अडथळा असल्यास काचनलिकेत फलन घडवून भ्रूण स्त्रीच्या गर्भाशयात सोडतात.\n• **२) सरोगेसी:** स्वतःच्या गर्भाशयात रोपण अशक्य असलेल्या स्त्रियांसाठी अन्य निरोगी स्त्रीच्या गर्भाशयात भ्रूण वाढवला जातो.\n• **३) वीर्यपेढी:** रक्तपेढीप्रमाणेच शारीरिक-मानसिक तपासणी केलेल्या दात्यांचे शुक्राणू गोठवून साठवले जातात.",
                "IVF में परखनली में निषेचन कराकर भ्रूण गर्भाशय में रखते हैं; सरोगेसी में अन्य महिला का गर्भाशय प्रयुक्त होता है; शुक्राणु बैंक में स्वस्थ दाता के शुक्राणु सुरक्षित रहते हैं।",
                "**आधुनिक तकनीक (3 अंक):**\n• 1) IVF (काँच नलिका निषेचन)।\n• 2) सरोगेसी (किराए की कोख)।\n• 3) स्पर्म बैंक (स्वस्थ दाता शुक्राणु संग्रहण)।",
                "IVF fertilizes ovum & sperm outside in a test tube before uterine transfer; Surrogacy implants embryo into another woman's uterus; Sperm Bank stores screened donor semen.",
                "**Assisted Reproductive Technologies (3 Marks):**\n• **1) IVF:** Ovum fertilized outside body in sterile dish, embryo transferred to mother's uterus (treats low sperm count/blocked oviduct).\n• **2) Surrogacy:** Embryo formed from couple's gametes implanted in another healthy woman's uterus.\n• **3) Sperm Bank:** Cryopreserves semen from medically screened donors."),
            BioBoardItem(2, 3,
                "[३ गुण - मानवी आर्तवचक्र] मानवी स्त्रीच्या आर्तवचक्राचे (Menstrual Cycle - २८ ते ३० दिवस) चार टप्पे आणि त्यातील संप्रेरकांची भूमिका स्पष्ट करा.",
                "[3 अंक - आर्तव चक्र] मानव मादा में आर्तव चक्र (Menstrual Cycle) की अवधि तथा इसमें चार प्रमुख हार्मोन की भूमिका लिखिए।",
                "[3 Marks - Human Reproduction] Explain the 28–30 day Menstrual Cycle, naming the four regulating hormones and four phases.",
                "पियुषिका ग्रंथीचे FSH व LH आणि अंडाशयाचे इस्ट्रोजेन व प्रोजेस्टेरॉन ही ४ संप्रेरके आर्तवस्राव, पुटिका पुनर्विकास, अंडमोचन (१४वा दिवस) व स्रावी अवस्था नियंत्रित करतात.",
                "**आर्तवचक्र (३ गुण):**\n• **४ संप्रेरके:** FSH, LH (पियुषिका), इस्ट्रोजेन व प्रोजेस्टेरॉन (अंडाशय).\n• **अवस्था:** १) ऋतुस्राव (१–५ दिवस), २) पुटिका विकास (६–१३), ३) अंडमोचन (~१४वा दिवस LH मुळे), ४) पितपिंड व स्रावी अवस्था (फलन न झाल्यास पुन्हा चक्र सुरू).",
                "FSH, LH, एस्ट्रोजन व प्रोजेस्टेरोन हार्मोन 28 दिन का आर्तव चक्र (ऋतुस्राव, पुटिका, अंडोत्सर्ग 14वाँ दिन, स्रावी चरण) नियंत्रित करते हैं।",
                "**आर्तव चक्र (3 अंक):** FSH, LH, एस्ट्रोजन व प्रोजेस्टेरोन द्वारा नियंत्रित 4 अवस्थाएँ — रजोधर्म, पुटिका वृद्धि, अंडोत्सर्ग (14वाँ दिन) एवं स्रावी चरण।",
                "FSH, LH (pituitary) & Estrogen, Progesterone (ovary) regulate Menstrual, Follicular, Ovulatory (day 14) & Secretory phases.",
                "**Menstrual Cycle (3 Marks):**\n• **4 Hormones:** FSH, LH, Estrogen, Progesterone.\n• **Phases:** 1) Menstruation (Days 1–5), 2) Regeneration/Follicular (6–13), 3) Ovulation (~Day 14 via LH surge), 4) Secretory/Corpus luteum phase (15–28)."),
            BioBoardItem(2, 2,
                "[२ गुण - जुळी मुले] एकयुग्मजी (Identical) आणि द्वियुग्मजी (Fraternal) जुळ्या मुलांमधील मुख्य फरक स्पष्ट करा.",
                "[2 अंक - जुड़वाँ संतान] समरूप (Identical) और भ्रातृ (Fraternal) जुड़वाँ संतान में मुख्य अंतर स्पष्ट कीजिए।",
                "[2 Marks - Twins] Differentiate between Monozygotic (Identical) and Dizygotic (Fraternal) twins.",
                "एकयुग्मजी जुळे एकाच युग्मनजाच्या दोन भागांपासून बनतात (सारखेच रूप व लिंग), तर द्वियुग्मजी जुळे दोन स्वतंत्र अंडपेशी व दोन शुक्राणूंपासून बनतात (वेगळे लिंग असू शकते).",
                "**जुळी मुले तुलना (२ गुण):**\n• **एकयुग्मजी (Monozygotic):** एकाच युग्मनजाचे ८ दिवसांत विभाजन; तंतोतंत सारखे व एकच लिंग.\n• **द्वियुग्मजी (Dizygotic):** दोन स्वतंत्र अंडपेशी + दोन शुक्राणू; जनुकीयदृष्ट्या भिन्न (लिंग वेगळे असू शकते).",
                "समरूप (Monozygotic) एक ही युग्मनज से बनते हैं अतः समान रूप-लिंग के होते हैं; भ्रातृ (Dizygotic) दो अलग अंडाणु-शुक्राणु से बनते हैं।",
                "**जुड़वाँ संतान (2 अंक):** समरूप (1 युग्मनज → समान गुण/लिंग) बनाम द्वि-युग्मनजी (2 अंडाणु+2 शुक्राणु → भिन्न गुण)।",
                "Monozygotic split from 1 zygote (genetically identical, same sex); Dizygotic develop from 2 separate ova fertilized by 2 sperms (distinct traits).",
                "**Monozygotic vs Dizygotic Twins (2 Marks):**\n• **Monozygotic (Identical):** Single zygote divides into two embryos within 8 days — identical DNA & same sex.\n• **Dizygotic (Fraternal):** Two separate oocytes fertilized by two sperms — genetically distinct, may differ in sex."),

            // Ch 4: Environmental Management (6 items)
            BioBoardItem(3, 3,
                "[३ गुण - जैवविविधता संवर्धन] 'देवराई' (Sacred Groves) म्हणजे काय? संवेदनशील जैवविविधतेच्या संवर्धनात देवरायांचे महत्त्व स्पष्ट करा.",
                "[3 अंक - पर्यावरण संरक्षण] 'देवराई (Sacred Groves)' क्या है? जैव विविधता संरक्षण में इसका महत्व लिखिए।",
                "[3 Marks - Conservation] What are 'Sacred Groves' (Devrai)? Explain their cultural and ecological importance in India.",
                "देवाच्या नावाने राखलेले व परंपरागत जतन केलेले जंगल म्हणजे 'देवराई'; यामध्ये दुर्मिळ औषधी वनस्पती, पक्षी व वन्यजीव कोणतीही शिकार न होता सुरक्षित राहतात (भारतात >१३,००० देवराया).",
                "**देवराई संवर्धन (३ गुण):**\n• **व्याख्या:** सरकारच्या वनविभागाने नव्हे तर स्थानिक समाजाने देवाच्या नावाने राखून ठेवलेले अभयारण्य.\n• **महत्त्व:** १) दुर्मिळ वनस्पती व पशुपक्ष्यांना पूर्ण संरक्षण; २) भारतात १३,००० हून अधिक व पश्चिम घाटात दाट देवराया आहेत.",
                "जनमानस द्वारा ईश्वर के नाम पर संरक्षित पवित्र वन 'देवराई' कहलाते हैं (भारत में >13,000); ये दुर्लभ प्रजातियों का सुरक्षित आश्रय हैं।",
                "**देवराई (3 अंक):** समाज द्वारा धार्मिक आस्था से संरक्षित वन, जो लुप्तप्राय वनस्पतियों व जीवों को प्राकृतिक सुरक्षा प्रदान करते हैं।",
                "Forests conserved traditionally in God's name by local communities (>13,000 in India) acting as undisturbed sanctuaries for endangered species.",
                "**Sacred Groves / Devrai (3 Marks):**\n• Forests protected by local communities in the name of deities rather than forest laws.\n• Over 13,000 groves across India (especially Western Ghats) preserve rare medicinal flora and wildlife undisturbed."),
            BioBoardItem(3, 3,
                "[३ गुण - धोक्यातील प्रजाती] IUCN वर्गीकरणानुसार धोक्यात आलेल्या प्रजातींचे ४ प्रकार — संकटग्रस्त, दुर्मिळ, संवेदनशील आणि अनिश्चित सोदाहरण लिहा.",
                "[3 अंक - लुप्तप्राय प्रजातियाँ] संकटग्रस्त, दुर्लभ, संवेदनशील तथा अनिश्चित प्रजातियों का उदाहरण सहित वर्गीकरण लिखिए।",
                "[3 Marks - Threatened Species] Classify threatened species into Endangered, Rare, Vulnerable, and Indeterminate with examples.",
                "संकटग्रस्त (लायन-टेल्ड मकॉक, तणमोर), दुर्मिळ (रेड पांडा, कस्तुरी मृग), संवेदनशील (वाघ, सिंह), अनिश्चित (शेकरू/Giant Squirrel).",
                "**धोक्यातील ४ गट (३ गुण):**\n• **१) संकटग्रस्त (Endangered):** संख्या अत्यंत कमी (उदा. लायन-टेल्ड वानर, तणमोर).\n• **२) दुर्मिळ (Rare):** स्थानिक व मर्यादित संख्या (उदा. रेड पांडा, कस्तुरी मृग).\n• **३) संवेदनशील (Vulnerable):** संख्या घटत चालली (उदा. वाघ, गीर सिंह).\n• **४) अनिश्चित (Indeterminate):** लाजाळू सवयींमुळे नेमकी माहिती नाही (उदा. शेकरू).",
                "संकटग्रस्त (लायन-टेल्ड बंदर), दुर्लभ (रेड पांडा), संवेदनशील (बाघ, सिंह), अनिश्चित (शेकरू गिलहरी)।",
                "**संकटग्रस्त वर्गीकरण (3 अंक):** 1) संकटग्रस्त (तणमोर), 2) दुर्लभ (रेड पांडा), 3) संवेदनशील (बाघ/सिंह), 4) अनिश्चित (शेकरू)।",
                "Endangered (Lion-tailed macaque, Lesser florican), Rare (Red panda, Musk deer), Vulnerable (Tiger, Lion), Indeterminate (Giant squirrel/Shekru).",
                "**IUCN Categories (3 Marks):**\n• **1) Endangered:** Rapidly declining (Lion-tailed macaque, Lesser florican).\n• **2) Rare:** Endemic small populations (Red Panda, Musk deer).\n• **3) Vulnerable:** Continuously declining (Tiger, Asiatic Lion).\n• **4) Indeterminate:** Shy habits limit exact census (Giant Squirrel / Shekru)."),
            BioBoardItem(3, 5,
                "[दीर्घोत्तरी - ५ गुण] पर्यावरण संवर्धनाची गरज का आहे? पर्यावरण रक्षणात सामान्य नागरिकाची भूमिका व 'जादव मोलाई पायेन्ग' यांची प्रेरणादायी गोष्ट लिहा.",
                "[दीर्घ उत्तरीय - 5 अंक] पर्यावरण संरक्षण की आवश्यकता क्यों है? 'जादव मोलाई पायेंग' के कार्य तथा नागरिक की 5 भूमिकाएँ लिखिए।",
                "[5 Marks Long Answer] Why is environmental conservation crucial? Explain Jadav Molai Payeng's achievement and a citizen's conservation roles.",
                "आसामच्या मोलाई पायेन्ग यांनी एकट्याने १३६० एकरवर घनदाट जंगल ('मोलाई काठोनी') निर्माण केले; नागरिकांनी संवर्धन, नियंत्रण, निर्मिती, जतन व जागृती केली पाहिजे.",
                "**पर्यावरण संवर्धन व नागरिक भूमिका (५ गुण):**\n• **१) गरज:** निसर्गसमतोल, शुद्ध हवा-पाणी, जैवविविधता व भावी पिढ्यांचे अस्तित्व टिकवण्यासाठी.\n• **२) जादव मोलाई पायेन्ग ('भारताचे वनपुरुष'):** ब्रह्मपुत्रेच्या ओसाड पात्रात ३० वर्षे झाडे लावून **१,३६० एकरचे मोलाई जंगल** उभारले (पद्मश्री सन्मान).\n• **३) नागरिकांच्या ५ भूमिका:** संवर्धन (Conservation), नियंत्रण (Control), निर्मिती (Production), जतन (Preservation) आणि जनजागृती (Awareness).",
                "जादव मोलाई पायेंग ने असम में अकेले 1360 एकड़ 'मोलाई जंगल' उगाया; नागरिक की भूमिका: संरक्षण, नियंत्रण, उत्पादन, सुरक्षा व जागरूकता।",
                "**पर्यावरण संरक्षण (5 अंक):** 1) पारिस्थितिकी संतुलन हेतु अनिवार्य; 2) 'फॉरेस्ट मैन ऑफ इंडिया' जादव मोलाई पायेंग ने 1360 एकड़ वन उगाया; 3) हर नागरिक वृक्षारोपण, पुनर्चक्रण व कचरा नियंत्रण करे।",
                "Jadav Molai Payeng ('Forest Man of India') single-handedly grew a 1,360-acre forest in Assam; citizens contribute via Conservation, Control, Production, Preservation & Awareness.",
                "**Environmental Conservation (5 Marks):**\n• **1) Need:** Sustain food chains, clean air/water, climate stability & future survival.\n• **2) Inspiration — Jadav Molai Payeng:** Planted trees over 30 years along barren Brahmaputra sandbar to build the **1,360-acre 'Molai Kathoni'** forest (Padma Shri).\n• **3) Citizen Roles:** Conservation, Control of pollutants, Eco-production, Preservation & Prevention/Awareness."),

            // Ch 9: Social Health & Ch 10: Disaster Management (8 items)
            BioBoardItem(8, 5,
                "[दीर्घोत्तरी - ५ गुण] 'सामाजिक आरोग्य' (Social Health) धोक्यात आणणारे घटक कोणते? सायबर गुन्हे, मोबाईल व्यसन आणि तणाव व्यवस्थापनाचे उपाय स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] सामाजिक स्वास्थ्य को प्रभावित करने वाले प्रमुख कारक, साइबर अपराध एवं तनाव प्रबंधन के उपाय विस्तार से लिखिए।",
                "[5 Marks Long Answer] Analyze factors disturbing Social Health, rising Cyber Crimes/Selfie hazards, and practical Stress Management methods.",
                "ताणतणाव, व्यसनाधीनता, एकाकीपणा व सायबर गुन्हे (पासवर्ड/खाते चोरी, सायबर स्टॉकिंग) सामाजिक आरोग्य बिघडवतात; खेळ, छंद, संवाद, योगासने व 'सलाम मुंबई फाऊंडेशन' उपायांमुळे आरोग्य सुधारते.",
                "**सामाजिक आरोग्य व उपाय (५ गुण):**\n• **१) बाधक घटक:** आर्थिक विषमता, मानसिक ताण, व्यसनाधीनता (तंबाखू/दारू), मोबाईल व सेल्फीचे व्यसन, सायबर गुन्हे (बँक OTP फसवणूक, वैयक्तिक माहिती चोरी, आयटी कायदा २०००).\n• **२) सेल्फी व अपघात:** रस्ते, रेल्वे किंवा कड्यांजवळ सेल्फी काढल्याने जीवितहानी होते.\n• **३) तणाव व्यवस्थापनाचे ५ उपाय:** अ) संवाद वाढवणे (मित्र-पालक), ब) छंद जोपासणे (संगीत, वाचन, चित्रकला), क) मैदानी खेळ व व्यायाम, ड) हास्य क्लब व योग-प्राणायाम, इ) निसर्ग सान्निध्य व समुपदेशन.",
                "तनाव, नशाखोरी, मोबाइल व्यसन व साइबर अपराध सामाजिक स्वास्थ्य बिगाड़ते हैं; संवाद, खेल, संगीत-पठन शौक, योग व परामर्श से तनाव दूर होता है।",
                "**सामाजिक स्वास्थ्य एवं तनाव प्रबंधन (5 अंक):**\n• **बाधक कारक:** मानसिक तनाव, तंबाकू/शराब लत, मोबाइल व सेल्फी दुर्घटनाएँ, साइबर क्राइम (IT Act 2000 दंडनीय)।\n• **प्रबंधन:** संवाद, मैदानी खेल, संगीत/बागवानी शौक, योग-ध्यान एवं सलाम मुंबई फाउंडेशन जैसे अभियान।",
                "Stress, addictions, loneliness, cybercrime (IT Act 2000) & selfie mishaps harm social health; cured via communication, outdoor sports, hobbies, yoga & counselling.",
                "**Social Health & Stress Management (5 Marks):**\n• **1) Disruptive Factors:** Chronic mental stress, tobacco/alcohol addiction, excessive screen-time/selfie accidents & Cyber Crimes (OTP theft, hacking — punishable under IT Act 2000).\n• **2) Stress Management:** Open communication with family/friends, pursuing hobbies (music, reading, gardening), outdoor sports, yoga/laughter clubs & anti-tobacco drives (Salaam Mumbai Foundation)."),
            BioBoardItem(8, 2,
                "[२ गुण - व्यसनमुक्ती] तंबाखू व मद्य सेवनामुळे मानवी शरीरावर आणि सामाजिक आरोग्यावर होणारे घातक परिणाम स्पष्ट करा.",
                "[2 अंक - व्यसन के दुष्परिणाम] तंबाकू एवं मद्यपान से शारीरिक और सामाजिक स्वास्थ्य पर पड़ने वाले दुष्प्रभाव लिखिए।",
                "[2 Marks - Addiction Hazards] Explain the physical and social consequences of tobacco and alcohol consumption.",
                "तंबाखूतील निकोटीनमुळे तोंड-फुफ्फुसाचा कर्करोग व हृदयविकार होतात, तर मद्यामुळे यकृत खराब होऊन (Cirrhosis) मेंदू नियंत्रण सुटते व कौटुंबिक कलह वाढतो.",
                "**तंबाखू व मद्य दुष्परिणाम (२ गुण):**\n• १) **शारीरिक हानी:** तोंड, घसा व फुफ्फुसाचा कर्करोग; अल्कोहोलमुळे चेतासंस्था व यकृताची कायमची हानी.\n• २) **सामाजिक हानी:** आर्थिक बरबादी, कौटुंबिक हिंसाचार व कार्यक्षमता घटणे.",
                "तंबाकू से मुँह-फेफड़ों का कैंसर व हृदय रोग; मद्य से यकृत-तंत्रिका तंत्र क्षति और पारिवारिक-आर्थिक विनाश होता है।",
                "**नशा दुष्परिणाम (2 अंक):** कैंसर, यकृत रोग, मानसिक असंतुलन एवं पारिवारिक व आर्थिक पतन।",
                "Tobacco causes oral/lung cancer & heart disease; Alcohol damages nervous system/liver and sparks domestic strife & poverty.",
                "**Tobacco & Alcohol Hazards (2 Marks):**\n• **Physical:** Nicotine/carcinogens cause oral/lung cancer; alcohol damages brain, nervous system and liver.\n• **Social:** Financial drain, workplace absenteeism, and domestic conflict."),
            BioBoardItem(9, 5,
                "[दीर्घोत्तरी - ५ गुण] आपत्ती व्यवस्थापनाची (Disaster Management) प्रमुख तीन टप्प्यांतील कार्ये व 'आपत्कालीन प्रतिसाद' (ABC प्रथमोपचार व मॉक ड्रिल) स्पष्ट करा.",
                "[दीर्घ उत्तरीय - 5 अंक] आपदा प्रबंधन चक्र के चरण, प्राथमिक उपचार (ABC) एवं 'मॉक ड्रिल (Mock Drill)' का महत्व स्पष्ट कीजिए।",
                "[5 Marks Long Answer] Describe Disaster Management phases (Pre, During, Post), First-Aid ABC protocol, and the purpose of Mock Drills.",
                "पूर्वतयारी व प्रतिबंध (Preparation/Mitigation), आपत्कालीन प्रतिसाद व बचाव कार्य (Response/Rescue), आणि पुनर्वसन व पुनर्निर्माण (Rehabilitation); मॉक ड्रिलमुळे प्रत्यक्षातील गोंधळ व जीवितहानी टळते.",
                "**आपत्ती व्यवस्थापन व मॉक ड्रिल (५ गुण):**\n• **१) आपत्तीपूर्व अवस्था:** संभाव्य धोक्यांचा अभ्यास, नकाशे, सुरक्षित निवारे व नागरिक प्रशिक्षण.\n• **२) आपत्तीकालीन टप्पा (प्रतिसाद व बचाव):** तात्काळ मदत, **ABC प्रथमोपचार** (Airway श्वसनमार्ग, Breathing श्वसन, Circulation रक्तप्रवाह), NDRF (राष्ट्रीय आपत्ती प्रतिसाद दल) कार्य.\n• **३) आपत्तीनंतरचा टप्पा:** पुनर्वसन, मानसोपचार, इमारती व रस्त्यांचे पुनर्निर्माण.\n• **४) मॉक ड्रिल (Mock Drill):** शाळा-इमारतींत आग/भूकंप आपत्तीचा कृत्रिम सराव, ज्यामुळे प्रतिसाद वेळ कमी होऊन चेंगराचेंगरी टळते.",
                "आपदा-पूर्व तैयारी, आपातकालीन बचाव (ABC प्राथमिक उपचार व NDRF) एवं आपदा-पश्चात पुनर्वास; मॉक ड्रिल से घबराहट व जनहानि रुकती है।",
                "**आपदा प्रबंधन (5 अंक):**\n• **3 चरण:** पूर्व-तैयारी, त्वरित बचाव व ABC प्राथमिक उपचार (Airway, Breathing, Circulation) + NDRF, तथा पुनर्वास।\n• **मॉक ड्रिल:** विद्यालयों में आपदा अभ्यास से निकासी गति बढ़ती और भगदड़ रुकती है।",
                "Pre-disaster preparedness, Emergency Rescue (ABC First-Aid: Airway/Breathing/Circulation + NDRF), Post-disaster Rehabilitation, plus Mock Drills cutting panic & response time.",
                "**Disaster Management & Mock Drills (5 Marks):**\n• **1) Pre-disaster:** Hazard mapping, early warning, awareness & safety training.\n• **2) Emergency/Rescue:** Quick evacuation, **ABC First-Aid** (Airway, Breathing, Circulation), **RICE** for sprains, **NDRF/SDRF** deployment.\n• **3) Post-disaster:** Rehabilitation, medical counselling & reconstruction.\n• **4) Mock Drill:** Simulated emergency drills in schools verify exit readiness and prevent stampedes."),
            BioBoardItem(9, 2,
                "[२ गुण - प्रथमोपचार चिन्हे] साप चावल्यास, तसेच हात-पाय मुरगळल्यास किंवा भाजल्यास त्वरित कोणता शास्त्रीय प्रथमोपचार (First-Aid) करावा?",
                "[2 अंक - प्राथमिक उपचार] सर्पदंश, जलने या मोच आने पर तुरंत कौन-सा वैज्ञानिक प्राथमिक उपचार करना चाहिए?",
                "[2 Marks - First Aid] State immediate scientific First-Aid measures for burns/scalds, sprains (RICE), and snakebite.",
                "भाजल्यास थंड पाणी ओतावे; मुरगळल्यास RICE पद्धत (Rest, Ice, Compression, Elevation); साप चावल्यास जखम पाण्याने धुऊन रुग्णास शांत ठेवून तात्काळ रुग्णालयात न्यावे.",
                "**तात्काळ प्रथमोपचार (२ गुण):**\n• **१) भाजणे:** थंड पाण्याखाली धरणे (बर्फ वा टूथपेस्ट लावू नये), निर्जंतुक पट्टी.\n• **२) मुरगळणे (RICE):** विश्रांती (Rest), बर्फ शेक (Ice), घट्ट पट्टी (Compression), भाग उंच ठेवणे (Elevation).\n• **३) साप चावल्यास:** जखमेच्या वर सैल पट्टी, रुग्णास धीर देणे (चिरफाड/तोंडाने ओढणे टाळावे) व अँटी-व्हेनमसाठी त्वरित रुग्णालय.",
                "जलने पर ठंडा जल; मोच में RICE (आराम, बर्फ, दबाव पट्टी, ऊँचा उठाना); सर्पदंश में घाव धोकर घबराहट रोकें व तुरंत अस्पताल ले जाएँ।",
                "**प्राथमिक उपचार (2 अंक):** जलने पर ठंडा पानी; मोच में RICE; सर्पदंश में घाव धोना, मरीज को शांत रखना व एंटी-वेनम हेतु अस्पताल।",
                "Minor burns: cold running water; Sprains: RICE (Rest, Ice, Compression, Elevation); Snakebite: wash wound, immobilize limb calmly, rush to hospital.",
                "**Emergency First-Aid (2 Marks):**\n• **Burns:** Hold under cool running water for 10 min; cover with sterile gauze.\n• **Sprain (RICE):** Rest, Ice pack, Compression bandage, Elevation.\n• **Snakebite:** Wash wound gently, tie loose cloth above bite, keep victim calm & rush for anti-venom."),

            // Additional 10-Mark Comprehensive Case Studies (2 items across Bio/Env)
            BioBoardItem(2, 10,
                "[१० गुण केस-स्टडी - मानवी व लिंगनिश्चिती] मानवातील लिंगनिश्चिती कशी होते (XX व XY गुणसूत्रे), तसेच लैंगिक आरोग्य व भ्रूणलिंग निदान बंदी कायद्याचे (PCPNDT) महत्त्व सविस्तर स्पष्ट करा.",
                "[10 अंक केस-स्टडी] मानव में लिंग निर्धारण (XX-XY गुणसूत्र) की क्रियाविधि तथा PCPNDT कानून व प्रजनन स्वास्थ्य का महत्व समझाइए।",
                "[10 Marks Comprehensive Case Study] Analyze Human Sex Determination (22+XX vs 22+XY chromosomes), debunk myths blaming women for child sex, and explain PCPNDT Act.",
                "पुरुषाकडील २२+X किंवा २२+Y शुक्राणू अंडपेशीशी (२२+X) कसा संयोग पावतो यावरून मुलाचे लिंग ठरते — यात स्त्रीची कोणतीही भूमिका नसते; PCPNDT कायदा स्त्रीभ्रूणहत्या रोखतो.",
                "**१० गुण संपूर्ण केस-स्टडी बोर्ड उत्तर:**\n• **(a) गुणसूत्र रचना:** मानवात ४६ (२३ जोड्या) गुणसूत्रे असतात — २२ जोडी अलिंगी व १ जोडी लिंगगुणसूत्रे (स्त्री: **44+XX**, पुरुष: **44+XY**).\n• **(b) युग्मक निर्मिती:** अर्धसूत्री विभाजनाने स्त्रीची सर्व अंडपेशी **22+X** असतात, तर पुरुषाची निम्मी शुक्राणू **22+X** व निम्मी **22+Y** असतात.\n• **(c) लिंगनिश्चिती:** `22+X` अंडपेशी + `22+X` शुक्राणू = **मुलगी (44+XX)**; `22+X` अंडपेशी + `22+Y` शुक्राणू = **मुलगा (44+XY)**.\n• **(d) वैज्ञानिक सत्य:** संतती मुलगा होईल की मुलगी हे पूर्णतः पुरुषाकडून येणाऱ्या शुक्राणूवर अवलंबून असते; त्यामुळे स्त्रीस दोष देणे पूर्णपणे अशास्त्रीय आहे.\n• **(e) कायदा (PCPNDT Act):** गर्भधारणा पूर्व व प्रसूतीपूर्व लिंग निदानास भारतात सक्त कायदेशीर बंदी असून 'बेटी बचाओ'मुळे लिंग गुणोत्तर सुधारण्यास मदत होते.",
                "पिता का 22+X या 22+Y शुक्राणु माता के 22+X अंडाणु से मिलकर संतान का लिंग तय करता है; इसमें स्त्री का कोई दोष नहीं और PCPNDT कानून कन्या भ्रूण हत्या रोकता है।",
                "**10 अंक केस-स्टडी उत्तर पुस्तिका:**\n• **(a) गुणसूत्र:** मानव में 46 गुणसूत्र (स्त्री: 44+XX, पुरुष: 44+XY)।\n• **(b) लिंग निर्धारण:** अंडाणु सदैव `22+X` होते हैं, पर शुक्राणु `22+X` या `22+Y` होते हैं। यदि Y शुक्राणु निषेचन करे तो लड़का (44+XY) और X करे तो लड़की (44+XX)।\n• **(c) सामाजिक संदेश:** संतान का लिंग पिता के गुणसूत्र से तय होता है, माता इसके लिए जिम्मेदार नहीं; PCPNDT कानून कन्या भ्रूण हत्या को दंडनीय बनाता है।",
                "Father's 22+X or 22+Y sperm fertilizing mother's 22+X ovum strictly determines child's sex; blaming women is baseless and PCPNDT Act bans prenatal sex selection.",
                "**Complete 10-Mark Case Study Board Answer:**\n• **(a) Chromosome Complement:** Humans possess 46 (23 pairs): females `44+XX`, males `44+XY`.\n• **(b) Gamete Formation:** All ova carry `22+X`; sperms carry either `22+X` (50%) or `22+Y` (50%).\n• **(c) Determination Cross:** `(22+X) + (22+X) → 44+XX (Girl)`; `(22+X) + (22+Y) → 44+XY (Boy)`.\n• **(d) Scientific Myth Busting:** Father's sperm strictly determines the biological sex of the child; blaming mothers is scientifically baseless.\n• **(e) Legal Safeguard (PCPNDT Act):** Prenatal sex testing is strictly criminalized to curb female foeticide and protect India's sex ratio."),
            BioBoardItem(4, 10,
                "[१० गुण केस-स्टडी - हरित ऊर्जा तुलना] कोळसा-आधारित औष्णिक प्रकल्पांच्या तुलनेत सौर, पवन आणि जलविद्युत प्रकल्प भारतासाठी दीर्घकाळात का आवश्यक आहेत? सर्व ऊर्जा स्रोतांचे सखोल विश्लेषण करा.",
                "[10 अंक केस-स्टडी - हरित ऊर्जा] कोयला-तापीय संयंत्रों की तुलना में भारत के लिए सौर, पवन व जलविद्युत हरित ऊर्जा क्यों अनिवार्य हैं? विस्तृत विश्लेषण कीजिए।",
                "[10 Marks Comprehensive Case Study] Compare Fossil/Nuclear power against Green Energy (Hydro, Wind, Solar PV & Thermal) on sustainability, emissions, efficiency & India's geography.",
                "जीवाश्म इंधने कोळसा-तेल मर्यादित व CO₂/SO₂ प्रदूषक आहेत; उलट सूर्यप्रकाश, वारा व जल हे अक्षय, शून्य-उत्सर्जन हरित स्रोत भारताच्या उष्णकटिबंधीय भूगोलासाठी शाश्वत व स्वस्त आहेत.",
                "**१० गुण केस-स्टडी बोर्ड उत्तरपत्रिका:**\n• **(a) पारंपरिक मर्यादा:** औष्णिक प्रकल्पांतून हरितगृह वायू (CO₂), आम्लपर्जन्य (SO₂, NOx) व काजळी पसरते; कोळसा २०० वर्षांत संपण्याचा धोका आहे.\n• **(b) अणुऊर्जा जोखीम:** इंधन कमी लागते पण किरणोत्सारी कचरा विल्हेवाट व अपघात अतिधोकादायक असतात.\n• **(c) जलविद्युत:** स्वच्छ अक्षय ऊर्जा व कोयनासारखे मोठे प्रकल्प यशस्वी, पण धरण विस्थापनाचा प्रश्न.\n• **(d) पवन ऊर्जा:** तामिळनाडू, महाराष्ट्र व गुजरातच्या किनारपट्टीवर अपार क्षमता.\n• **(e) सौर क्रांती:** भारत विषुववृत्ताजवळ असल्याने वर्षभर भरपूर सौर ऊर्जा; सिलिकॉन PV पॅनेलवर कोणताही फिरता भाग व धूर नाही — हेच शाश्वत 'ग्रीन एनर्जी' भविष्य आहे.",
                "कोयला-पेट्रोल सीमित भंडार व CO₂/SO₂ प्रदूषक हैं; इसके विपरीत सौर, पवन व जल ऊर्जा अक्षय एवं प्रदूषण-रहित हैं जो भारत के भूगोल के लिए सर्वश्रेष्ठ भविष्य हैं।",
                "**10 अंक केस-स्टडी मॉडल उत्तर:**\n• **(a) जीवाश्म संकट:** कोयला व पेट्रोल सीमित भंडार हैं तथा CO₂/SO₂ व अम्लीय वर्षा से पर्यावरण नष्ट करते हैं।\n• **(b) नाभिकीय सीमा:** विकिरण व कचरा निपटान की गंभीर समस्या।\n• **(c) हरित ऊर्जा लाभ:** सौर, पवन व जल ऊर्जा प्रदूषण-रहित व अक्षय हैं। भारत में प्रचुर धूप (Solar PV) व लंबी तटरेखा (Wind) इन्हें भविष्य का सर्वश्रेष्ठ विकल्प बनाते हैं।",
                "Fossil coal/oil are finite and emit CO₂/acid-rain gases; renewable Solar, Wind & Hydro offer clean, zero-emission energy ideal for sunny, coastal India.",
                "**Complete 10-Mark Case Study Board Answer:**\n• **(a) Fossil Fuel Crisis:** Coal/oil plants emit greenhouse CO₂, acid-rain gases (SO₂/NOx), and particulate soot while depleting finite geological reserves.\n• **(b) Nuclear Trade-off:** High output with zero CO₂, yet radioactive waste and meltdown hazards persist.\n• **(c) Hydroelectric Power:** Clean renewable reservoir energy (e.g., Koyna), constrained only by dam submergence.\n• **(d) Wind Farms:** Ideal along Maharashtra, Gujarat, and Tamil Nadu coastlines.\n• **(e) Solar Dominance:** Located in the sunny tropical belt, India leverages direct Solar PV (DC→AC) and Solar Thermal systems cleanly without moving turbines.")
        )

        curated.forEachIndexed { idx, item ->
            addQ(
                item.chIdx, item.marks, 1700 + idx * 17,
                item.qM, item.qH, item.qE,
                item.cM,
                listOf(
                    "ही प्रक्रिया केवळ निर्जीव धातूंमध्ये घडून त्यात जनुकीय बदल किंवा ऊती विभाजन होत नाही.",
                    "सर्व सजीवांना या प्रक्रियेसाठी बाह्य विद्युत भट्टी व रासायनिक आम्लाची कायम गरज असते.",
                    "या घटनेमुळे निसर्गचक्र पूर्णपणे थांबून पृथ्वीवरील ऑक्सिजन संपून जातो."
                ),
                item.sM,
                item.cH,
                listOf(
                    "यह प्रक्रिया केवल निर्जीव धातुओं में घटित होती है और इसमें कोई आनुवंशिक या जैविक योगदान नहीं।",
                    "सभी जीवों को इस क्रिया हेतु बाहरी विद्युत बैटरी व अम्लीय रसायन आवश्यक होते हैं।",
                    "इससे प्रकृति का संतुलन रुक जाता है और वायुमंडल से ऑक्सीजन समाप्त हो जाती है।"
                ),
                item.sH,
                item.cE,
                listOf(
                    "This phenomenon occurs exclusively inside non-living minerals without any cellular or genetic activity.",
                    "Organisms rely entirely on external high-voltage furnaces rather than biological enzymes or hormones.",
                    "It permanently halts natural biogeochemical cycles and exhausts atmospheric oxygen."
                ),
                item.sE
            )
        }

        // =====================================================================
        // 8. Additional Ch 1..10 Concept & Scientific Reason Pack (38 unique 2M/3M -> total 119+)
        // =====================================================================
        data class QuickBoardRow(
            val chIdx: Int, val marks: Int,
            val qM: String, val qH: String, val qE: String,
            val cM: String, val wM: String, val sM: String,
            val cH: String, val wH: String, val sH: String,
            val cE: String, val wE: String, val sE: String
        )
        val extraPack = listOf(
            QuickBoardRow(0, 2,
                "[२ गुण - मानव उत्क्रांती] मानवी उत्क्रांतीचा क्रमिक प्रवास (रामापिथेकस ते क्रो-मॅग्नॉन मानव) दोन मुख्य बदलांसह स्पष्ट करा.",
                "[2 अंक - मानव विकास] रामापिथेकस से क्रो-मैग्नॉन तक मानव विकास की मुख्य विशेषताएँ बताइए।",
                "[2 Marks - Human Evolution] Trace key milestones in Human Evolution from Ramapithecus to Homo sapiens.",
                "सुमारे ७ कोटी वर्षांपूर्वी लेमूरसारख्या पूर्वजांपासून वानर व २ कोटी वर्षांपूर्वी रामापिथेकस, निअँडरथल ते बुद्धिमान क्रो-मॅग्नॉन (मेंदू आकारमान वाढ व ताठ चालणे) विकसित झाला.",
                "मानवाची उत्क्रांती केवळ समुद्रात माशांपासून थेट एकाच शतकात घडून आली.",
                "**मानव उत्क्रांती (२ गुण):** दोन मुख्य बदल — **१) ताठ चालणे (हात मोकळे झाले)** व **२) मेंदूच्या आकारमानात वाढ**. क्रम: रामापिथेकस → ऑस्ट्रॅलोपिथेकस → निपुण मानव → ताठ चालणारा → निअँडरथल → क्रो-मॅग्नॉन.",
                "लगभग 2 करोड़ वर्ष पूर्व रामापिथेकस से ऑस्ट्रेलोपिथेकस, निएंडरथल होते हुए क्रो-मैग्नॉन (सीधी चाल व बड़ा मस्तिष्क) मानव विकसित हुआ।",
                "मानव का विकास केवल पिछले सौ वर्षों में सीधे जलीय शैवाल से हुआ।",
                "**मानव विकास (2 अंक):** सीधा खड़ा चलना (हाथ मुक्त होना) व मस्तिष्क आयतन बढ़ना। क्रम: रामापिथेकस → ऑस्ट्रेलोपिथेकस → निएंडरथल → क्रो-मैग्नॉन।",
                "Evolved from Ramapithecus (~20M yrs) via Australopithecus, Homo habilis, erectus & Neanderthal to Cro-Magnon (upright posture + enlarged cranial brain).",
                "Humans appeared instantaneously 500 years ago directly from marine algae without primate ancestors.",
                "**Human Evolution (2 Marks):** Marked by **upright bipedal gait** (freeing hands for tools) and **progressive brain expansion** from Ramapithecus → Australopithecus → Neanderthal → Homo sapiens (Cro-Magnon)."),
            QuickBoardRow(1, 2,
                "[२ गुण - जीवनसत्त्वे] जल-विद्राव्य (B, C) आणि स्निग्ध-विद्राव्य (A, D, E, K) जीवनसत्त्वे आणि पाण्याचे शरीरातील महत्त्व स्पष्ट करा.",
                "[2 अंक - विटामिन एवं जल] जल-विलेय (B, C) व वसा-विलेय (A, D, E, K) विटामिन तथा शरीर में जल का महत्व लिखिए।",
                "[2 Marks - Vitamins & Water] Classify vitamins into water-soluble & fat-soluble and explain why water is essential in cells.",
                "A, D, E, K स्निग्ध-विद्राव्य तर B, C जल-विद्राव्य आहेत; आपल्या शरीरात ~६५-७०% पाणी असून रक्तात ~९०% पाणी असल्याने पोषके वहन व तापमान नियंत्रण होते.",
                "सर्व जीवनसत्त्वे केवळ लोखंडाच्या गोळ्यांत विरघळतात व शरीरात पाण्याचे प्रमाण ५% पेक्षा कमी असते.",
                "**जीवनसत्त्वे व पाणी (२ गुण):** १) **स्निग्ध-विद्राव्य:** A, D, E, K. २) **जल-विद्राव्य:** B, C. ३) **पाणी:** शरीरात ६५–७०% पाणी (रक्तद्रवात ९०%) असल्याने पेशी कार्य व चयापचय सुरळीत राहतात.",
                "A, D, E, K वसा-विलेय तथा B, C जल-विलेय हैं; शरीर का 65-70% व रक्त प्लाज्मा का 90% भाग जल होकर उपापचय संचालित करता है।",
                "मानव शरीर में जल 5% से कम होता है और सभी विटामिन केवल धातुओं में घुलते हैं।",
                "**विटामिन एवं जल (2 अंक):** वसा-विलेय (A,D,E,K) बनाम जल-विलेय (B,C); 65-70% जल उपापचय व ताप नियंत्रण हेतु आवश्यक है।",
                "Vitamins A, D, E, K are fat-soluble; B & C are water-soluble. Body is ~65–70% water (blood plasma 90%), vital for cellular metabolism and transport.",
                "All vitamins dissolve exclusively in molten iron and human blood plasma contains less than 2% water.",
                "**Vitamins & Water (2 Marks):** Fat-soluble (A, D, E, K) vs Water-soluble (B, C). Water (~65–70% of body mass) regulates temperature and enables cellular transport."),
            QuickBoardRow(1, 2,
                "[२ गुण - पेशी चक्र] समसूत्री विभाजनापूर्वी अंतरावस्थेत (Interphase) जनुकीय द्रव्य दुप्पट का होते व ते कायिक वाढीस का गरजेचे आहे?",
                "[2 अंक - अंतरावस्था] समसूत्री विभाजन से पूर्व अंतरावस्था में DNA प्रतिकृति क्यों आवश्यक है?",
                "[2 Marks - Cell Cycle] Why is DNA replication during Interphase essential prior to Mitotic cell division?",
                "जन्य पेशींमध्ये मूळ मातृपेशीइतकीच द्विगुणित (2n) गुणसूत्र संख्या अबाधित राहावी म्हणून विभाजनापूर्वी DNA ची अचूक प्रतिकृती तयार होते.",
                "पेशीतील सर्व DNA पूर्णपणे नष्ट करून नवीन पेशी रिकाम्या ठेवण्यासाठी अंतरावस्था होते.",
                "**अंतरावस्था व DNA प्रतिकृती (२ गुण):** दोन नवीन समान जन्य पेशींना पूर्ण **2n** गुणसूत्रे समप्रमाणात मिळण्यासाठी DNA दुप्पट होणे अनिवार्य असते.",
                "ताकि दोनों नई संतति कोशिकाओं को मातृ कोशिका के समान पूर्ण 2n गुणसूत्र मिल सकें।",
                "विभाजन से पहले संपूर्ण DNA नष्ट करके कोशिका को केंद्रक-रहित बनाने हेतु।",
                "**अंतरावस्था (2 अंक):** दोनों संतति कोशिकाओं में समान 2n गुणसूत्र बनाए रखने हेतु DNA द्विगुणन आवश्यक है।",
                "DNA duplicates during Interphase so both daughter cells inherit an identical diploid (2n) chromosome complement.",
                "DNA is digested completely during Interphase so daughter cells function without nuclei.",
                "**Interphase & DNA Replication (2 Marks):** Ensures equal distribution of identical diploid (2n) genetic material to both daughter cells during Mitosis."),
            QuickBoardRow(2, 2,
                "[२ गुण - अलैंगिक प्रजनन] हायड्रा मधील 'मुकुलायन' (Budding) आणि अमीबा मधील 'द्विविभाजन' (Binary Fission) यांतील फरक स्पष्ट करा.",
                "[2 अंक - अलैंगिक जनन] हाइड्रा में 'मुकुलन (Budding)' तथा अमीबा में 'द्विविभाजन' के मध्य अंतर स्पष्ट कीजिए।",
                "[2 Marks - Asexual Reproduction] Compare Budding in Hydra vs Binary Fission in Amoeba (or Paramoecium).",
                "अमीबात अनुकूल स्थितीत जनक पेशी दोन समान भागांत विभागते (साधे द्विविभाजन), तर हायड्रात बाह्य उंचवट्यातून (मुकुल) नवीन पिल्लू वाढून वेगळे होते.",
                "हायड्रा व अमीबा या दोघांतही केवळ फुलांच्या परागकणांतून लैंगिक फलन घडून येते.",
                "**अलैंगिक प्रजनन (२ गुण):** १) **द्विविभाजन:** एकपेशीय अमीबा/पॅरामेशियममध्ये एकाचे दोन समान जीव. २) **मुकुलायन:** बहुपेशीय हायड्रा/यीस्टवर 'कलिका' वाढून नवा सजीव.",
                "अमीबा में जनक कोशिका दो समान भागों में बंटती है (द्विविभाजन); हाइड्रा में शरीर पर कली (मुकुल) उगकर नया जीव बनता है।",
                "अमीबा और हाइड्रा दोनों केवल पुष्प परागण द्वारा ही प्रजनन करते हैं।",
                "**अलैंगिक जनन (2 अंक):** द्विविभाजन (अमीबा-समान विभाजन) बनाम मुकुलन (हाइड्रा-बाह्य कली विकास)।",
                "Amoeba divides into two equal daughter cells via Binary Fission; multicellular Hydra grows an external Bud that matures and detaches.",
                "Both Amoeba and Hydra reproduce exclusively through insect-pollinated flowers.",
                "**Binary Fission vs Budding (2 Marks):** Unicellular Amoeba splits equally into 2 cells; multicellular Hydra develops a mitotic outgrowth (Bud) into a new organism."),
            QuickBoardRow(2, 3,
                "[३ गुण - मानवी प्रजनन] पुरुष प्रजनन संस्थेतील वृषण (Testes - उदरपोकळीबाहेर का?) व पुरःस्थ ग्रंथीचे कार्य स्पष्ट करा.",
                "[3 अंक - मानव जनन तंत्र] पुरुष जनन तंत्र में वृषण उदर गुहा के बाहर वृषणकोष में क्यों होते हैं तथा सहायक ग्रंथियों का क्या कार्य है?",
                "[3 Marks - Human Male System] Why are human testes located outside the abdominal cavity in the scrotum, and what do accessory glands secrete?",
                "शुक्राणू निर्मितीसाठी शरीराच्या ३७°C पेक्षा २–३°C कमी तापमान लागते म्हणून वृषण वृषणकोषात असतात; पुरःस्थ व काऊपर ग्रंथी शुक्राणूंना पोषक व प्रवाही वीर्य द्रव पुरवतात.",
                "शुक्राणू उकळत्या ५००°C तापमानात तयार व्हावेत म्हणून वृषण उदराबाहेर असतात.",
                "**पुरुष प्रजनन संस्था (३ गुण):** १) **वृषणकोष:** शुक्राणू निर्मितीसाठी शरीरापेक्षा २–३°C कमी तापमान राखतात व टेस्टोस्टेरॉन स्रवतात. २) **ग्रंथी (शुक्राशय, पुरःस्थ):** फ्रुक्टोजयुक्त द्रव स्रवून शुक्राणूंना पोषण व गती देतात.",
                "शुक्राणु निर्माण हेतु शरीर से 2-3°C कम तापमान चाहिए अतः वृषणकोष बाहर होते हैं; शुक्राशय व प्रोस्टेट ग्रंथियाँ पोषण द्रव (वीर्य) बनाती हैं।",
                "शुक्राणु निर्माण को 100°C ताप देने के लिए वृषण बाहर स्थित होते हैं।",
                "**पुरुष जनन तंत्र (3 अंक):** कम ताप (2-3°C नीचे) हेतु वृषणकोष; सहायक ग्रंथियाँ शुक्राणु पोषण व परिवहन हेतु वीर्य द्रव बनाती हैं।",
                "Sperm production (Spermatogenesis) needs 2–3°C cooler temperature than 37°C core; Seminal vesicles & Prostate secrete nutrient-rich semen.",
                "Testes stay outside to warm sperms above 60°C and prevent secretion of seminal fluid.",
                "**Human Male Reproductive System (3 Marks):** Scrotum keeps testes 2–3°C below body temperature for spermatogenesis; Seminal vesicles & Prostate secrete nourishing alkaline fluid (semen)."),
            QuickBoardRow(3, 2,
                "[२ गुण - संवेदनशील जैव क्षेत्र] भारतातील पश्चिम घाट, मानस व सुंदरबन या तीन जैवविविधतेच्या संवेदनशील स्थळांवरील (Hotspots) संकटे कोणती?",
                "[2 अंक - जैव विविधता हॉटस्पॉट] भारत के पश्चिमी घाट, मानस और सुंदरबन हॉटस्पॉट क्षेत्रों के प्रमुख खतरे लिखिए।",
                "[2 Marks - Biodiversity Hotspots] Name the threats faced by Western Ghats, Manas Sanctuary, and Sundarbans hotspots in India.",
                "पश्चिम घाटात खाणकाम व अधिवास नाश (आशियाई सिंह/तांडेल माकड); मानसमध्ये धरणे व पाणी उपसा (एकशिंगी गेंडा/वाघ); सुंदरबनमध्ये जंगलतोड व धरणे (बंगाल वाघ).",
                "या तीनही जंगलांत वाळवंटी उष्णता असून तेथे कोणतेही वन्यजीव अस्तित्वात नाहीत.",
                "**भारतातील ३ संवेदनशील क्षेत्रे (२ गुण):** १) **पश्चिम घाट:** खाणकाम व विकासामुळे आशियाई सिंह व रानगव्यांना धोका. २) **मानस (आसाम):** धरणांमुळे वाघ व एकशिंगी गेंड्यास धोका. ३) **सुंदरबन (प. बंगाल):** खारफुटी नाश व धरणांमुळे बंगाल वाघास धोका.",
                "पश्चिमी घाट (खनन व वन विनाश), मानस (बाँध व जल दोहन-गैंडा/बाघ), सुंदरबन (अति-दोहन व बाँध-बंगाल टाइगर)।",
                "इन क्षेत्रों में मरुस्थलीय सूखा होने से कोई जीव नहीं रहता।",
                "**जैव विविधता संकट (2 अंक):** पश्चिमी घाट (खनन), मानस (बाँध/गैंडा), सुंदरबन (बांध/बंगाल बाघ)।",
                "Western Ghats (mining/mining projects hurting Asiatic lion/bison); Manas (dams hurting Tiger & Rhino); Sundarbans (dams/deforestation hurting Bengal Tiger).",
                "All three locations are barren ice deserts devoid of trees or mammals.",
                "**Indian Hotspots at Risk (2 Marks):** Western Ghats (mining), Manas Sanctuary (dams threatening One-horned Rhino & Tiger), Sundarbans (excessive fishing/dams threatening Bengal Tiger)."),
            QuickBoardRow(4, 2,
                "[शास्त्रीय कारणे द्या - २ गुण] पवनचक्की व सौर ऊर्जा हे हरित ऊर्जेचे स्रोत असूनही भारतातील सर्व वीज फक्त त्यांच्यावर अवलंबून का राहू शकत नाही?",
                "[वैज्ञानिक कारण - 2 अंक] पवन और सौर ऊर्जा हरित स्रोत होने पर भी संपूर्ण विद्युत आपूर्ति केवल इन्हीं पर निर्भर क्यों नहीं रह सकती?",
                "[Give Scientific Reason - 2 Marks] Despite being clean green sources, why cannot power grids rely solely on Solar and Wind without storage/hybrids?",
                "सूर्यप्रकाश रात्री व ढगाळ दिवसांत उपलब्ध नसतो आणि वाऱ्याचा वेग सर्वत्र समान नसतो; म्हणून मोठ्या क्षमतेच्या बॅटरी साठवण व हायब्रीड प्रणाली गरजेच्या ठरतात.",
                "सौर व पवन ऊर्जेतून तयार होणारी वीज तारांमधून कधीच वाहू शकत नाही.",
                "**शास्त्रीय कारण (२ गुण):** १) सौर पॅनेल रात्री/पावसाळ्यात वीज देत नाहीत. २) वाऱ्याचा वेग अनियमित असतो. ३) त्यामुळे सातत्यपूर्ण पुरवठ्यासाठी बॅटरी बँक वा इतर प्रकल्पांची जोड आवश्यक असते.",
                "रात व बादलों में सौर ऊर्जा तथा हवा रुकने पर पवन ऊर्जा घट जाती है, अतः सतत आपूर्ति हेतु भंडारण या मिश्रित ग्रिड आवश्यक है।",
                "सौर और पवन बिजली विद्युत तारों में प्रवाहित नहीं हो सकती।",
                "**वैज्ञानिक कारण (2 अंक):** सौर-पवन ऊर्जा मौसम और समय पर निर्भर (अनियमित) है, अतः ऊर्जा भंडारण या हाइब्रिड तंत्र अनिवार्य है।",
                "Sunlight is absent at night/cloudy weather and wind speeds fluctuate; reliable baseload supply requires energy storage or hybrid grids.",
                "Electricity produced by solar panels cannot travel through standard copper transmission cables.",
                "**Scientific Reason (2 Marks):** Solar output drops at night/cloudy skies and wind speed fluctuates; uninterrupted grid stability needs high-capacity storage or hybrid plants."),
            QuickBoardRow(5, 2,
                "[शास्त्रीय कारणे द्या - २ गुण] कासव हे पाणी व जमीन दोन्हीवर राहते तरी ते उभयचर नसून सरीसृप (Reptilia) वर्गात का येते?",
                "[वैज्ञानिक कारण - 2 अंक] कछुआ जल और थल दोनों में रहता है, फिर भी उसे उभयचर (Amphibia) के बजाय सरीसृप वर्ग में क्यों रखते हैं?",
                "[Give Scientific Reason - 2 Marks] Although a tortoise/turtle moves in water and on land, why is it classified under Class Reptilia instead of Amphibia?",
                "कासवाची त्वचा कोरडी व खवलेयुक्त/कवचयुक्त असते, पायांना नखे असतात आणि ते फुफ्फुसांद्वारेच श्वसन करते (त्वचा ओलसर नसते) — ही सर्व सरीसृप लक्षणे आहेत.",
                "कासव पाण्यात श्वास न घेता राहू शकते आणि त्यास अंड्यांऐवजी दुग्धग्रंथी असतात.",
                "**शास्त्रीय कारण (२ गुण):** १) कासवाची त्वचा कोरडी व कवच/खवलेयुक्त असते (उभयचरांसारखी ओलसर व त्वचीय श्वसन नाही). २) श्वसन केवळ **फुफ्फुसांद्वारे** व पायांना नखे असतात. म्हणून ते सरीसृप आहे.",
                "कछुए की त्वचा सूखी व शल्कमय होती है, पंजों में नाखून होते हैं और यह केवल फेफड़ों से श्वसन करता है (त्वचीय श्वसन नहीं)।",
                "कछुए के शरीर पर बाल व दूध पिलाने वाली ग्रंथियाँ होती हैं।",
                "**वैज्ञानिक कारण (2 अंक):** शुष्क शल्कमय त्वचा, नाखूनयुक्त पैर व केवल फुफ्फुसीय श्वसन होने के कारण कछुआ सरीसृप है।",
                "Tortoises have dry scaly/shelled skin, clawed digits, and breathe strictly via lungs (no moist cutaneous respiration as in Amphibians).",
                "Tortoises breathe solely through gills underwater and possess mammary glands.",
                "**Scientific Reason (2 Marks):** Tortoises possess dry scaly skin/carapace, clawed digits, and breathe exclusively via lungs without moist cutaneous respiration."),
            QuickBoardRow(6, 2,
                "[२ गुण - जैवविघटनशील प्लास्टिक व स्वच्छ तंत्रज्ञान] सूक्ष्मजैविक प्रक्रियांनी तयार होणारी कोणतीही चार उपयुक्त रसायने व त्यांची कार्ये लिहा.",
                "[2 अंक - सूक्ष्मजैविक रसायन] किण्वन से निर्मित चार प्रमुख सूक्ष्मजैविक रसायन एवं उनके उपयोग लिखिए।",
                "[2 Marks - Microbial Fermentation] State four commercial organic acids/enzymes produced using microbes and their industrial uses.",
                "लॅक्टिक आम्ल (कागद/दही), सायट्रिक आम्ल (शीतपेये/कँडी), ग्लुटॅमिक आम्ल (अजिनोमोटो स्वाद) आणि सूक्ष्मजैविक विकरे (कपडे धुण्याचे डिटर्जंट व चीज).",
                "सर्व सूक्ष्मजीव केवळ शुद्ध पेट्रोल व लोखंड वितळवून खनिजे तयार करतात.",
                "**सूक्ष्मजैविक रसायने (२ गुण):** १) लॅक्टिक आम्ल (आम्लता/प्रथिने बंधन), २) सायट्रिक आम्ल (पेये/मिठाई), ३) इटाकॉनिक आम्ल (कागद/रंग), ४) विकरे (डिटर्जंटमध्ये कमी तापमानाला डाग काढणे).",
                "लैक्टिक अम्ल (दही/कागज), सिट्रिक अम्ल (पेय/कैंडी), ग्लूटामिक अम्ल (अजीनोमोटो) और एंजाइम (डिटर्जेंट में दाग हटाना)।",
                "सूक्ष्मजीव केवल भारी स्टील और कंक्रीट का निर्माण करते हैं।",
                "**सूक्ष्मजैविक उत्पाद (2 अंक):** सिट्रिक अम्ल (शीतपेय), लैक्टिक अम्ल (दही), ग्लूटामिक अम्ल (स्वाद) व एंजाइम (डिटर्जेंट)।",
                "Lactic acid (paper/food), Citric acid (beverages/toffees), Glutamic acid (monosodium glutamate) & Microbial Enzymes (low-temp stain removal in detergents).",
                "Microbes ferment limestone into heavy steel bars for skyscraper construction.",
                "**Microbial Chemicals (2 Marks):** Citric acid (soft drinks/candies), Lactic acid (food/tannery), Itaconic acid (resins/paper), and Enzymes (detergent stain removal at low temp)."),
            QuickBoardRow(7, 2,
                "[२ गुण - पनीर व जैव-प्रौद्योगिकी] पनीर (Cheese) उत्पादनात वनस्पती/सूक्ष्मजीवांपासून मिळवलेले 'व्हेजिटेरियन रेनेट' (Rennet) का वापरतात?",
                "[2 अंक - पनीर निर्माण] पनीर बनाने में पारंपरिक जंतु रेनेट के स्थान पर सूक्ष्मजीव-निर्मित 'शाकाहारी रेनेट' का उपयोग क्यों बढ़ रहा है?",
                "[2 Marks - Dairy Microbiology] Why has fungal protease enzyme replaced animal calf rennet in modern Cheese manufacturing?",
                "पूर्वी लहान वासराच्या जठरातून रेनेट विकर काढत असत; आता बुरशीपासून मिळणारे प्रोटीएज विकर संपूर्ण शाकाहारी, स्वस्त व मोठ्या प्रमाणावर शुद्ध मिळते.",
                "बुरशीपासून मिळणारे विकर वापरल्याने पनीर १०० वर्षे न कुजता दगडासारखे कठीण राहते.",
                "**शाकाहारी रेनेट (२ गुण):** वासराच्या जठराऐवजी बुरशीजन्य **प्रोटीएज (Protease)** विकर वापरल्याने पनीर पूर्णतः शाकाहारी व नैतिकदृष्ट्या स्वीकारार्ह बनते.",
                "बछड़े के आमाशय के बजाय कवक से प्राप्त प्रोटीएज एंजाइम से बना पनीर पूर्णतः शाकाहारी व अधिक शुद्ध होता है।",
                "कवक एंजाइम पनीर को पत्थर जैसा कठोर बनाने हेतु उपयोग होता है।",
                "**शाकाहारी रेनेट (2 अंक):** कवक प्रोटीएज एंजाइम जंतु-हिंसा रहित शाकाहारी पनीर निर्माण संभव बनाता है।",
                "Fungal protease enzyme coagulates milk cleanly without harming calves, making modern cheese 100% vegetarian and economical.",
                "Fungal protease turns cheese permanently radioactive and inedible.",
                "**Vegetarian Rennet (2 Marks):** Fungal **protease enzyme** coagulates casein cleanly without slaughtering calves, producing ethical vegetarian cheese."),
            QuickBoardRow(8, 2,
                "[२ गुण - सलाम मुंबई फाऊंडेशन] तंबाखूविरोधी 'सलाम मुंबई फाऊंडेशन' आणि सरकारी 'धूम्रपान बंदी' कायद्यांचे शालेय विद्यार्थ्यांत महत्त्व काय?",
                "[2 अंक - व्यसन जागरूकता] 'सलाम मुंबई फाउंडेशन' और तंबाकू-विरोधी कानूनों का विद्यार्थियों के जीवन में क्या महत्व है?",
                "[2 Marks - Salaam Mumbai Foundation] Explain the role of NGOs like Salaam Mumbai Foundation in creating tobacco-free schools.",
                "विद्यार्थ्यांमध्ये तंबाखूच्या घातक परिणामांबद्दल नाट्य, पोस्टर व प्रतिज्ञेतून जागृती करून शाळा तंबाखूमुक्त करणे व सार्वजनिक ठिकाणी धूम्रपानास कायद्याने आळा घालणे.",
                "या संस्था शाळांमध्ये विद्यार्थ्यांना तंबाखू उत्पादन व विक्रीचे मोफत प्रशिक्षण देतात.",
                "**तंबाखूमुक्त शाळा अभियान (२ गुण):** नाट्य, कला व संवादातून तंबाखूविरोधी सवय लावून मुंबई व महाराष्ट्रभरात शेकडो शाळा तंबाखूमुक्त करण्याचे कार्य संस्था करत आहे.",
                "नुक्कड़ नाटक, कला व शपथ द्वारा विद्यार्थियों को तंबाकू से दूर रखकर सैकड़ों विद्यालयों को तंबाकू-मुक्त बनाना।",
                "ये संस्थाएँ छात्रों को तंबाकू खेती का प्रशिक्षण देती हैं।",
                "**सलाम मुंबई फाउंडेशन (2 अंक):** खेल, कला व जागरूकता से तंबाकू-मुक्त विद्यालय निर्माण।",
                "Empowers school students through drama, art & pledges to stay tobacco-free and enforce public smoking bans.",
                "Teaches adolescents how to manufacture and advertise smokeless tobacco packets.",
                "**Salaam Mumbai Foundation (2 Marks):** Educates youth via workshops, theatre, and anti-tobacco pledges, transforming schools across Maharashtra into tobacco-free zones."),
            QuickBoardRow(9, 2,
                "[२ गुण - सायबर गुन्हे सुरक्षा] ऑनलाइन बँकिंग व सोशल मीडिया वापरताना सायबर फसवणूक टाळण्यासाठी चार महत्त्वाची सुरक्षा तत्त्वे लिहा.",
                "[2 अंक - साइबर सुरक्षा] ऑनलाइन बैंकिंग व सोशल मीडिया में साइबर अपराधों से बचने के चार सुरक्षा नियम लिखिए।",
                "[2 Marks - Cyber Safety] State four practical safety precautions students must follow to prevent cyber fraud and identity theft.",
                "OTP, पिन, बँक पासवर्ड कधीही शेअर करू नये; अनोळखी लिंक उघडू नयेत; मजबूत पासवर्ड ठेवावेत; आणि फसवणूक झाल्यास तात्काळ सायबर क्राईम सेलकडे तक्रार करावी.",
                "सर्व पासवर्ड सोशल मीडिया प्रोफाइलवर सार्वजनिकपणे लिहून ठेवावेत जेणेकरून विसरणार नाहीत.",
                "**सायबर सुरक्षा ४ तत्त्वे (२ गुण):** १) PIN/OTP व आधार-खाते माहिती गुप्त ठेवणे, २) फिशिंग लिंक टाळणे, ३) मजबूत द्वि-स्तरीय पासवर्ड, ४) संशयास्पद व्यवहाराची सायबर पोलीस (१९३०) कडे तक्रार.",
                "OTP/PIN गुप्त रखना, अनजान लिंक न खोलना, मजबूत पासवर्ड व साइबर हेल्पलाइन (1930) पर शिकायत करना।",
                "अपना ATM पिन और OTP सार्वजनिक रूप से सोशल मीडिया पर साझा करना।",
                "**साइबर सुरक्षा (2 अंक):** OTP गुप्त रखें, अनजान लिंक से बचें, मजबूत पासवर्ड अपनाएँ व साइबर सेल में रिपोर्ट करें।",
                "Never share OTP/PIN/passwords, avoid suspicious phishing links, enable strong 2FA passwords, and report scams immediately to Cyber Crime Cell.",
                "Post bank passwords and ATM PINs publicly on social media stories for quick backup.",
                "**Cyber Safety Rules (2 Marks):** 1) Never share PIN/OTP/CVV; 2) Avoid phishing links/unknown downloads; 3) Use strong 2FA passwords; 4) Report fraud promptly to Cyber Crime Cell.")
        )

        extraPack.forEachIndexed { idx, r ->
            addQ(
                r.chIdx, r.marks, 1900 + idx * 13,
                r.qM, r.qH, r.qE,
                r.cM,
                listOf(
                    r.wM,
                    "हा नियम केवळ वनस्पती नसलेल्या वाळवंटी ग्रहांवरच लागू होतो व पृथ्वीशी संबंधित नाही.",
                    "या प्रक्रियेत कोणतीही जीवशास्त्रीय ऊर्जा, संप्रेरके किंवा पेशीय यंत्रणा सहभागी नसते."
                ),
                r.sM,
                r.cH,
                listOf(
                    r.wH,
                    "यह सिद्धांत केवल निर्जीव पत्थरों पर लागू होता है, सजीवों पर नहीं।",
                    "इस प्रक्रिया में किसी भी कोशिका या हार्मोन का कोई योगदान नहीं होता।"
                ),
                r.sH,
                r.cE,
                listOf(
                    r.wE,
                    "This biological principle operates strictly inside non-living igneous rocks without cellular machinery.",
                    "It is an outdated rule disproved permanently for all terrestrial organisms."
                ),
                r.sE
            )
        }

        // =====================================================================
        // 9. Ch 2/3: Parametric Chromosome Ploidy (2n Somatic vs n Gamete) (10 unique 2M)
        // =====================================================================
        val ploidySpecies = listOf(
            Triple("मानव (Human)", "मानव (Human)", 46),
            Triple("मका (Maize)", "मक्का (Maize)", 20),
            Triple("कांदा (Onion)", "प्याज (Onion)", 16),
            Triple("वाटाणा (Pea)", "मटर (Pea)", 14),
            Triple("भात (Rice)", "चावल (Rice)", 24),
            Triple("बेडूक (Frog)", "मेंढक (Frog)", 26),
            Triple("मांजर (Cat)", "बिल्ली (Cat)", 38),
            Triple("कुत्रा (Dog)", "कुत्ता (Dog)", 78),
            Triple("घोडा (Horse)", "घोड़ा (Horse)", 64),
            Triple("मधमाशी (Honeybee Queen)", "मधुमक्खी (रानी)", 32)
        )
        ploidySpecies.forEachIndexed { idx, (spM, spH, diploid2n) ->
            val spE = spM.substringAfter("(").substringBefore(")")
            val haploidN = diploid2n / 2
            addQ(
                1, 2, 2100 + idx * 7,
                "[२ गुण - पेशी विभाजन व गुणसूत्रे] $spM च्या कायिक पेशींत (Somatic cell) $diploid2n गुणसूत्रे (2n) आहेत. सूत्री व अर्धसूत्री विभाजनानंतर मिळणाऱ्या जन्य पेशींत प्रत्येकी किती गुणसूत्रे असतील?",
                "[2 अंक - कोशिका विभाजन] $spH की कायिक कोशिका में $diploid2n गुणसूत्र (2n) हैं। समसूत्री व अर्धसूत्री विभाजन से बनी संतति कोशिकाओं में कितने गुणसूत्र होंगे?",
                "[2 Marks - Cell Division] A somatic cell of $spE contains $diploid2n chromosomes (2n). How many chromosomes will daughter cells possess after Mitosis vs Meiosis?",
                "सूत्री विभाजनाने कायिक पेशींत $diploid2n (2n) गुणसूत्रे कायम राहतात; अर्धसूत्री विभाजनाने जनन युग्मकांमध्ये निम्मी म्हणजे $haploidN (n) गुणसूत्रे होतात.",
                listOf(
                    "सूत्री विभाजनाने गुणसूत्रे निम्मी ($haploidN) होतात आणि अर्धसूत्री विभाजनाने ती दुप्पट (${diploid2n * 2}) वाढतात.",
                    "दोन्ही विभाजनांनंतर गुणसूत्रांची संख्या नेहमीच $haploidN किंवा शून्य राहते.",
                    "अर्धसूत्री विभाजनामुळे प्रत्येक जन्य पेशीत ${diploid2n + 10} गुणसूत्रे होतात."
                ),
                "**गुणसूत्र संतुलन (२ गुण):**\n• १) **सूत्री विभाजन (Mitosis):** द्विगुणित वाढ व दुरुस्ती → **$diploid2n (2n)** गुणसूत्रे कायम राहतात.\n• २) **अर्धसूत्री विभाजन (Meiosis):** युग्मक निर्मिती → निम्मी **$haploidN (n)** गुणसूत्रे (फलनानंतर पुन्हा 2n होतात).",
                "समसूत्री विभाजन में $diploid2n (2n) गुणसूत्र समान रहते हैं, जबकि अर्धसूत्री विभाजन में युग्मकों में आधे अर्थात $haploidN (n) गुणसूत्र हो जाते हैं।",
                listOf(
                    "समसूत्री से संख्या आधी ($haploidN) और अर्धसूत्री से दुगुनी (${diploid2n * 2}) हो जाती है।",
                    "दोनों विभाजनों के बाद गुणसूत्र सदैव $haploidN हो जाते हैं।",
                    "अर्धसूत्री विभाजन में प्रत्येक युग्मक को ${diploid2n + 10} गुणसूत्र मिलते हैं।"
                ),
                "**गुणसूत्र संख्या (2 अंक):**\n• **समसूत्री (Mitosis):** कायिक कोशिकाओं में **$diploid2n (2n)** समान रहती है।\n• **अर्धसूत्री (Meiosis):** युग्मकों में घटकर आधी **$haploidN (n)** हो जाती है ताकि निषेचन पर पुनः 2n बने।",
                "Mitosis preserves the full diploid count of $diploid2n (2n), whereas Meiosis halves chromosome count to $haploidN (n) in gametes.",
                listOf(
                    "Mitosis halves chromosomes to $haploidN while Meiosis doubles them to ${diploid2n * 2} per cell.",
                    "Both divisions permanently shrink chromosomes to $haploidN across all tissues.",
                    "Meiosis produces ${diploid2n + 10} chromosomes inside every pollen grain or egg."
                ),
                "**Chromosome Ploidy Rule (2 Marks):**\n• **Mitosis (Equational):** Daughter cells retain exact **$diploid2n (2n)** chromosomes.\n• **Meiosis (Reductional):** Gametes receive haploid **$haploidN (n)** chromosomes so fertilization restores $diploid2n (2n)."
            )
        }

        // =====================================================================
        // 10. Ch 2: Parametric Vitamin & Coenzyme Roles in Cellular Respiration (8 unique 2M)
        // =====================================================================
        data class VitCase(val vName: String, val coEnzM: String, val coEnzH: String, val coEnzE: String, val defM: String, val defH: String, val defE: String)
        val vitCases = listOf(
            VitCase("जीवनसत्त्व B₂ (Riboflavin / रिबोफ्लाविन)", "FADH₂ (फ्लॅविन ॲडेनिन डायन्यूक्लिओटाइड)", "FADH₂ सह-एंजाइम", "FADH₂ coenzyme in Krebs cycle & ETC",
                "त्वचा फाटणे, ओठांच्या कडा चिरणे व पेशीय ऑक्सिडीकरण मंदावणे", "होंठ व मुँह के किनारे फटना तथा कोशिकीय श्वसन में कमी", "Cracked lips (cheilosis), skin lesions & impaired mitochondrial electron transfer"),
            VitCase("जीवनसत्त्व B₅ / B₃ (Nicotinamide / निॲसिन)", "NADH₂ (निकोटिनामाइड ॲडेनिन डायन्यूक्लिओटाइड)", "NADH₂ सह-एंजाइम", "NADH₂ coenzyme carrying electrons in glycolysis/Krebs",
                "पेशीय ऊर्जानिर्मिती घटणे व पेलाग्रा त्वचारोग", "पेलाग्रा त्वचा रोग एवं कोशिकीय ATP उत्पादन घटना", "Pellagra (dermatitis) and severely reduced cellular ATP generation"),
            VitCase("जीवनसत्त्व A (Retinol / रेटिनॉल)", "डोळ्यातील रोडोप्सिन व दृष्टी कार्य", "दृष्टिपटल रोडोप्सिन वर्णक निर्माण", "Retinal rhodopsin pigment & epithelial integrity",
                "रातांधळेपणा (Night blindness) व डोळे कोरडे पडणे", "रतौंधी (Night blindness) व कॉर्निया शुष्कता", "Night blindness (Nyctalopia) and dry corneal epithelial tissues"),
            VitCase("जीवनसत्त्व C (Ascorbic Acid)", "कोलॅजेन प्रथिन संश्लेषण व रोगप्रतिकारशक्ती", "कोलेजन निर्माण व रोग प्रतिरोधकता", "Collagen synthesis, wound healing & antioxidant immunity",
                "स्कर्वी (Scurvy) — हिरड्यांतून रक्त येणे व जखमा उशिरा भरणे", "स्कर्वी — मसूड़ों से खून आना व घाव देर से भरना", "Scurvy (bleeding swollen gums, loose teeth, delayed wound healing)"),
            VitCase("जीवनसत्त्व D (Calciferol / सूर्यप्रकाश जीवनसत्त्व)", "कॅल्शियम व फॉस्फरस शोषण — हाडे बळकटी", "कैल्शियम अवशोषण एवं अस्थि मजबूती", "Intestinal Calcium/Phosphorus absorption for bone mineralization",
                "मुडदूस (Rickets) व हाडे ठिसूळ होणे", "सूखा रोग (Rickets) व हड्डियाँ कमजोर होना", "Rickets in children (bowed soft bones) and Osteomalacia in adults"),
            VitCase("जीवनसत्त्व K (Phylloquinone)", "रक्त गोठण्यासाठी प्रोथ्रॉम्बिन निर्मिती", "रक्त स्कंदन हेतु प्रोथ्रॉम्बिन संश्लेषण", "Hepatic synthesis of blood-clotting factors (Prothrombin)",
                "जखम झाल्यास रक्त न गोठणे व अतिरक्तस्राव", "चोट लगने पर रक्त का थक्का न जमना", "Delayed blood clotting causing dangerous haemorrhage after injury"),
            VitCase("जीवनसत्त्व E (Tocopherol)", "पेशीपटल अँटिऑक्सिडंट व प्रजनन आरोग्य", "कोशिका झिल्ली एंटीऑक्सीडेंट एवं जनन सुरक्षा", "Antioxidant cell-membrane protection & reproductive health",
                "स्नायू अशक्तपणा व प्रजनन क्षमतेत घट", "पेशी दुर्बलता एवं प्रजनन क्षमता में कमी", "Muscular weakness and impaired reproductive fertility"),
            VitCase("जीवनसत्त्व B₁ (Thiamine)", "चेतासंस्था कार्य व पायरुव्हेट चयापचय", "तंत्रिका तंत्र कार्य एवं कार्बोहायड्रेट उपापचय", "Nerve conduction and Pyruvate dehydrogenase metabolism",
                "बेरी-बेरी (स्नायू दुर्बलता व चेतादोष)", "बेरी-बेरी (मांसपेशी कमजोरी व तंत्रिका दोष)", "Beriberi causing severe nerve inflammation and muscular weakness")
        )
        vitCases.forEachIndexed { idx, v ->
            addQ(
                1, 2, 2200 + idx * 11,
                "[२ गुण - जीवनसत्त्वे व सह-विकरे] ${v.vName} चे मानवी पेशीय चयापचयात कार्य काय आहे व त्याच्या अभावामुळे कोणता विकार होतो?",
                "[2 अंक - विटामिन भूमिका] ${v.vName} का कोशिकीय उपापचय में क्या योगदान है तथा इसकी कमी से कौन-सा रोग होता है?",
                "[2 Marks - Nutrition & Metabolism] State the biochemical role of ${v.vName} in cellular health and the deficiency disorder caused by its lack.",
                "हे ${v.coEnzM} साठी अत्यावश्यक आहे; याच्या कमतरतेमुळे ${v.defM} आढळते.",
                listOf(
                    "हे जीवनसत्त्व केवळ हाडांमध्ये सोडियम क्लोराईड साठवण्याचे काम करते आणि त्याचा आजारांशी संबंध नाही.",
                    "या जीवनसत्त्वामुळे शरीरातील सर्व ग्लुकोज व प्रथिने नष्ट होतात.",
                    "हे फक्त हिरव्या शैवालांमध्येच असते व मानवी आहारात निरुपयोगी आहे."
                ),
                "**${v.vName} (२ गुण बोर्ड उत्तर):**\n• **१) जैवरासायनिक कार्य:** ${v.coEnzM}.\n• **२) कमतरतेचे दुष्परिणाम:** ${v.defM}.",
                "यह ${v.coEnzH} में सहायक है; इसकी कमी से ${v.defH} होता है।",
                listOf(
                    "यह केवल हड्डियों में नमक जमा करने का कार्य करता है और इसकी कमी से कोई रोग नहीं होता।",
                    "यह शरीर में संपूर्ण ऊर्जा को नष्ट कर देता है।",
                    "मानव आहार में इसकी कोई आवश्यकता नहीं होती।"
                ),
                "**${v.vName} (2 अंक):**\n• **कार्य:** ${v.coEnzH}।\n• **कमी से रोग:** ${v.defH}।",
                "Essential for ${v.coEnzE}; its deficiency leads to ${v.defE}.",
                listOf(
                    "It dissolves enamel off teeth and stops ATP production inside normal cells.",
                    "Human bodies synthesize unlimited quantities from atmospheric nitrogen without diet.",
                    "Deficiency produces no physiological symptoms or metabolic disorders."
                ),
                "**${v.vName} (2 Marks Board Answer):**\n• **Metabolic Role:** Crucial for ${v.coEnzE}.\n• **Deficiency Disorder:** ${v.defE}."
            )
        }

        // =====================================================================
        // 11. Ch 10: Parametric Disaster Types & Emergency Management (8 unique 2M/3M)
        // =====================================================================
        data class DisCase(val nameM: String, val nameH: String, val nameE: String, val actM: String, val actH: String, val actE: String)
        val disCases = listOf(
            DisCase("भूकंप (Earthquake - भूगर्भीय आपत्ती)", "भूकंप (भूगर्भीय आपदा)", "Earthquake Disaster Response",
                "मजबूत टेबलाखाली आश्रय (Drop-Cover-Hold), लिफ्ट न वापरणे, गॅस-वीज मुख्य स्विच बंद करणे व मोकळ्या मैदानात जाणे.",
                "मजबूत मेज के नीचे छिपें (Drop-Cover-Hold), लिफ्ट न लें, बिजली-गैस बंद कर खुले मैदान में जाएँ।",
                "Practice Drop-Cover-Hold under sturdy desks, avoid elevators/glass windows, shut gas/power mains, evacuate to open ground."),
            DisCase("महापूर (Floods - जलवायू आपत्ती)", "बाढ़ (जलवायु आपदा)", "Flood Safety & Rehabilitation",
                "उंचावरील सुरक्षित ठिकाणी स्थलांतर, शुद्ध उकळलेले पाणी पिणे, तुटलेल्या विजेच्या तारांपासून दूर राहणे व मदत क्रमांक १०७०/१०७७ वापरणे.",
                "ऊँचे सुरक्षित स्थान पर जाएँ, उबला पानी पिएँ, गिरे बिजली तारों से दूर रहें व सहायता नंबर 1077 पर संपर्क करें।",
                "Move to higher ground, avoid walking through fast floodwaters or fallen power lines, drink boiled/chlorinated water."),
            DisCase("औद्योगिक वायू गळती (भोपाळ वायू दुर्घटना धडा)", "औद्योगिक गैस रिसाव (भोपाल त्रासदी)", "Toxic Industrial Gas Leak",
                "ओला रुमाल नाक-तोंडावर धरून वाऱ्याच्या विरुद्ध/लंब दिशेने तात्काळ बाहेर पडणे, कारखान्याभोवती हरित पट्टा व चेतावणी सायरन असणे.",
                "गीला कपड़ा मुँह पर रखकर हवा की विपरीत दिशा में दूर भागें; कारखानों में सुरक्षित अलार्म व हरित क्षेत्र अनिवार्य हो।",
                "Cover nose/mouth with wet cloth, evacuate perpendicular/upwind from leak plume, enforce industrial buffer zones & sirens."),
            DisCase("इमारत आग (Fire Emergency & अग्निशामक १०१)", "अग्निकांड सुरक्षा (हेल्पलाइन 101)", "Fire Safety & Evacuation Protocol",
                "धूर असल्यास जमिनीलगत सरपटत बाहेर पडावे, लिफ्टऐवजी जिने वापरावेत, वीज आग असल्यास पाणी न ओतता CO₂ अग्निशामक वापरावा.",
                "धुएँ में झुककर रेंगते हुए सीढ़ियों से बाहर निकलें, लिफ्ट न लें, तथा बिजली की आग पर CO₂ अग्निशामक उपयोग करें।",
                "Crawl low beneath toxic smoke, use emergency stairs (never lifts), apply CO₂/dry-powder extinguisher on electrical fires, call 101."),
            DisCase("दरड कोसळणे (Landslide - माळीन दुर्घटना)", "भूस्खलन (पर्वतीय आपदा)", "Landslide & Slope Failure Mitigation",
                "अतिवृष्टी काळात डोंगरउतारावरील भेगांकडे लक्ष ठेवणे, अनियंत्रित वृक्षतोड-खाणकाम थांबवणे व उतार मजबूत करणारे वृक्ष लावणे.",
                "भारी वर्षा में पहाड़ी दरारों की निगरानी, अनियंत्रित वनोन्मूलन रोकना व ढलान पर गहरी जड़ों वाले वृक्ष लगाना।",
                "Monitor hill-slope cracks during monsoons, halt unregulated deforestation/quarrying, stabilize slopes with retaining walls & vetiver roots."),
            DisCase("चक्रीवादळ व त्सुनामी (Cyclone & Tsunami Warning)", "चक्रवात एवं सुनामी पूर्व चेतावनी", "Cyclone & Tsunami Early Warning",
                "IMD व INCOIS चेतावणी मिळताच किनारपट्टीपासून दूर उंच जागी जाणे, आपत्कालीन किट (टॉर्च, औषधे, सुका आहार, रेडिओ) सोबत ठेवणे.",
                "मौसम विभाग की चेतावनी मिलते ही तटीय क्षेत्र खाली कर ऊँचे स्थान पर जाएँ और आपातकालीन किट साथ रखें।",
                "Heed IMD/INCOIS early alerts, evacuate low coasts promptly, and keep an emergency kit (torch, battery radio, water, medicines)."),
            DisCase("राष्ट्रीय व राज्य आपत्ती प्रतिसाद दल (NDRF & SDRF)", "NDRF और SDRF बचाव बल", "Role of NDRF & SDRF Forces",
                "२००५ च्या आपत्ती व्यवस्थापन कायद्यानुसार स्थापित NDRF देशातील पूर, भूकंप व इमारत कोसळण्यात आधुनिक बचाव उपकरणांसह तत्पर मदत करते.",
                "आपदा प्रबंधन अधिनियम 2005 के तहत गठित NDRF बाढ़, भूकंप व मलबे से लोगों को बचाने हेतु प्रशिक्षित विशेष बल है।",
                "Established under Disaster Management Act 2005, NDRF/SDRF conduct specialized search, canine rescue, and emergency relief nationwide."),
            DisCase("रस्ते अपघात व तात्काळ वैद्यकीय प्रतिसाद (१०८ रुग्णवाहिका)", "सड़क दुर्घटना एवं 108 एम्बुलेंस सेवा", "Road Accident & 108 Trauma Response",
                "रक्तस्राव थांबवण्यासाठी जखमेवर स्वच्छ कापडाने दाब द्यावा, मान-पाठीला अनावश्यक हलवू नये व तात्काळ १०८ वर कॉल करावा.",
                "रक्तस्राव रोकने हेतु साफ कपड़े से दबाव डालें, रीढ़/गर्दन न हिलाएँ व तुरंत 108 एम्बुलेंस बुलाएँ।",
                "Apply firm clean pressure to stop bleeding, immobilize neck/spine if fracture suspected, keep airway clear, and dial 108.")
        )
        disCases.forEachIndexed { idx, d ->
            addQ(
                9, 2, 2300 + idx * 13,
                "[२ गुण - आपत्ती व्यवस्थापन] '${d.nameM}' परिस्थितीत नागरिकाने घ्यायची शास्त्रीय दक्षता व प्रतिबंधात्मक उपाय लिहा.",
                "[2 अंक - आपदा प्रबंधन] '${d.nameH}' की स्थिति में नागरिक को कौन-सी वैज्ञानिक सावधानियाँ व बचाव उपाय अपनाने चाहिए?",
                "[2 Marks - Disaster Management] State essential scientific safety protocols and mitigation measures during a ${d.nameE}.",
                d.actM,
                listOf(
                    "आपत्तीच्या वेळी लिफ्टचा वापर करून खिडकीजवळ उभे राहावे आणि घाबरून धावावे.",
                    "कोणतीही मदत यंत्रणा न बोलावता धोकादायक इमारतीत पुन्हा प्रवेश करावा.",
                    "अफवा पसरवून रस्त्यावरील रुग्णवाहिकेचा मार्ग अडवावा."
                ),
                "**${d.nameM} (२ गुण बोर्ड उत्तर):**\n• **तात्काळ बचाव व दक्षता:** ${d.actM}",
                d.actH,
                listOf(
                    "आपात स्थिति में लिफ्ट का उपयोग कर काँच की खिड़की के पास खड़े रहना चाहिए।",
                    "बिना सुरक्षा के क्षतिग्रस्त इमारत में दोबारा घुसना चाहिए।",
                    "अफवाह फैलाकर 108 एम्बुलेंस का रास्ता रोक देना चाहिए।"
                ),
                "**${d.nameH} (2 अंक):**\n• **सावधानियाँ व उपाय:** ${d.actH}",
                d.actE,
                listOf(
                    "Run blindly into glass windows or take high-speed elevators during emergencies.",
                    "Re-enter collapsing or gas-filled structures without rescue training.",
                    "Spread unverified rumours blocking emergency fire and ambulance corridors."
                ),
                "**${d.nameE} (2 Marks Board Answer):**\n• **Protocol & Mitigation:** ${d.actE}"
            )
        }

        return list
    }
}
