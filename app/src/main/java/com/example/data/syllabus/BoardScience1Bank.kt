package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions
import kotlin.math.abs

/**
 * Generates 135+ unique MSBSHSE Class 10 (2026-27 Balbharati) Science & Technology Part - 1
 * Board-Standard questions (2M, 3M, 5M, 10M) across all 10 chapters in Marathi, Hindi, and English.
 * Every question has 4 multi-line descriptive options and a structured Board Model Answer Sheet.
 */
internal object BoardScience1Bank {

    private fun sub(n: Int): String = n.toString().map {
        when (it) {
            '0' -> '₀'; '1' -> '₁'; '2' -> '₂'; '3' -> '₃'; '4' -> '₄'
            '5' -> '₅'; '6' -> '₆'; '7' -> '₇'; '8' -> '₈'; '9' -> '₉'
            else -> it
        }
    }.joinToString("")

    fun generate(medium: Medium, subject: SubjectDef): List<McqQuestion> {
        val subj = subject.name.get(medium)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i], medium)
        val list = mutableListOf<McqQuestion>()

        // =========================================================================
        // Ch 1: Gravitation — Numericals (Weight W = mg, Free fall v = gt) & Concepts
        // =========================================================================
        val massCases = listOf(5, 10, 15, 20, 25, 30, 40, 50, 60, 75)
        massCases.forEachIndexed { idx, mKg ->
            val wEarth = mKg * 10
            val wMoon = wEarth / 6.0
            val wMoonStr = String.format("%.1f", wMoon)
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - संख्यात्मक] एका वस्तूचे पृथ्वीवरील वस्तुमान $mKg kg आहे (g = 10 m/s² मानून). पृथ्वीवरील व चंद्रावरील तिचे वजन (Weight) सूत्राच्या साहाय्याने काढा."
                Medium.HINDI -> "[2 अंक - आंकिक] एक वस्तु का पृथ्वी पर द्रव्यमान $mKg kg है (g = 10 m/s² लें)। सूत्र की सहायता से पृथ्वी तथा चंद्रमा पर उसका भार (Weight) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks - Numerical] An object has a mass of $mKg kg on Earth (take g = 10 m/s²). Using standard formulas, calculate its weight on Earth and on the Moon."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "वस्तुमान m = $mKg kg सर्वत्र स्थिर राहते; पृथ्वीवर वजन W = mg = $wEarth N आणि चंद्रावर W/6 ≈ $wMoonStr N असते.",
                    "वस्तुमान चंद्रावर घटून ${mKg / 6} kg होते आणि पृथ्वीवरील वजन केवळ ${mKg * 2} N इतकेच असते.",
                    "पृथ्वीवर वजन $mKg N असून चंद्रावर गुरुत्वीय बल नसल्याने वजन शून्य (0 N) होते.",
                    "पृथ्वीवर वजन ${wEarth * 2} N आणि चंद्रावर वजन पृथ्वीच्या सहापट (${wEarth * 6} N) वाढते."
                )
                Medium.HINDI -> listOf(
                    "द्रव्यमान m = $mKg kg सर्वत्र समान रहता है; पृथ्वी पर भार W = mg = $wEarth N और चंद्रमा पर W/6 ≈ $wMoonStr N होता है।",
                    "चंद्रमा पर द्रव्यमान घटकर ${mKg / 6} kg हो जाता है और पृथ्वी पर भार केवल ${mKg * 2} N होता है।",
                    "पृथ्वी पर भार $mKg N है तथा चंद्रमा पर गुरुत्वाकर्षण न होने से भार शून्य (0 N) हो जाता है।",
                    "पृथ्वी पर भार ${wEarth * 2} N और चंद्रमा पर पृथ्वी का छह गुना (${wEarth * 6} N) बढ़ जाता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Mass remains invariant at $mKg kg everywhere; weight on Earth W = m·g = $wEarth N and on the Moon ≈ W/6 = $wMoonStr N.",
                    "Mass shrinks to ${mKg / 6} kg on the Moon, while weight on Earth equals only ${mKg * 2} N.",
                    "Weight on Earth equals $mKg N, and weight on the Moon drops completely to 0 N due to zero gravity.",
                    "Weight on Earth is ${wEarth * 2} N, and weight on the Moon increases six-fold to ${wEarth * 6} N."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेली माहिती (Given):**\n• वस्तूचे वस्तुमान (m) = $mKg kg, पृथ्वीवरील गुरुत्वीय त्वरण (g) = 10 m/s².\n\n**सूत्रे (Formulas):**\n• पृथ्वीवरील वजन: W_earth = m × g\n• चंद्रावरील वजन: W_moon = W_earth / 6 (चंद्रावरील g पृथ्वीच्या 1/6 पट असते)\n\n**पायरी-पायरीने गणना:**\n• 1) W_earth = $mKg × 10 = $wEarth N.\n• 2) W_moon = $wEarth / 6 ≈ $wMoonStr N.\n\n**अंतिम उत्तर:**\n• वस्तूचे पृथ्वीवरील वजन $wEarth N व चंद्रावरील वजन सुमारे $wMoonStr N आहे, परंतु तिचे वस्तुमान $mKg kg स्थिर राहील."
                Medium.HINDI -> "**दिया गया (Given):**\n• वस्तु का द्रव्यमान (m) = $mKg kg, पृथ्वी पर गुरुत्वीय त्वरण (g) = 10 m/s²।\n\n**सूत्र (Formulas):**\n• पृथ्वी पर भार: W_earth = m × g\n• चंद्रमा पर भार: W_moon = W_earth / 6\n\n**चरणबद्ध गणना:**\n• 1) W_earth = $mKg × 10 = $wEarth N।\n• 2) W_moon = $wEarth / 6 ≈ $wMoonStr N।\n\n**अंतिम उत्तर:**\n• पृथ्वी पर भार $wEarth N और चंद्रमा पर लगभग $wMoonStr N है, जबकि द्रव्यमान $mKg kg अपरिवर्तित रहता है।"
                Medium.ENGLISH -> "**Given:**\n• Mass (m) = $mKg kg, Acceleration due to gravity on Earth (g) = 10 m/s².\n\n**Formula:**\n• Weight on Earth: W = m × g\n• Weight on Moon: W_moon = W_earth / 6 (since g_moon ≈ g_earth / 6)\n\n**Step-by-Step Calculation:**\n• 1) W_earth = $mKg × 10 = $wEarth N.\n• 2) W_moon = $wEarth / 6 ≈ $wMoonStr N.\n\n**Final Answer:**\n• Weight is $wEarth N on Earth and $wMoonStr N on the Moon, while mass stays constant at $mKg kg."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), mKg * 7 + idx)
            list.add(buildBoardQ(medium, subj, ch(0), 2, q, opts, cIdx, cOpt, sol))
        }

        val freeFallTimes = listOf(2, 3, 4, 5, 6, 7, 8, 9)
        freeFallTimes.forEach { tSec ->
            val vFinal = 10 * tSec
            val dist = 5 * tSec * tSec
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण - मुक्त पतन] एका उंच इमारतीवरून एक लोखंडी चेंडू मुक्त पतन (Free Fall) करत खाली पडतो. $tSec सेकंदांनंतर त्याचा वेग (v) व कापलेले अंतर (s) काढा (u = 0, g = 10 m/s²)."
                Medium.HINDI -> "[3 अंक - मुक्त पतन] एक ऊँची इमारत से एक लोहे की गेंद मुक्त पतन (u = 0, g = 10 m/s²) करती है। $tSec सेकंड के बाद उसका वेग (v) और तय की गई दूरी (s) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks - Free Fall] An iron ball drops freely from a tall tower starting from rest (u = 0, g = 10 m/s²). Calculate its final velocity (v) and distance fallen (s) after $tSec seconds."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "न्यूटनच्या गतिविषयक समीकरणांनुसार v = gt = $vFinal m/s आणि s = ½gt² = $dist m इतके अंतर पार पडते.",
                    "वेग स्थिर राहून v = 10 m/s आणि कापलेले अंतर s = ${10 * tSec} m इतके मिळते.",
                    "v = ${vFinal + 10} m/s आणि s = gt² सूत्रामुळे दुप्पट अंतर ${dist * 2} m मिळते.",
                    "गुरुत्वीय त्वरण शून्य मानल्याने v = 0 m/s आणि s = ${tSec * 2} m असे चुकीचे उत्तर येते."
                )
                Medium.HINDI -> listOf(
                    "न्यूटन के गति समीकरणों से अंतिम वेग v = gt = $vFinal m/s और तय दूरी s = ½gt² = $dist m प्राप्त होती है।",
                    "वेग नियत रहकर v = 10 m/s और दूरी s = ${10 * tSec} m प्राप्त होती है।",
                    "सूत्र-त्रुटि से s = gt² लगाने पर दूरी दुगुनी ${dist * 2} m और वेग ${vFinal + 10} m/s मिलता है।",
                    "मुक्त पतन में त्वरण शून्य मानने से वेग 0 m/s और दूरी ${tSec * 2} m मिलती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Using Newton's kinematical equations, v = u + gt = $vFinal m/s and height s = ½gt² = $dist m.",
                    "Velocity stays uniform at v = 10 m/s and linear distance equals s = ${10 * tSec} m.",
                    "Omitting the ½ factor in s = gt² erroneously doubles the height to ${dist * 2} m with v = ${vFinal + 10} m/s.",
                    "Assuming zero acceleration during free fall produces v = 0 m/s and s = ${tSec * 2} m."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले (Given):** प्रारंभिक वेग u = 0 m/s, कालावधी t = $tSec s, गुरुत्वीय त्वरण g = 10 m/s².\n\n**सूत्रे:**\n• 1) v = u + g·t\n• 2) s = u·t + ½ g·t²\n\n**गणना:**\n• v = 0 + (10 × $tSec) = $vFinal m/s.\n• s = 0 + ½ × 10 × ($tSec)² = 5 × ${tSec * tSec} = $dist m.\n\n**निष्कर्ष:** $tSec सेकंदांनंतर चेंडूचा वेग $vFinal m/s असून त्याने $dist m उंचीवरून पतन केले असेल."
                Medium.HINDI -> "**दिया गया:** प्रारंभिक वेग u = 0 m/s, समय t = $tSec s, g = 10 m/s²।\n\n**सूत्र:**\n• 1) v = u + g·t\n• 2) s = u·t + ½ g·t²\n\n**गणना:**\n• v = 0 + 10 × $tSec = $vFinal m/s।\n• s = 0 + ½ × 10 × ($tSec)² = 5 × ${tSec * tSec} = $dist m।\n\n**अंतिम उत्तर:** $tSec सेकंड पश्चात वेग $vFinal m/s तथा तय की गई ऊर्ध्वाधर दूरी $dist m है।"
                Medium.ENGLISH -> "**Given:** Initial velocity u = 0 m/s, Time t = $tSec s, g = 10 m/s².\n\n**Kinematical Formulas:**\n• 1) v = u + g·t\n• 2) s = u·t + ½ g·t²\n\n**Calculation:**\n• v = 0 + (10 × $tSec) = $vFinal m/s.\n• s = 0 + ½ × 10 × ($tSec)² = 5 × ${tSec * tSec} = $dist m.\n\n**Final Answer:** After $tSec s, final velocity is $vFinal m/s and distance fallen is $dist m."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), tSec * 13)
            list.add(buildBoardQ(medium, subj, ch(0), 3, q, opts, cIdx, cOpt, sol))
        }

        // =========================================================================
        // Ch 2: Periodic Classification — Electronic Configuration -> Period & Group
        // =========================================================================
        val elemCases = listOf(
            Triple("Li (Z=3)", "2, 1", 2 to 1),
            Triple("Be (Z=4)", "2, 2", 2 to 2),
            Triple("B (Z=5)", "2, 3", 2 to 13),
            Triple("C (Z=6)", "2, 4", 2 to 14),
            Triple("N (Z=7)", "2, 5", 2 to 15),
            Triple("O (Z=8)", "2, 6", 2 to 16),
            Triple("F (Z=9)", "2, 7", 2 to 17),
            Triple("Na (Z=11)", "2, 8, 1", 3 to 1),
            Triple("Mg (Z=12)", "2, 8, 2", 3 to 2),
            Triple("Al (Z=13)", "2, 8, 3", 3 to 13),
            Triple("Si (Z=14)", "2, 8, 4", 3 to 14),
            Triple("P (Z=15)", "2, 8, 5", 3 to 15),
            Triple("S (Z=16)", "2, 8, 6", 3 to 16),
            Triple("Cl (Z=17)", "2, 8, 7", 3 to 17),
            Triple("K (Z=19)", "2, 8, 8, 1", 4 to 1),
            Triple("Ca (Z=20)", "2, 8, 8, 2", 4 to 2)
        )
        elemCases.forEachIndexed { idx, (elem, config, pg) ->
            val (period, group) = pg
            val valence = if (group <= 2) group else group - 10
            val metalClass = when {
                group <= 2 -> Triple("धातू (अल्क/अल्कधर्मी)", "धातु (क्षारीय)", "Metal (electropositive donor)")
                group == 13 && period == 3 -> Triple("धातू (ॲल्युमिनियम)", "धातु (एल्युमिनियम)", "Metal (post-transition)")
                group == 13 || group == 14 && (period == 2 && group == 13 || period == 3 && group == 14) -> Triple("धातुसदृश / अधातू वर्ग", "उपधातु / अधातु वर्ग", "Metalloid / Non-metal")
                else -> Triple("अधातू (इलेक्ट्रॉन स्वीकारणारा)", "अधातु (ऋणविद्युत)", "Non-metal (electronegative acceptor)")
            }
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] आधुनिक आवर्तसारणीनुसार मूलद्रव्य $elem चे इलेक्ट्रॉन संरूपण लिहा व त्याचा आवर्त (Period), गण (Group) आणि संयुजा ठरवा."
                Medium.HINDI -> "[3 अंक] आधुनिक आवर्त सारणी के अनुसार तत्व $elem का इलेक्ट्रॉनिक विन्यास लिखिए तथा इसका आवर्त, समूह और संयोजकता निर्धारित कीजिए।"
                Medium.ENGLISH -> "[3 Marks] Write the electronic configuration of element $elem and determine its Period, Group, and Valency in the Modern Periodic Table."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "इलेक्ट्रॉन संरूपण ($config) असल्याने $period कवच म्हणजे आवर्त $period, गण $group आणि ${metalClass.first} गुणधर्म दिसतो.",
                    "कवचांची संख्या ${period + 1} मानून आवर्त ${period + 1} व गण $valence असा चुकीचा निष्कर्ष निघतो.",
                    "अंतिम कवचातील इलेक्ट्रॉन दुर्लक्षून गण 18 (निष्क्रिय वायू) आणि आवर्त 1 असे ठरवले जाते.",
                    "संरूपण उलट क्रमाने मानल्याने आवर्त $valence व गण $period असा विसंगत परिणाम मिळतो."
                )
                Medium.HINDI -> listOf(
                    "इलेक्ट्रॉनिक विन्यास ($config) के कारण $period कोश अर्थात् आवर्त $period, समूह $group तथा ${metalClass.second} प्रकृति निर्धारित होती है।",
                    "कोशों की संख्या ${period + 1} गिनने से गलत आवर्त ${period + 1} और समूह $valence प्राप्त होता है।",
                    "संयोजकता इलेक्ट्रॉनों को अनदेखा कर इसे समूह 18 (निष्क्रिय गैस) व आवर्त 1 में माना जाता है।",
                    "विन्यास को विपरीत क्रम लेने से आवर्त $valence व समूह $period का गलत स्थान निकलता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Electronic configuration ($config) has $period shells → Period $period, Group $group, showing ${metalClass.third} character.",
                    "Counting ${period + 1} shells erroneously places the element in Period ${period + 1} and Group $valence.",
                    "Ignoring valence electrons misclassifies it as a Noble Gas in Group 18 and Period 1.",
                    "Swapping shell count and valence electrons wrongly gives Period $valence and Group $period."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड आदर्श उत्तर:**\n• **१) इलेक्ट्रॉन संरूपण ($elem):** ($config)\n• **२) आवर्त (Period):** एकूण इलेक्ट्रॉन कवचांची संख्या = $period, म्हणून हे मूलद्रव्य आवर्त **$period** मध्ये आहे.\n• **३) गण (Group):** बाह्यतम कवचात $valence संयुजा इलेक्ट्रॉन आहेत; नियमानुसार गण क्रमांक = **$group**.\n• **४) संयुजा व गुणधर्म:** अष्टक/द्विक पूर्ण करण्याच्या प्रवृत्तीनुसार वर्तन व **${metalClass.first}** स्वरूप स्पष्ट होते."
                Medium.HINDI -> "**संपूर्ण बोर्ड मॉडल उत्तर:**\n• **1) इलेक्ट्रॉनिक विन्यास ($elem):** ($config)\n• **2) आवर्त (Period):** भरे हुए इलेक्ट्रॉन कोशों की संख्या = $period, अतः आवर्त = **$period**।\n• **3) समूह (Group):** बाह्यतम कोश में $valence संयोजी इलेक्ट्रॉन होने से इसका समूह = **$group**।\n• **4) संयोजकता व प्रकृति:** इलेक्ट्रॉन लेन-देन की प्रवृत्ति से यह **${metalClass.second}** गुण दर्शाता है।"
                Medium.ENGLISH -> "**Complete Board Model Answer:**\n• **1) Electronic Configuration ($elem):** ($config)\n• **2) Period Number:** Number of occupied electron shells = $period → belongs to **Period $period**.\n• **3) Group Number:** With $valence valence electrons, it lies in **Group $group**.\n• **4) Valency & Nature:** Based on tendency to lose/gain/share electrons to achieve octet/duplet stability, it behaves as a **${metalClass.third}**."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), idx * 5 + period)
            list.add(buildBoardQ(medium, subj, ch(1), 3, q, opts, cIdx, cOpt, sol))
        }

        // =========================================================================
        // Ch 4: Effects of Electric Current — Power P = V*I & Heat H = I^2*R*t
        // =========================================================================
        val elecCases = listOf(
            Triple(220, 2, 10), Triple(220, 5, 6), Triple(200, 4, 5), Triple(110, 4, 8),
            Triple(240, 5, 4), Triple(220, 1, 15), Triple(250, 4, 6), Triple(120, 5, 10),
            Triple(220, 3, 10), Triple(200, 5, 8)
        )
        elecCases.forEachIndexed { idx, (v, i, tSec) ->
            val power = v * i
            val heat = power * tSec
            val res = v / i
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण - संख्यात्मक] $v V विभवांतराच्या स्रोताला जोडलेल्या विद्युत इस्त्रीतून $i A विद्युतधारा वाहते. विद्युत शक्ती (P), रोध (R) आणि $tSec सेकंदांत निर्माण होणारी उष्णता (H) काढा."
                Medium.HINDI -> "[3 अंक - आंकिक] $v V विभवांतर से जुड़ी विद्युत इस्त्री से $i A धारा प्रवाहित होती है। विद्युत शक्ति (P), प्रतिरोध (R) तथा $tSec सेकंड में उत्पन्न ऊष्मा (H) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks - Numerical] An electric iron connected to a $v V mains supply draws $i A current. Calculate its Electric Power (P), Resistance (R), and Heat produced (H) in $tSec seconds."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "शक्ती P = V·I = $power W, रोध R = V/I = $res Ω, आणि जूलच्या नियमानुसार उष्णता H = P·t = $heat J मिळते.",
                    "शक्ती P = V/I = $res W, रोध R = ${v * i} Ω आणि उष्णता H = ${power / tSec} J असे चुकीचे उत्तर येते.",
                    "विभवांतर व धारा यांची बेरीज केल्याने P = ${v + i} W व उष्णता H = ${(v + i) * tSec} J मिळते.",
                    "वेळ t ने भागल्यामुळे उष्णता H = ${power / tSec} J व शक्ती दुप्पट ${power * 2} W होते."
                )
                Medium.HINDI -> listOf(
                    "शक्ति P = V·I = $power W, प्रतिरोध R = V/I = $res Ω, तथा जूल के नियम से ऊष्मा H = P·t = $heat J प्राप्त होती है।",
                    "सूत्र बदलने से शक्ति P = $res W, प्रतिरोध R = ${v * i} Ω और ऊष्मा ${power / tSec} J मिलती है।",
                    "विभवांतर व धारा को जोड़ने से शक्ति ${v + i} W और ऊष्मा ${(v + i) * tSec} J प्राप्त होती है।",
                    "समय से भाग देने पर ऊष्मा ${power / tSec} J व शक्ति दुगुनी ${power * 2} W आती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Power P = V·I = $power W, Resistance R = V/I = $res Ω, and Joule Heat H = P·t = $heat J.",
                    "Inverting formulas yields P = $res W, R = ${v * i} Ω, and heat H = ${power / tSec} J.",
                    "Adding voltage and current gives erroneous P = ${v + i} W and H = ${(v + i) * tSec} J.",
                    "Dividing by time produces H = ${power / tSec} J and doubles power to ${power * 2} W."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** V = $v V, I = $i A, t = $tSec s.\n\n**सूत्रे:**\n• P = V × I | R = V / I | H = I²Rt = V·I·t\n\n**गणना:**\n• 1) शक्ती P = $v × $i = $power W.\n• 2) रोध R = $v / $i = $res Ω.\n• 3) उष्णता H = $power × $tSec = $heat Joules.\n\n**अंतिम उत्तर:** उपकरण शक्ती = $power W, रोध = $res Ω व $tSec सेकंदांत $heat J उष्णता निर्माण होते."
                Medium.HINDI -> "**दिया गया:** V = $v V, I = $i A, t = $tSec s।\n\n**सूत्र:** P = V × I | R = V / I | H = V·I·t\n\n**गणना:**\n• 1) P = $v × $i = $power W।\n• 2) R = $v / $i = $res Ω।\n• 3) H = $power × $tSec = $heat J।\n\n**अंतिम उत्तर:** विद्युत शक्ति $power W, प्रतिरोध $res Ω और उत्पन्न ऊष्मा $heat J है।"
                Medium.ENGLISH -> "**Given:** Potential difference V = $v V, Current I = $i A, Time t = $tSec s.\n\n**Formulas:** P = V × I, Ohm's Law R = V / I, Joule's Heat H = V·I·t\n\n**Calculation:**\n• 1) P = $v × $i = $power W.\n• 2) R = $v / $i = $res Ω.\n• 3) H = $power × $tSec = $heat J.\n\n**Final Answer:** Power = $power W, Resistance = $res Ω, and Heat generated = $heat J."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), v + idx * 11)
            list.add(buildBoardQ(medium, subj, ch(3), 3, q, opts, cIdx, cOpt, sol))
        }

        // =========================================================================
        // Ch 7: Lenses — Power of Lens P = 1/f(m) & Optical Nature (10 unique 2M)
        // =========================================================================
        val lensFocals = listOf(10, -10, 20, -20, 25, -25, 40, -40, 50, -50)
        lensFocals.forEachIndexed { idx, fCm ->
            val pVal = 100.0 / fCm
            val pSign = if (pVal > 0) "+" else ""
            val pFormatted = if (pVal % 1.0 == 0.0) "$pSign${pVal.toInt()} D" else "$pSign${String.format("%.1f", pVal)} D"
            val lensType = if (fCm > 0) Triple("बहिर्गोल भिंग (अभिसारी) — दूरदृष्टिता निवारण", "उत्तल लेंस (अभिसारी) — दूरदृष्टि दोष निवारण", "Convex (Converging) lens — corrects Hypermetropia")
            else Triple("अंतर्गोल भिंग (अपसारी) — निकटदृष्टिता निवारण", "अवतल लेंस (अपसारी) — निकट दृष्टि दोष निवारण", "Concave (Diverging) lens — corrects Myopia")
            val wrongSignP = if (pVal > 0) "-${abs(pVal.toInt())} D" else "+${abs(pVal.toInt())} D"

            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - भिंग] एका भिंगाचे नाभीय अंतर f = ${if (fCm > 0) "+" else ""}$fCm cm आहे. भिंगाची शक्ती (Power) काढा व त्या भिंगाचा प्रकार व उपयोग सांगा."
                Medium.HINDI -> "[2 अंक - लेंस] एक लेंस की फोकस दूरी f = ${if (fCm > 0) "+" else ""}$fCm cm है। लेंस की क्षमता (Power) ज्ञात कीजिए तथा उसका प्रकार व उपयोग लिखिए।"
                Medium.ENGLISH -> "[2 Marks - Lenses] A spherical lens has a focal length f = ${if (fCm > 0) "+" else ""}$fCm cm. Calculate its Power in Dioptres and state its type and vision-defect application."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "f = ${fCm / 100.0} m वापरून P = 1/f = $pFormatted मिळते; हे ${lensType.first} साठी उपयुक्त आहे.",
                    "नाभीय अंतर मीटरमध्ये न बदलता P = $fCm D असे चुकीचे मूल्य व विरुद्ध भिंग प्रकार मानला जातो.",
                    "चिन्हाचा उलट वापर केल्याने शक्ती $wrongSignP मिळते व अपसारी/अभिसारी गुणधर्म उलट होतात.",
                    "P = f² सूत्र वापरून ${fCm * fCm} D अशी मोठी व अव्यवहार्य शक्ती मिळते."
                )
                Medium.HINDI -> listOf(
                    "f = ${fCm / 100.0} m रखने पर P = 1/f = $pFormatted प्राप्त होती है; यह ${lensType.second} हेतु उपयोगी है।",
                    "मीटर में बदले बिना P = $fCm D का गलत मान और विपरीत लेंस प्रकार माना जाता है।",
                    "विपरीत चिह्न लेने से क्षमता $wrongSignP हो जाती है जिससे लेंस की प्रकृति गलत बताई जाती है।",
                    "P = f² लगाने से ${fCm * fCm} D का अवास्तविक मान प्राप्त होता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Converting f = ${fCm / 100.0} m gives Power P = 1/f = $pFormatted; this ${lensType.third}.",
                    "Without converting cm to metres, P = $fCm D is obtained with a misidentified lens type.",
                    "Flipping the sign convention erroneously yields $wrongSignP and reverses converging/diverging action.",
                    "Squaring the focal length P = f² yields an invalid power of ${fCm * fCm} D."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** नाभीय अंतर f = $fCm cm = ${fCm / 100.0} m.\n\n**सूत्र:** भिंगाची शक्ती P = 1 / f (मीटरमध्ये) = 100 / f (सेमीमध्ये)\n\n**गणना:**\n• P = 100 / ($fCm) = **$pFormatted**.\n\n**प्रकार व उपयोग:** ${lensType.first} दृष्टीदोषासाठी चष्म्यात वापरतात."
                Medium.HINDI -> "**दिया गया:** f = $fCm cm = ${fCm / 100.0} m।\n\n**सूत्र:** P = 1 / f (m में) = 100 / f (cm में)\n\n**गणना:**\n• P = 100 / ($fCm) = **$pFormatted**।\n\n**प्रकार व उपयोग:** यह **${lensType.second}** के चश्मे में प्रयुक्त होता है।"
                Medium.ENGLISH -> "**Given:** Focal length f = $fCm cm = ${fCm / 100.0} m.\n\n**Formula:** Power P = 1 / f (in metres)\n\n**Calculation:**\n• P = 1 / (${fCm / 100.0}) = **$pFormatted**.\n\n**Type & Medical Use:** Being ${if (fCm > 0) "positive" else "negative"}, it is a **${lensType.third}**."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), abs(fCm) + idx * 3)
            list.add(buildBoardQ(medium, subj, ch(6), 2, q, opts, cIdx, cOpt, sol))
        }

        // =========================================================================
        // Ch 9: Carbon Compounds — IUPAC Alkane/Alkene/Alkyne Series (12 unique 2M)
        // =========================================================================
        val hydrocarbons = listOf(
            Triple(2, "Alkane (अल्केन)", "C${sub(2)}H${sub(6)} (Ethane)"),
            Triple(3, "Alkane (अल्केन)", "C${sub(3)}H${sub(8)} (Propane)"),
            Triple(4, "Alkane (अल्केन)", "C${sub(4)}H${sub(10)} (Butane)"),
            Triple(5, "Alkane (अल्केन)", "C${sub(5)}H${sub(12)} (Pentane)"),
            Triple(2, "Alkene (अल्कीन)", "C${sub(2)}H${sub(4)} (Ethene)"),
            Triple(3, "Alkene (अल्कीन)", "C${sub(3)}H${sub(6)} (Propene)"),
            Triple(4, "Alkene (अल्कीन)", "C${sub(4)}H${sub(8)} (Butene)"),
            Triple(5, "Alkene (अल्कीन)", "C${sub(5)}H${sub(10)} (Pentene)"),
            Triple(2, "Alkyne (अल्काईन)", "C${sub(2)}H${sub(2)} (Ethyne)"),
            Triple(3, "Alkyne (अल्काईन)", "C${sub(3)}H${sub(4)} (Propyne)"),
            Triple(4, "Alkyne (अल्काईन)", "C${sub(4)}H${sub(6)} (Butyne)"),
            Triple(5, "Alkyne (अल्काईन)", "C${sub(5)}H${sub(8)} (Pentyne)")
        )
        hydrocarbons.forEachIndexed { idx, (nC, seriesName, correctFormula) ->
            val isAlkane = seriesName.startsWith("Alkane")
            val isAlkene = seriesName.startsWith("Alkene")
            val genFormula = when {
                isAlkane -> "CnH₂n₊₂"
                isAlkene -> "CnH₂n"
                else -> "CnH₂n₋₂"
            }
            val bondType = when {
                isAlkane -> Triple("एकेरी सहसंयुज बंध (-C-C-, संतृप्त)", "एकल सहसंयोजक बंध (संतृप्त)", "single C-C covalent bond (Saturated)")
                isAlkene -> Triple("दुहेरी सहसंयुज बंध (-C=C-, असंतृप्त)", "द्वि-सहसंयोजक बंध (असंतृप्त)", "double C=C covalent bond (Unsaturated)")
                else -> Triple("तिहेरी सहसंयुज बंध (-C≡C-, असंतृप्त)", "त्रि-सहसंयोजक बंध (असंतृप्त)", "triple C≡C covalent bond (Unsaturated)")
            }
            val hCount = when {
                isAlkane -> 2 * nC + 2
                isAlkene -> 2 * nC
                else -> 2 * nC - 2
            }
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - कार्बनी संयुगे] $seriesName समजातीय श्रेणीत $nC कार्बन अणू असलेल्या हायड्रोकार्बनचे रेणूसूत्र, सामान्य सूत्र व बंध प्रकार स्पष्ट करा."
                Medium.HINDI -> "[2 अंक - कार्बनिक यौगिक] $seriesName सजातीय श्रेणी में $nC कार्बन परमाणु वाले हाइड्रोकार्बन का अणुसूत्र, सामान्य सूत्र व बंध प्रकार स्पष्ट कीजिए।"
                Medium.ENGLISH -> "[2 Marks - Carbon Compounds] For the $nC-carbon member of the $seriesName homologous series, state its general formula, molecular formula, and carbon-carbon bond saturation."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "सामान्य सूत्र $genFormula नुसार अचूक रेणूसूत्र $correctFormula मिळते व यामध्ये ${bondType.first} असतो.",
                    "हायड्रोजन संख्या चुकीने ${hCount + 4} घेतल्याने संयुजा असंतुलित राहते व रेणूसूत्र बदलते.",
                    "कार्बन संयुजा ३ मानल्याने सर्व हायड्रोकार्बनमध्ये फक्त तिहेरी बंध असल्याचा चुकीचा निष्कर्ष निघतो.",
                    "या श्रेणीचे सामान्य सूत्र CnH₂n₊₄ मानल्याने चुकीचे रेणूसूत्र C${sub(nC)}H${sub(2 * nC + 4)} मिळते."
                )
                Medium.HINDI -> listOf(
                    "सामान्य सूत्र $genFormula से सटीक अणुसूत्र $correctFormula प्राप्त होता है तथा इसमें ${bondType.second} होता है।",
                    "हाइड्रोजन परमाणुओं की संख्या ${hCount + 4} मानने से कार्बन की चतुःसंयोजकता भंग होती है।",
                    "कार्बन की संयोजकता 3 मानकर सभी हाइड्रोकार्बन को त्रि-बंध वाला बता दिया जाता है।",
                    "श्रेणी का सामान्य सूत्र CnH₂n₊₄ लेने से गलत अणुसूत्र C${sub(nC)}H${sub(2 * nC + 4)} बनता है।"
                )
                Medium.ENGLISH -> listOf(
                    "General formula $genFormula gives $correctFormula featuring a ${bondType.third} character.",
                    "Assigning ${hCount + 4} hydrogens violates carbon's tetravalency and produces an impossible structure.",
                    "Incorrectly assuming trivalent carbon treats all members as having identical triple bonds.",
                    "Using an invalid general formula CnH₂n₊₄ yields an incorrect formula C${sub(nC)}H${sub(2 * nC + 4)}."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर:**\n• **समजातीय श्रेणी:** $seriesName (सलग दोन सदस्यांत -CH₂- चे अंतर असते).\n• **सामान्य सूत्र:** $genFormula, येथे n = $nC.\n• **गणना:** हायड्रोजन अणू = $hCount → रेणूसूत्र = **$correctFormula**.\n• **बंधन:** कार्बन अणूंमध्ये **${bondType.first}** आढळतो."
                Medium.HINDI -> "**संपूर्ण बोर्ड उत्तर:**\n• **सजातीय श्रेणी:** $seriesName (क्रमागत सदस्यों में -CH₂- का अंतर)।\n• **सामान्य सूत्र:** $genFormula (यहाँ n = $nC)।\n• **अणुसूत्र:** **$correctFormula**।\n• **बंध प्रकृति:** इसमें **${bondType.second}** पाया जाता है।"
                Medium.ENGLISH -> "**Complete Board Model Answer:**\n• **Homologous Series:** $seriesName (successive members differ by -CH₂- unit and 14 u mass).\n• **General Formula:** $genFormula; substituting n = $nC yields $hCount hydrogens.\n• **Molecular Formula & Name:** **$correctFormula**.\n• **Bonding & Saturation:** Contains **${bondType.third}**."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), nC * 17 + idx)
            list.add(buildBoardQ(medium, subj, ch(8), 2, q, opts, cIdx, cOpt, sol))
        }

        // =========================================================================
        // Rich Curated Board Analytical Questions (2M, 3M, 5M, 10M) Across All 10 Chapters
        // =========================================================================
        list.addAll(curatedScience1Questions(medium, subj, ::ch))
        return list
    }

    private fun curatedScience1Questions(
        medium: Medium,
        subj: String,
        ch: (Int) -> String
    ): List<McqQuestion> {
        val list = mutableListOf<McqQuestion>()

        fun addQ(
            chIdx: Int,
            marks: Int,
            seed: Int,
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

        // Ch 1 (Gravitation) - 5M Kepler's Laws & 3M Escape Velocity
        addQ(
            0, 5, 101,
            "[दीर्घोत्तरी - ५ गुण] केप्लरचे ग्रहांच्या गतीविषयक तीनही नियम आकृतीच्या संदर्भाने सविस्तर स्पष्ट करा आणि न्यूटनने त्यांचा उपयोग कसा केला ते लिहा.",
            "[दीर्घ उत्तरीय - 5 अंक] केप्लर के ग्रहों की गति के तीनों नियम आकृति के संदर्भ में स्पष्ट कीजिए और बताइए कि न्यूटन ने इनका क्या निष्कर्ष निकाला?",
            "[5 Marks Long Answer] State Kepler's three laws of planetary motion with reference to an elliptical orbit, and explain how Newton used them to deduce the inverse-square law of gravity.",
            "केप्लरचा पहिला नियम (लंबवर्तुळाकार कक्षा व सूर्य एका नाभीवर), दुसरा नियम (समान काळात समान क्षेत्रफळ) आणि तिसरा नियम (T² ∝ r³ → यावरून न्यूटनने F ∝ 1/r² सिद्ध केले).",
            listOf(
                "ग्रह सूर्याभोवती परिपूर्ण वर्तुळाकार कक्षेत समान वेगाने फिरतात व बल अंतराच्या समप्रमाणात (F ∝ r) असते.",
                "केप्लरच्या तिसऱ्या नियमानुसार T³ ∝ r² असून सूर्य कक्षेच्या मध्यभागी व पृथ्वी दुसऱ्या नाभीवर असते.",
                "केप्लरने केवळ पृथ्वीवरील मुक्त पतनाचे नियम सांगितले असून त्यांचा अवकाशीय ग्रहांशी संबंध नाही."
            ),
            "**केप्लरचे तीन नियम व न्यूटनचा निष्कर्ष (५ गुण बोर्ड उत्तर):**\n• **१) केप्लरचा पहिला नियम (कक्षांचा नियम):** ग्रहाची कक्षा ही लंबवर्तुळाकार असून सूर्य त्या लंबवर्तुळाच्या एका नाभीवर (Focus) असतो.\n• **२) केप्लरचा दुसरा नियम (क्षेत्रफळांचा नियम):** ग्रहाला सूर्याशी जोडणारी सरळ रेषा समान कालावधीत समान क्षेत्रफळ व्यापते (सूर्याजवळ वेग जास्त, दूर वेग कमी).\n• **३) केप्लरचा तिसरा नियम (आवर्तकालाचा नियम):** सूर्याची परिक्रमा करणाऱ्या ग्रहाच्या आवर्तकालाचा वर्ग (T²) हा त्याच्या सूर्यापासूनच्या सरासरी अंतराच्या घनाच्या (r³) समप्रमाणात असतो (T² ∝ r³).\n• **४) न्यूटनचा व्यस्त वर्ग निष्कर्ष:** अभिकेंद्री बल F = mv²/r मध्ये v = 2πr/T आणि T² = K·r³ ठेवल्यास F = (4π²m / K)·(1/r²) म्हणजेच **F ∝ 1/r²** सिद्ध होते.",
            "केप्लर का प्रथम नियम (दीर्घवृत्ताकार कक्षा, सूर्य एक नाभि पर), द्वितीय नियम (समान समय में समान क्षेत्रफल), तृतीय नियम (T² ∝ r³ जिससे न्यूटन ने F ∝ 1/r² सिद्ध किया)।",
            listOf(
                "ग्रह सूर्य के चारों ओर पूर्ण वृत्ताकार पथ पर एकसमान चाल से चलते हैं तथा बल दूरी के समानुपाती (F ∝ r) होता है।",
                "तीसरे नियम के अनुसार T³ ∝ r² होता है तथा सूर्य दीर्घवृत्त के ठीक केंद्र में स्थित रहता है।",
                "केप्लर के नियम केवल पृथ्वी के अंदर गिरने वाले पिंडों के लिए मान्य हैं, ग्रहों पर लागू नहीं होते।"
            ),
            "**केप्लर के तीन नियम एवं न्यूटन का व्युत्क्रम वर्ग नियम (5 अंक मॉडल उत्तर):**\n• **1) प्रथम नियम (कक्षाओं का नियम):** प्रत्येक ग्रह की कक्षा दीर्घवृत्ताकार होती है और सूर्य उस दीर्घवृत्त की एक नाभि (Focus) पर स्थित होता है।\n• **2) द्वितीय नियम (क्षेत्रफल का नियम):** ग्रह को सूर्य से जोड़ने वाली रेखा समान समयांतराल में समान क्षेत्रफल तय करती है।\n• **3) तृतीय नियम (आवर्तकाल का नियम):** ग्रह के परिक्रमण काल का वर्ग (T²) सूर्य से उसकी औसत दूरी के घन (r³) के समानुपाती होता है (T² / r³ = K)।\n• **4) न्यूटन का निष्कर्ष:** अभिकेंद्रीय बल F = mv²/r में v = 2πr/T और T² = K·r³ रखने पर F ∝ 1/r² प्राप्त होता है।",
            "Kepler's 1st Law (elliptical orbit, Sun at one focus), 2nd Law (equal areas swept in equal times), and 3rd Law (T² ∝ r³, from which Newton derived inverse-square F ∝ 1/r²).",
            listOf(
                "Planets revolve in strictly circular orbits at constant speed with gravitational force proportional to distance (F ∝ r).",
                "Kepler's Third Law states T³ ∝ r² while keeping the Sun exactly at the geometric center of the circle.",
                "Kepler's laws describe terrestrial projectile motion rather than planetary motion around the Sun."
            ),
            "**Kepler's Three Laws & Newton's Inverse-Square Deduction (5 Marks):**\n• **1) First Law (Law of Orbits):** The orbit of a planet is an ellipse with the Sun at one of its foci.\n• **2) Second Law (Law of Areas):** The line joining the planet and the Sun sweeps equal areas in equal intervals of time (planet moves faster near perihelion).\n• **3) Third Law (Law of Periods):** The square of period of revolution around the Sun is directly proportional to the cube of mean distance (T² ∝ r³, i.e., T²/r³ = K).\n• **4) Newton's Deduction:** Using centripetal force F = mv²/r with v = 2πr/T and substituting r³/T² = 1/K yields F = (4π²m/K)(1/r²), proving **F ∝ 1/r²**."
        )

        addQ(
            0, 2, 102,
            "[शास्त्रीय कारणे द्या - २ गुण] गुरुत्वीय त्वरण 'g' चे मूल्य विषुववृत्तापेक्षा ध्रुवांवर जास्त का असते?",
            "[वैज्ञानिक कारण - 2 अंक] पृथ्वी के गुरुत्वीय त्वरण (g) का मान भूमध्य रेखा की अपेक्षा ध्रुवों पर अधिक क्यों होता है?",
            "[Give Scientific Reason - 2 Marks] Why is the value of acceleration due to gravity (g) greater at the poles than at the equator?",
            "पृथ्वी ध्रुवांजवळ काहीशी चपटी असल्याने विषुववृत्तीय त्रिज्या जास्त व ध्रुवीय त्रिज्या कमी असते; तसेच g = GM/R² नुसार त्रिज्या कमी तेथे g जास्त असतो.",
            listOf(
                "ध्रुवांवर हवामान अतिथंड असल्याने पृथ्वीचे वस्तुमान तेथे जास्त असते व विषुववृत्तावर शून्य असते.",
                "पृथ्वीचा आकार परिपूर्ण गोलाकार असल्यामुळे त्रिज्या सर्वत्र समान असून ध्रुवांवर सूर्यकिरण तिरपे पडतात.",
                "गुरुत्वीय त्वरण g हे त्रिज्येच्या वर्गाच्या समप्रमाणात (g ∝ R²) असल्याने विषुववृत्तावर जास्त असते."
            ),
            "**शास्त्रीय कारण (२ गुण):**\n• १) पृथ्वीचा आकार परिपूर्ण गोलाकार नसून ती ध्रुवांजवळ काहीशी चपटी व विषुववृत्तावर फुगीर आहे.\n• २) त्यामुळे पृथ्वीची विषुववृत्तीय त्रिज्या ध्रुवीय त्रिज्येपेक्षा अधिक असते (R_equator > R_poles).\n• ३) g = GM / R² या सूत्रानुसार g ∝ 1/R² (त्रिज्येच्या वर्गाच्या व्यस्त प्रमाणात).\n• ४) म्हणून ध्रुवांवर त्रिज्या कमी असल्यामुळे तेथे g चे मूल्य (9.832 m/s²) विषुववृत्तापेक्षा (9.78 m/s²) जास्त असते.",
            "पृथ्वी ध्रुवों पर चपटी होने से ध्रुवीय त्रिज्या कम और भूमध्यरेखीय त्रिज्या अधिक होती है; सूत्र g = GM/R² से त्रिज्या कम होने पर ध्रुवों पर g अधिक होता है।",
            listOf(
                "ध्रुवों पर अत्यधिक बर्फ होने के कारण पृथ्वी का संपूर्ण द्रव्यमान केवल ध्रुवों पर केंद्रित रहता है।",
                "पृथ्वी पूर्णतः गोलाकार है, अतः केवल चुंबकीय क्षेत्र के कारण ध्रुवों पर g अधिक महसूस होता है।",
                "सूत्र g ∝ R² होने के कारण अधिक त्रिज्या वाले भूमध्य रेखा पर g का मान अधिकतम होता है।"
            ),
            "**वैज्ञानिक कारण (2 अंक):**\n• 1) पृथ्वी पूर्णतः गोलाकार नहीं है; यह ध्रुवों पर थोड़ी चपटी और भूमध्य रेखा पर उभरी हुई है।\n• 2) इसलिए ध्रुवीय त्रिज्या भूमध्यरेखीय त्रिज्या से कम होती है (R_pole < R_equator)।\n• 3) सूत्र g = GM/R² के अनुसार गुरुत्वीय त्वरण त्रिज्या के वर्ग के व्युत्क्रमानुपाती (g ∝ 1/R²) होता है।\n• 4) अतः कम त्रिज्या के कारण ध्रुवों पर g (9.832 m/s²) भूमध्य रेखा (9.78 m/s²) से अधिक होता है।",
            "Earth bulges at the equator and flattens at the poles (R_pole < R_equator); since g = GM/R² (g ∝ 1/R²), smaller radius at poles yields higher g.",
            listOf(
                "Heavy polar ice increases Earth's total mass at the poles while the equator remains lighter.",
                "Earth is an exact sphere, so only stronger polar magnetism raises the effective value of g.",
                "Because g is directly proportional to R², greater equatorial radius creates stronger gravity."
            ),
            "**Scientific Reason (2 Marks):**\n• 1) Due to rotation, Earth is slightly flattened at the poles and bulged at the equator (oblate spheroid).\n• 2) Thus, equatorial radius is larger than polar radius by ~21 km.\n• 3) By Newton's relation **g = GM / R²**, g is inversely proportional to R² (g ∝ 1/R²).\n• 4) Consequently, g is maximum at the poles (9.832 m/s²) and minimum at the equator (9.78 m/s²)."
        )

        // Ch 2 (Periodic Classification) - 2M Reasons & 5M Trends
        addQ(
            1, 2, 103,
            "[शास्त्रीय कारणे द्या - २ गुण] एकाच आवर्तात डावीकडून उजवीकडे जाताना मूलद्रव्यांची अणू त्रिज्या (Atomic Radius) का कमी होते?",
            "[वैज्ञानिक कारण - 2 अंक] किसी आवर्त में बाएँ से दाएँ जाने पर तत्वों की परमाणु त्रिज्या (Atomic Radius) क्यों घटती है?",
            "[Give Scientific Reason - 2 Marks] Why does the atomic radius decrease as we move from left to right across a period?",
            "आवर्तात कवच संख्या स्थिर राहून अणुअंक व केंद्रकीय प्रभार वाढत जातो; त्यामुळे बाह्यतम इलेक्ट्रॉन अधिक जोराने केंद्रकाकडे खेचले जातात व अणू आकुंचन पावतो.",
            listOf(
                "डावीकडून उजवीकडे जाताना प्रत्येक पावलावर एक नवीन इलेक्ट्रॉन कवच (Shell) वाढत जाते.",
                "केंद्रकातील प्रोटॉन संख्या सतत कमी होते ज्यामुळे इलेक्ट्रॉनांवरील आकर्षण संपते.",
                "मूलद्रव्यांचा अणुवस्तुमानांक घटत जातो आणि संयुजा शून्य होते."
            ),
            "**शास्त्रीय कारण (२ गुण):**\n• १) एकाच आवर्तात डावीकडून उजवीकडे जाताना इलेक्ट्रॉन त्याच बाह्यतम कवचात भरले जातात (कवच संख्या स्थिर राहते).\n• २) प्रत्येक टप्प्यावर अणुअंक १ ने वाढल्याने केंद्रकावरील धन प्रभार (Nuclear Charge) वाढतो.\n• ३) वाढलेल्या केंद्रकीय प्रभारामुळे संयुजा इलेक्ट्रॉन केंद्रकाकडे अधिक प्रबळ बलाने खेचले जातात.\n• ४) परिणामी अणूचे आकारमान आकुंचन पावून अणू त्रिज्या क्रमाने कमी होत जाते.",
            "आवर्त में कोश संख्या समान रहते हुए परमाणु क्रमांक और नाभिकीय आवेश बढ़ता है, जिससे बाह्यतम इलेक्ट्रॉन अधिक बल से नाभिक की ओर आकर्षित होते हैं और आकार घटता है।",
            listOf(
                "बाएँ से दाएँ जाने पर प्रत्येक अगले तत्व में एक नया इलेक्ट्रॉन कोश जुड़ता जाता है।",
                "नाभिक में प्रोटॉनों की संख्या कम होती जाती है जिससे आकर्षण घट जाता है।",
                "केवल न्यूट्रॉन बढ़ने से इलेक्ट्रॉन कक्षा से बाहर धकेले जाते हैं।"
            ),
            "**वैज्ञानिक कारण (2 अंक):**\n• 1) एक ही आवर्त में बाएँ से दाएँ जाने पर सभी अतिरिक्त इलेक्ट्रॉन समान संयोजी कोश में जुड़ते हैं (कोशों की संख्या नियत रहती है)।\n• 2) परमाणु क्रमांक बढ़ने के साथ नाभिक में धनावेश (प्रोटॉन संख्या) लगातार बढ़ता है।\n• 3) प्रबल प्रभावी नाभिकीय आवेश के कारण बाह्यतम इलेक्ट्रॉन नाभिक के अधिक निकट खिंचते हैं।\n• 4) अतः परमाणु त्रिज्या बाएँ से दाएँ क्रमशः घटती जाती है।",
            "Shell count stays constant across a period while nuclear charge (+Z) rises, pulling valence electrons closer to the nucleus and shrinking atomic size.",
            listOf(
                "A brand-new electron shell is added at each successive element moving right across a period.",
                "Number of protons decreases from left to right, weakening inward electrostatic attraction.",
                "Atomic size depends strictly on neutron count rather than nuclear positive charge."
            ),
            "**Scientific Reason (2 Marks):**\n• 1) Moving left to right in a period, electrons enter the **same outermost shell** (shell count remains fixed).\n• 2) Meanwhile, atomic number increases by 1 at each step, increasing positive **effective nuclear charge**.\n• 3) Stronger electrostatic attraction pulls the valence shell closer towards the nucleus.\n• 4) Hence, **atomic radius steadily decreases** across a period."
        )

        // Ch 3 (Chemical Reactions) - 3M Types of Reactions & Redox + Corrosion/Rancidity
        addQ(
            2, 3, 104,
            "[३ गुण - रासायनिक अभिक्रिया] CuO + H₂ → Cu + H₂O या अभिक्रियेत ऑक्सिडीकरण व क्षपण (Redox) कसे घडते ते ऑक्सिडीकारक व क्षपणकासह स्पष्ट करा.",
            "[3 अंक - रासायनिक अभिक्रिया] CuO + H₂ → Cu + H₂O अभिक्रिया में ऑक्सीकरण, अपचयन, ऑक्सीकारक एवं अपचायक को स्पष्ट कीजिए।",
            "[3 Marks - Redox Reaction] In CuO + H₂ → Cu + H₂O, identify the substances oxidized/reduced along with the oxidizing and reducing agents.",
            "H₂ मध्ये ऑक्सिजन मिसळल्याने H₂ चे ऑक्सिडीकरण (H₂O) होते तर CuO मधून ऑक्सिजन गेल्याने CuO चे क्षपण (Cu) होते; CuO ऑक्सिडीकारक तर H₂ क्षपणक आहे.",
            listOf(
                "CuO चे ऑक्सिडीकरण होऊन तो Cu बनतो आणि H₂ चे क्षपण होऊन तो ऑक्सिडीकारक म्हणून कार्य करतो.",
                "येथे केवळ संयोग अभिक्रिया घडते असून ऑक्सिजन किंवा हायड्रोजनचे कोणतेही आदानप्रदान होत नाही.",
                "पाणी (H₂O) हा या अभिक्रियेतील मुख्य ऑक्सिडीकारक असून तांबे (Cu) क्षपणक आहे."
            ),
            "**रेडॉक्स अभिक्रिया बोर्ड उत्तर (३ गुण):**\n• **१) ऑक्सिडीकरण (Oxidation):** अभिक्रियेत H₂ ने ऑक्सिजन स्वीकारून H₂O तयार केला, म्हणून **H₂ चे ऑक्सिडीकरण** झाले.\n• **२) क्षपण (Reduction):** CuO ने ऑक्सिजन गमावून Cu तयार केला, म्हणून **CuO चे क्षपण** झाले.\n• **३) ऑक्सिडीकारक व क्षपणक:** CuO ऑक्सिजन पुरवतो म्हणून **CuO हा ऑक्सिडीकारक** (Oxidizing agent), तर H₂ ऑक्सिजन काढून घेतो म्हणून **H₂ हा क्षपणक** (Reducing agent) आहे.\n• **निष्कर्ष:** ऑक्सिडीकरण व क्षपण एकाच वेळी घडत असल्याने ही रेडॉक्स (Redox) अभिक्रिया आहे.",
            "H₂ में ऑक्सीजन जुड़ने से H₂ का ऑक्सीकरण (H₂O) तथा CuO से ऑक्सीजन हटने से CuO का अपचयन (Cu) होता है; CuO ऑक्सीकारक और H₂ अपचायक है।",
            listOf(
                "CuO का ऑक्सीकरण होकर Cu बनता है और H₂ का अपचयन होकर पानी प्राप्त होता है।",
                "यह केवल वियोजन अभिक्रिया है जिसमें इलेक्ट्रॉन या ऑक्सीजन का कोई विनिमय नहीं होता।",
                "उत्पाद H₂O इस अभिक्रिया में ऑक्सीकारक तथा तांबा (Cu) अपचायक की भूमिका निभाता है।"
            ),
            "**रेडॉक्स अभिक्रिया मॉडल उत्तर (3 अंक):**\n• **1) ऑक्सीकरण:** H₂ ऑक्सीजन ग्रहण करके H₂O में परिवर्तित होता है → **H₂ का ऑक्सीकरण**।\n• **2) अपचयन:** CuO ऑक्सीजन त्यागकर Cu में परिवर्तित होता है → **CuO का अपचयन**।\n• **3) ऑक्सीकारक व अपचायक:** ऑक्सीजन देने के कारण **CuO ऑक्सीकारक** और ऑक्सीजन हटाने के कारण **H₂ अपचायक** है।\n• **निष्कर्ष:** दोनों प्रक्रियाएँ साथ होने से यह रेडॉक्स अभिक्रिया कहलाती है।",
            "H₂ gains oxygen to oxidize into H₂O (H₂ is reducing agent), while CuO loses oxygen to reduce into Cu (CuO is oxidizing agent).",
            listOf(
                "CuO gets oxidized into Cu metal while H₂ acts as the primary oxidizing agent.",
                "It is purely a thermal decomposition reaction without any gain or loss of oxygen.",
                "Water (H₂O) serves as the oxidizing agent while metallic Copper reduces Hydrogen."
            ),
            "**Redox Analysis (3 Marks):**\n• **1) Oxidation:** H₂ gains oxygen to form H₂O → **H₂ is oxidized**.\n• **2) Reduction:** CuO loses oxygen to form Cu → **CuO is reduced**.\n• **3) Agents:** **CuO** supplies oxygen (hence **Oxidizing Agent**); **H₂** removes oxygen (hence **Reducing Agent**).\n• Since oxidation and reduction proceed simultaneously, it is a **Redox reaction**."
        )

        addQ(
            2, 2, 105,
            "[शास्त्रीय कारणे द्या - २ गुण] तळलेले व तेलकट खाद्यपदार्थ दीर्घकाळ टिकवण्यासाठी हवाबंद डब्यात का ठेवतात किंवा पिशवीत नायट्रोजन वायू का भरतात?",
            "[वैज्ञानिक कारण - 2 अंक] तले हुए खाद्य पदार्थों के पैकेट में नाइट्रोजन गैस क्यों भरी जाती है अथवा उन्हें वायुरोधी डिब्बों में क्यों रखा जाता है?",
            "[Give Scientific Reason - 2 Marks] Why is Nitrogen gas flushed into sealed packets of fried chips or oil-rich foods?",
            "हवेतील ऑक्सिजनमुळे तेल व तुपाचे ऑक्सिडीकरण होऊन खवटपणा (Rancidity) येतो; निष्क्रिय नायट्रोजन वायू ऑक्सिडीकरण थांबवून चव व वास टिकवतो.",
            listOf(
                "नायट्रोजन वायूमुळे पदार्थ अधिक गरम व तिखट होतात व जिवाणूंची वाढ जलद होते.",
                "तेलकट पदार्थ हवेतील पाण्याची वाफ शोषून बर्फासारखे कठीण बनू नयेत म्हणून ऑक्सिजन भरतात.",
                "नायट्रोजन तेलाशी अभिक्रिया करून नवीन साखर व जीवनसत्त्वे तयार करतो."
            ),
            "**शास्त्रीय कारण (२ गुण):**\n• १) तेल किंवा तूप वापरून बनवलेले खाद्यपदार्थ हवेच्या संपर्कात राहिल्यास हवेतील ऑक्सिजनमुळे त्यांचे ऑक्सिडीकरण (Oxidation) होते.\n• २) या प्रक्रियेला **खवटपणा (Rancidity)** म्हणतात, ज्यामुळे अन्नाचा वास व चव बदलते.\n• ३) हवाबंद डब्यांत ऑक्सिजनचा संपर्क टळतो, तर पॅकेटमध्ये **नायट्रोजन (N₂)** सारखा निष्क्रिय वायू भरल्यास तो प्रतिऑक्सिडक म्हणून काम करतो.\n• ४) त्यामुळे ऑक्सिडीकरण टळून अन्नपदार्थ दीर्घकाळ ताजे व सुरक्षित राहतात.",
            "वायु के ऑक्सीजन से तेल-वसा का ऑक्सीकरण होकर विकृतगंधिता (Rancidity) उत्पन्न होती है; निष्क्रिय नाइट्रोजन गैस ऑक्सीकरण रोककर भोजन ताज़ा रखती है।",
            listOf(
                "नायट्रोजन गैस चिप्स को अतिरिक्त मीठा बनाती है तथा नमी बढ़ाने का कार्य करती है।",
                "चिप्स पैकेट में ऑक्सीजन भरने से स्वाद सुधरता है और तेल का घनत्व बढ़ जाता है।",
                "नाइट्रोजन वसा से संयोग कर नए विटामिन और कार्बोहाइड्रेट का निर्माण करती है।"
            ),
            "**वैज्ञानिक कारण (2 अंक):**\n• 1) तेल या घी युक्त खाद्य पदार्थ खुले रहने पर हवा की ऑक्सीजन से ऑक्सीकृत होकर खराब स्वाद व गंध देने लगते हैं — इसे **विकृतगंधिता (Rancidity)** कहते हैं।\n• 2) वायुरोधी डिब्बों में ऑक्सीजन प्रवेश रुकने से ऑक्सीकरण मंद पड़ जाता है।\n• 3) पैकेट में **नाइट्रोजन (N₂)** जैसी कम क्रियाशील/निष्क्रिय गैस भरने से ऑक्सीजन बाहर निकल जाती है।\n• 4) परिणामस्वरूप वसा का ऑक्सीकरण नहीं होता और खाद्य सामग्री लंबे समय तक स्वादिष्ट बनी रहती है।",
            "Atmospheric oxygen oxidizes fats/oils causing Rancidity (foul smell & taste); flushing inert Nitrogen gas displaces oxygen and prevents oxidation.",
            listOf(
                "Nitrogen reacts vigorously with cooking oil to synthesize preservative sugars and crisp salt.",
                "Oxygen gas is sealed inside packets specifically to accelerate crisp browning of potato slices.",
                "Nitrogen acts as a cooling refrigerant that freezes moisture inside sealed snack bags."
            ),
            "**Scientific Reason (2 Marks):**\n• 1) Fats and oils in fried food undergo slow aerial **oxidation** on exposure to oxygen, producing foul smell and stale taste (**Rancidity**).\n• 2) Airtight containers cut off fresh oxygen contact.\n• 3) Flushing unreactive **Nitrogen (N₂)** gas removes trapped oxygen inside packets.\n• 4) Thus, oxidation is prevented and food stays fresh and crunchy longer."
        )

        // Ch 4 (Electric Current) - 5M DC Electric Motor & AC Generator
        addQ(
            3, 5, 106,
            "[दीर्घोत्तरी - ५ गुण] विद्युत चलित्राची (Electric Motor) रचना, कार्यतत्त्व व कार्य सविस्तर स्पष्ट करा आणि फ्लेमिंगचा कोणता नियम वापरला जातो ते लिहा.",
            "[दीर्घ उत्तरीय - 5 अंक] विद्युत मोटर (Electric Motor) का सिद्धांत, संरचना एवं कार्यविधि विस्तार से समझाइए तथा प्रयुक्त नियम का नाम लिखिए।",
            "[5 Marks Long Answer] Explain the Principle, Construction, and Working of an Electric Motor (DC Motor), naming the rule used to find coil force direction.",
            "फ्लेमिंगच्या डाव्या हाताच्या नियमानुसार चुंबकीय क्षेत्रातील धारावाहक कुंडलावर परस्परविरुद्ध बल कार्य करते व अर्धवलये (Split-ring Commutator) दर अर्ध्या फेऱ्यानंतर धारा बदलतात.",
            listOf(
                "विद्युत चलित्र यांत्रिक ऊर्जेचे विद्युत ऊर्जेत रूपांतर करते व त्यात फ्लेमिंगच्या उजव्या हाताचा नियम वापरला जातो.",
                "विद्युत चलित्रात अर्धवलयांची गरज नसते कारण चुंबक स्वतःहून फिरत राहतो.",
                "कुंडल केवळ एका दिशेने सरळ रेषेत ढकलले जाते व फिरण्याची गती प्राप्त करत नाही."
            ),
            "**विद्युत चलित्र — ५ गुण संपूर्ण बोर्ड उत्तर:**\n• **१) तत्त्व:** विद्युत ऊर्जेचे यांत्रिक ऊर्जेत रूपांतर करणे. चुंबकीय क्षेत्रात ठेवलेल्या विद्युतवाहक तारेवर बल कार्य करते.\n• **२) प्रमुख भाग (रचना):** अ) शक्तिशाली नालाकृती चुंबक, ब) ABCD आयताकृती तांब्याचे कुंडल, क) दोन अर्धवलये (Split rings X व Y - Commutator), ड) कार्बन ब्रशेस (E व F), इ) विद्युत घट (Battery).\n• **३) नियम:** बलाची दिशा शोधण्यासाठी **फ्लेमिंगच्या डाव्या हाताचा नियम** वापरतात.\n• **४) कार्य:** जेव्हा कुंडलातून A→B→C→D अशी धारा वाहते, तेव्हा AB भुजेवर खालच्या दिशेने तर CD भुजेवर वरच्या दिशेने बल लागते व कुंडल घटिकावत दिशेने अर्धा फेरा फिरते. अर्ध्या फेऱ्यानंतर अर्धवलये ब्रश बदलतात ज्यामुळे धारा D→C→B→A उलट होते व कुंडल सतत एकाच दिशेने फिरत राहते.\n• **५) उपयोग:** पंखे, मिक्सर, वॉशिंग मशीन, पाण्याचे पंप.",
            "फ्लेमिंग के बाएँ हाथ के नियम से चुंबकीय क्षेत्र में धारावाही कुंडली पर विपरीत बल-युग्म लगता है और विभक्त वलय (Split-ring Commutator) प्रत्येक आधे घूर्णन पर धारा की दिशा उलटकर निरंतर घूर्णन कराता है।",
            listOf(
                "विद्युत मोटर यांत्रिक ऊर्जा को विद्युत ऊर्जा में बदलती है तथा फ्लेमिंग के दाएँ हाथ के नियम पर चलती है।",
                "इसमें विभक्त वलय (कम्यूटेटर) का कोई कार्य नहीं होता, बल्कि केवल स्थायी चुंबक घूमता है।",
                "प्रत्येक आधे चक्कर पर कुंडली रुककर विपरीत दिशा में वापस लौटती है।"
            ),
            "**विद्युत मोटर (5 अंक संपूर्ण बोर्ड उत्तर):**\n• **1) सिद्धांत:** विद्युत ऊर्जा को यांत्रिक ऊर्जा में बदलना। चुंबकीय क्षेत्र में स्थित धारावाही चालक पर बल लगता है।\n• **2) संरचना:** नाल चुंबक, आयताकार कुंडली ABCD, विभक्त वलय (X, Y) जो कम्यूटेटर का कार्य करते हैं, कार्बन ब्रश (E, F) तथा बैटरी।\n• **3) नियम:** बल की दिशा **फ्लेमिंग के बाएँ हाथ के नियम** से ज्ञात की जाती है।\n• **4) कार्यविधि:** धारा A→B→C→D बहने पर AB नीचे व CD ऊपर की ओर बल अनुभव करती है जिससे कुंडली घूमती है। आधे चक्कर बाद विभक्त वलय संपर्क बदलकर धारा की दिशा उलट देते हैं, जिससे कुंडली निरंतर एक ही दिशा में घूमती रहती है।\n• **5) उपयोग:** पंखा, मिक्सर, जल पंप।",
            "Operating on Fleming's Left-Hand Rule, opposite forces create torque on current-carrying coil ABCD while a Split-Ring Commutator reverses current every half turn for continuous rotation.",
            listOf(
                "An electric motor converts mechanical motion into alternating current via Fleming's Right-Hand Rule.",
                "Full slip rings keep coil current unidirectional forever, so the coil freezes vertically after 90°.",
                "The magnet poles rotate continuously around a stationary battery-powered armature coil."
            ),
            "**Electric Motor (5 Marks Complete Board Answer):**\n• **1) Principle:** Converts **Electrical energy into Mechanical energy**; a current-carrying conductor placed in a magnetic field experiences a mechanical force.\n• **2) Construction:** Strong horseshoe magnet, rectangular insulated copper coil ABCD, two **Split Rings** (X, Y forming commutator), stationary **Carbon Brushes** (E, F), and DC Battery.\n• **3) Rule:** Direction of force is determined by **Fleming's Left-Hand Rule**.\n• **4) Working:** When current flows A→B→C→D, AB gets pushed down and CD pushed up, rotating the coil anticlockwise. After half rotation (180°), split rings swap brushes, reversing current along D→C→B→A so torque stays in the same rotational sense continuously.\n• **5) Uses:** Fans, mixers, washing machines, pumps."
        )

        // Ch 5 (Heat) - 5M Anomalous Behaviour of Water (Hope's Apparatus) & Latent Heat
        addQ(
            4, 5, 107,
            "[दीर्घोत्तरी - ५ गुण] पाण्याचे असंगत आचरण (Anomalous Behaviour of Water) म्हणजे काय? होपच्या उपकरणाच्या साहाय्याने त्याचा प्रयोग व थंड प्रदेशातील जलचरांचे जतन कसे होते ते स्पष्ट करा.",
            "[दीर्घ उत्तरीय - 5 अंक] जल का असंगत व्यवहार क्या है? होप के उपकरण द्वारा इसका अध्ययन तथा अतिशीत प्रदेशों में जलीय जीवों के जीवित रहने का कारण स्पष्ट कीजिए।",
            "[5 Marks Long Answer] Define Anomalous Behaviour of Water. Explain its demonstration using Hope's Apparatus and how it preserves aquatic life in frozen lakes.",
            "0°C ते 4°C दरम्यान पाणी तापवल्यास प्रसरण न होता आकुंचन पावते (4°C ला कमाल घनता); होपच्या उपकरणात तळाशी 4°C व वर 0°C बर्फ तयार होतो ज्यामुळे तलाव तळाशी द्रव राहतो.",
            listOf(
                "पाणी 0°C पासून 100°C पर्यंत सर्व तापमानांत सारख्याच दराने प्रसरण पावते व 0°C ला कमाल घनता असते.",
                "होपच्या उपकरणात बर्फ तळाशी जमा होतो आणि पृष्ठभागाचे तापमान 10°C पर्यंत वाढते.",
                "बर्फ हा उष्णतेचा सर्वोत्तम सुवाहक असल्याने थंडी थेट तलावाच्या तळापर्यंत वेगाने पोहोचते."
            ),
            "**पाण्याचे असंगत आचरण व होपचे उपकरण (५ गुण बोर्ड उत्तर):**\n• **१) व्याख्या:** बहुतेक द्रव तापवल्यास प्रसरण पावतात, परंतु पाणी 0°C पासून 4°C पर्यंत तापवल्यास ते **आकुंचन पावते** आणि 4°C नंतर प्रसरण पावते. यास पाण्याचे असंगत आचरण म्हणतात.\n• **२) कमाल घनता:** 4°C तापमानाला पाण्याचे आकारमान किमान व **घनता कमाल** असते.\n• **३) होपचा प्रयोग:** मध्यभागी गोठण मिश्रण (बर्फ + मीठ) ठेवलेल्या उभ्या नळकांड्यात T₁ (खालचा) व T₂ (वरचा) असे दोन तापमापी बसवतात. सुरुवातीला थंड झालेले 4°C घन पाणी खाली बसून T₁ लवकर 4°C वर स्थिरावतो; नंतर 4°C→0°C हलके पाणी वर जाऊन T₂ वेगाने 0°C होतो व वर बर्फ साचतो.\n• **४) जलचरांचे रक्षण:** थंड प्रदेशात तलावाच्या वरचा थर 0°C ला गोठतो, पण बर्फ उष्णतेचा **दुर्वाहक** असल्याने खालील 4°C च्या पाण्याची उष्णता बाहेर जात नाही व मासे-जलचर जिवंत राहतात.",
            "0°C से 4°C तक गर्म करने पर जल फैलने के बजाय सिकुड़ता है (4°C पर अधिकतम घनत्व); होप उपकरण में नीचे 4°C व ऊपर 0°C पर बर्फ जमती है जिससे झीलों के नीचे जलीय जीवन सुरक्षित रहता है।",
            listOf(
                "जल 0°C से 100°C तक समान दर से फैलता है तथा 0°C पर इसका घनत्व सर्वाधिक होता है।",
                "होप उपकरण में नीचे वाला तापमापी पहले 0°C पर पहुँचता है और बर्फ तली में जमती है।",
                "बर्फ ऊष्मा की उत्तम सुचालक है जिससे ठंडक आसानी से तल तक पहुँचती है।"
            ),
            "**जल का असंगत व्यवहार एवं होप उपकरण (5 अंक मॉडल उत्तर):**\n• **1) परिभाषा:** 0°C से 4°C तक गर्म करने पर पानी फैलने की जगह सिकुड़ता है और 4°C के बाद सामान्य रूप से फैलता है। 4°C पर पानी का घनत्व **अधिकतम** व आयतन न्यूनतम होता है।\n• **2) होप उपकरण प्रयोग:** मध्य कटोरे में हिमकारी मिश्रण (बर्फ+नमक) रखने पर निचला तापमापी T₁ पहले 4°C पर स्थिर होता है (अधिक घन जल नीचे बैठता है), फिर ऊपरी तापमापी T₂ तेजी से 0°C होकर सतह पर बर्फ जमाता है।\n• **3) जलीय जीवन संरक्षण:** ठंडे प्रदेशों में झील की ऊपरी सतह 0°C पर बर्फ बन जाती है। बर्फ ऊष्मा का **कुचालक** होने से नीचे का 4°C जल बाहर ठंडा नहीं हो पाता और मछलियाँ जीवित रहती हैं।",
            "Between 0°C and 4°C, water contracts on heating (maximum density at 4°C); Hope's apparatus proves lower thermometer stabilizes at 4°C while top freezes at 0°C, insulating deeper 4°C aquatic life.",
            listOf(
                "Water expands uniformly from 0°C to 100°C with peak density occurring at 0°C ice.",
                "In Hope's apparatus, the bottom thermometer freezes to 0°C first while the surface stays warm at 10°C.",
                "Surface ice acts as a fast thermal conductor, cooling the entire lake bottom below freezing."
            ),
            "**Anomalous Behaviour of Water & Hope's Apparatus (5 Marks):**\n• **1) Definition:** Unlike normal liquids, water contracts when heated from **0°C to 4°C** and expands above 4°C. Thus water has minimum volume and **maximum density at 4°C**.\n• **2) Hope's Apparatus:** A vertical cylinder wrapped centrally with freezing mixture (ice+salt) has lower (T₁) and upper (T₂) thermometers. Dense 4°C water sinks first, stabilizing T₁ at 4°C; lighter water cooling from 4°C→0°C rises so T₂ drops rapidly to 0°C and ice forms at top.\n• **3) Aquatic Life Survival:** In winter lakes, surface ice (0°C) acts as a **poor conductor of heat**, trapping 4°C liquid water underneath so aquatic organisms survive."
        )

        // Ch 6 (Refraction of Light) - 3M Rainbow Formation & Dispersion
        addQ(
            5, 3, 108,
            "[३ गुण - अपवर्तन व अपस्करण] आकाशात इंद्रधनुष्य (Rainbow) कसे तयार होते? त्यामध्ये कोणकोणत्या तीन प्रकाशीय घटना एकाच वेळी घडतात ते स्पष्ट करा.",
            "[3 अंक - प्रकाश का अपवर्तन] आकाश में इंद्रधनुष (Rainbow) का निर्माण कैसे होता है? इसमें सम्मिलित तीनों प्रकाशीय घटनाओं को स्पष्ट कीजिए।",
            "[3 Marks - Refraction & Dispersion] Explain how a rainbow is formed in the sky, specifying the three optical phenomena taking place inside water droplets.",
            "पावसाच्या थेंबातून सूर्यप्रकाशाचे अपवर्तन, अपस्करण (Dispersion) आणि पूर्ण आंतरिक परावर्तन (Total Internal Reflection) या तीनही घटना एकत्र घडून ७ रंगांचा पट्टा दिसतो.",
            listOf(
                "पाण्याच्या थेंबामध्ये केवळ सरळ रेषेतील परावर्तन होते व सर्व रंग एकत्र मिसळतात.",
                "इंद्रधनुष्य नेहमी सूर्याच्या दिशेनेच दिसते आणि त्यात फक्त लाल व निळा हे दोनच रंग असतात.",
                "ढगांमध्ये प्रकाशाचे व्यतिकरण व विद्युत विसर्जन होऊन इंद्रधनुष्य तयार होते."
            ),
            "**इंद्रधनुष्य निर्मिती बोर्ड उत्तर (३ गुण):**\n• **१) पार्श्वभूमी:** पावसानंतर हवेत असलेले असंख्य सूक्ष्म जलथेंब लहान **लोलकाप्रमाणे (Prism)** कार्य करतात.\n• **२) प्रकाशीय घटना १ (अपवर्तन व अपस्करण):** सूर्यप्रकाश जलथेंबात शिरताना अपवर्तित होतो आणि तांबड्यापासून जांभळ्यापर्यंत ७ रंगांत विभक्त (**अपस्करण**) होतो.\n• **३) घटना २ (पूर्ण आंतरिक परावर्तन):** हे विभक्त किरण थेंबाच्या मागील पृष्ठभागावरून थेंबातच आत परावर्तित होतात (**Total Internal Reflection**).\n• **४) घटना ३ (पुन्हा अपवर्तन):** थेंबातून बाहेर पडताना किरण पुन्हा अपवर्तित होऊन प्रेक्षकाच्या डोळ्यापर्यंत पोहोचतात व सूर्याच्या विरुद्ध दिशेस इंद्रधनुष्य दिसते.",
            "वर्षा की सूक्ष्म बूँदों में सूर्य के प्रकाश का अपवर्तन, वर्ण-विक्षेपण (Dispersion) एवं पूर्ण आंतरिक परावर्तन एक साथ होने से सूर्य के विपरीत दिशा में सतरंगी इंद्रधनुष दिखाई देता है।",
            listOf(
                "पानी की बूँदों में केवल साधारण परावर्तन होता है और श्वेत प्रकाश बिना टूटे लौट आता है।",
                "इंद्रधनुष सदैव सूर्य की ओर ही दिखाई देता है तथा इसमें केवल दो रंग होते हैं।",
                "वायुमंडलीय धूल और विद्युत तरंगों के टकराव से इंद्रधनुष बनता है।"
            ),
            "**इंद्रधनुष निर्माण (3 अंक मॉडल उत्तर):**\n• **1) जल बूँद की भूमिका:** वर्षा के बाद वायुमंडल में लटकी सूक्ष्म पानी की बूँदें छोटे **प्रिज्म** का कार्य करती हैं।\n• **2) अपवर्तन व वर्ण-विक्षेपण:** सूर्यप्रकाश बूँद में प्रवेश करते ही अपवर्तित होकर सात रंगों (बैंगनी से लाल) में विभाजित हो जाता है।\n• **3) पूर्ण आंतरिक परावर्तन:** बूँद की भीतरी सतह से यह रंगीन प्रकाश भीतर ही परावर्तित होता है।\n• **4) निर्गमन:** बूँद से बाहर निकलते समय पुनः अपवर्तन होता है और सूर्य के विपरीत दिशा में इंद्रधनुष दिखता है।",
            "Water droplets act as tiny prisms causing simultaneous Refraction, Dispersion (splitting into 7 colours), and Total Internal Reflection inside each droplet.",
            listOf(
                "Water droplets reflect sunlight straight back without refraction or colour separation.",
                "A rainbow always forms directly in front of the Sun containing only red and blue bands.",
                "Electrical lightning discharges inside rainclouds create the seven coloured arcs."
            ),
            "**Rainbow Formation (3 Marks Board Answer):**\n• **1) Tiny Prism Effect:** Suspended rain droplets act as miniature optical prisms.\n• **2) Refraction & Dispersion:** Entering sunlight refracts and splits (**disperses**) into seven constituent colours (VIBGYOR).\n• **3) Total Internal Reflection:** The dispersed rays strike the back inner wall of the droplet and undergo internal reflection.\n• **4) Final Refraction:** Exiting rays refract again toward the observer (with Sun behind the observer), forming the rainbow arc."
        )

        // Ch 7 (Lenses) - 5M Myopia vs Hypermetropia
        addQ(
            6, 5, 109,
            "[दीर्घोत्तरी - ५ गुण] निकटदृष्टिता (Myopia) आणि दूरदृष्टिता (Hypermetropia) या दोन दृष्टीदोषांची कारणे, प्रतिमा कोठे तयार होते आणि त्यांचे निवारण कसे केले जाते ते तुलनात्मकरीत्या लिहा.",
            "[दीर्घ उत्तरीय - 5 अंक] निकट दृष्टि दोष (Myopia) और दूर दृष्टि दोष (Hypermetropia) के कारण, प्रतिबिंब स्थिति तथा उपयुक्त लेंस द्वारा निवारण की तुलना कीजिए।",
            "[5 Marks Long Answer] Compare Myopia (Near-sightedness) and Hypermetropia (Far-sightedness) with respect to symptoms, causes, image position, and corrective lenses.",
            "निकटदृष्टितेत जवळचे स्पष्ट दिसते (प्रतिमा दृष्टीपटलापुढे; निवारण: अंतर्गोल भिंग), तर दूरदृष्टितेत दूरचे स्पष्ट दिसते (प्रतिमा दृष्टीपटलामागे; निवारण: बहिर्गोल भिंग).",
            listOf(
                "निकटदृष्टितेत प्रतिमा दृष्टीपटलामागे तयार होते व निवारणासाठी बहिर्गोल भिंग (धन शक्ती) वापरतात.",
                "दूरदृष्टितेत डोळ्याचा गोल लांबट झाल्याने दूरच्या वस्तू दृष्टीपटलाच्या पुढेच एकत्र येतात.",
                "दोन्ही दृष्टीदोष केवळ सपाट काचेचा चष्मा वापरून बरे होतात."
            ),
            "**दृष्टीदोष तुलनात्मक बोर्ड उत्तर (५ गुण):**\n• **१) निकटदृष्टिता (Myopia):** जवळच्या वस्तू स्पष्ट दिसतात पण दूरच्या अस्पष्ट दिसतात.\n• **कारण:** नेत्रभिंगाची वक्रता वाढणे (नाभीय अंतर घटणे) किंवा नेत्रगोल लांबट होणे.\n• **प्रतिमा व निवारण:** दूरच्या वस्तूची प्रतिमा **दृष्टीपटलाच्या पुढे** तयार होते; निवारणासाठी योग्य नाभीय अंतराचे **अंतर्गोल (अपसारी / ऋण शक्ती)** भिंग वापरतात.\n• **२) दूरदृष्टिता (Hypermetropia):** दूरच्या वस्तू स्पष्ट दिसतात पण जवळच्या अस्पष्ट दिसतात.\n• **कारण:** नेत्रभिंगाची वक्रता कमी होणे (नाभीय अंतर वाढणे) किंवा नेत्रगोल चपटा होणे.\n• **प्रतिमा व निवारण:** जवळच्या वस्तूची प्रतिमा **दृष्टीपटलाच्या मागे** तयार होते; निवारणासाठी **बहिर्गोल (अभिसारी / धन शक्ती)** भिंग वापरतात.",
            "निकट दृष्टि दोष में पास की वस्तु स्पष्ट दिखती है (प्रतिबिंब रेटिना से पहले; निवारण: अवतल लेंस), जबकि दूर दृष्टि दोष में दूर की वस्तु स्पष्ट दिखती है (प्रतिबिंब रेटिना के पीछे; निवारण: उत्तल लेंस)।",
            listOf(
                "निकट दृष्टि दोष में प्रतिबिंब रेटिना के पीछे बनता है और उत्तल लेंस का उपयोग होता है।",
                "दूर दृष्टि दोष में नेत्र गोलक के लंबा होने से प्रकाश किरणें रेटिना से पहले ही केंद्रित हो जाती हैं।",
                "दोनों दोष केवल समतल काँच के चश्मे से ठीक हो जाते हैं।"
            ),
            "**दृष्टि दोष तुलनात्मक मॉडल उत्तर (5 अंक):**\n• **1) निकट दृष्टि दोष (Myopia):** पास का स्पष्ट किंतु दूर का धुंधला दिखता है। कारण: नेत्र लेंस की वक्रता बढ़ना / नेत्र गोलक लंबा होना। प्रतिबिंब **रेटिना से पहले** बनता है। निवारण: **अवतल (अपसारी) लेंस**।\n• **2) दूर दृष्टि दोष (Hypermetropia):** दूर का स्पष्ट किंतु पास का धुंधला दिखता है। कारण: लेंस की वक्रता कम होना / नेत्र गोलक चपटा होना। प्रतिबिंब **रेटिना के पीछे** बनता है। निवारण: **उत्तल (अभिसारी) लेंस**।",
            "In Myopia, nearby objects are clear (image forms in front of retina; fixed by Concave lens); in Hypermetropia, distant objects are clear (image forms behind retina; fixed by Convex lens).",
            listOf(
                "In Myopia, rays converge behind the retina and require a positive-power Convex lens.",
                "In Hypermetropia, elongation of the eyeball focuses distant light well before the retina.",
                "Both defects are corrected permanently using simple plane glass spectacles."
            ),
            "**Myopia vs Hypermetropia (5 Marks Board Comparison):**\n• **1) Myopia (Near-sightedness):** Near objects clear, distant blurred.\n  - *Causes:* Increased curvature of cornea/eye lens (shorter focal length) or elongated eyeball.\n  - *Image:* Forms **in front of the retina**.\n  - *Correction:* Suitable **Concave (diverging, negative power)** lens.\n• **2) Hypermetropia (Far-sightedness):** Distant clear, near blurred.\n  - *Causes:* Decreased curvature (longer focal length) or flattened eyeball.\n  - *Image:* Forms **behind the retina**.\n  - *Correction:* Suitable **Convex (converging, positive power)** lens."
        )

        // Ch 8 (Metallurgy) - 5M Hall-Heroult Process & Froth Floatation
        addQ(
            7, 5, 110,
            "[दीर्घोत्तरी - ५ गुण] बॉक्साइटपासून ॲल्युमिनियम निष्कर्षणातील 'हॉल-हेरोल्ट' (Hall-Héroult) विद्युत अपघटन पद्धतीची रचना, क्रायोलाईटचे कार्य व दोन्ही इलेक्ट्रोडवरील अभिक्रिया स्पष्ट करा.",
            "[दीर्घ उत्तरीय - 5 अंक] बॉक्साइट से एल्युमिनियम के निष्कर्षण की 'हॉल-हेरॉल्ट' (Hall-Héroult) विद्युत अपघटन विधि, क्रायोलाइट की भूमिका एवं इलेक्ट्रोड अभिक्रियाएँ लिखिए।",
            "[5 Marks Long Answer] Describe the Hall-Héroult electrolytic reduction of Alumina, explaining the role of Cryolite/Fluorspar and writing Anode & Cathode reactions.",
            "वितळलेल्या शुद्ध ॲल्युमिनाचा द्रवणांक (>2000°C) कमी करून 1000°C वर आणण्यासाठी क्रायोलाईट व फ्ल्युअरस्पार मिसळतात; ऋणाग्रावर Al³⁺ + 3e⁻ → Al तर धनाग्रावर ऑक्सिजन मुक्त होतो.",
            listOf(
                "क्रायोलाईट वापरल्याने ॲल्युमिनियमचा द्रवणांक 3000°C पर्यंत वाढतो व विद्युत प्रवाह थांबतो.",
                "धनाग्रावर शुद्ध ॲल्युमिनियम जमा होते आणि ऋणाग्रावर हायड्रोजन वायू बाहेर पडतो.",
                "ॲल्युमिना थेट कोळशाबरोबर तापवून अपघटन करता येते, विद्युत अपघटनाची गरज नसते."
            ),
            "**हॉल-हेरोल्ट विद्युत अपघटन (५ गुण बोर्ड उत्तर):**\n• **१) उपकरण व विद्युत अपघटनी:** ग्राफाईटचा थर असलेली लोखंडी टाकी **ऋणाग्र (Cathode)** तर कार्बनचे कांडे **धनाग्र (Anode)** म्हणून काम करतात.\n• **२) क्रायोलाईट (Na₃AlF₆) व फ्ल्युअरस्पार (CaF₂):** शुद्ध ॲल्युमिनाचा (Al₂O₃) द्रवणांक २०००°C पेक्षा जास्त असतो. तो कमी करून **~१०००°C** वर आणण्यासाठी आणि विद्युत वाहकता वाढवण्यासाठी ही द्रव्ये मिसळतात.\n• **३) ऋणाग्र अभिक्रिया (Cathode):** Al³⁺ + 3e⁻ → Al (द्रवरूप ॲल्युमिनियम तळाशी साचते).\n• **४) धनाग्र अभिक्रिया (Anode):** 2O²⁻ → O₂ + 4e⁻ (मुक्त झालेला ऑक्सिजन कार्बन धनाग्राशी संयोग पावून CO₂ बनवतो, त्यामुळे धनाग्र वेळोवेळी बदलावे लागतात).",
            "शुद्ध एल्युमिना का उच्च गलनांक (>2000°C) घटाकर ~1000°C करने हेतु क्रायोलाइट व फ्लुओरस्पार मिलाते हैं; कैथोड पर Al³⁺ + 3e⁻ → Al और एनोड पर ऑक्सीजन मुक्त होती है।",
            listOf(
                "क्रायोलाइट एल्युमिना का गलनांक बढ़ाकर 3000°C कर देता है और धारा रोकता है।",
                "शुद्ध एल्युमिनियम एनोड पर जमा होता है तथा कैथोड पर हाइड्रोजन गैस निकलती है।",
                "कार्बन के साथ साधारण गर्म करने पर ही एल्युमिना का अपचयन हो जाता है।"
            ),
            "**हॉल-हेरॉल्ट प्रक्रिया (5 अंक मॉडल उत्तर):**\n• **1) सेल संरचना:** ग्रेफाइट अस्तर वाला स्टील टैंक **कैथोड** व लटकी कार्बन छड़ें **एनोड** हैं।\n• **2) क्रायोलाइट (Na₃AlF₆) एवं फ्लुओरस्पार (CaF₂):** Al₂O₃ का गलनांक (>2000°C) घटाकर **~1000°C** करने व चालकता बढ़ाने हेतु मिलाए जाते हैं।\n• **3) कैथोड अभिक्रिया:** Al³⁺ + 3e⁻ → Al (द्रव एल्युमिनियम तली में एकत्र)।\n• **4) एनोड अभिक्रिया:** 2O²⁻ → O₂ + 4e⁻ (गैस कार्बन एनोड को ऑक्सीकृत कर CO₂ बनाती है, अतः एनोड समय-समय पर बदलते हैं)।",
            "Cryolite and Fluorspar lower alumina's melting point from >2000°C to ~1000°C and raise conductivity; Cathode reduces Al³⁺ + 3e⁻ → Al while Anode liberates O₂ which oxidizes carbon rods.",
            listOf(
                "Cryolite elevates the melting point above 3000°C and insulates the molten bath against current.",
                "Pure molten aluminium collects at the positive carbon anode while hydrogen gas bubbles at the cathode.",
                "Alumina is easily reduced by heating with coke directly without using any electrolysis."
            ),
            "**Hall-Héroult Process (5 Marks Complete Board Answer):**\n• **1) Electrolytic Cell:** Steel tank lined with graphite serves as **Cathode**; suspended graphite rods act as **Anode**.\n• **2) Role of Cryolite (Na₃AlF₆) & Fluorspar (CaF₂):** Pure Al₂O₃ melts above 2000°C. Adding these lowers the melting point to **~1000°C** and improves electrical conductivity.\n• **3) Cathode Reaction:** Al³⁺ + 3e⁻ → Al (molten aluminium sinks to the bottom).\n• **4) Anode Reaction:** 2O²⁻ → O₂↑ + 4e⁻ (liberated oxygen reacts with hot carbon anodes forming CO₂, so anodes are replaced periodically)."
        )

        addQ(
            7, 3, 111,
            "[३ गुण - धातूंचे संक्षारण] गंजणे (Rusting) प्रतिबंधाचे तीन प्रमुख उपाय — जस्तविलेपन (Galvanizing), कथिलीकरण (Tinning) आणि धनाग्रीकरण (Anodizing) स्पष्ट करा.",
            "[3 अंक - संक्षारण रोकथाम] संक्षारण रोकने के तीन उपाय — यशदलेपन (Galvanizing), कलई करना (Tinning) और एनोडीकरण (Anodizing) स्पष्ट कीजिए।",
            "[3 Marks - Corrosion Prevention] Explain Galvanizing, Tinning, and Anodizing as methods to prevent corrosion of metals.",
            "जस्तविलेपनात लोखंडावर झिंकचा, कथिलीकरणात तांबे-पितळेवर कथिलाचा (टिन) थर देतात, तर धनाग्रीकरणात विद्युत अपघटनाद्वारे Al/Cu वर मजबूत ऑक्साईड थर तयार करतात.",
            listOf(
                "जस्तविलेपनात लोखंडावर सोन्याचा पातळ थर देतात तर कथिलीकरणात पारा लावला जातो.",
                "धनाग्रीकरणात धातूपासून सर्व ऑक्साईड काढून त्याला पूर्णपणे पाण्यात विरघळवले जाते.",
                "तीन्ही प्रक्रियांमध्ये केवळ प्लास्टिक पेंट ब्रशने लावला जातो."
            ),
            "**संक्षारण प्रतिबंधक उपाय (३ गुण बोर्ड उत्तर):**\n• **१) जस्तविलेपन (Galvanizing):** लोखंड किंवा पोलादाचे गंजण्यापासून संरक्षण करण्यासाठी त्यावर जस्ताचा (Zinc) पातळ थर चढवतात (उदा. पत्रे, खिळे).\n• **२) कथिलीकरण (Tinning / कल्हई):** तांबे व पितळेच्या भांड्यांवर आंबट अन्नामुळे तयार होणाऱ्या विषारी हिरव्या थरापासून बचाव करण्यासाठी वितळलेल्या कथिलाचा (Tin) थर देतात.\n• **३) धनाग्रीकरण (Anodizing):** विद्युत अपघटनात ॲल्युमिनियम धनाग्र म्हणून वापरून त्यावर **Al₂O₃ (ऑक्साईड)** चा एकसमान, कठीण व गंजरोधक थर तयार करतात.",
            "यशदलेपन में लोहे पर जिंक की परत, कलई में तांबे-पीतल पर टिन (Sn) की परत और एनोडीकरण में विद्युत अपघटन से Al पर मजबूत ऑक्साइड परत चढ़ाई जाती है।",
            listOf(
                "यशदलेपन में लोहे पर सोने की परत तथा कलई में पारे का लेप लगाया जाता है।",
                "एनोडीकरण में धातु का सारा ऑक्साइड हटाकर उसे तेज़ाब में घोल दिया जाता है।",
                "तीनों विधियों में केवल सामान्य तेल पेंट का उपयोग होता है।"
            ),
            "**संक्षारण नियंत्रण (3 अंक मॉडल उत्तर):**\n• **1) यशदलेपन (Galvanizing):** लोहे व इस्पात को जंग से बचाने हेतु उन पर **जस्ते (Zn)** की पतली परत चढ़ाना।\n• **2) कलई करना (Tinning):** तांबे/पीतल के बर्तनों में अम्लीय भोजन से जहरीले हरे लेप से बचने हेतु पिघले **टिन (Sn)** की परत चढ़ाना।\n• **3) एनोडीकरण (Anodizing):** विद्युत अपघटन में Al को एनोड बनाकर उस पर कठोर एकसमान **ऑक्साइड परत** बनाना।",
            "Galvanizing coats iron with Zinc; Tinning coats copper/brass utensils with molten Tin to stop toxic verdigris; Anodizing electrolytically forms a protective oxide coat on Al.",
            listOf(
                "Galvanizing coats iron with molten Mercury, while Tinning applies liquid Lead for cooking pots.",
                "Anodizing chemically strips off all surface oxides to expose bare reactive metal to seawater.",
                "All three processes simply involve brushing ordinary latex wall paint onto iron rods."
            ),
            "**Corrosion Prevention Methods (3 Marks):**\n• **1) Galvanizing:** Coating iron or steel articles (nails, roofing sheets) with a thin layer of **Zinc (Zn)** to prevent rusting.\n• **2) Tinning (Kalhai):** Coating copper or brass cooking vessels with molten **Tin (Sn)** to prevent toxic greenish verdigris formation from acidic food.\n• **3) Anodizing:** Electrolysis using Al/Cu as Anode in dilute acid to grow a thick, uniform, protective **oxide layer (Al₂O₃)**."
        )

        // Ch 9 (Carbon Compounds) - 10M Comprehensive Case Study (Esterification & Saponification + Functional Groups)
        addQ(
            8, 10, 112,
            "[१० गुण केस-स्टडी - कार्बनी संयुगे] इथेनॉल (CH₃CH₂OH) व इथेनॉइक आम्ल (CH₃COOH) यांच्यातील एस्टरीकरण अभिक्रिया (Esterification), साबुणीकरण (Saponification) व सोडियम कार्बोनेट सोबतच्या अभिक्रियांचे समीकरणांसह संपूर्ण विश्लेषण करा.",
            "[10 अंक केस-स्टडी - कार्बनिक यौगिक] एथेनॉल (CH₃CH₂OH) व एथेनॉइक अम्ल (CH₃COOH) की एस्टरीकरण अभिक्रिया, साबुनीकरण तथा Na₂CO₃ से क्रिया का समीकरण सहित संपूर्ण विश्लेषण कीजिए।",
            "[10 Marks Comprehensive Case Study] Analyze the industrial chemistry of Ethanol (CH₃CH₂OH) and Ethanoic Acid (CH₃COOH): Esterification, Saponification, reaction with Na₂CO₃, and glacial acetic acid property.",
            "सान्द्र H₂SO₄ च्या उपस्थितीत इथेनॉइक आम्ल + इथेनॉल → सुगंधी इथिल इथेनोएट (एस्टर) + पाणी; NaOH बरोबर साबुणीकरण होते तर Na₂CO₃ बरोबर फसफसणारा CO₂ वायू मुक्त होतो.",
            listOf(
                "इथेनॉल व इथेनॉइक आम्लाच्या अभिक्रियेत केवळ हायड्रोजन वायू व मीठ तयार होतात आणि कोणत्याही उत्प्रेरकाची गरज नसते.",
                "एस्टर हा अत्यंत दुर्गंधीयुक्त काळा घन पदार्थ असून त्याचा उपयोग केवळ कोळसा निर्मितीत होतो.",
                "इथेनॉइक आम्लाची सोडियम कार्बोनेटशी अभिक्रिया होतच नाही व ते थंडीत गोठत नाही."
            ),
            "**संपूर्ण १० गुण बोर्ड केस-स्टडी उत्तरपत्रिका:**\n• **(a) एस्टरीकरण (Esterification):** इथेनॉइक आम्ल (CH₃COOH) आणि इथेनॉल (CH₃CH₂OH) यांना आम्ल उत्प्रेरकाच्या (सान्द्र H₂SO₄) सान्निध्यात तापवल्यास गोड सुगंधी **इथिल इथेनोएट (Ester)** तयार होतो:\n  `CH₃COOH + CH₃CH₂OH —(H⁺)→ CH₃COOCH₂CH₃ + H₂O`.\n• **(b) उपयोग:** एस्टरचा उपयोग **अत्तरे (Perfumes)** व खाद्यपदार्थांत सुवासिक पदार्थ बनवण्यासाठी होतो.\n• **(c) साबुणीकरण (Saponification):** एस्टरची सोडियम हायड्रॉक्साइड (NaOH) बरोबर अभिक्रिया केल्यास पुन्हा अल्कोहोल व कार्बॉक्झिलिक आम्लाचा सोडियम क्षार मिळतो:\n  `CH₃COOC₂H₅ + NaOH → CH₃COONa + C₂H₅OH`.\n• **(d) Na₂CO₃ सोबत अभिक्रिया:** इथेनॉइक आम्लाची सोडियम कार्बोनेटशी अभिक्रिया होऊन **फसफसणारा CO₂ वायू** मुक्त होतो:\n  `2CH₃COOH + Na₂CO₃ → 2CH₃COONa + H₂O + CO₂↑`.\n• **(e) ग्लेशियल ॲसेटिक आम्ल:** शुद्ध इथेनॉइक आम्लाचा द्रवणांक २९० K (~१७°C) असल्याने हिवाळ्यात ते बर्फासारखे गोठते म्हणून त्यास ग्लेशियल ॲसेटिक आम्ल म्हणतात.",
            "सांद्र H₂SO₄ की उपस्थिति में एथेनॉइक अम्ल + एथेनॉल → मीठी गंध वाला एथिल एथेनोएट (एस्टर) + जल; NaOH से साबुनीकरण व Na₂CO₃ से CO₂ गैस निकलती है।",
            listOf(
                "एथेनॉल और एथेनॉइक अम्ल की अभिक्रिया से केवल हाइड्रोजन गैस बनती है और उत्प्रेरक आवश्यक नहीं होता।",
                "एस्टर अत्यंत दुर्गंधयुक्त काला ठोस पदार्थ होता है जिसका उपयोग केवल कोयला उत्पादन में होता है।",
                "एथेनॉइक अम्ल सोडियम कार्बोनेट से बिल्कुल क्रिया नहीं करता तथा ठंड में नहीं जमता।"
            ),
            "**संपूर्ण 10 अंक केस-स्टडी उत्तर पुस्तिका:**\n• **(a) एस्टरीकरण:** सांद्र H₂SO₄ की उपस्थिति में `CH₃COOH + C₂H₅OH → CH₃COOC₂H₅ (एस्टर) + H₂O`। एस्टर फलों जैसी मीठी सुगंध देते हैं व इत्र में प्रयुक्त होते हैं।\n• **(b) साबुनीकरण:** `CH₃COOC₂H₅ + NaOH → CH₃COONa + C₂H₅OH` (साबुन निर्माण में समान सिद्धांत)।\n• **(c) Na₂CO₃ से क्रिया:** `2CH₃COOH + Na₂CO₃ → 2CH₃COONa + H₂O + CO₂↑` (तीव्र बुदबुदाहट के साथ CO₂ गैस चूने के पानी को दूधिया करती है)।\n• **(d) ग्लेशियल एसिटिक अम्ल:** शुद्ध एथेनॉइक अम्ल का गलनांक 290 K (17°C) होने से सर्दियों में यह बर्फ समान जम जाता है।",
            "Conc. H₂SO₄ catalyzes ethanoic acid + ethanol into sweet-smelling ethyl ethanoate ester + water; NaOH causes saponification while Na₂CO₃ evolves brisk CO₂.",
            listOf(
                "Ethanol and ethanoic acid react without any catalyst to release pure hydrogen gas and metal ash.",
                "Esters are foul-smelling black solids used solely for coal smelting in heavy blast furnaces.",
                "Ethanoic acid shows zero reaction with sodium carbonate and never freezes near 17°C."
            ),
            "**Complete 10-Mark Board Case Study Model Answer:**\n• **(a) Esterification Reaction:** Heating Ethanoic acid with Ethanol in presence of acid catalyst (conc. H₂SO₄) produces sweet-smelling **Ethyl Ethanoate (Ester)**:\n  `CH₃-COOH + CH₃-CH₂OH —(H⁺)→ CH₃-COO-CH₂-CH₃ + H₂O`\n• **(b) Uses of Esters:** Sweet fruity fragrance used in **perfumes and flavouring agents**.\n• **(c) Saponification:** Treating an ester with NaOH regenerates ethanol and sodium ethanoate (basis of soap making):\n  `CH₃COOC₂H₅ + NaOH → CH₃COONa + C₂H₅OH`\n• **(d) Reaction with Sodium Carbonate:** Produces brisk effervescence of **CO₂** turning lime water milky:\n  `2CH₃COOH + Na₂CO₃ → 2CH₃COONa + H₂O + CO₂↑`\n• **(e) Glacial Acetic Acid:** Pure ethanoic acid freezes at ~290 K (17°C) during winter, appearing ice-like."
        )

        // Ch 10 (Space Missions) - 3M Orbits & 5M Satellite Launch Vehicles & Debris
        addQ(
            9, 3, 113,
            "[३ गुण - अवकाश मोहिमा] कृत्रिम उपग्रहांच्या कक्षांचे तीन प्रकार (HEO, MEO, LEO) उंची व मुख्य उपयोगांसह स्पष्ट करा.",
            "[3 अंक - अंतरिक्ष अभियान] कृत्रिम उपग्रहों की तीनों कक्षाओं (HEO, MEO, LEO) की ऊँचाई व मुख्य उपयोगों का वर्णन कीजिए।",
            "[3 Marks - Space Missions] Classify Artificial Satellite Orbits into High, Medium, and Low Earth Orbits (HEO, MEO, LEO) with altitude ranges and key applications.",
            "HEO (>35,780 km: भूस्थिर दूरसंचार/हवामान), MEO (2000–35,780 km: ध्रुवीय/नेव्हिगेशन GPS) आणि LEO (180–2000 km: आंतरराष्ट्रीय अंतराळ स्थानक व दुर्बिणी).",
            listOf(
                "LEO म्हणजे चंद्र ते मंगळ दरम्यानची कक्षा असून तेथे सर्व भूस्थिर दूरचित्रवाणी उपग्रह सोडतात.",
                "HEO ची उंची केवळ 100 km असते आणि त्यातील उपग्रह ९० मिनिटांत पृथ्वीप्रदक्षिणा पूर्ण करतात.",
                "सर्व कृत्रिम उपग्रह एकाच वेळी १० km उंचीवर स्थिर असतात."
            ),
            "**उपग्रह कक्षा बोर्ड उत्तर (३ गुण):**\n• **१) उच्च पृथ्वी कक्षा (HEO > 35,780 km):** विषुववृत्तावर ३५,७८० km उंचीवरील भूस्थिर (Geosynchronous) उपग्रहांचा आवर्तकाल २४ तास असल्याने ते पृथ्वीवरून स्थिर भासतात. उपयोग: दूरसंचार, टीव्ही प्रसारण, हवामानशास्त्र.\n• **२) मध्यम पृथ्वी कक्षा (MEO: 2,000 ते 35,780 km):** आवर्तकाल ~२ ते २४ तास; बहुतेक ध्रुवीय कक्षा किंवा GPS नेव्हिगेशन उपग्रहांसाठी वापर.\n• **३) निम्न पृथ्वी कक्षा (LEO: 180 ते 2,000 km):** आवर्तकाल ~९० मिनिटे. उपयोग: आंतरराष्ट्रीय अंतराळ स्थानक (ISS), हबल दुर्बीण व पृथ्वी निरीक्षणाची शास्त्रीय मोहीम.",
            "HEO (>35,780 km: भूतुल्यकालिक संचार/मौसम), MEO (2,000–35,780 km: GPS नेविगेशन) एवं LEO (180–2,000 km: ISS अंतरिक्ष स्टेशन व हबल दूरबीन)।",
            listOf(
                "LEO चंद्रमा से मंगल के बीच की कक्षा है जहाँ सभी भूतुल्यकालिक टीवी उपग्रह रखे जाते हैं।",
                "HEO की ऊँचाई केवल 100 km होती है और इसके उपग्रह 90 मिनट में एक चक्कर लगाते हैं।",
                "सभी कृत्रिम उपग्रह पृथ्वी की सतह से मात्र 10 km ऊपर एक स्थान पर लटके रहते हैं।"
            ),
            "**उपग्रह कक्षाएँ (3 अंक मॉडल उत्तर):**\n• **1) उच्च पृथ्वी कक्षा (HEO > 35,780 km):** भूतुल्यकालिक (24 घंटे परिक्रमण काल) — दूरसंचार, टीवी एवं मौसम विज्ञान।\n• **2) मध्यम पृथ्वी कक्षा (MEO: 2,000–35,780 km):** नेविगेशन (GPS) एवं ध्रुवीय निरीक्षण।\n• **3) निम्न पृथ्वी कक्षा (LEO: 180–2,000 km):** ~90 मिनट परिक्रमण काल — अंतर्राष्ट्रीय अंतरिक्ष स्टेशन (ISS), हबल दूरबीन एवं वैज्ञानिक प्रयोग।",
            "HEO (>35,780 km: geosynchronous telecom/weather), MEO (2,000–35,780 km: GPS navigation) & LEO (180–2,000 km: ISS & Hubble telescope).",
            listOf(
                "LEO spans between the Moon and Mars and carries all 24-hour geosynchronous television relays.",
                "HEO satellites orbit at merely 100 km altitude and finish each Earth revolution in 90 minutes.",
                "Every artificial satellite hovers stationary at 10 km altitude inside the lower troposphere."
            ),
            "**Artificial Satellite Orbits (3 Marks Board Answer):**\n• **1) High Earth Orbit (HEO > 35,780 km):** Period = 24 hrs (**Geosynchronous** above equator; appears stationary). Used in telecommunications, TV broadcasting, meteorology.\n• **2) Medium Earth Orbit (MEO: 2,000 to 35,780 km):** Period 2–24 hrs; used for Global Positioning System (GPS) navigation and polar survey satellites.\n• **3) Low Earth Orbit (LEO: 180 to 2,000 km):** Period ~90 minutes; houses International Space Station (ISS), Hubble Telescope, and Earth resource mapping satellites."
        )

        addQ(
            9, 2, 114,
            "[२ गुण - अवकाश कचरा व व्यवस्थापन] अवकाशातील कचरा (Space Debris) म्हणजे काय? त्याचे धोके व व्यवस्थापन का आवश्यक आहे?",
            "[2 अंक - अंतरिक्ष मलबा] अंतरिक्ष कचरा (Space Debris) क्या है? इसके खतरे तथा प्रबंधन की आवश्यकता स्पष्ट कीजिए।",
            "[2 Marks - Space Debris] What is Space Debris? State its hazards and why active space debris management is urgently needed.",
            "निकामी उपग्रह, रॉकेटचे सुटलेले टप्पे व धडकेतून तयार झालेले तुकडे म्हणजे अवकाशीय कचरा; अतिउच्च वेगामुळे ते कार्यरत उपग्रहांना धडकून मोठे नुकसान करू शकतात.",
            listOf(
                "अवकाशीय कचरा म्हणजे केवळ चंद्रावरील माती व उल्कापिंड, जे पृथ्वीच्या वातावरणात आपोआप नष्ट होत नाहीत.",
                "हा कचरा उपग्रहांच्या इंधनाचा वेग वाढवून अंतराळ प्रवास सोपा बनवतो.",
                "अवकाशीय कचऱ्यामुळे पृथ्वीवर समुद्री भरती-ओहोटी निर्माण होते."
            ),
            "**अवकाश कचरा बोर्ड उत्तर (२ गुण):**\n• **१) व्याख्या:** कार्यान्वित नसलेले उपग्रह, प्रक्षेपकांचे सुटे भाग व उपग्रहांच्या टकरीतून निर्माण झालेले अनंत तुकडे म्हणजे **अवकाशीय कचरा**.\n• **२) धोका:** हे तुकडे प्रतिसेकंद अनेक किलोमीटर वेगाने फिरत असल्याने कार्यरत उपग्रह किंवा अंतराळ स्थानकावर आदळून प्राणघातक व आर्थिक नुकसान करू शकतात.\n• **३) व्यवस्थापन:** नवीन उपग्रहांच्या मार्गात अडथळा टळावा म्हणून अंतराळ संस्था (ISRO/NASA) लेसर ट्रॅकिंग व डी-ऑर्बिट तंत्रज्ञान विकसित करत आहेत.",
            "निष्क्रिय उपग्रह, रॉकेट के अलग हुए चरण व टकराव से बने टुकड़े अंतरिक्ष कचरा हैं; अत्यधिक वेग के कारण ये सक्रिय उपग्रहों से टकराकर भारी क्षति कर सकते हैं।",
            listOf(
                "अंतरिक्ष कचरा केवल चंद्रमा की धूल और धूमकेतु की बर्फ है जो मानव-निर्मित वस्तुओं से अलग रहता है।",
                "यह मलबा उपग्रहों को अतिरिक्त ईंधन प्रदान कर उनकी अंतरिक्ष यात्रा को सुरक्षित बनाता है।",
                "अंतरिक्ष में घूमता यह कचरा पृथ्वी के महासागरों में दैनिक ज्वार-भाटा उत्पन्न करता है।"
            ),
            "**अंतरिक्ष कचरा (2 अंक):**\n• **1) परिभाषा:** निष्क्रिय उपग्रह, रॉकेट के अलग हुए भाग व टकराव से बने टुकड़े **अंतरिक्ष मलबा** कहलाते हैं।\n• **2) खतरा:** अत्यधिक वेग के कारण ये सक्रिय उपग्रहों व अंतरिक्ष यात्रियों के लिए गंभीर घातक संकट पैदा करते हैं, अतः इनका प्रबंधन अनिवार्य है।",
            "Defunct satellites, detached rocket stages & collision fragments orbiting at hyper-velocity threaten active spacecraft and astronauts, demanding tracking and de-orbiting.",
            listOf(
                "Space debris consists purely of natural lunar soil and distant asteroids posing zero collision risk.",
                "Floating fragments supply bonus propellant to boost the operational lifespan of active satellites.",
                "Orbital debris directly generates oceanic high and low tides across Earth's coastlines."
            ),
            "**Space Debris & Management (2 Marks):**\n• **1) Definition:** Non-functional satellites, detached rocket stages, and collision fragments orbiting Earth constitute **Space Debris**.\n• **2) Hazard & Need:** Moving at hyper-velocities (~7–8 km/s), even tiny fragments can puncture active satellites or crewed spacecraft; thus tracking and de-orbiting debris is vital."
        )

        // Add additional high-yield Ch 1..10 2M & 3M questions for rich chapter coverage
        addQ(
            0, 2, 115,
            "[२ गुण - वस्तुमान व वजन] 'वस्तुमान' (Mass) आणि 'वजन' (Weight) यांमधील चार प्रमुख फरक तक्त्याद्वारे स्पष्ट करा.",
            "[2 अंक - अंतर स्पष्ट करें] 'द्रव्यमान' (Mass) और 'भार' (Weight) के बीच चार प्रमुख अंतर लिखिए।",
            "[2 Marks - Distinguish Between] State four clear differences between Mass and Weight of a body.",
            "वस्तुमान ही द्रव्यसंचयाची अदिश राशी (SI एकक kg, सर्वत्र स्थिर), तर वजन ही पृथ्वीचे गुरुत्वीय बल दर्शवणारी सदिश राशी (SI एकक Newton, स्थानानुसार बदलते).",
            listOf(
                "वस्तुमान न्यूटनमध्ये मोजतात व ते चंद्रावर १/६ पट कमी होते, तर वजन किलोग्राममध्ये सर्वत्र स्थिर राहते.",
                "वस्तुमान सदिश राशी असून पृथ्वीच्या केंद्रावर ते शून्य असते.",
                "वजन आणि वस्तुमान या दोन्ही एकाच भौतिक राशी आहेत."
            ),
            "**वस्तुमान विरुद्ध वजन (२ गुण - ४ मुद्दे):**\n• १) **व्याख्या:** वस्तुमान = वस्तूतील द्रव्यसंचय; वजन = पृथ्वीने वस्तूवर लावलेले गुरुत्वीय बल (W = mg).\n• २) **राशी प्रकार:** वस्तुमान अदिश (Scalar) राशी; वजन सदिश (Vector) राशी.\n• ३) **SI एकक:** वस्तुमान = किलोग्रॅम (kg); वजन = न्यूटन (N).\n• ४) **स्थिरता:** वस्तुमान विश्वात सर्वत्र स्थिर असते; वजन g नुसार बदलते (पृथ्वीच्या केंद्रावर W = 0).",
            "द्रव्यमान पदार्थ की मात्रा (अदिश, SI इकाई kg, सर्वत्र नियत) है जबकि भार गुरुत्वीय बल W = mg (सदिश, SI इकाई Newton, स्थान व g के साथ बदलता) है।",
            listOf(
                "द्रव्यमान को न्यूटन में मापा जाता है तथा चंद्रमा पर यह 1/6 हो जाता है जबकि भार सदैव स्थिर रहता है।",
                "द्रव्यमान एक सदिश राशि है जिसका मान पृथ्वी के ठीक केंद्र पर शून्य हो जाता है।",
                "द्रव्यमान और भार पूर्णतः समान भौतिक राशियाँ हैं जिनके मात्रक व दिशा में कोई अंतर नहीं है।"
            ),
            "**द्रव्यमान बनाम भार (2 अंक - 4 बिंदु):**\n• 1) द्रव्यमान पदार्थ की मात्रा है; भार पृथ्वी का गुरुत्वाकर्षण बल (W = mg) है।\n• 2) द्रव्यमान अदिश राशि (kg) है; भार सदिश राशि (Newton) है।\n• 3) द्रव्यमान हर स्थान पर नियत रहता है; भार स्थान व g के साथ बदलता है।\n• 4) पृथ्वी के केंद्र पर द्रव्यमान अपरिवर्तित, पर भार शून्य हो जाता है।",
            "Mass is scalar amount of matter (kg, constant everywhere); Weight is gravitational vector force W = mg (Newton, varies with g and is zero at Earth's centre).",
            listOf(
                "Mass is measured in Newtons and drops to one-sixth on the Moon while Weight stays universally constant.",
                "Mass is a directional vector quantity that shrinks to zero at the geometric centre of the Earth.",
                "Mass and Weight represent identical physical quantities with the exact same SI unit and properties."
            ),
            "**Mass vs Weight (2 Marks - 4 Points):**\n• **1) Meaning:** Mass = amount of matter; Weight = gravitational force acting on it (W = mg).\n• **2) Quantity:** Mass is Scalar; Weight is Vector (directed towards Earth's centre).\n• **3) SI Unit:** Mass in **kilogram (kg)**; Weight in **Newton (N)**.\n• **4) Variation:** Mass is constant everywhere; Weight changes with g (becomes zero at Earth's centre)."
        )

        addQ(
            1, 2, 116,
            "[२ गुण - आवर्तसारणी] न्यूलँड्सच्या अष्टकांच्या नियमाच्या (Newlands' Law of Octaves) प्रमुख तीन मर्यादा स्पष्ट करा.",
            "[2 अंक - आवर्त सारणी] न्यूलैंड्स के अष्टक नियम (Law of Octaves) की प्रमुख तीन सीमाएँ (कमियाँ) लिखिए।",
            "[2 Marks - Periodic Classification] State three major limitations of Newlands' Law of Octaves.",
            "हा नियम केवळ कॅल्शियम (Ca) पर्यंतच लागू पडला, एकाच स्वराखाली Co-Ni असे दोन मूलद्रव्ये बसवली आणि नंतर शोधलेल्या निष्क्रिय वायूंना जागा नव्हती.",
            listOf(
                "न्यूलँड्सने अणुअंकाचा वापर करून सर्व ११८ मूलद्रव्यांचे अचूक वर्गीकरण केले होते.",
                "हा नियम केवळ निष्क्रिय वायू व हॅलोजनसाठीच सर्वप्रथम लागू झाला.",
                "न्यूलँड्सच्या सारणीत अणुवस्तुमानांक नेहमी उतरत्या क्रमाने मांडले होते."
            ),
            "**न्यूलँड्सच्या अष्टकांच्या मर्यादा (२ गुण):**\n• १) हा नियम केवळ **कॅल्शियम (Ca)** या हलक्या मूलद्रव्यापर्यंतच लागू पडला; जड मूलद्रव्यांत अष्टकाचा गुणधर्म जुळला नाही.\n• २) सर्व ज्ञात ५६ मूलद्रव्ये बसवण्यासाठी काही वेळा एकाच रकान्यात दोन मूलद्रव्ये (उदा. **Co व Ni**, Ce व La) ठेवली.\n• ३) भिन्न गुणधर्म असलेल्या मूलद्रव्यांना (उदा. Co-Ni ला Cl/Br सोबत) एकाच स्वराखाली ठेवले व नवीन मूलद्रव्यांसाठी मोकळ्या जागा ठेवल्या नाहीत.",
            "अष्टक नियम केवल कैल्शियम (Ca) तक लागू हुआ, कई खानों में दो तत्व (Co-Ni) साथ रखे गए तथा नए अक्रिय गैसों के लिए कोई रिक्त स्थान नहीं था।",
            listOf(
                "न्यूलैंड्स ने आधुनिक परमाणु क्रमांक के आधार पर सभी 118 तत्वों का त्रुटिरहित वर्गीकरण किया था।",
                "यह नियम मुख्य रूप से केवल निष्क्रिय गैसों तथा भारी रेडियोधर्मी तत्वों पर ही सफल रहा।",
                "न्यूलैंड्स की सारणी में सभी तत्व घटते हुए परमाणु द्रव्यमान के क्रम में सजाए गए थे।"
            ),
            "**न्यूलैंड्स अष्टक नियम की सीमाएँ (2 अंक):**\n• 1) यह नियम केवल **कैल्शियम (Ca)** तक ही लागू हो सका।\n• 2) कई खानों में दो-दो तत्व (जैसे Co-Ni) एक साथ रखने पड़े और असमान गुण वाले तत्व एक समूह में आ गए।\n• 3) बाद में खोजे गए नए तत्वों (जैसे अक्रिय गैसें) के लिए कोई रिक्त स्थान नहीं था।",
            "Applicable only up to Calcium (Ca); crammed two elements per slot (Co-Ni) & dissimilar elements together, leaving zero gaps for new Noble Gases.",
            listOf(
                "Newlands successfully classified all 118 modern elements strictly according to ascending atomic number.",
                "His octave law operated predominantly for heavy radioactive actinides and inert noble gases.",
                "Elements in Newlands' octaves were arranged in descending order of atomic mass."
            ),
            "**Limitations of Newlands' Octaves (2 Marks):**\n• 1) Valid only up to **Calcium (Ca)**; heavier elements did not obey the 8th-element repetition.\n• 2) Placed **two elements in a single slot** (e.g., Co & Ni; Ce & La) and grouped dissimilar elements together.\n• 3) Assumed only 56 elements existed in nature, leaving no room for newly discovered elements (like Noble Gases)."
        )

        addQ(
            3, 2, 117,
            "[शास्त्रीय कारणे द्या - २ गुण] विद्युत बल्बमध्ये कुंतल (Filament) बनवण्यासाठी 'टंगस्टन' धातूचा आणि वितळतारेसाठी (Fuse) कमी द्रवणांकाच्या संमिश्राचा वापर का करतात?",
            "[वैज्ञानिक कारण - 2 अंक] विद्युत बल्ब का तंतु (Filament) बनाने के लिए 'टंगस्टन' धातु का उपयोग क्यों किया जाता है?",
            "[Give Scientific Reason - 2 Marks] Why is Tungsten metal used to make the filament of an electric bulb, whereas low-melting alloy is used for a fuse wire?",
            "टंगस्टनचा द्रवणांक अत्यंत उच्च (~3422°C) असल्याने तो न वितळता तीव्र उष्णतेत प्रकाश देतो; उलट वितळतार जास्त धारेला लगेच वितळून परिपथ सुरक्षित करते.",
            listOf(
                "टंगस्टनचा द्रवणांक फक्त 100°C असल्याने तो विद्युत प्रवाहाने त्वरित वितळून परिपथ बंद करतो.",
                "तांबे आणि ॲल्युमिनियमपेक्षा टंगस्टन अतिशय स्वस्त व थंड धातू आहे.",
                "वितळतारेचा द्रवणांक टंगस्टनपेक्षा दहापट जास्त ठेवला जातो."
            ),
            "**शास्त्रीय कारण (२ गुण):**\n• १) बल्बमध्ये जूलच्या उष्णता नियमानुसार विद्युत धारेमुळे प्रचंड उष्णता निर्माण होते.\n• २) **टंगस्टन धातूचा द्रवणांक अत्यंत उच्च (~३४२२°C)** असल्याने तो न वितळता पांढराशुभ्र तप्त होऊन प्रकाश उत्सर्जित करतो.\n• ३) याउलट **वितळतार (Fuse)** लेड-टिन संमिश्राची असून तिचा द्रवणांक कमी असतो; त्यामुळे शॉर्ट-सर्किट झाल्यास ती तात्काळ वितळून उपकरणांचे रक्षण करते.",
            "टंगस्टन का उच्च गलनांक (~3422°C) उसे पिघले बिना तीव्र प्रकाश देने योग्य बनाता है; जबकि कम गलनांक वाली फ्यूज तार अति-धारा पर पिघलकर सुरक्षा करती है।",
            listOf(
                "टंगस्टन का गलनांक केवल 100°C होने से वह विद्युत धारा प्रवाहित होते ही तुरंत पिघल जाता है।",
                "ताँबे और एल्युमिनियम की तुलना में टंगस्टन अत्यंत सस्ता तथा धारा प्रवाहित करने पर ठंडा रहने वाला धातु है।",
                "फ्यूज तार का गलनांक हमेशा टंगस्टन तंतु से दस गुना अधिक रखा जाता है।"
            ),
            "**वैज्ञानिक कारण (2 अंक):**\n• 1) विद्युत धारा के ऊष्मीय प्रभाव से बल्ब का तंतु अत्यंत गर्म हो जाता है।\n• 2) **टंगस्टन का गलनांक अत्यंत उच्च (~3422°C)** होने से यह पिघले बिना तीव्र श्वेत प्रकाश देता है।\n• 3) इसके विपरीत **फ्यूज तार** कम गलनांक वाली मिश्रधातु की होती है ताकि अधिक धारा आने पर तुरंत पिघलकर परिपथ तोड़ दे।",
            "Tungsten's ultra-high melting point (~3422°C) lets it glow white-hot without melting; low-melting fuse alloy melts quickly during overloads to break the circuit.",
            listOf(
                "Tungsten melts around 100°C, causing the filament to snap immediately upon closing the switch.",
                "Tungsten remains completely cold during high current flow, preventing any thermal radiation inside bulbs.",
                "Fuse wires are engineered with a melting point ten times higher than a Tungsten bulb filament."
            ),
            "**Scientific Reason (2 Marks):**\n• 1) An electric bulb filament heats up intensely by Joule's heating effect (`H = I²Rt`).\n• 2) **Tungsten** has an extraordinarily high melting point (~3422°C), enabling it to glow white-hot and emit light without melting.\n• 3) Conversely, a **Fuse wire** uses a low-melting alloy so it melts immediately during overloads/short-circuits to protect appliances."
        )

        addQ(
            5, 2, 118,
            "[शास्त्रीय कारणे द्या - २ गुण] सूर्योदयाच्या आधी आणि सूर्यास्तानंतरही काही काळ सूर्य का दिसत राहतो, तसेच तारे लुकलुकताना का दिसतात?",
            "[वैज्ञानिक कारण - 2 अंक] सूर्योदय से थोड़ा पहले और सूर्यास्त के बाद भी सूर्य दिखाई देता है तथा तारे टिमटिमाते क्यों हैं?",
            "[Give Scientific Reason - 2 Marks] Why is the Sun visible slightly before actual sunrise and after sunset, and why do stars twinkle while planets do not?",
            "वातावरणाच्या थरांची घनता उंचीनुसार बदलत असल्याने होणाऱ्या 'वातावरणीय अपवर्तनामुळे' (Atmospheric Refraction) सूर्य आभासीरीत्या उंचावर दिसतो व ताऱ्यांची जागा बदलते.",
            listOf(
                "सूर्य व तारे स्वतःचा प्रकाश दर दोन सेकंदांनी बंद व सुरू करत असतात.",
                "पृथ्वीवर वातावरण नसल्यामुळे प्रकाशाचे पूर्ण आंतरिक परावर्तन होते.",
                "ग्रह ताऱ्यांपेक्षा कोट्यवधी किलोमीटर दूर असल्याने ते जास्त लुकलुकतात."
            ),
            "**शास्त्रीय कारण (२ गुण):**\n• १) पृथ्वीच्या वातावरणाची घनता व अपवर्तनांक पृथ्वीपृष्ठाजवळ सर्वाधिक असून उंचीनुसार कमी होतो.\n• २) क्षितिजाजवळून येणारे सूर्यकिरण वातावरणातून प्रवास करताना स्तंभिकेकडे झुकतात (वातावरणीय अपवर्तन), त्यामुळे सूर्य प्रत्यक्षात क्षितिजाखाली असतानाही आभासीरीत्या वर (~२ मिनिटे आधी व नंतर) दिसतो.\n• ३) तारे अत्यंत दूर व **बिंदूस्रोत** असल्याने हलत्या हवेमुळे त्यांची आभासी स्थिती व तीव्रता सतत बदलून ते लुकलुकतात; ग्रह जवळ असल्याने विस्तृत स्रोतामुळे लुकलुकत नाहीत.",
            "वायुमंडल का अपवर्तनांक ऊँचाई के साथ बदलने से 'वायुमंडलीय अपवर्तन' द्वारा सूर्य आभासी ऊँचा दिखता है व बिंदु-स्रोत तारों की तीव्रता बदलती रहती है।",
            listOf(
                "सूर्य और दूरस्थ तारे हर दो सेकंड में अपनी नाभिकीय चमक बंद और चालू करते रहते हैं।",
                "पृथ्वी के चारों ओर वायुमंडल न होने के कारण प्रकाश का पूर्ण आंतरिक परावर्तन होता है।",
                "ग्रह तारों से कहीं अधिक दूर होने के कारण बिंदुओं जैसे दिखते हैं और तीव्रता से टिमटिमाते हैं।"
            ),
            "**वैज्ञानिक कारण (2 अंक):**\n• 1) पृथ्वी के वायुमंडल का अपवर्तनांक ऊँचाई के साथ बदलता रहता है (**वायुमंडलीय अपवर्तन**)।\n• 2) क्षितिज से आने वाली सूर्य किरणें नीचे झुकने से सूर्योदय से ~2 मिनट पहले व सूर्यास्त के ~2 मिनट बाद तक आभासी सूर्य दिखता है।\n• 3) तारे बिंदु-स्रोत होने से हवा की हलचल से उनकी तीव्रता बदलती है (टिमटिमाना), जबकि ग्रह निकट व विस्तृत स्रोत होने से नहीं टिमटिमाते।",
            "Atmospheric refraction through varying air density shifts the apparent Sun higher near horizon and fluctuates light from distant point-source stars (unlike extended planets).",
            listOf(
                "Both the Sun and stars switch their thermonuclear light emission on and off every two seconds.",
                "Earth lacks an atmosphere, causing starlight to undergo total internal reflection in empty vacuum.",
                "Planets are vastly farther away than stars and therefore twinkle more intensely in night skies."
            ),
            "**Scientific Reason (2 Marks):**\n• 1) Earth's atmosphere has smoothly increasing refractive index towards the ground.\n• 2) Due to **Atmospheric Refraction**, rays from the Sun just below the horizon bend downward, creating an apparent higher image ~2 min before sunrise and after sunset.\n• 3) Stars act as distant **point sources** whose apparent brightness/position fluctuates rapidly with moving air (twinkling), whereas closer planets act as extended collections of point sources averaging out fluctuations."
        )

        addQ(
            6, 2, 119,
            "[२ गुण - मानवी डोळा] मानवी डोळ्यातील 'समायोजन शक्ती' (Power of Accommodation) आणि 'प्रेसबायोपिया' (वृद्धदृष्टिता) म्हणजे काय?",
            "[2 अंक - मानव नेत्र] मानव नेत्र की 'समंजन क्षमता' (Power of Accommodation) और 'जरा-दूरदृष्टिता' (Presbyopia) क्या है?",
            "[2 Marks - Human Eye] Define 'Power of Accommodation' of the human eye and explain Presbyopia with its corrective lens.",
            "रोमक स्नायूंद्वारे नेत्रभिंगाचे नाभीय अंतर आपोआप बदलण्याच्या क्षमतेला समायोजन शक्ती म्हणतात; वयानुसार ही क्षमता घटल्याने होणाऱ्या दोषास प्रेसबायोपिया म्हणतात (द्विनाभीय भिंग).",
            listOf(
                "केवळ बाहुलीचा रंग बदलण्याच्या क्षमतेला समायोजन शक्ती म्हणतात व प्रेसबायोपिया जन्मजात असतो.",
                "प्रेसबायोपियामध्ये बुबुळ पूर्णपणे काढून त्याऐवजी काचेचा गोळा बसवला जातो.",
                "रोमक स्नायू केवळ कानातील ध्वनी तरंग मोजण्याचे कार्य करतात."
            ),
            "**मानवी डोळा व प्रेसबायोपिया (२ गुण):**\n• **१) समायोजन शक्ती:** रोमक स्नायू (Ciliary Muscles) आकुंचन किंवा प्रसरण पावून नेत्रभिंगाची वक्रता व नाभीय अंतर आवश्यकतेनुसार बदलतात, ज्यामुळे जवळच्या व दूरच्या वस्तू स्पष्ट दिसतात.\n• **२) प्रेसबायोपिया:** वाढत्या वयानुसार रोमक स्नायू दुर्बल होऊन व भिंगाची लवचिकता कमी होऊन समायोजन शक्ती घटते.\n• **३) निवारण:** दोन्ही अंतराचे दोष एकत्र असल्यास **द्विनाभीय भिंगाचा (Bifocal Lens)** चष्मा वापरतात (वर अंतर्गोल, खाली बहिर्गोल).",
            "पक्ष्माभी पेशियों द्वारा नेत्र लेंस की फोकस दूरी बदलने की क्षमता 'समंजन क्षमता' है; आयु के साथ इसके घटने से 'जरा-दूरदृष्टिता' होती है (निवारण: द्विफोकसी लेंस)।",
            listOf(
                "आँख की पुतली का रंग बदलने की क्षमता को समंजन क्षमता कहते हैं और यह दोष जन्म से होता है।",
                "जरा-दूरदृष्टिता के उपचार में नेत्र लेंस निकालकर उसके स्थान पर साधारण समतल दर्पण लगाया जाता है।",
                "पक्ष्माभी पेशियाँ केवल कान के पर्दे में ध्वनि तरंगों की आवृत्ति मापने का कार्य करती हैं।"
            ),
            "**समंजन क्षमता एवं जरा-दूरदृष्टिता (2 अंक):**\n• **1) समंजन क्षमता:** पक्ष्माभी पेशियों (Ciliary muscles) द्वारा नेत्र लेंस की फोकस दूरी आवश्यकतानुसार बदलने की क्षमता।\n• **2) जरा-दूरदृष्टिता (Presbyopia):** वृद्धावस्था में पक्ष्माभी पेशियों के कमजोर होने से यह क्षमता घट जाती है। निवारण हेतु **द्विफोकसी लेंस (Bifocal)** उपयोग होता है।",
            "Eye lens ability (via ciliary muscles) to adjust focal length is Power of Accommodation; aging loss causes Presbyopia, corrected with Bifocal lenses.",
            listOf(
                "Changing iris pigment colour defines accommodation, and Presbyopia is strictly a congenital defect at birth.",
                "Presbyopia treatment requires surgically replacing the crystalline lens with a flat plane mirror.",
                "Ciliary muscles reside inside the middle ear strictly to amplify incoming acoustic sound waves."
            ),
            "**Power of Accommodation & Presbyopia (2 Marks):**\n• **1) Power of Accommodation:** The natural ability of the eye lens (via ciliary muscles) to adjust its focal length so near and distant objects focus sharply on the retina.\n• **2) Presbyopia:** Age-related weakening of ciliary muscles and reduced lens flexibility causing loss of accommodation; corrected using **Bifocal lenses** (upper concave, lower convex)."
        )

        addQ(
            9, 5, 120,
            "[दीर्घोत्तरी - ५ गुण] भारताची चांद्रयान व मंगळयान मोहीम तसेच उपग्रह प्रक्षेपकाची (PSLV/GSLV) टप्प्याटप्प्याने कार्यपद्धती का आवश्यक असते ते स्पष्ट करा.",
            "[दीर्घ उत्तरीय - 5 अंक] उपग्रह प्रक्षेपक (PSLV/GSLV) में बहु-चरणीय (Multi-stage) प्रणाली क्यों आवश्यक है? भारत के चंद्रयान व मंगलयान अभियानों का महत्व लिखिए।",
            "[5 Marks Long Answer] Why are Satellite Launch Vehicles (like ISRO's PSLV) multi-staged, and what milestones did India's Chandrayaan and Mangalyaan missions achieve?",
            "इंधन जळून रिकाम्या झालेल्या टाक्या मोकळ्या केल्यास प्रक्षेपकाचे वजन कमी होऊन वेग वाढतो (मुक्तीवेग >11.2 km/s); चांद्रयान-१ ने चंद्रावर पाणी शोधले तर मंगळयान पहिल्याच प्रयत्नात यशस्वी झाले.",
            listOf(
                "एकच मोठी टाकी वापरल्यास रॉकेट अधिक वेगाने उडते व ते १० मिनिटांत सूर्यावर पोहोचते.",
                "भारताच्या अवकाश मोहिमांमध्ये कधीही स्वदेशी उपग्रह प्रक्षेपकांचा वापर झालेला नाही.",
                "चांद्रयान मोहिमेचा उद्देश केवळ मंगळ ग्रहाचे तापमान मोजणे हा होता."
            ),
            "**अवकाश प्रक्षेपक व भारतीय मोहिमा (५ गुण बोर्ड उत्तर):**\n• **१) बहु-टप्पा प्रक्षेपक (Multi-stage Launcher):** उपग्रहाला पृथ्वीच्या गुरुत्वाकर्षणातून बाहेर काढण्यासाठी प्रचंड इंधनाची गरज असते, ज्यामुळे प्रक्षेपकाचे वजन खूप वाढते. इंधन संपलेली टाकी वेगळी (Detach) केल्याने उरलेल्या भागाचे वजन घटून वेग प्रचंड वाढतो व इंधन वाचते (उदा. PSLVचे ४ टप्पे).\n• **२) चांद्रयान मोहिमा (ISRO):** २००८ मधील चांद्रयान-१ ने चंद्रावर **पाण्याच्या अस्तित्वाचा (H₂O/OH)** ऐतिहासिक शोध लावला; चांद्रयान-३ ने दक्षिण ध्रुवावर यशस्वी सॉफ्ट लँडिंग केले.\n• **३) मंगळयान (MOM):** २०१३ मध्ये ISRO ने अत्यंत कमी खर्चात व **पहिल्याच प्रयत्नात** मंगळ ग्रहाच्या कक्षेत यान प्रस्थापित करून जागतिक विक्रम रचला.",
            "खाली ईंधन टंकियाँ अलग होने से रॉकेट का भार घटता व वेग बढ़ता है; चंद्रयान-1 ने चंद्रमा पर जल खोजा तथा मंगलयान प्रथम प्रयास में सफल हुआ।",
            listOf(
                "एक विशाल टंकी रखने से रॉकेट बिना वजन घटाए दस मिनट में सूर्य की सतह तक पहुँच जाता है।",
                "भारत के किसी भी चंद्र या मंगल अभियान में स्वदेशी प्रक्षेपण यानों का उपयोग नहीं किया गया है।",
                "चंद्रयान अभियान का एकमात्र उद्देश्य मंगल ग्रह के वायुमंडल का तापमान मापना था।"
            ),
            "**उपग्रह प्रक्षेपक एवं भारतीय अभियान (5 अंक):**\n• **1) बहु-चरणीय प्रक्षेपक:** ईंधन समाप्त होने पर खाली टंकियाँ अलग हो जाती हैं, जिससे द्रव्यमान घटता है और रॉकेट न्यूनतम ईंधन में पलायन वेग/कक्षीय वेग प्राप्त करता है।\n• **2) चंद्रयान-1 (2008):** विश्व को सर्वप्रथम चंद्रमा पर **जल** के प्रमाण दिए।\n• **3) मंगलयान (MOM):** भारत विश्व का पहला देश बना जिसने प्रथम प्रयास व न्यूनतम लागत में मंगल कक्षा में प्रवेश किया।",
            "Detaching empty fuel stages slashes dead weight so upper stages reach orbital/escape velocity efficiently; Chandrayaan-1 found lunar water & Mangalyaan succeeded on maiden attempt.",
            listOf(
                "A single permanent fuel tank allows rockets to accelerate faster and land on the Sun within ten minutes.",
                "ISRO has never built indigenous launch vehicles and relied exclusively on hired balloons for lunar orbits.",
                "Chandrayaan missions were designed solely to record surface temperatures inside Martian volcanoes."
            ),
            "**Multi-Stage Launch Vehicles & ISRO Milestones (5 Marks):**\n• **1) Need for Multi-stage Rockets (e.g., PSLV):** Fuel accounts for most of launch mass. Detaching empty fuel stages mid-flight slashes dead weight, allowing the upper payload stage to attain required orbital/escape velocity (**11.2 km/s**) efficiently.\n• **2) Chandrayaan Missions:** Chandrayaan-1 (2008) discovered **water molecules on the Moon**; Chandrayaan-3 achieved historic lunar south-pole soft landing.\n• **3) Mangalyaan (MOM, 2013):** India became the first nation to enter Mars orbit on its maiden attempt at record low cost."
        )

        // Ch 3: Chemical Reactions — 10 Parametric Balanced Equation & Reaction Type Questions
        data class ChemRxnCase(
            val eq: String,
            val typeM: String, val typeH: String, val typeE: String,
            val descM: String, val descH: String, val descE: String
        )
        val rxnCases = listOf(
            ChemRxnCase("2Mg + O₂ → 2MgO", "संयोग व उष्मादायी अभिक्रिया", "संयोजन व ऊष्माक्षेपी अभिक्रिया", "Combination & Exothermic Reaction",
                "दोन अभिकारकांपासून एकच मॅग्नेशियम ऑक्साईड उत्पाद तीव्र प्रकाशासह तयार होते.", "दो अभिकारकों से एकल उत्पाद MgO तीव्र प्रकाश के साथ बनता है।", "Two reactants combine to form a single Magnesium Oxide product releasing intense light & heat."),
            ChemRxnCase("CaCO₃ —(Δ)→ CaO + CO₂↑", "अपघटन (औष्णिक विघटन) व उष्माग्राही", "वियोजन (ऊष्मीय अपघटन) व ऊष्माशोषी", "Thermal Decomposition & Endothermic",
                "उष्णतेच्या साहाय्याने कॅल्शियम कार्बोनेटचे कळीचा चुना (CaO) व CO₂ मध्ये विघटन होते.", "ऊष्मा पाकर CaCO₃ का कली चूना (CaO) व CO₂ में अपघटन होता है।", "Calcium carbonate absorbs heat to break down into Calcium Oxide (quicklime) and CO₂ gas."),
            ChemRxnCase("Fe(s) + CuSO₄(aq) → FeSO₄(aq) + Cu(s)", "विस्थापन अभिक्रिया (Displacement)", "विस्थापन अभिक्रिया", "Single Displacement Reaction",
                "अधिक अभिक्रियाशील लोह कमी अभिक्रियाशील तांब्यास विस्थापित करून निळा रंग फिकट हिरवा करते.", "अधिक क्रियाशील लोहा कम क्रियाशील ताँबे को विस्थापित कर नीले घोल को हल्का हरा करता है।", "More reactive Iron displaces Copper from blue CuSO₄, turning solution pale green FeSO₄."),
            ChemRxnCase("AgNO₃(aq) + NaCl(aq) → AgCl↓ + NaNO₃(aq)", "दुहेरी विस्थापन व अवक्षेपण", "द्वि-विस्थापन व अवक्षेपण अभिक्रिया", "Double Displacement & Precipitation",
                "दोन्ही क्षारांतील आयनांची अदलाबदल होऊन पांढरा अविद्राव्य AgCl चा अवक्षेप तयार होतो.", "आयनों के परस्पर आदान-प्रदान से सफेद अघुलनशील AgCl अवक्षेप बनता है।", "Exchange of ions between reactants produces an insoluble white precipitate of Silver Chloride (AgCl)."),
            ChemRxnCase("Zn(s) + 2HCl(aq) → ZnCl₂(aq) + H₂↑", "विस्थापन व उष्मादायी अभिक्रिया", "विस्थापन व ऊष्माक्षेपी अभिक्रिया", "Displacement with Hydrogen Evolution",
                "जस्त सौम्य हायड्रोक्लोरिक आम्लातून हायड्रोजन वायू विस्थापित करते व पॉप ध्वनीने जळतो.", "जस्ता तनु HCl से हाइड्रोजन गैस विस्थापित करता है जो फट ध्वनि से जलती है।", "Zinc displaces Hydrogen gas from dilute HCl producing brisk effervescence that burns with a pop sound."),
            ChemRxnCase("2H₂O —(विद्युत/Electric)→ 2H₂↑ + O₂↑", "विद्युत अपघटन अभिक्रिया", "विद्युत अपघटन (वियोजन)", "Electrolytic Decomposition",
                "विद्युत प्रवाहामुळे पाण्याचे २:१ आकारमानाच्या प्रमाणात हायड्रोजन व ऑक्सिजनमध्ये अपघटन होते.", "विद्युत धारा से जल का 2:1 आयतन अनुपात में H₂ व O₂ में वियोजन होता है।", "Electric current decomposes acidulated water into Hydrogen and Oxygen gases in 2:1 volume ratio."),
            ChemRxnCase("BaCl₂(aq) + Na₂SO₄(aq) → BaSO₄↓ + 2NaCl(aq)", "दुहेरी विस्थापन व अवक्षेपण", "द्वि-विस्थापन व श्वेत अवक्षेपण", "Double Displacement Precipitation",
                "Ba²⁺ आणि SO₄²⁻ आयनांच्या संयोगाने बेरियम सल्फेटचा पांढरा अवक्षेप तळाशी जमा होतो.", "Ba²⁺ व SO₄²⁻ के संयोग से बेरियम सल्फेट का सफेद अवक्षेप बनता है।", "Barium ions react with Sulphate ions via ion exchange forming a dense white precipitate of BaSO₄."),
            ChemRxnCase("2KClO₃ —(Δ, MnO₂)→ 2KCl + 3O₂↑", "उत्प्रेरित औष्णिक अपघटन", "उत्प्रेरित ऊष्मीय वियोजन", "Catalyzed Thermal Decomposition",
                "मँगनीज डायऑक्साइड (MnO₂) उत्प्रेरक अभिक्रियेचा वेग वाढवून पोटॅशियम क्लोरेटचे अपघटन करतो.", "MnO₂ उत्प्रेरक की उपस्थिति में KClO₃ का KCl व O₂ में तीव्र अपघटन होता है।", "MnO₂ acts as a positive catalyst accelerating thermal breakdown of KClO₃ into KCl and Oxygen."),
            ChemRxnCase("NaOH(aq) + HCl(aq) → NaCl(aq) + H₂O(l)", "उदासिनीकरण (दुहेरी विस्थापन)", "उदासीनीकरण अभिक्रिया", "Neutralization Reaction",
                "प्रबळ आम्लारी व प्रबळ आम्ल संयोग पावून उदासीन क्षार (मीठ) आणि पाणी निर्माण करतात.", "प्रबल क्षार व प्रबल अम्ल परस्पर क्रिया कर लवण (NaCl) और जल बनाते हैं।", "Strong base NaOH and strong acid HCl react to yield neutral salt NaCl and water with heat release."),
            ChemRxnCase("2Pb(NO₃)₂ —(Δ)→ 2PbO + 4NO₂↑ + O₂↑", "औष्णिक अपघटन (तपकिरी धूर)", "ऊष्मीय वियोजन (भूरे धुएँ सहित)", "Thermal Decomposition with NO₂ fumes",
                "लेड नायट्रेट तापवल्यास पिवळा लेड ऑक्साईड व तपकिरी रंगाचे नायट्रोजन डायऑक्साइड वायू निघतात.", "लेड नाइट्रेट गर्म करने पर पीला PbO और लाल-भूरे रंग की NO₂ गैस निकलती है।", "Heating Lead Nitrate crystals produces yellow PbO residue and reddish-brown fumes of NO₂ gas.")
        )
        rxnCases.forEachIndexed { idx, r ->
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - रासायनिक अभिक्रिया] संतुलित समीकरण `${r.eq}` चा अचूक अभिक्रिया प्रकार ओळखा व रासायनिक बदलाचे कारण स्पष्ट करा."
                Medium.HINDI -> "[2 अंक - रासायनिक अभिक्रिया] संतुलित समीकरण `${r.eq}` की अभिक्रिया का सटीक प्रकार पहचानिए तथा उसका रासायनिक कारण स्पष्ट कीजिए।"
                Medium.ENGLISH -> "[2 Marks - Chemical Reactions] Identify the exact type of reaction represented by `${r.eq}` and explain the underlying chemical mechanism."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "ही **${r.typeM}** असून ${r.descM}",
                    "ही केवळ भौतिक अवस्थांतर प्रक्रिया असून यात कोणतेही रासायनिक बंध तुटत नाहीत किंवा तयार होत नाहीत.",
                    "या अभिक्रियेत अणूंचे रूपांतर होऊन नवीन मूलद्रव्ये अणुभट्टीप्रमाणे तयार होतात.",
                    "अभिक्रिया उलट दिशेने न होणारी केवळ प्रकाशसंश्लेषण प्रक्रिया आहे."
                )
                Medium.HINDI -> listOf(
                    "यह **${r.typeH}** है क्योंकि ${r.descH}",
                    "यह केवल भौतिक अवस्था परिवर्तन है जिसमें न तो पुराने रासायनिक बंध टूटते हैं न नए बनते हैं।",
                    "इस क्रिया में तत्वों के नाभिक बदलकर बिल्कुल नए परमाणु निर्मित होते हैं।",
                    "यह केवल हरे पौधों में होने वाली प्रकाश संश्लेषण प्रक्रिया है।"
                )
                Medium.ENGLISH -> listOf(
                    "This is a **${r.typeE}**: ${r.descE}",
                    "It is strictly a reversible physical change where no chemical bonds are broken or formed.",
                    "Atomic nuclei transmute to generate brand-new chemical elements not present in reactants.",
                    "It occurs strictly as biological photosynthesis inside plant chloroplasts."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**संपूर्ण बोर्ड उत्तर (२ गुण):**\n• **समीकरण:** `${r.eq}` (अभिकारक व उत्पाद अणू संतुलित).\n• **प्रकार:** **${r.typeM}**.\n• **स्पष्टीकरण:** ${r.descM}"
                Medium.HINDI -> "**संपूर्ण बोर्ड मॉडल उत्तर (2 अंक):**\n• **समीकरण:** `${r.eq}`।\n• **प्रकार:** **${r.typeH}**।\n• **व्याख्या:** ${r.descH}"
                Medium.ENGLISH -> "**Complete Board Model Answer (2 Marks):**\n• **Balanced Equation:** `${r.eq}` (obeys Law of Conservation of Mass).\n• **Reaction Type:** **${r.typeE}**.\n• **Mechanism & Observation:** ${r.descE}"
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 500 + idx * 7)
            list.add(buildBoardQ(medium, subj, ch(2), 2, q, opts, cIdx, cOpt, sol))
        }

        // Ch 5: Heat — 10 Parametric Calorimetry & Latent Heat Numericals (Q = m·c·ΔT & Q = m·L)
        data class HeatCase(val matM: String, val matH: String, val matE: String, val massG: Int, val cCal: Double, val dT: Int)
        val heatCases = listOf(
            HeatCase("पाणी (c = 1.0)", "जल (c = 1.0)", "Water (c = 1.0 cal/g°C)", 200, 1.0, 30),
            HeatCase("पाणी (c = 1.0)", "जल (c = 1.0)", "Water (c = 1.0 cal/g°C)", 500, 1.0, 40),
            HeatCase("तांबे (c = 0.1)", "ताँबा (c = 0.1)", "Copper (c = 0.1 cal/g°C)", 400, 0.1, 50),
            HeatCase("तांबे (c = 0.1)", "ताँबा (c = 0.1)", "Copper (c = 0.1 cal/g°C)", 250, 0.1, 80),
            HeatCase("ॲल्युमिनियम (c = 0.2)", "एल्युमिनियम (c = 0.2)", "Aluminium (c = 0.2 cal/g°C)", 300, 0.2, 50),
            HeatCase("ॲल्युमिनियम (c = 0.2)", "एल्युमिनियम (c = 0.2)", "Aluminium (c = 0.2 cal/g°C)", 500, 0.2, 30),
            HeatCase("चांदी (c = 0.05)", "चाँदी (c = 0.05)", "Silver (c = 0.05 cal/g°C)", 200, 0.05, 60),
            HeatCase("लोखंड (c = 0.11)", "लोहा (c = 0.11)", "Iron (c = 0.11 cal/g°C)", 500, 0.11, 20)
        )
        heatCases.forEachIndexed { idx, h ->
            val qCal = (h.massG * h.cCal * h.dT).toInt()
            val qKcal = String.format("%.2f", qCal / 1000.0)
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - उष्णता गणना] ${h.massG} ग्रॅम ${h.matM} चे तापमान ${h.dT}°C ने वाढवण्यासाठी किती उष्णता ऊर्जा (कॅलरी व किलोकॅलरीमध्ये) लागेल?"
                Medium.HINDI -> "[2 अंक - ऊष्मा आंकिक] ${h.massG} g ${h.matH} का तापमान ${h.dT}°C बढ़ाने हेतु आवश्यक ऊष्मा की मात्रा (cal तथा kcal में) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks - Heat Numerical] Calculate the heat energy (in cal and kcal) required to raise the temperature of ${h.massG} g of ${h.matE} by ${h.dT}°C."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "उष्णता विनिमय सूत्र Q = m × c × ΔT वापरून Q = $qCal cal म्हणजेच $qKcal kcal उष्णता लागते.",
                    "विशिष्ट उष्माधारकता c दुर्लक्षून Q = m × ΔT = ${h.massG * h.dT} cal असे चुकीचे उत्तर काढले जाते.",
                    "वस्तुमान व तापमान यांची बेरीज करून Q = ${h.massG + h.dT} cal इतकी उष्णता मोजली जाते.",
                    "तापमानातील बदलाने भागल्यामुळे Q = ${h.massG / h.dT} cal मिळते."
                )
                Medium.HINDI -> listOf(
                    "सूत्र Q = m × c × ΔT लगाने पर आवश्यक ऊष्मा Q = $qCal cal अर्थात $qKcal kcal प्राप्त होती है।",
                    "विशिष्ट ऊष्मा धारिता c की उपेक्षा करने पर गलत उत्तर ${h.massG * h.dT} cal आता है।",
                    "द्रव्यमान और ताप को जोड़ने से ऊष्मा ${h.massG + h.dT} cal मिलती है।",
                    "ताप परिवर्तन से भाग देने पर ऊष्मा घटकर ${h.massG / h.dT} cal प्राप्त होती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Using Q = m × c × ΔT gives Q = $qCal cal = $qKcal kcal of absorbed heat energy.",
                    "Omitting specific heat capacity c erroneously yields Q = m·ΔT = ${h.massG * h.dT} cal.",
                    "Adding mass and temperature difference yields an incorrect dimension of ${h.massG + h.dT} cal.",
                    "Dividing mass by ΔT produces Q = ${h.massG / h.dT} cal."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** वस्तुमान m = ${h.massG} g, विशिष्ट उष्माधारकता c = ${h.cCal} cal/g°C, तापमान फरक ΔT = ${h.dT}°C.\n\n**सूत्र:** शोषलेली उष्णता **Q = m × c × ΔT**\n\n**गणना:** Q = ${h.massG} × ${h.cCal} × ${h.dT} = **$qCal cal** = **$qKcal kcal**."
                Medium.HINDI -> "**दिया गया:** m = ${h.massG} g, c = ${h.cCal} cal/g°C, ΔT = ${h.dT}°C।\n\n**सूत्र:** **Q = m × c × ΔT**\n\n**गणना:** Q = ${h.massG} × ${h.cCal} × ${h.dT} = **$qCal cal** = **$qKcal kcal**।"
                Medium.ENGLISH -> "**Given:** Mass m = ${h.massG} g, Specific heat c = ${h.cCal} cal/g°C, ΔT = ${h.dT}°C.\n\n**Formula:** Heat Energy **Q = m × c × ΔT**\n\n**Calculation:** Q = ${h.massG} × ${h.cCal} × ${h.dT} = **$qCal cal** = **$qKcal kcal**."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 600 + idx * 11)
            list.add(buildBoardQ(medium, subj, ch(4), 2, q, opts, cIdx, cOpt, sol))
        }

        val latentCases = listOf(100, 250)
        latentCases.forEachIndexed { idx, iceMass ->
            val qMelt = iceMass * 80
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण - अप्रकट उष्मा] 0°C तापमानाच्या $iceMass g बर्फाचे पूर्णपणे 0°C तापमानाच्या पाण्यात रूपांतर करण्यासाठी किती उष्णता लागेल? (वितळणाचा विशिष्ट अप्रकट उष्मा L = 80 cal/g). तापमान स्थिर का राहते?"
                Medium.HINDI -> "[3 अंक - गुप्त ऊष्मा] 0°C के $iceMass g बर्फ को 0°C के जल में पूर्णतः पिघलाने हेतु कितनी ऊष्मा लगेगी (L = 80 cal/g)? अवस्था परिवर्तन में ताप स्थिर क्यों रहता है?"
                Medium.ENGLISH -> "[3 Marks - Latent Heat] Calculate the heat needed to melt $iceMass g of ice at 0°C completely into water at 0°C (L_melt = 80 cal/g), and explain why temperature remains constant."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "Q = m·L = $qMelt cal ($qMelt / 1000 kcal); दिलेली उष्णता केवळ रेणूंमधील आकर्षण बंध तोडून अवस्था बदलण्यासाठी वापरली जाते म्हणून तापमान 0°C स्थिर राहते.",
                    "Q = ${iceMass * 540} cal असून बर्फ वितळताना तापमान तात्काळ 100°C पर्यंत वाढत जाते.",
                    "0°C ला अवस्था बदल होत असल्याने कोणत्याही उष्णतेची गरज नसते (Q = 0 cal).",
                    "बर्फ वितळताना सर्व उष्णता उष्णतामापीत साठवली जाते व रेणूंमधील बंध अधिक घट्ट होतात."
                )
                Medium.HINDI -> listOf(
                    "Q = m·L = $qMelt cal; संपूर्ण ऊष्मा कणों के आकर्षण बल को तोड़कर अवस्था बदलने में खर्च होती है जिससे ताप 0°C नियत रहता है।",
                    "Q = ${iceMass * 540} cal और पिघलते समय ताप तुरंत 100°C तक बढ़ जाता है।",
                    "समान ताप 0°C रहने के कारण किसी गुप्त ऊष्मा की आवश्यकता नहीं होती (Q = 0 cal)।",
                    "यह ऊष्मा अणुओं के मध्य बंधों को और मजबूत बनाने में व्यय होती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Q = m·L = $qMelt cal; all absorbed heat breaks intermolecular bonds to change state from solid to liquid without raising kinetic energy, keeping temperature constant at 0°C.",
                    "Using steam latent heat gives ${iceMass * 540} cal while water temperature immediately jumps to 100°C.",
                    "Because initial and final temperatures are both 0°C, Q = m·c·0 = 0 cal is needed.",
                    "Absorbed heat strengthens crystal bonds inside ice rather than melting it."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** m = $iceMass g, बर्फाचा विशिष्ट अप्रकट उष्मा L = 80 cal/g.\n\n**सूत्र व गणना:** Q = m × L = $iceMass × 80 = **$qMelt cal** (${qMelt / 1000.0} kcal).\n\n**शास्त्रीय स्पष्टीकरण:** संपूर्ण उष्णता बर्फाच्या रेणूंमधील आंतररेण्वीय बंध शिथिल करून अवस्थांतर (घन → द्रव) घडवण्यासाठी खर्च होते; गतिज ऊर्जा न वाढल्याने तापमान 0°C वर स्थिर राहते."
                Medium.HINDI -> "**दिया गया:** m = $iceMass g, गलन की गुप्त ऊष्मा L = 80 cal/g।\n\n**गणना:** Q = m × L = $iceMass × 80 = **$qMelt cal** (${qMelt / 1000.0} kcal)।\n\n**कारण:** यह ऊष्मा अणुओं के बीच के आकर्षण बल को कम करके अवस्था परिवर्तन (ठोस → द्रव) करती है, इसलिए ताप 0°C स्थिर रहता है।"
                Medium.ENGLISH -> "**Given:** m = $iceMass g, Specific latent heat of fusion L = 80 cal/g.\n\n**Formula & Calculation:** Q = m × L = $iceMass × 80 = **$qMelt cal** (${qMelt / 1000.0} kcal).\n\n**Reason for Constant Temperature:** All supplied energy goes exclusively into weakening intermolecular forces during solid-to-liquid phase transition rather than increasing molecular kinetic energy."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 650 + idx * 5)
            list.add(buildBoardQ(medium, subj, ch(4), 3, q, opts, cIdx, cOpt, sol))
        }

        // Ch 6: Refraction of Light — 8 Refractive Index Numericals (v = c / n)
        val nCases = listOf(
            Triple("काच (Glass)", "काँच (Glass)", 1.50),
            Triple("पाणी (Water)", "जल (Water)", 1.33),
            Triple("हिरा (Diamond)", "हीरा (Diamond)", 2.40),
            Triple("माणिक (Ruby)", "माणिक्य (Ruby)", 1.75),
            Triple("अल्कोहोल (Alcohol)", "अल्कोहल (Alcohol)", 1.36),
            Triple("फ्लिंट काच (Flint Glass)", "फ्लिंट काँच", 1.60),
            Triple("बर्फ (Ice)", "बर्फ (Ice)", 1.31),
            Triple("बेंझीन (Benzene)", "बेंजीन (Benzene)", 1.50 + 0.02)
        )
        nCases.forEachIndexed { idx, (medM, medH, nVal) ->
            val medE = when (idx) {
                0 -> "Crown Glass"; 1 -> "Water"; 2 -> "Diamond"; 3 -> "Ruby"; 4 -> "Alcohol"; 5 -> "Flint Glass"; 6 -> "Ice"; else -> "Dense Glass"
            }
            val vSci = String.format("%.2f", 3.0 / nVal)
            val wrongMult = String.format("%.2f", 3.0 * nVal)
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण - अपवर्तन संख्यात्मक] $medM चा निरपेक्ष अपवर्तनांक n = $nVal आहे (निर्वातातील प्रकाश वेग c = 3 × 10⁸ m/s). त्या माध्यमातील प्रकाशाचा वेग काढा."
                Medium.HINDI -> "[2 अंक - अपवर्तन आंकिक] यदि $medH का निरपेक्ष अपवर्तनांक n = $nVal तथा निर्वात में प्रकाश की चाल c = 3 × 10⁸ m/s है, तो इस माध्यम में प्रकाश का वेग ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks - Refraction Numerical] If the absolute refractive index of $medE is n = $nVal (speed of light in vacuum c = 3 × 10⁸ m/s), find the velocity of light in $medE."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "सूत्र n = c / v वरून v = (3 × 10⁸) / $nVal ≈ $vSci × 10⁸ m/s (घन माध्यमात प्रकाश मंदावतो).",
                    "गुणाकार v = c × n केल्याने निर्वातापेक्षा जास्त म्हणजे $wrongMult × 10⁸ m/s वेग मिळतो.",
                    "प्रकाशाचा वेग सर्व माध्यमांत ३ × १०⁸ m/s इतकाच स्थिर राहतो, तो बदलत नाही.",
                    "अपवर्तनांक n म्हणजे थेट प्रकाशाचा वेग मानून उत्तर $nVal × 10⁸ m/s दिले जाते."
                )
                Medium.HINDI -> listOf(
                    "सूत्र n = c / v से v = (3 × 10⁸) / $nVal ≈ $vSci × 10⁸ m/s प्राप्त होता है (माध्यम सघन होने से चाल घटती है)।",
                    "v = c × n का गलत सूत्र लगाने से चाल निर्वात से अधिक ($wrongMult × 10⁸ m/s) मिलती है।",
                    "प्रकाश की चाल सभी पारदर्शी माध्यमों में सदैव 3 × 10⁸ m/s नियत रहती है।",
                    "अपवर्तनांक को ही चाल मानकर गलत उत्तर $nVal × 10⁸ m/s लिखा जाता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Using n = c / v yields v = (3 × 10⁸) / $nVal ≈ $vSci × 10⁸ m/s (light slows down in denser medium).",
                    "Multiplying v = c × n erroneously exceeds speed limit c giving $wrongMult × 10⁸ m/s.",
                    "Speed of light remains strictly 3 × 10⁸ m/s inside every transparent optical medium.",
                    "Equating v directly to n gives an unphysical speed of $nVal × 10⁸ m/s."
                )
            }
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:** निरपेक्ष अपवर्तनांक n = $nVal, निर्वातातील प्रकाश वेग c = 3 × 10⁸ m/s.\n\n**सूत्र:** n = c / v ⇒ **v = c / n**\n\n**गणना:** v = (3 × 10⁸) / $nVal ≈ **$vSci × 10⁸ m/s**."
                Medium.HINDI -> "**दिया गया:** n = $nVal, c = 3 × 10⁸ m/s।\n\n**सूत्र:** n = c / v ⇒ **v = c / n**\n\n**गणना:** v = (3 × 10⁸) / $nVal ≈ **$vSci × 10⁸ m/s**।"
                Medium.ENGLISH -> "**Given:** Absolute refractive index n = $nVal, c = 3 × 10⁸ m/s.\n\n**Formula:** n = c / v ⇒ **v = c / n**\n\n**Calculation:** v = (3 × 10⁸) / $nVal ≈ **$vSci × 10⁸ m/s**."
            }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 700 + idx * 13)
            list.add(buildBoardQ(medium, subj, ch(5), 2, q, opts, cIdx, cOpt, sol))
        }

        // Ch 8: Metallurgy — 6 Ore Concentration & Extraction Process Questions (3M each)
        data class MetCase(val titleM: String, val titleH: String, val titleE: String, val ansM: String, val ansH: String, val ansE: String, val solM: String, val solH: String, val solE: String)
        val metCases = listOf(
            MetCase("सल्फाइड धातुके व फेन तरण पद्धत (Froth Floatation)", "सल्फाइड अयस्क एवं झाग प्लवन विधि", "Sulphide Ores & Froth Floatation Method",
                "जलस्नेही मृदा अशुद्धी पाण्यात बुडते तर जलविरोधी सल्फाइड धातुक पाईन तेलाच्या फेसासोबत वर तरंगते (उदा. झिंक ब्लेंड ZnS, कॉपर पायराईट).",
                "जलरागी अशुद्धियाँ नीचे बैठती हैं तथा जलविरागी सल्फाइड अयस्क पाइन तेल के झाग के साथ तैरता है (जैसे ZnS)।",
                "Hydrophobic metal sulphide ore wets with pine oil and floats in air-agitated froth while hydrophilic gangue wets with water and sinks.",
                "**फेन तरण पद्धत (३ गुण):**\n• १) तत्त्व: धातुक कणांचे जलविरोधी व तेलस्नेही गुणधर्म vs अशुद्धीचे जलस्नेही गुणधर्म.\n• २) प्रक्रिया: बारीक चूर्ण पाण्यात व पाईन तेलात मिसळून हवेचे बुडबुडे सोडतात.\n• ३) निष्कर्ष: सल्फाइड धातुक (ZnS, CuFeS₂) फेसासोबत वरून वेगळे काढतात.",
                "**झाग प्लवन विधि (3 अंक):**\n• 1) सिद्धांत: सल्फाइड अयस्क तेल-स्नेही (जलविरोधी) व गैंग जल-स्नेही होता है।\n• 2) विधि: पाइन तेल व जल में हवा प्रवाहित करने पर सल्फाइड अयस्क झाग के साथ तैरकर अलग होता है।",
                "**Froth Floatation Method (3 Marks):**\n• **1) Principle:** Differential wetting — sulphide ores wet preferentially with pine oil (hydrophobic); gangue wets with water (hydrophilic).\n• **2) Process:** Compressed air agitates water + pine oil + crushed ore tank; ore rises with froth and is skimmed off (e.g., ZnS, CuFeS₂)."),
            MetCase("बायरची पद्धत (Bayer's Process) — बॉक्साईट शुद्धीकरण", "बायार विधि — बॉक्साइट शोधन", "Bayer's Process — Alumina Concentration",
                "बॉक्साईट (Al₂O₃·2H₂O) उभयधर्मी असल्याने NaOH मध्ये विरघळून सोडियम ॲल्युमिनेट बनते, तर लोह-सिलिका अशुद्धी अविद्राव्य राहून गाळली जाते.",
                "उभयधर्मी बॉक्साइट NaOH में घुलकर सोडियम एल्युमिनेट बनाता है, जबकि Fe₂O₃ व सिलिका अशुद्धियाँ अविलेय रहकर छन जाती हैं।",
                "Amphoteric Al₂O₃ dissolves in hot NaOH forming soluble Sodium Aluminate while Fe₂O₃/SiO₂ gangue stays insoluble and is filtered out.",
                "**बायरची पद्धत (३ गुण):**\n• १) निश्छालन (Leaching): दळलेले बॉक्साईट जलीय NaOH मध्ये १४०°C–१५०°C तापवून `NaAlO₂` तयार करतात.\n• २) गाळण: अविद्राव्य लोह ऑक्साईड अशुद्धी वेगळी करतात.\n• ३) अवक्षेपण व निस्तापन: `Al(OH)₃` चे अवक्षेपण करून १०००°C तापवल्यास शुद्ध ॲल्युमिना (`Al₂O₃`) मिळते.",
                "**बायार विधि (3 अंक):**\n• 1) बॉक्साइट को NaOH में पचाकर घुलनशील सोडियम एल्युमिनेट (`NaAlO₂`) बनाते हैं।\n• 2) अशुद्धियाँ छानकर `Al(OH)₃` का अवक्षेप लेते हैं व 1000°C पर शुद्ध `Al₂O₃` प्राप्त करते हैं।",
                "**Bayer's Process (3 Marks):**\n• **1) Digestion:** Digested in hot conc. NaOH at 140–150°C (`Al₂O₃·2H₂O + 2NaOH → 2NaAlO₂ + 3H₂O`).\n• **2) Dilution & Precipitation:** Diluting precipitates `Al(OH)₃` while ferric oxide impurities are filtered out.\n• **3) Calcination:** Heating `Al(OH)₃` at 1000°C yields pure anhydrous **Alumina (Al₂O₃)**."),
            MetCase("भाजणे (Roasting) आणि निस्तापन (Calcination)", "भर्जन (Roasting) एवं निस्तापन (Calcination)", "Roasting vs Calcination in Extraction",
                "भाजणे म्हणजे सल्फाइड धातुक भरपूर हवेत तापवून ऑक्साईड बनवणे (`2ZnS+3O₂→2ZnO+2SO₂`), तर निस्तापन म्हणजे कार्बोनेट धातुक मर्यादित हवेत तापवणे (`ZnCO₃→ZnO+CO₂`).",
                "भर्जन में सल्फाइड अयस्क को अधिक वायु में गर्म करते हैं, जबकि निस्तापन में कार्बोनेट अयस्क को सीमित वायु में गर्म करके ऑक्साइड बनाते हैं।",
                "Roasting heats sulphide ores strongly in excess air (`2ZnS+3O₂→2ZnO+2SO₂`), whereas Calcination heats carbonate ores in limited/no air (`ZnCO₃→ZnO+CO₂`).",
                "**भाजणे विरुद्ध निस्तापन (३ गुण):**\n• १) भाजणे: सल्फाइड धातुकांसाठी (ZnS) भरपूर ऑक्सिजन पुरवठा व SO₂ वायू बाहेर पडतो.\n• २) निस्तापन: कार्बोनेट धातुकांसाठी (ZnCO₃) मर्यादित हवा व CO₂ वायू बाहेर पडतो.",
                "**भर्जन बनाम निस्तापन (3 अंक):**\n• 1) भर्जन: सल्फाइड अयस्क, अधिक वायु, SO₂ निष्कासन।\n• 2) निस्तापन: कार्बोनेट अयस्क, सीमित वायु, CO₂ निष्कासन।",
                "**Roasting vs Calcination (3 Marks):**\n• **Roasting:** Applied to **sulphide ores** in **excess air** (`2ZnS + 3O₂ → 2ZnO + 2SO₂↑`).\n• **Calcination:** Applied to **carbonate ores** in **limited air** (`ZnCO₃ → ZnO + CO₂↑`). Both convert ores into easily reducible oxides."),
            MetCase("थर्मिट अभिक्रिया (Thermit Welding)", "थर्मिट अभिक्रिया (रेल वेल्डिंग)", "Thermit Reaction (Aluminothermic Reduction)",
                "अत्यंत उष्मादायी अभिक्रियेत ॲल्युमिनियम आयर्न ऑक्साईडचे क्षपण करते (`Fe₂O₃ + 2Al → 2Fe + Al₂O₃ + उष्णता`) ज्यामुळे वितळलेले लोह रेल्वे रुळ जोडते.",
                "अत्यधिक ऊष्माक्षेपी अभिक्रिया में Al द्वारा Fe₂O₃ का अपचयन होकर पिघला लोहा प्राप्त होता है, जो टूटी रेल पटरियाँ जोड़ने में प्रयुक्त होता है।",
                "Al acts as a strong reducing agent displacing Iron from `Fe₂O₃ + 2Al → 2Fe(molten) + Al₂O₃ + Heat`, used to weld cracked railway tracks.",
                "**थर्मिट वेल्डिंग (३ गुण):**\n• १) अभिक्रिया: `Fe₂O₃ + 2Al → 2Fe + Al₂O₃ + प्रचंड उष्णता`.\n• २) तत्त्व: अधिक अभिक्रियाशील Al धातू लोहास विस्थापित करते व प्रचंड उष्णतेने लोह द्रवरूप मिळते.\n• ३) उपयोग: तुटलेले रेल्वे रुळ किंवा अवजड यंत्रभाग जोडणे.",
                "**थर्मिट अभिक्रिया (3 अंक):**\n• 1) `Fe₂O₃ + 2Al → 2Fe + Al₂O₃ + ऊष्मा`।\n• 2) प्राप्त द्रवित लोहा रेल पटरियों की दरारें भरने (वेल्डिंग) के काम आता है।",
                "**Thermit Process (3 Marks):**\n• **Equation:** `Fe₂O₃(s) + 2Al(s) → 2Fe(l) + Al₂O₃(s) + Large Heat`.\n• **Application:** Highly exothermic displacement produces molten Iron directly at the crack site to weld broken railway tracks and heavy machinery."),
            MetCase("चुंबकीय विलगीकरण पद्धत (Magnetic Separation)", "चुंबकीय पृथक्करण विधि", "Magnetic Separation of Cassiterite Ore",
                "कॅसिटेराईट धातुकात अचुंबकीय स्टॅनिक ऑक्साईड (SnO₂) कंटेनरमध्ये पलीकडे पडते तर चुंबकीय फेरस टंगस्टेट (FeWO₄) रोलरखाली जवळच गोळा होते.",
                "कैसेटेराइट अयस्क में अचुंबकीय SnO₂ दूर गिरता है जबकि चुंबकीय FeWO₄ अशुद्धि चुंबकीय रोलर के ठीक नीचे अलग एकत्र होती है।",
                "In Cassiterite ore, magnetic `FeWO₄` impurities drop close beneath the magnetic roller while non-magnetic `SnO₂` ore flies off into a separate collector.",
                "**चुंबकीय विलगीकरण (३ गुण):**\n• १) रचना: अचुंबकीय व चुंबकीय अशा दोन रोलरवरून फिरणारा चामड्याचा पट्टा.\n• २) कॅसिटेराईट विभाजन: अचुंबकीय **SnO₂** दूरच्या भांड्यात व चुंबकीय **FeWO₄** अशुद्धी रोलरजवळ वेगळी होते.",
                "**चुंबकीय पृथक्करण (3 अंक):**\n• पट्टे से गिरने पर अचुंबकीय टिन ऑक्साइड (`SnO₂`) दूर व चुंबकीय `FeWO₄` पास गिरकर अलग हो जाते हैं।",
                "**Magnetic Separation (3 Marks):**\n• Crushed Cassiterite drops from a conveyor belt moving over a magnetic roller.\n• **Magnetic fraction (`FeWO₄`)** clings momentarily and drops near the roller; **Non-magnetic ore (`SnO₂`)** falls farther away cleanly."),
            MetCase("उच्च अभिक्रियाशील धातूंचे निष्कर्षण (Na, K, Ca, Mg)", "अति क्रियाशील धातुओं (Na, K, Mg) का निष्कर्षण", "Extraction of Highly Reactive Metals (NaCl Electrolysis)",
                "सोडियम-पोटॅशियमची ऑक्सिजनशी तीव्र आसक्ती असल्याने कार्बनने त्यांचे क्षपण होत नाही; म्हणून वितळलेल्या NaCl चे विद्युत अपघटन करून Na ऋणाग्रावर मिळवतात.",
                "Na, Mg की ऑक्सीजन से अत्यधिक बंधुता होने से कार्बन से अपचयन असंभव है; अतः गलित NaCl के विद्युत अपघटन से कैथोड पर Na प्राप्त होता है।",
                "Because Na/Mg/Ca have stronger affinity for Oxygen than Carbon, they are extracted by electrolytic reduction of molten chlorides (Cathode: `Na⁺ + e⁻ → Na`).",
                "**उच्च अभिक्रियाशील धातू निष्कर्षण (३ गुण):**\n• १) कारण: या धातू कार्बनपेक्षा जास्त अभिक्रियाशील असल्याने कोळशाने क्षपण होत नाही.\n• २) विद्युत अपघटन: वितळलेल्या NaCl मध्ये ऋणाग्रावर `2Na⁺ + 2e⁻ → 2Na` व धनाग्रावर `2Cl⁻ → Cl₂ + 2e⁻`.",
                "**उच्च क्रियाशील धातु निष्कर्षण (3 अंक):**\n• कार्बन से अपचयन असंभव होने के कारण गलित NaCl का विद्युत अपघटन करते हैं (कैथोड पर Na, एनोड पर Cl₂)।",
                "**Electrolytic Reduction of Reactive Metals (3 Marks):**\n• Carbon cannot reduce oxides of Na, K, Ca, Mg. Molten NaCl is electrolyzed: **Cathode:** `Na⁺ + e⁻ → Na` (metal); **Anode:** `2Cl⁻ → Cl₂↑ + 2e⁻`.")
        )
        metCases.forEachIndexed { idx, m ->
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण - धातुविज्ञान] ${m.titleM} सविस्तर तत्त्व, प्रक्रिया व रासायनिक समीकरणासह स्पष्ट करा."
                Medium.HINDI -> "[3 अंक - धातुविज्ञान] ${m.titleH} का सिद्धांत, विधि एवं समीकरण सहित वर्णन कीजिए।"
                Medium.ENGLISH -> "[3 Marks - Metallurgy] Explain ${m.titleE}, stating its scientific principle, industrial process, and chemical behavior."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    m.ansM,
                    "या प्रक्रियेत कोणत्याही उष्णता, रसायने किंवा विद्युत प्रवाहाशिवाय केवळ साध्या चाळणीने सर्व धातू वेगळे होतात.",
                    "अशुद्धी धातूत अधिक घट्ट विरघळवण्यासाठी धातुकाला सायट्रिक आम्लात उकळले जाते.",
                    "या पद्धतीचा उपयोग केवळ अधातू क्लोरीन वायू तयार करण्यासाठी केला जातो."
                )
                Medium.HINDI -> listOf(
                    m.ansH,
                    "इस प्रक्रिया में बिना किसी ऊष्मा, रसायन या विद्युत के केवल छलनी से धातु अलग हो जाती है।",
                    "अयस्क की अशुद्धियाँ गलाने हेतु उसे शीतल जल में भिगोकर जमाया जाता है।",
                    "यह विधि केवल प्लास्टिक और काँच निर्माण में प्रयुक्त होती है।"
                )
                Medium.ENGLISH -> listOf(
                    m.ansE,
                    "All metal extraction occurs passively by sieving crushed rocks without heat, chemicals, or electricity.",
                    "Gangue impurities are intentionally fused permanently into pure metal using cold sugar solution.",
                    "This laboratory procedure is restricted exclusively to synthesizing noble gases."
                )
            }
            val sol = when (medium) { Medium.MARATHI -> m.solM; Medium.HINDI -> m.solH; Medium.ENGLISH -> m.solE }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 800 + idx * 9)
            list.add(buildBoardQ(medium, subj, ch(7), 3, q, opts, cIdx, cOpt, sol))
        }

        // Ch 10: Space Missions — 6 Indian Satellites, Escape Velocity & Launchers (2M/3M)
        data class SpaceCase(val titleM: String, val titleH: String, val titleE: String, val ansM: String, val ansH: String, val ansE: String, val solM: String, val solH: String, val solE: String)
        val spaceCases = listOf(
            SpaceCase("INSAT व GSAT उपग्रह मालिका", "INSAT एवं GSAT उपग्रह श्रृंखला", "INSAT & GSAT Satellite Series",
                "भूस्थिर कक्षेत (HEO) स्थापित INSAT/GSAT उपग्रह देशभरात दूरसंचार, टेलिव्हिजन प्रसारण, टेलिमेडिसिन व हवामान पूर्वानुमान सेवा पुरवतात.",
                "भूस्थिर कक्षा में स्थित INSAT/GSAT उपग्रह दूरसंचार, टीवी प्रसारण व मौसम पूर्वानुमान सेवाएँ प्रदान करते हैं।",
                "Placed in Geosynchronous HEO (~35,780 km), INSAT and GSAT power telecommunications, television broadcasting, and meteorological forecasting across India.",
                "**INSAT व GSAT उपग्रह (२ गुण):**\n• प्रकार: भूस्थिर दूरसंचार व हवामान उपग्रह.\n• उपयोग: टेलिव्हिजन नेटवर्क, आपत्ती सूचना व टेलिमेडिसिन.",
                "**INSAT/GSAT (2 अंक):** दूरसंचार, डीटीएच प्रसारण व मौसम पूर्वानुमान हेतु भूस्थिर उपग्रह।",
                "**INSAT & GSAT (2 Marks):** Geostationary Indian National Satellite series powering DTH TV, telecom networks, weather radar, and disaster alerts."),
            SpaceCase("EDUSAT आणि IRS उपग्रह", "EDUSAT तथा IRS उपग्रह", "EDUSAT & IRS (Remote Sensing) Satellites",
                "EDUSAT विशेषतः शैक्षणिक क्षेत्रासाठी आहे, तर IRS (Indian Remote Sensing) उपग्रह ध्रुवीय कक्षेत राहून शेती, वनसंपदा व भूगर्भ सर्वेक्षण करतात.",
                "EDUSAT शैक्षणिक प्रसारण हेतु तथा IRS उपग्रह ध्रुवीय कक्षा से कृषि, वन एवं खनिज संसाधनों के सुदूर संवेदन हेतु हैं।",
                "EDUSAT (GSAT-3) serves dedicated distance education, whereas IRS satellites in Polar LEO monitor crops, forests, water bodies, and disasters.",
                "**EDUSAT व IRS (२ गुण):**\n• EDUSAT: दूरस्थ शिक्षण व ई-लर्निंग प्रसारण.\n• IRS: नैसर्गिक संसाधने, पीक अंदाज व पूर निरीक्षण.",
                "**EDUSAT व IRS (2 अंक):** शिक्षा प्रसारण (EDUSAT) एवं कृषि-जल संसाधन निगरानी (IRS)।",
                "**EDUSAT & IRS (2 Marks):** EDUSAT delivers nationwide interactive classroom education; IRS monitors agriculture, forestry, and flood mapping."),
            SpaceCase("IRNSS (NavIC) दिशादर्शक प्रणाली", "IRNSS (NavIC) नेविगेशन प्रणाली", "IRNSS (NavIC) Indian Regional Navigation",
                "७ उपग्रहांची स्वदेशी NavIC प्रणाली भारतासह १,५०० km परिघात अचूक भौगोलिक स्थान (अक्षांश-रेखांश) व रस्ते-सागरी नेव्हिगेशन पुरवते.",
                "7 उपग्रहों का स्वदेशी NavIC तंत्र भारत व 1500 km क्षेत्र में सटीक अक्षांश-देशांतर व मार्ग निर्देशन देता है।",
                "A 7-satellite Indian constellation providing pinpoint latitude, longitude, and real-time land, marine, and aerial navigation up to 1,500 km beyond India.",
                "**IRNSS / NavIC (२ गुण):**\n• नाव: Indian Regional Navigation Satellite System.\n• कार्य: रस्ते, हवाई व सागरी वाहतुकीसाठी अचूक GPS सारखे स्थान-निदर्शन.",
                "**IRNSS (NavIC) (2 अंक):** स्वदेशी क्षेत्रीय नेविगेशन उपग्रह प्रणाली जो सटीक स्थान व दिशा बताती है।",
                "**IRNSS / NavIC (2 Marks):** India's autonomous regional GPS-equivalent constellation delivering accurate positioning and disaster rescue navigation."),
            SpaceCase("मुक्तीवेग (Escape Velocity) सूत्राचे महत्त्व", "पलायन वेग (Escape Velocity) का महत्व", "Escape Velocity Derivation & Importance",
                "पृथ्वीच्या गुरुत्वाकर्षणातून पूर्ण बाहेर पडण्यासाठी किमान ११.२ km/s मुक्तीवेग (`v_esc = √(2GM/R)`) आवश्यक असतो, म्हणून बहु-टप्पी रॉकेट वापरतात.",
                "पृथ्वी के गुरुत्व बंधन से पूर्णतः बाहर निकलने हेतु न्यूनतम 11.2 km/s पलायन वेग (`v_esc = √(2GM/R)`) आवश्यक होता है।",
                "Escape velocity (`v_esc = √(2gR) ≈ 11.2 km/s`) is the minimum launch speed needed for a spacecraft to break completely free from Earth's gravity.",
                "**मुक्तीवेग बोर्ड उत्तर (३ गुण):**\n• १) सूत्र: एकूण यांत्रिक ऊर्जा = 0 घेऊन `v_esc = √(2GM / R) = √(2gR)`.\n• २) मूल्य: पृथ्वीसाठी `v_esc ≈ 11.18 km/s`.\n• ३) प्रक्षेपण: मंगळ/चंद्र मोहिमांना या वेगापेक्षा जास्त वेग लागतो.",
                "**पलायन वेग (3 अंक):**\n• सूत्र `v_esc = √(2GM/R) = √(2gR) ≈ 11.2 km/s`। अंतराग्रही अभियानों हेतु यह आवश्यक है।",
                "**Escape Velocity (3 Marks):**\n• Equating kinetic energy to gravitational binding potential gives `v_esc = √(2GM/R) = √(2gR) ≈ 11.2 km/s` for Earth, independent of spacecraft mass."),
            SpaceCase("भारताचे महान अंतराळ शास्त्रज्ञ — विक्रम साराभाई व ए.पी.जे. अब्दुल कलाम", "विक्रम साराभाई व डॉ. कलाम का योगदान", "Vikram Sarabhai & Dr. A.P.J. Abdul Kalam",
                "डॉ. विक्रम साराभाई (भारतीय अंतराळ कार्यक्रमाचे जनक, ISRO स्थापना) आणि डॉ. कलाम (SLV-3 चे प्रकल्प प्रमुख) यांनी भारतास उपग्रह प्रक्षेपण क्षमता दिली.",
                "डॉ. विक्रम साराभाई (ISRO संस्थापक व भारतीय अंतरिक्ष जनक) व डॉ. कलाम (SLV-3 निर्माण) ने भारत को अंतरिक्ष शक्ति बनाया।",
                "Dr. Vikram Sarabhai founded India's space programme (INCOSPAR/ISRO), while Dr. A.P.J. Abdul Kalam led SLV-3 placing Rohini satellite in orbit (1980).",
                "**भारतीय अंतराळ योगदान (२ गुण):**\n• डॉ. विक्रम साराभाई: थुंबा प्रक्षेपण केंद्र व ISRO ची पायाभरणी.\n• डॉ. ए.पी.जे. कलाम: स्वदेशी प्रक्षेपक SLV-3 द्वारे रोहिणी उपग्रह प्रक्षेपण (१९८०).",
                "**भारतीय वैज्ञानिक (2 अंक):** साराभाई ने ISRO की नींव रखी व डॉ. कलाम ने स्वदेशी SLV-3 से रोहिणी प्रक्षेपित किया।",
                "**ISRO Pioneers (2 Marks):** Vikram Sarabhai established ISRO and Thumba equatorial range; Dr. Kalam directed indigenous SLV-3 launching Rohini (1980)."),
            SpaceCase("क्रांतिक कक्षीय वेग (Critical Velocity v_c) आणि उंचीचा परिणाम", "कक्षीय क्रांतिक वेग व ऊँचाई का प्रभाव", "Satellite Critical Orbital Velocity (v_c)",
                "उपग्रहाला वर्तुळाकार कक्षेत टिकवण्यासाठी लागणारा वेग `v_c = √(GM / (R+h))` असतो; त्यामुळे कक्षा जितकी उंच (h जास्त), तितका कक्षीय वेग कमी लागतो.",
                "कक्षीय वेग `v_c = √(GM/(R+h))` होने के कारण कक्षा की ऊँचाई (h) बढ़ने पर उपग्रह का कक्षीय वेग घटता जाता है।",
                "Critical orbital velocity `v_c = √(GM/(R+h))` balances centripetal force with gravity; higher altitude orbits (HEO) require lower orbital speed than LEO.",
                "**कक्षीय वेग (३ गुण):**\n• १) अभिकेंद्री बल = गुरुत्वीय बल ⇒ `mv_c²/(R+h) = GMm/(R+h)²`.\n• २) सूत्र: `v_c = √(GM / (R+h))`.\n• ३) निष्कर्ष: `h` वाढल्यास `v_c` घटतो व आवर्तकाल वाढतो.",
                "**क्रांतिक कक्षीय वेग (3 अंक):** `v_c = √(GM/(R+h))`। ऊँचाई h बढ़ने पर वेग घटता और आवर्तकाल बढ़ता है।",
                "**Critical Orbital Velocity (3 Marks):** Equating `mv²/(R+h) = GMm/(R+h)²` gives `v_c = √(GM/(R+h))`; hence higher altitude satellites move slower and have longer periods.")
        )
        spaceCases.forEachIndexed { idx, s ->
            val marks = if (idx >= 3) 3 else 2
            val q = when (medium) {
                Medium.MARATHI -> "[$marks गुण - अवकाश मोहिमा] ${s.titleM} या विषयी शास्त्रीय व उपयोगितेच्या दृष्टीने सविस्तर बोर्ड उत्तर लिहा."
                Medium.HINDI -> "[$marks अंक - अंतरिक्ष अभियान] ${s.titleH} के विषय में वैज्ञानिक सिद्धांत व उपयोगों सहित स्पष्ट उत्तर लिखिए।"
                Medium.ENGLISH -> "[$marks Marks - Space Missions] Write a detailed Board explanation on ${s.titleE} covering scientific principle and Indian applications."
            }
            val (cOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    s.ansM,
                    "हे तंत्रज्ञान केवळ समुद्राच्या तळाशी तेल शोधण्यासाठी व कोळसा खाणी खोदण्यासाठी वापरतात.",
                    "उपग्रह प्रक्षेपणात गुरुत्वाकर्षणाचा किंवा कक्षीय वेगाचा कोणताही परिणाम होत नाही.",
                    "भारताने अद्याप कोणताही उपग्रह स्वतःच्या भूमीवरून प्रक्षेपित केलेला नाही."
                )
                Medium.HINDI -> listOf(
                    s.ansH,
                    "इस तकनीक का उपयोग केवल गहरे समुद्र में खनन व रेल निर्माण में होता है।",
                    "उपग्रह प्रक्षेपण में गुरुत्वाकर्षण बल या ऊँचाई की कोई भूमिका नहीं होती।",
                    "भारत ने अब तक कोई स्वदेशी उपग्रह या नेविगेशन तंत्र विकसित नहीं किया है।"
                )
                Medium.ENGLISH -> listOf(
                    s.ansE,
                    "This technology operates strictly underground in coal mines rather than Earth orbit.",
                    "Earth's gravity and orbital altitude have zero influence on satellite velocity or mission design.",
                    "India lacks indigenous satellite launch vehicles and orbital navigation systems."
                )
            }
            val sol = when (medium) { Medium.MARATHI -> s.solM; Medium.HINDI -> s.solH; Medium.ENGLISH -> s.solE }
            val (opts, cIdx) = shuffledDescriptiveOptions(cOpt, listOf(w1, w2, w3), 900 + idx * 13)
            list.add(buildBoardQ(medium, subj, ch(9), marks, q, opts, cIdx, cOpt, sol))
        }

        return list
    }
}
