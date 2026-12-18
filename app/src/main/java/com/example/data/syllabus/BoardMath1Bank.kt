package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions
import kotlin.math.abs

/**
 * Generates 156 unique MSBSHSE Class 10 (2026-27) Descriptive Board Questions (2M, 3M, 5M)
 * across all 6 chapters of Mathematics Part - 1 (Algebra) — 26 unique Board sums per chapter.
 * Every question includes 4 multi-line descriptive analytical options and a complete
 * Given -> Formula -> Step-by-step Calculation -> Final Answer Statement solution.
 */
internal object BoardMath1Bank {

    fun generate(medium: Medium, subject: SubjectDef): List<McqQuestion> {
        val subj = subject.name.get(medium)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i], medium)
        val list = mutableListOf<McqQuestion>()

        // =========================================================================
        // CHAPTER 1: Linear Equations in Two Variables (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val detTuples = listOf(
            intArrayOf(5, 3, -7, -4), intArrayOf(4, 3, 2, 7), intArrayOf(3, -1, 1, 4),
            intArrayOf(5, -2, -3, 1), intArrayOf(7, 3, 5, 3), intArrayOf(6, 2, 4, 3),
            intArrayOf(8, 5, 3, 2), intArrayOf(9, 4, 2, 3), intArrayOf(2, -3, 4, 5),
            intArrayOf(10, 7, 3, 4)
        )
        detTuples.forEach { t ->
            val a = t[0]; val b = t[1]; val c = t[2]; val d = t[3]
            val ad = a * d
            val bc = b * c
            val ans = ad - bc
            val wrongAdd = ad + bc
            val wrongSwap = a * c - b * d
            val wrongSign = -(ad - bc)

            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] निश्चयक पद्धतीने (Determinant Method) D = | $a  $b ; $c  $d | ची किंमत पायरी-पायरीने काढा व योग्य विश्लेषणात्मक पर्याय निवडा."
                Medium.HINDI -> "[2 अंक] सारणिक विधि द्वारा D = | $a  $b ; $c  $d | का मान चरणबद्ध ज्ञात कीजिए और सही विश्लेषणात्मक उत्तर चुनिए।"
                Medium.ENGLISH -> "[2 Marks] Evaluate the determinant D = | $a  $b ; $c  $d | step-by-step and select the mathematically valid board derivation."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "तिरकस गुणाकार सूत्र D = (a×d) - (b×c) वापरून ($a×$d) - ($b×$c) = $ad - ($bc) = $ans ही निश्चयकाची अचूक किंमत मिळते.",
                    "तिरकस गुणाकारांची बेरीज (a×d) + (b×c) केल्यास $ad + ($bc) = $wrongAdd असे चुकीचे मूल्य मिळते.",
                    "स्तंभानुसार गुणाकार (a×c) - (b×d) घेतल्यास $wrongSwap हे विसंगत मूल्य मिळते.",
                    "वजाबाकीचा क्रम उलटा (b×c) - (a×d) ठेवल्याने चिन्ह बदलून $wrongSign अशी चूक होते."
                )
                Medium.HINDI -> listOf(
                    "सूत्र D = (a×d) - (b×c) का उपयोग कर ($a×$d) - ($b×$c) = $ad - ($bc) = $ans सारणिक का सटीक मान प्राप्त होता है।",
                    "दोनों गुणनफलों को जोड़ने पर (a×d) + (b×c) = $ad + ($bc) = $wrongAdd गलत मान प्राप्त होता है।",
                    "ऊर्ध्वाधर स्तंभ गुणा (a×c) - (b×d) लेने से सूत्र-त्रुटि के कारण $wrongSwap मिलता है।",
                    "घटाने का क्रम उलटकर (b×c) - (a×d) करने से विपरीत चिह्न $wrongSign प्राप्त होता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Applying D = (a×d) - (b×c), we compute ($a×$d) - ($b×$c) = $ad - ($bc) = $ans as the exact determinant value.",
                    "Adding the diagonal products (a×d) + (b×c) mistakenly gives $ad + ($bc) = $wrongAdd instead of subtracting.",
                    "Multiplying vertically along columns (a×c) - (b×d) gives $wrongSwap due to an incorrect formula.",
                    "Reversing subtraction order to (b×c) - (a×d) flips the sign and yields $wrongSign erroneously."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 31 + b * 7 + c)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  निश्चयक D = | $a  $b ; $c  $d |\n**सूत्र:**\n  | a  b ; c  d | = (a × d) - (b × c)\n**पायरी-पायरीने हल:**\n  १) पहिला तिरकस गुणाकार: a × d = $a × $d = $ad\n  २) दुसरा तिरकस गुणाकार: b × c = $b × $c = $bc\n  ३) वजाबाकी: D = $ad - ($bc) = $ans\n**अंतिम उत्तर:**\n  दिलेल्या निश्चयकाची किंमत $ans आहे."
                Medium.HINDI -> "**दिया है:**\n  सारणिक D = | $a  $b ; $c  $d |\n**सूत्र:**\n  | a  b ; c  d | = (a × d) - (b × c)\n**चरणबद्ध हल:**\n  1) मुख्य विकर्ण गुणा: $a × $d = $ad\n  2) द्वितीय विकर्ण गुणा: $b × $c = $bc\n  3) अंतर: D = $ad - ($bc) = $ans\n**अंतिम उत्तर:**\n  सारणिक का मान $ans है।"
                Medium.ENGLISH -> "**Given:**\n  Determinant D = | $a  $b ; $c  $d |\n**Formula:**\n  | a  b ; c  d | = (a × d) - (b × c)\n**Step-by-step Calculation:**\n  1) First cross-product: a × d = $a × $d = $ad\n  2) Second cross-product: b × c = $b × $c = $bc\n  3) Difference: D = $ad - ($bc) = $ans\n**Final Answer Statement:**\n  The value of the given determinant is $ans."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 2, q, opts.first, opts.second, "D = ($a×$d) - ($b×$c) = $ans", sol))
        }

        val cramerSystems = listOf(
            intArrayOf(1, 1, 14, 1, -1, 4),
            intArrayOf(1, 1, 20, 1, -1, 6),
            intArrayOf(1, 1, 16, 1, -1, 2),
            intArrayOf(1, 1, 24, 1, -1, 8),
            intArrayOf(2, 1, 13, 1, -1, 2),
            intArrayOf(3, 1, 17, 1, -1, 3),
            intArrayOf(2, -1, 7, 1, 1, 8),
            intArrayOf(3, -1, 11, 1, 1, 9)
        )
        cramerSystems.forEach { p ->
            val a1 = p[0]; val b1 = p[1]; val c1 = p[2]
            val a2 = p[3]; val b2 = p[4]; val c2 = p[5]
            val d = a1 * b2 - b1 * a2
            val dx = c1 * b2 - b1 * c2
            val dy = a1 * c2 - c1 * a2
            val x = dx / d
            val y = dy / d
            val eq1 = "${if (a1 == 1) "" else "$a1"}x ${if (b1 > 0) "+" else "-"} ${if (abs(b1) == 1) "" else "${abs(b1)}"}y = $c1"
            val eq2 = "${if (a2 == 1) "" else "$a2"}x ${if (b2 > 0) "+" else "-"} ${if (abs(b2) == 1) "" else "${abs(b2)}"}y = $c2"

            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] क्रेमरच्या पद्धतीने एकसामयिक समीकरणे सोडवा: $eq1 आणि $eq2. उकल (x, y) मिळवण्यासाठी अचूक गणना क्रम निवडा."
                Medium.HINDI -> "[3 अंक] क्रेमर की विधि द्वारा युगपत समीकरण हल कीजिए: $eq1 तथा $eq2। सही सारणिक गणना और हल (x, y) चुनिए।"
                Medium.ENGLISH -> "[3 Marks] Solve the simultaneous equations by Cramer's Rule: $eq1 and $eq2. Choose the valid step-by-step determinant result."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "निश्चयक D = $d, Dx = $dx आणि Dy = $dy मिळतात; म्हणून x = Dx/D = $x व y = Dy/D = $y ही अचूक उकल ($x, $y) आहे.",
                    "निर्देशक उलटे घेतल्याने x = $y आणि y = $x मिळतात, जे समीकरण $eq1 चे समाधान करत नाहीत.",
                    "D/Dx आणि D/Dy अशी व्यस्त सूत्रे वापरल्याने अपूर्णांकी चुकीची उकल मिळते.",
                    "Dx काढताना स्थिरपदाचे चिन्ह न बदलल्याने (x, y) = (${x + 2}, ${y - 1}) असा चुकीचा निर्देशक मिळतो."
                )
                Medium.HINDI -> listOf(
                    "सारणिक D = $d, Dx = $dx और Dy = $dy प्राप्त होते हैं; अतः x = Dx/D = $x तथा y = Dy/D = $y से सटीक हल ($x, $y) है।",
                    "चरों का मान बदलने पर (x, y) = ($y, $x) आता है जो समीकरण $eq1 को संतुष्ट नहीं करता।",
                    "गलत सूत्र x = D/Dx का प्रयोग करने से भिन्न में त्रुटिपूर्ण मान प्राप्त होता है।",
                    "Dx की गणना में चिह्न त्रुटि के कारण गलत हल (${x + 2}, ${y - 1}) प्राप्त होता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Determinants compute to D = $d, Dx = $dx, and Dy = $dy; hence x = Dx/D = $x and y = Dy/D = $y gives exact solution ($x, $y).",
                    "Swapping x and y gives ($y, $x), which fails verification when substituted back into $eq1.",
                    "Inverting Cramer's formula to x = D/Dx produces incorrect fractional coordinates.",
                    "Sign error while evaluating Dx shifts the intersection point erroneously to (${x + 2}, ${y - 1})."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = c1 * 13 + c2)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  $eq1  --- (I)\n  $eq2  --- (II)\n**सूत्र (क्रेमरची पद्धत):**\n  x = Dx / D  आणि  y = Dy / D\n**पायरी-पायरीने हल:**\n  १) D = |$a1  $b1 ; $a2  $b2| = ($a1×$b2) - ($b1×$a2) = $d\n  २) Dx = |$c1  $b1 ; $c2  $b2| = ($c1×$b2) - ($b1×$c2) = $dx\n  ३) Dy = |$a1  $c1 ; $a2  $c2| = ($a1×$c2) - ($c1×$a2) = $dy\n  ४) x = $dx / $d = $x  ;  y = $dy / $d = $y\n**अंतिम उत्तर:**\n  (x, y) = ($x, $y) ही दिलेल्या एकसामयिक समीकरणांची उकल आहे."
                Medium.HINDI -> "**दिया है:**\n  $eq1  --- (I)\n  $eq2  --- (II)\n**सूत्र (क्रेमर विधि):**\n  x = Dx / D  तथा  y = Dy / D\n**चरणबद्ध हल:**\n  1) D = |$a1  $b1 ; $a2  $b2| = $d\n  2) Dx = |$c1  $b1 ; $c2  $b2| = $dx\n  3) Dy = |$a1  $c1 ; $a2  $c2| = $dy\n  4) x = $dx / $d = $x  तथा  y = $dy / $d = $y\n**अंतिम उत्तर:**\n  समीकरणों का हल (x, y) = ($x, $y) है।"
                Medium.ENGLISH -> "**Given:**\n  $eq1  --- (I)\n  $eq2  --- (II)\n**Formula (Cramer's Rule):**\n  x = Dx / D  and  y = Dy / D\n**Step-by-step Calculation:**\n  1) D = |$a1  $b1 ; $a2  $b2| = ($a1×$b2) - ($b1×$a2) = $d\n  2) Dx = |$c1  $b1 ; $c2  $b2| = ($c1×$b2) - ($b1×$c2) = $dx\n  3) Dy = |$a1  $c1 ; $a2  $c2| = ($a1×$c2) - ($c1×$a2) = $dy\n  4) x = $dx / $d = $x  and  y = $dy / $d = $y\n**Final Answer Statement:**\n  (x, y) = ($x, $y) is the unique solution."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 3, q, opts.first, opts.second, "D=$d, Dx=$dx, Dy=$dy => ($x, $y)", sol))
        }

        val boatCases = listOf(
            20 to 5, 24 to 6, 18 to 4, 15 to 3, 22 to 4, 28 to 6, 16 to 2, 26 to 4
        )
        boatCases.forEach { (u, v) ->
            val down = u + v
            val up = u - v
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका होडीचा प्रवाहाच्या दिशेने वेग $down km/hr आणि प्रवाहाविरुद्ध दिशेने वेग $up km/hr आहे. संथ पाण्यातील होडीचा वेग (x) आणि प्रवाहाचा वेग (y) काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] एक नाव धारा की दिशा में $down km/hr तथा धारा के विपरीत $up km/hr की चाल से चलती है। शांत जल में नाव की चाल (x) व धारा की चाल (y) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] A boat travels downstream at $down km/hr and upstream at $up km/hr. Frame linear equations and find the boat's speed in still water and the stream's speed."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "समीकरणे x + y = $down व x - y = $up मिळतात; दोन्ही समीकरणे जोडून 2x = ${down + up} ⇒ संथ पाण्यात होडीचा वेग $u km/hr व प्रवाहाचा वेग $v km/hr मिळतो.",
                    "दोन्ही वेगांची थेट वजाबाकी न भागता घेतल्याने होडीचा वेग ${down + up} km/hr असा दुप्पट चुकून मिळतो.",
                    "प्रवाहाचा वेग काढताना बेरीज केल्याने वेग अदलाबदल होऊन होडीचा वेग $v km/hr व प्रवाह $u km/hr असा अयोग्य निष्कर्ष निघतो.",
                    "प्रवाहाविरुद्ध समीकरण x + y = $up मानल्याने दोन्ही वेग अपूर्णांकात व ऋणात्मक येतात."
                )
                Medium.HINDI -> listOf(
                    "समीकरण x + y = $down तथा x - y = $up बनते हैं; जोड़ने पर 2x = ${down + up} ⇒ नाव की चाल = $u km/hr और धारा की चाल = $v km/hr प्राप्त होती है।",
                    "दोनों चालों को सीधे जोड़कर 2 से भाग न देने पर नाव की चाल ${down + up} km/hr प्राप्त होने की त्रुटि होती है।",
                    "मानों की अदला-बदली होने से नाव की चाल $v km/hr और धारा की चाल $u km/hr प्राप्त होती है जो असंभव है।",
                    "धारा के विपरीत समीकरण गलत लेने से धारा की चाल अधिक और ऋणात्मक आती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Framing x + y = $down and x - y = $up and adding gives 2x = ${down + up}; hence boat speed = $u km/hr and stream speed = $v km/hr.",
                    "Adding both speeds without dividing by 2 wrongly yields boat speed as ${down + up} km/hr.",
                    "Reversing stream and boat speeds yields boat speed = $v km/hr and stream = $u km/hr, which fails upstream motion.",
                    "Using x - y = $down and x + y = $up produces a negative stream speed."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = u * 11 + v)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  प्रवाहाच्या दिशेने वेग = $down km/hr ; प्रवाहाविरुद्ध वेग = $up km/hr\n  मानूया संथ पाण्यातील होडीचा वेग = x km/hr आणि प्रवाहाचा वेग = y km/hr (x > y).\n**सूत्र व अटी:**\n  १) प्रवाहाच्या दिशेने वेग: x + y = $down  --- (I)\n  २) प्रवाहाविरुद्ध वेग: x - y = $up  --- (II)\n**पायरी-पायरीने हल:**\n  पायरी १ (समीकरण I व II ची बेरीज): 2x = $down + $up = ${down + up}  ⇒  x = $u\n  पायरी २ (x = $u समीकरण I मध्ये ठेवून): $u + y = $down  ⇒  y = $down - $u = $v\n**अंतिम उत्तर:**\n  संथ पाण्यातील होडीचा वेग $u km/hr आणि पाण्याच्या प्रवाहाचा वेग $v km/hr आहे."
                Medium.HINDI -> "**दिया है:**\n  धारा के अनुकूल चाल = $down km/hr ; धारा के प्रतिकूल चाल = $up km/hr\n  माना शांत जल में नाव की चाल = x km/hr और धारा की चाल = y km/hr।\n**चरणबद्ध हल:**\n  1) x + y = $down  --- (I)\n  2) x - y = $up  --- (II)\n  3) (I) + (II) करने पर: 2x = ${down + up}  ⇒  x = $u km/hr\n  4) x = $u समीकरण (I) में रखने पर: y = $down - $u = $v km/hr\n**अंतिम उत्तर:**\n  शांत जल में नाव की चाल $u km/hr तथा धारा की चाल $v km/hr है।"
                Medium.ENGLISH -> "**Given:**\n  Downstream speed = $down km/hr, Upstream speed = $up km/hr.\n  Let speed of boat in still water = x km/hr and speed of stream = y km/hr (x > y).\n**Equations:**\n  1) Downstream: x + y = $down  --- (I)\n  2) Upstream: x - y = $up  --- (II)\n**Step-by-step Calculation:**\n  Step 1 (Add I & II): 2x = ${down + up}  ⇒  x = $u km/hr\n  Step 2 (Substitute x = $u in I): $u + y = $down  ⇒  y = $v km/hr\n**Final Answer Statement:**\n  Speed of boat in still water is $u km/hr and speed of water current is $v km/hr."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 5, q, opts.first, opts.second, "x+y=$down, x-y=$up => x=$u, y=$v", sol))
        }

        // =========================================================================
        // CHAPTER 2: Quadratic Equations (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val quadDiscList = listOf(
            intArrayOf(1, 5, 4), intArrayOf(1, 6, 9), intArrayOf(1, 4, 5),
            intArrayOf(2, 5, 2), intArrayOf(1, -7, 10), intArrayOf(1, 8, 16),
            intArrayOf(2, -3, 1), intArrayOf(3, 5, 2), intArrayOf(1, -6, 9),
            intArrayOf(2, 5, 3)
        )
        quadDiscList.forEach { t ->
            val a = t[0]; val b = t[1]; val c = t[2]
            val delta = b * b - 4 * a * c
            val eq = "${if (a == 1) "" else "$a"}x² ${if (b >= 0) "+ ${b}x" else "- ${abs(b)}x"} + $c = 0"
            val natureDescMr = when {
                delta > 0 -> "विवेचक Δ = $delta (> 0) असल्याने या वर्गसमीकरणाची दोन्ही मुळे वास्तव व असमान आहेत."
                delta == 0 -> "विवेचक Δ = 0 असल्याने या वर्गसमीकरणाची दोन्ही मुळे वास्तव व समान आहेत."
                else -> "विवेचक Δ = $delta (< 0) असल्याने या वर्गसमीकरणाची मुळे वास्तव संख्या नाहीत."
            }
            val natureDescHi = when {
                delta > 0 -> "विविक्तकर Δ = $delta (> 0) होने से इसके दोनों मूल वास्तविक और असमान हैं।"
                delta == 0 -> "विविक्तकर Δ = 0 होने से इसके दोनों मूल वास्तविक और समान हैं।"
                else -> "विविक्तकर Δ = $delta (< 0) होने से इसके मूल वास्तविक नहीं हैं।"
            }
            val natureDescEn = when {
                delta > 0 -> "Since Δ = $delta > 0, the quadratic equation has two real and unequal roots."
                delta == 0 -> "Since Δ = 0, the quadratic equation has real and equal roots."
                else -> "Since Δ = $delta < 0, the roots of the quadratic equation are not real."
            }

            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] वर्गसमीकरण $eq चा विवेचक (Δ = b² - 4ac) काढा आणि त्यावरून मुळांचे स्वरूप (Nature of Roots) ठरवा."
                Medium.HINDI -> "[2 अंक] वर्गसमीकरण $eq का विविक्तकर (Δ = b² - 4ac) ज्ञात कर मूलों की प्रकृति निर्धारित कीजिए।"
                Medium.ENGLISH -> "[2 Marks] Find the value of the discriminant (Δ = b² - 4ac) for $eq and determine the nature of its roots."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "a=$a, b=$b, c=$c ठेवून Δ = ($b)² - 4($a)($c) = $delta मिळतो; म्हणून $natureDescMr",
                    "Δ = b² + 4ac सूत्र वापरल्याने चुकीची किंमत ${b * b + 4 * a * c} मिळते आणि मुळांचे स्वरूप चुकते.",
                    "Δ काढताना फक्त 4ac न वजा करता b² - ac घेतल्याने चूक होऊन मुळांचा चुकीचा निष्कर्ष निघतो.",
                    "Δ = $delta मिळूनही मुळे नेहमी काल्पनिक असतात असा अयोग्य निष्कर्ष दिला आहे."
                )
                Medium.HINDI -> listOf(
                    "a=$a, b=$b, c=$c रखने पर Δ = ($b)² - 4($a)($c) = $delta प्राप्त होता है; अतः $natureDescHi",
                    "गलत सूत्र b² + 4ac से Δ = ${b * b + 4 * a * c} आता है जिससे मूलों की प्रकृति गलत निकलती है।",
                    "4 से गुणा न करने पर b² - ac = ${b * b - a * c} गलत विविक्तकर प्राप्त होता है।",
                    "Δ = $delta होने के बावजूद मूलों को सदैव अपरिभाषित मान लिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "With a=$a, b=$b, c=$c, Δ = ($b)² - 4($a)($c) = $delta; therefore $natureDescEn",
                    "Using the incorrect formula b² + 4ac yields ${b * b + 4 * a * c} and misclassifies the roots.",
                    "Omitting the factor 4 in 4ac yields ${b * b - a * c}, producing the wrong nature of roots.",
                    "Even after obtaining Δ = $delta, it wrongly concludes that all quadratic roots are equal."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 17 + b * 5 + c)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  $eq ची तुलना ax² + bx + c = 0 शी करून a = $a, b = $b, c = $c\n**सूत्र:**\n  विवेचक Δ = b² - 4ac\n**पायरी-पायरीने हल:**\n  १) Δ = ($b)² - 4 × ($a) × ($c)\n  २) Δ = ${b * b} - ${4 * a * c} = $delta\n**अंतिम उत्तर:**\n  $natureDescMr"
                Medium.HINDI -> "**दिया है:**\n  $eq की तुलना ax² + bx + c = 0 से करने पर a = $a, b = $b, c = $c\n**सूत्र:**\n  विविक्तकर Δ = b² - 4ac\n**चरणबद्ध हल:**\n  1) Δ = ($b)² - 4($a)($c) = ${b * b} - ${4 * a * c} = $delta\n**अंतिम उत्तर:**\n  $natureDescHi"
                Medium.ENGLISH -> "**Given:**\n  Comparing $eq with ax² + bx + c = 0: a = $a, b = $b, c = $c\n**Formula:**\n  Discriminant Δ = b² - 4ac\n**Step-by-step Calculation:**\n  1) Δ = ($b)² - 4($a)($c)\n  2) Δ = ${b * b} - ${4 * a * c} = $delta\n**Final Answer Statement:**\n  $natureDescEn"
            }
            list.add(buildBoardQ(medium, subj, ch(1), 2, q, opts.first, opts.second, "Δ = $delta", sol))
        }

        val alphaBetaCases = listOf(
            3 to 2, 4 to 3, 5 to 2, 6 to 1, 5 to 3, 7 to 2, 4 to 2, 6 to 2
        )
        alphaBetaCases.forEach { (r1, r2) ->
            val sumRoots = r1 + r2
            val prodRoots = r1 * r2
            val sqSum = sumRoots * sumRoots - 2 * prodRoots
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] जर α व β ही x² - ${sumRoots}x + $prodRoots = 0 या वर्गसमीकरणाची मुळे असतील, तर α + β, αβ आणि α² + β² च्या किमती काढा."
                Medium.HINDI -> "[3 अंक] यदि समीकरण x² - ${sumRoots}x + $prodRoots = 0 के मूल α और β हों, तो α + β, αβ तथा α² + β² का मान ज्ञात करें।"
                Medium.ENGLISH -> "[3 Marks] If α and β are the roots of x² - ${sumRoots}x + $prodRoots = 0, find the values of α + β, αβ, and α² + β²."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "α + β = -b/a = $sumRoots आणि αβ = c/a = $prodRoots; नित्यसमानता (α + β)² - 2αβ वापरून α² + β² = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum मिळते.",
                    "α + β = -$sumRoots असे चुकीचे चिन्ह वापरून (α + β)² + 2αβ घेतल्याने ${sumRoots * sumRoots + 2 * prodRoots} हे अयोग्य उत्तर येते.",
                    "α² + β² = (α + β)² असा थेट वर्ग केल्याने मध्यपद 2αβ सुटून ${sumRoots * sumRoots} मिळते.",
                    "αβ = -c/a मानल्याने चिन्ह चूक होऊन α² + β² = ${sumRoots * sumRoots + 2 * prodRoots} मिळते."
                )
                Medium.HINDI -> listOf(
                    "α + β = -b/a = $sumRoots तथा αβ = c/a = $prodRoots है; सर्वसमिका (α + β)² - 2αβ से α² + β² = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum प्राप्त होता है।",
                    "गलत सूत्र (α + β)² + 2αβ से गणना करने पर ${sumRoots * sumRoots + 2 * prodRoots} त्रुटिपूर्ण मान आता है।",
                    "α² + β² को सीधे (α + β)² लिखने से ${sumRoots * sumRoots} आता है जो गलत है।",
                    "अचर पद का चिह्न उलटकर αβ = -$prodRoots लेने से योग ${sumRoots * sumRoots + 2 * prodRoots} गलत आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Using α + β = -b/a = $sumRoots and αβ = c/a = $prodRoots, identity (α + β)² - 2αβ gives α² + β² = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum.",
                    "Mistakenly using (α + β)² + 2αβ yields ${sumRoots * sumRoots + 2 * prodRoots} instead of subtracting 2αβ.",
                    "Assuming α² + β² = (α + β)² omits the -2αβ term and gives ${sumRoots * sumRoots}.",
                    "Taking α + β = -$sumRoots and αβ = -$prodRoots leads to an incorrect total."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = r1 * 19 + r2)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  x² - ${sumRoots}x + $prodRoots = 0 ⇒ a = 1, b = -$sumRoots, c = $prodRoots\n**सूत्र:**\n  १) α + β = -b/a  ;  २) αβ = c/a\n  ३) α² + β² = (α + β)² - 2αβ\n**पायरी-पायरीने हल:**\n  पायरी १: α + β = -(-$sumRoots)/1 = $sumRoots\n  पायरी २: αβ = $prodRoots/1 = $prodRoots\n  पायरी ३: α² + β² = ($sumRoots)² - 2($prodRoots) = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum\n**अंतिम उत्तर:**\n  α + β = $sumRoots, αβ = $prodRoots आणि α² + β² = $sqSum."
                Medium.HINDI -> "**दिया है:**\n  a = 1, b = -$sumRoots, c = $prodRoots\n**सूत्र:**\n  α + β = -b/a = $sumRoots ; αβ = c/a = $prodRoots ; α² + β² = (α + β)² - 2αβ\n**चरणबद्ध हल:**\n  1) α² + β² = ($sumRoots)² - 2($prodRoots)\n  2) = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum\n**अंतिम उत्तर:**\n  α + β = $sumRoots, αβ = $prodRoots तथा α² + β² = $sqSum."
                Medium.ENGLISH -> "**Given:**\n  Comparing x² - ${sumRoots}x + $prodRoots = 0 with ax²+bx+c=0: a = 1, b = -$sumRoots, c = $prodRoots.\n**Formula:**\n  α + β = -b/a ; αβ = c/a ; α² + β² = (α + β)² - 2αβ\n**Step-by-step Calculation:**\n  1) α + β = -(-$sumRoots)/1 = $sumRoots\n  2) αβ = $prodRoots/1 = $prodRoots\n  3) α² + β² = ($sumRoots)² - 2($prodRoots) = ${sumRoots * sumRoots} - ${2 * prodRoots} = $sqSum\n**Final Answer Statement:**\n  α + β = $sumRoots, αβ = $prodRoots, and α² + β² = $sqSum."
            }
            list.add(buildBoardQ(medium, subj, ch(1), 3, q, opts.first, opts.second, "α²+β² = $sqSum", sol))
        }

        val rectCases = listOf(6 to 10, 8 to 12, 9 to 15, 5 to 9, 7 to 12, 10 to 16, 12 to 18, 11 to 17)
        rectCases.forEach { (b, l) ->
            val diff = l - b
            val area = l * b
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका आयताकृती शेताची लांबी त्याच्या रुंदीपेक्षा $diff m ने जास्त आहे आणि क्षेत्रफळ $area sq.m आहे. वर्गसमीकरण तयार करून शेताची लांबी व रुंदी काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] एक आयताकार खेत की लंबाई उसकी चौड़ाई से $diff m अधिक है तथा क्षेत्रफल $area वर्ग मीटर है। वर्गसमीकरण बनाकर लंबाई व चौड़ाई ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] The length of a rectangular garden is $diff m more than its breadth and its area is $area sq.m. Form a quadratic equation and find its dimensions."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "रुंदी x मानल्यास x(x + $diff) = $area ⇒ x² + ${diff}x - $area = 0 बनते; अवयव (x + $l)(x - $b) = 0 वरून धनात्मक मूल्य x = $b m रुंदी व $l m लांबी मिळते.",
                    "परिमितीचे सूत्र 2(x + x + $diff) = $area वापरल्याने रेषीय समीकरण होऊन अयोग्य मापे येतात.",
                    "अवयव पाडताना चिन्हे उलटी घेतल्याने लांबी $b m व रुंदी $l m अशी विसंगत उलट मापे मिळतात.",
                    "ऋण मूळ x = -$l स्वीकारल्याने लांबी व रुंदी ऋणात्मक मानली गेली आहे, जी अशक्य आहे."
                )
                Medium.HINDI -> listOf(
                    "चौड़ाई x लेने पर x(x + $diff) = $area ⇒ x² + ${diff}x - $area = 0; गुणनखंड (x + $l)(x - $b) = 0 से चौड़ाई = $b m तथा लंबाई = $l m मिलती है।",
                    "परिमाप सूत्र 2(2x + $diff) = $area लगाने से त्रुटिपूर्ण माप प्राप्त होते हैं।",
                    "लंबाई व चौड़ाई के मान उलटे लेकर चौड़ाई $l m और लंबाई $b m लिखी गई है।",
                    "ऋणात्मक मूल x = -$l को स्वीकार करने से भुजाएँ ऋणात्मक प्राप्त होती हैं जो असंभव है।"
                )
                Medium.ENGLISH -> listOf(
                    "Letting breadth = x gives x(x + $diff) = $area ⇒ x² + ${diff}x - $area = 0; factoring (x + $l)(x - $b) = 0 gives positive root breadth = $b m and length = $l m.",
                    "Applying perimeter formula 2(2x + $diff) = $area forms a wrong linear equation instead of area.",
                    "Swapping length and breadth assigns breadth = $l m and length = $b m contrary to the given condition.",
                    "Retaining the negative root x = -$l yields invalid negative geometric dimensions."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = l * 23 + b)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  आयताकृती शेताचे क्षेत्रफळ = $area sq.m ; लांबी = रुंदी + $diff m\n  मानूया रुंदी = x m, म्हणून लांबी = (x + $diff) m\n**सूत्र:**\n  आयताचे क्षेत्रफळ = लांबी × रुंदी\n**पायरी-पायरीने हल:**\n  १) x(x + $diff) = $area\n  २) x² + ${diff}x - $area = 0\n  ३) अवयव: (x + $l)(x - $b) = 0  ⇒  x = -$l किंवा x = $b\n  ४) लांबी/रुंदी कधीही ऋण नसते, म्हणून x = $b m\n  ५) लांबी = $b + $diff = $l m\n**अंतिम उत्तर:**\n  शेताची लांबी $l m आणि रुंदी $b m आहे."
                Medium.HINDI -> "**दिया है:**\n  क्षेत्रफल = $area वर्ग मीटर; माना चौड़ाई = x m और लंबाई = (x + $diff) m\n**सूत्र:**\n  आयत का क्षेत्रफल = लंबाई × चौड़ाई\n**चरणबद्ध हल:**\n  1) x(x + $diff) = $area ⇒ x² + ${diff}x - $area = 0\n  2) (x + $l)(x - $b) = 0 ⇒ x = $b (क्योंकि लंबाई ऋणात्मक नहीं होती)\n  3) लंबाई = $b + $diff = $l m\n**अंतिम उत्तर:**\n  खेत की लंबाई $l m तथा चौड़ाई $b m है।"
                Medium.ENGLISH -> "**Given:**\n  Area = $area sq.m ; Let breadth = x m, so length = (x + $diff) m.\n**Formula:**\n  Area of rectangle = length × breadth\n**Step-by-step Calculation:**\n  1) x(x + $diff) = $area\n  2) x² + ${diff}x - $area = 0\n  3) Factorizing: (x + $l)(x - $b) = 0 ⇒ x = -$l or x = $b\n  4) Since breadth cannot be negative, x = $b m\n  5) Length = $b + $diff = $l m\n**Final Answer Statement:**\n  The length of the garden is $l m and breadth is $b m."
            }
            list.add(buildBoardQ(medium, subj, ch(1), 5, q, opts.first, opts.second, "l=$l m, b=$b m", sol))
        }

        // =========================================================================
        // CHAPTER 3: Arithmetic Progression (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val apTermCases = listOf(
            Triple(2, 3, 15), Triple(5, 4, 12), Triple(3, 5, 16), Triple(7, 2, 20), Triple(10, 5, 14),
            Triple(4, 6, 11), Triple(6, 3, 19), Triple(8, 5, 13), Triple(9, 4, 15), Triple(12, 3, 18)
        )
        apTermCases.forEach { (a, d, n) ->
            val tn = a + (n - 1) * d
            val seq = "$a, ${a + d}, ${a + 2 * d}, ${a + 3 * d}, ..."
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] अंकगणिती श्रेढी $seq चे प्रथम पद (a), सामान्य फरक (d) लिहून सूत्रानुसार ${n}वे पद (t_$n) काढा."
                Medium.HINDI -> "[2 अंक] अंकगणितीय श्रृंखला $seq के लिए प्रथम पद (a), सामान्य अंतर (d) लिखिए तथा सूत्र से ${n}वाँ पद (t_$n) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] For the Arithmetic Progression $seq, write first term (a), common difference (d), and find the ${n}th term (t_$n)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "येथे a = $a, d = $d; सूत्र tₙ = a + (n - 1)d वापरून t_$n = $a + (${n - 1})×$d = $tn मिळते.",
                    "सूत्र चुकून tₙ = a + nd वापरल्याने उत्तर ${a + n * d} मिळते, ज्यामध्ये एक जादा फरक जोडला जातो.",
                    "a आणि d ची अदलाबदल करून a = $d व d = $a घेतल्याने अयोग्य पद ${d + (n - 1) * a} मिळते.",
                    "(n - 1) ऐवजी (n - 2) वापरल्याने एका पदाने कमी उत्तर ${tn - d} मिळते."
                )
                Medium.HINDI -> listOf(
                    "यहाँ a = $a, d = $d; सूत्र tₙ = a + (n - 1)d से t_$n = $a + (${n - 1})×$d = $tn प्राप्त होता है।",
                    "गलत सूत्र a + nd लगाने से एक अंतर अधिक जुड़कर ${a + n * d} मान आता है।",
                    "a और d को परस्पर बदलने से त्रुटिपूर्ण मान ${d + (n - 1) * a} प्राप्त होता है।",
                    "(n - 1) के स्थान पर (n - 2) लेने से उत्तर ${tn - d} कम हो जाता है।"
                )
                Medium.ENGLISH -> listOf(
                    "With a = $a and d = $d, formula tₙ = a + (n - 1)d computes t_$n = $a + (${n - 1})×$d = $tn.",
                    "Using tₙ = a + nd wrongly adds an extra d and yields ${a + n * d}.",
                    "Swapping a = $d and d = $a produces an incorrect term value of ${d + (n - 1) * a}.",
                    "Substituting (n - 2) instead of (n - 1) shifts the result down to ${tn - d}."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 29 + d * 7 + n)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  श्रेढी: $seq ⇒ a = $a, d = ${a + d} - $a = $d, n = $n\n**सूत्र:**\n  tₙ = a + (n - 1)d\n**पायरी-पायरीने हल:**\n  १) t_$n = $a + ($n - 1) × $d\n  २) t_$n = $a + ${n - 1} × $d = $a + ${(n - 1) * d} = $tn\n**अंतिम उत्तर:**\n  दिलेल्या अंकगणिती श्रेढीचे ${n}वे पद t_$n = $tn आहे."
                Medium.HINDI -> "**दिया है:**\n  a = $a, d = $d, n = $n\n**सूत्र:**\n  tₙ = a + (n - 1)d\n**चरणबद्ध हल:**\n  1) t_$n = $a + ($n - 1) × $d = $a + ${(n - 1) * d} = $tn\n**अंतिम उत्तर:**\n  श्रृंखला का ${n}वाँ पद $tn है।"
                Medium.ENGLISH -> "**Given:**\n  a = $a, d = ${a + d} - $a = $d, n = $n\n**Formula:**\n  tₙ = a + (n - 1)d\n**Step-by-step Calculation:**\n  1) t_$n = $a + ($n - 1) × $d\n  2) t_$n = $a + ${(n - 1) * d} = $tn\n**Final Answer Statement:**\n  The ${n}th term of the given A.P. is $tn."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 2, q, opts.first, opts.second, "t_$n = $tn", sol))
        }

        val apSumCases = listOf(
            Triple(3, 4, 20), Triple(5, 5, 16), Triple(2, 6, 15), Triple(4, 3, 22),
            Triple(6, 4, 18), Triple(1, 5, 24), Triple(7, 2, 21), Triple(10, 4, 14)
        )
        apSumCases.forEach { (a, d, n) ->
            val sn = (n * (2 * a + (n - 1) * d)) / 2
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] एका अंकगणिती श्रेढीत a = $a आणि सामान्य फरक d = $d आहे, तर पहिल्या $n पदांची बेरीज (S_$n) काढा."
                Medium.HINDI -> "[3 अंक] एक अंकगणितीय श्रृंखला में a = $a और d = $d है, तो प्रथम $n पदों का योगफल (S_$n) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] In an A.P., a = $a and common difference d = $d. Find the sum of the first $n terms (S_$n)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "सूत्र Sₙ = (n/2)[2a + (n - 1)d] वापरून S_$n = ($n/2)[${2 * a} + ${(n - 1) * d}] = $sn ही अचूक बेरीज मिळते.",
                    "कंसात 2a ऐवजी फक्त a वापरल्याने बेरीज कमी होऊन ${(n * (a + (n - 1) * d)) / 2} येते.",
                    "बाहेर n/2 ने न गुणता फक्त n ने गुणल्याने दुप्पट चुकीचे मूल्य ${sn * 2} मिळते.",
                    "(n - 1) ऐवजी n वापरल्याने प्रत्येक पदात d ची वाढ होऊन ${sn + n * d / 2} असे उत्तर येते."
                )
                Medium.HINDI -> listOf(
                    "सूत्र Sₙ = (n/2)[2a + (n - 1)d] से S_$n = ($n/2)[${2 * a} + ${(n - 1) * d}] = $sn प्राप्त होता है।",
                    "कोष्ठक में 2a के बजाय केवल a लेने पर कम योगफल ${(n * (a + (n - 1) * d)) / 2} आता है।",
                    "n/2 से गुणा करने के बजाय n से गुणा करने पर दुगुना गलत मान ${sn * 2} मिलता है।",
                    "(n - 1) की जगह n लेने से त्रुटिपूर्ण उत्तर प्राप्त होता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Substituting into Sₙ = (n/2)[2a + (n - 1)d] gives ($n/2)[${2 * a} + ${(n - 1) * d}] = $sn.",
                    "Writing a instead of 2a inside the bracket reduces the sum incorrectly to ${(n * (a + (n - 1) * d)) / 2}.",
                    "Forgetting the /2 factor outside doubles the answer wrongly to ${sn * 2}.",
                    "Replacing (n - 1)d with nd yields an inflated incorrect sum."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 19 + d * 11 + n)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  a = $a, d = $d, n = $n\n**सूत्र:**\n  Sₙ = (n/2) [2a + (n - 1)d]\n**पायरी-पायरीने हल:**\n  १) S_$n = ($n/2) [2($a) + ($n - 1) × $d]\n  २) S_$n = ($n/2) [${2 * a} + ${(n - 1) * d}] = ($n/2) × ${2 * a + (n - 1) * d}\n  ३) S_$n = $sn\n**अंतिम उत्तर:**\n  पहिल्या $n पदांची बेरीज S_$n = $sn आहे."
                Medium.HINDI -> "**दिया है:**\n  a = $a, d = $d, n = $n\n**सूत्र:**\n  Sₙ = (n/2)[2a + (n - 1)d]\n**चरणबद्ध हल:**\n  1) S_$n = ($n/2)[${2 * a} + ${(n - 1) * d}] = $sn\n**अंतिम उत्तर:**\n  प्रथम $n पदों का योगफल S_$n = $sn है।"
                Medium.ENGLISH -> "**Given:**\n  a = $a, d = $d, n = $n\n**Formula:**\n  Sₙ = (n/2)[2a + (n - 1)d]\n**Step-by-step Calculation:**\n  1) S_$n = ($n/2)[2($a) + ($n - 1)$d]\n  2) S_$n = ($n/2) × ${2 * a + (n - 1) * d} = $sn\n**Final Answer Statement:**\n  Sum of first $n terms S_$n = $sn."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 3, q, opts.first, opts.second, "S_$n = $sn", sol))
        }

        val apWordCases = listOf(
            Triple(20, 2, 27), Triple(24, 3, 25), Triple(18, 4, 22), Triple(30, 5, 18),
            Triple(15, 2, 30), Triple(22, 2, 26), Triple(25, 3, 20), Triple(16, 4, 24)
        )
        apWordCases.forEach { (a, d, n) ->
            val sn = (n * (2 * a + (n - 1) * d)) / 2
            val nth = a + (n - 1) * d
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका नाट्यगृहात पहिल्या रांगेत $a खुर्च्या, दुसऱ्या रांगेत ${a + d} खुर्च्या आणि तिसऱ्या रांगेत ${a + 2 * d} खुर्च्या आहेत. एकूण $n रांगा असल्यास शेवटच्या रांगेत व संपूर्ण नाट्यगृहात एकूण किती खुर्च्या असतील?"
                Medium.HINDI -> "[HOTS • 5 अंक] एक सभागार की पहली पंक्ति में $a, दूसरी में ${a + d} तथा तीसरी में ${a + 2 * d} कुर्सियाँ हैं। यदि कुल $n पंक्तियाँ हों, तो अंतिम पंक्ति और कुल कुर्सियों की संख्या ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] An auditorium has $a seats in row 1, ${a + d} in row 2, ${a + 2 * d} in row 3, continuing in A.P. for $n rows. Find seats in the ${n}th row and total seating capacity."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "a = $a, d = $d असल्याने t_$n = $nth खुर्च्या शेवटच्या रांगेत व S_$n = $sn एकूण खुर्च्या संपूर्ण नाट्यगृहात असतील.",
                    "शेवटच्या रांगेतील खुर्च्या ${nth - d} मानल्याने एकूण बेरीज चुकून ${sn - n} मिळते.",
                    "tₙ आणि Sₙ यांची किंमत उलटी केल्यास शेवटच्या रांगेत $sn व एकूण $nth खुर्च्या असा अशक्य निष्कर्ष निघतो.",
                    "प्रत्येक रांगेत सारख्याच ($a) खुर्च्या मानून गुणाकार केल्यास केवळ ${a * n} असा चुकीचा आकडा येतो."
                )
                Medium.HINDI -> listOf(
                    "a = $a, d = $d से अंतिम पंक्ति में t_$n = $nth कुर्सियाँ और कुल S_$n = $sn कुर्सियाँ होंगी।",
                    "अंतिम पंक्ति की गणना में tₙ = a + nd रखने से ${nth + d} कुर्सियाँ प्राप्त होती हैं जो गलत है।",
                    "प्रत्येक पंक्ति में समान $a कुर्सियाँ मानने पर कुल संख्या ${a * n} आती है।",
                    "Sₙ सूत्र में /2 छोड़ने पर कुल कुर्सियाँ ${sn * 2} प्राप्त होने की गलती होती है।"
                )
                Medium.ENGLISH -> listOf(
                    "With a = $a and d = $d, the ${n}th row has t_$n = $nth seats and total capacity S_$n = $sn seats.",
                    "Using tₙ = a + nd shifts the last row count to ${nth + d} and distorts S_$n.",
                    "Assuming constant $a seats per row wrongly yields ${a * n} total seats.",
                    "Omitting the 1/2 multiplier in Sₙ doubles the auditorium capacity to ${sn * 2}."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 37 + n)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  रांगांमधील खुर्च्या: $a, ${a + d}, ${a + 2 * d}, ... ही अंकगणिती श्रेढी आहे.\n  a = $a, d = $d, n = $n\n**सूत्र:**\n  १) tₙ = a + (n - 1)d   २) Sₙ = (n/2)[2a + (n - 1)d]\n**पायरी-पायरीने हल:**\n  पायरी १: t_$n = $a + ($n - 1) × $d = $a + ${(n - 1) * d} = $nth खुर्च्या\n  पायरी २: S_$n = ($n/2) × ($a + $nth) = ($n/2) × ${a + nth} = $sn खुर्च्या\n**अंतिम उत्तर:**\n  ${n}व्या रांगेत $nth खुर्च्या आणि संपूर्ण नाट्यगृहात एकूण $sn खुर्च्या आहेत."
                Medium.HINDI -> "**दिया है:**\n  a = $a, d = $d, n = $n\n**सूत्र:**\n  tₙ = a + (n - 1)d तथा Sₙ = (n/2)(t₁ + tₙ)\n**चरणबद्ध हल:**\n  1) t_$n = $a + (${n - 1})×$d = $nth कुर्सियाँ\n  2) S_$n = ($n/2) × ($a + $nth) = $sn कुर्सियाँ\n**अंतिम उत्तर:**\n  ${n}वीं पंक्ति में $nth और कुल $sn कुर्सियाँ हैं।"
                Medium.ENGLISH -> "**Given:**\n  Seats per row form A.P. $a, ${a + d}, ${a + 2 * d}, ... ⇒ a = $a, d = $d, n = $n\n**Formula:**\n  tₙ = a + (n - 1)d and Sₙ = (n/2)[t₁ + tₙ]\n**Step-by-step Calculation:**\n  1) t_$n = $a + ($n - 1)$d = $nth seats\n  2) S_$n = ($n/2)($a + $nth) = $sn seats\n**Final Answer Statement:**\n  Row $n$ has $nth seats and total auditorium capacity is $sn seats."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 5, q, opts.first, opts.second, "t_$n=$nth, S_$n=$sn", sol))
        }

        // =========================================================================
        // CHAPTER 4: Financial Planning (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val gstInvoiceCases = listOf(
            1000 to 18, 2000 to 12, 5000 to 18, 4000 to 5, 3000 to 12,
            2500 to 28, 1500 to 18, 6000 to 5, 8000 to 12, 4000 to 18
        )
        gstInvoiceCases.forEach { (taxable, rate) ->
            val gstAmt = (taxable * rate) / 100
            val half = gstAmt / 2
            val total = taxable + gstAmt
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] एका वस्तूची करपात्र किंमत ₹$taxable असून GST दर $rate% आहे. CGST, SGST आणि ग्राहकासाठी एकूण बिल रक्कम काढा."
                Medium.HINDI -> "[2 अंक] किसी वस्तु का करयोग्य मूल्य ₹$taxable है तथा GST दर $rate% है। CGST, SGST और कुल बिल राशि ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] The taxable value of an article is ₹$taxable and GST rate is $rate%. Calculate CGST, SGST, and total invoice amount."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "एकूण GST = ₹$gstAmt (CGST = ₹$half व SGST = ₹$half), त्यामुळे ग्राहकास भरावी लागणारी एकूण किंमत = $taxable + $gstAmt = ₹$total मिळते.",
                    "CGST आणि SGST प्रत्येकी पूर्ण ₹$gstAmt मानल्याने कर दुप्पट होऊन बिल ₹${taxable + 2 * gstAmt} चुकून मिळते.",
                    "करपात्र किमतीतून GST वजा केल्याने कमी केलेली चुकीची किंमत ₹${taxable - gstAmt} मिळते.",
                    "फक्त CGST = ₹$half जोडून SGST वगळल्याने अर्धवट किंमत ₹${taxable + half} येते."
                )
                Medium.HINDI -> listOf(
                    "कुल GST = ₹$gstAmt (CGST = ₹$half, SGST = ₹$half) है; अतः कर सहित कुल बिल = ₹$total होगा।",
                    "CGST और SGST दोनों को ₹$gstAmt लेने से दुगुना कर जुड़कर ₹${taxable + 2 * gstAmt} आता है।",
                    "कर जोड़ने के बजाय घटाने पर ₹${taxable - gstAmt} त्रुटिपूर्ण राशि आती है।",
                    "केवल आधा कर (CGST) जोड़ने से बिल ₹${taxable + half} अधूरा निकलता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Total GST is ₹$gstAmt (CGST = ₹$half and SGST = ₹$half), making the total invoice value $taxable + $gstAmt = ₹$total.",
                    "Charging ₹$gstAmt each for CGST and SGST doubles the tax wrongly to ₹${taxable + 2 * gstAmt}.",
                    "Subtracting GST instead of adding yields an under-billed value of ₹${taxable - gstAmt}.",
                    "Adding only CGST (₹$half) and omitting SGST leaves the total short at ₹${taxable + half}."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = taxable + rate)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  करपात्र किंमत = ₹$taxable, GST दर = $rate%\n**सूत्र:**\n  GST = (करपात्र किंमत × दर) / 100 ; CGST = SGST = GST / 2\n**पायरी-पायरीने हल:**\n  १) एकूण GST = ($taxable × $rate) / 100 = ₹$gstAmt\n  २) CGST = SGST = ₹$gstAmt / 2 = ₹$half\n  ३) एकूण किंमत = ₹$taxable + ₹$gstAmt = ₹$total\n**अंतिम उत्तर:**\n  CGST = ₹$half, SGST = ₹$half आणि एकूण देय रक्कम ₹$total आहे."
                Medium.HINDI -> "**दिया है:**\n  करयोग्य मूल्य = ₹$taxable, GST = $rate%\n**चरणबद्ध हल:**\n  1) कुल GST = ₹$gstAmt\n  2) CGST = SGST = ₹$half\n  3) कुल राशि = $taxable + $gstAmt = ₹$total\n**अंतिम उत्तर:**\n  CGST = ₹$half, SGST = ₹$half और कुल बिल ₹$total है।"
                Medium.ENGLISH -> "**Given:**\n  Taxable Value = ₹$taxable, GST Rate = $rate%\n**Formula:**\n  GST = (Rate/100) × Taxable Value ; CGST = SGST = GST / 2\n**Step-by-step Calculation:**\n  1) Total GST = ($rate/100) × $taxable = ₹$gstAmt\n  2) CGST = SGST = ₹$half\n  3) Total Invoice = $taxable + $gstAmt = ₹$total\n**Final Answer Statement:**\n  CGST = ₹$half, SGST = ₹$half, and Total Price = ₹$total."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 2, q, opts.first, opts.second, "CGST=₹$half, Total=₹$total", sol))
        }

        val itcCases = listOf(
            Triple(1800, 2250, "Trader A"), Triple(3200, 4100, "Trader B"), Triple(4500, 5600, "Medha Enterprises"),
            Triple(6000, 7800, "Prakash Electronics"), Triple(2400, 3150, "Sahyadri Traders"),
            Triple(5400, 6900, "Kiran Distributors"), Triple(7200, 9000, "Omkar Stores"), Triple(8500, 10200, "Anand Agencies")
        )
        itcCases.forEach { (itc, outTax, trader) ->
            val payable = outTax - itc
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] '$trader' ने खरेदीच्या वेळी ₹$itc इतका Input Tax (ITC) भरला व विक्री करताना ₹$outTax Output Tax गोळा केला, तर शासनास देय GST, CGST व SGST काढा."
                Medium.HINDI -> "[3 अंक] '$trader' ने खरीद पर ₹$itc इनपुट टैक्स (ITC) दिया और बिक्री पर ₹$outTax आउटपुट टैक्स एकत्र किया। सरकार को देय GST, CGST व SGST ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] '$trader' paid ₹$itc as Input Tax (ITC) at purchase and collected ₹$outTax Output Tax on sales. Find Payable GST, CGST, and SGST."
            }
            val halfPay = payable / 2
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "देय GST = Output Tax - ITC = $outTax - $itc = ₹$payable असल्याने CGST = ₹$halfPay आणि SGST = ₹$halfPay भरावे लागतील.",
                    "Output Tax व ITC यांची बेरीज केल्याने देय कर ₹${outTax + itc} असा अवाजवी येतो.",
                    "पूर्ण Output Tax ₹$outTax शासनास जमा मानल्याने ITC चा लाभ नाकारला जातो.",
                    "फक्त ITC ₹$itc हाच देय कर मानल्याने कर मोजणी चुकते."
                )
                Medium.HINDI -> listOf(
                    "देय GST = Output Tax - ITC = $outTax - $itc = ₹$payable तथा CGST = ₹$halfPay एवं SGST = ₹$halfPay है।",
                    "आउटपुट और इनपुट कर को जोड़ने पर ₹${outTax + itc} गलत देय राशि प्राप्त होती है।",
                    "ITC घटाए बिना पूरा ₹$outTax देय मानने से दोहरे कराधान की त्रुटि होती है।",
                    "केवल ITC ₹$itc को देय कर मान लेना नियम के विरुद्ध है।"
                )
                Medium.ENGLISH -> listOf(
                    "Payable GST = Output Tax - ITC = $outTax - $itc = ₹$payable, which splits equally into CGST = ₹$halfPay and SGST = ₹$halfPay.",
                    "Adding Output Tax and ITC wrongly yields ₹${outTax + itc} payable to the government.",
                    "Ignoring Input Tax Credit charges the entire ₹$outTax again erroneously.",
                    "Reporting ₹$itc directly as payable tax ignores the output tax collected on sales."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = itc + outTax)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  Input Tax Credit (ITC) = ₹$itc ; Output Tax = ₹$outTax\n**सूत्र:**\n  देय GST = Output Tax - ITC ; CGST = SGST = देय GST / 2\n**पायरी-पायरीने हल:**\n  १) देय GST = ₹$outTax - ₹$itc = ₹$payable\n  २) CGST = ₹$payable / 2 = ₹$halfPay ; SGST = ₹$halfPay\n**अंतिम उत्तर:**\n  देय GST = ₹$payable (CGST = ₹$halfPay व SGST = ₹$halfPay)."
                Medium.HINDI -> "**दिया है:**\n  ITC = ₹$itc, Output Tax = ₹$outTax\n**सूत्र:**\n  देय GST = Output Tax - ITC\n**चरणबद्ध हल:**\n  1) देय GST = $outTax - $itc = ₹$payable\n  2) CGST = SGST = ₹$halfPay\n**अंतिम उत्तर:**\n  देय GST = ₹$payable (प्रत्येक CGST/SGST = ₹$halfPay)।"
                Medium.ENGLISH -> "**Given:**\n  ITC = ₹$itc ; Output Tax = ₹$outTax\n**Formula:**\n  Payable GST = Output Tax - ITC\n**Step-by-step Calculation:**\n  1) Payable GST = $outTax - $itc = ₹$payable\n  2) CGST = SGST = $payable / 2 = ₹$halfPay\n**Final Answer Statement:**\n  Payable GST is ₹$payable (CGST = ₹$halfPay, SGST = ₹$halfPay)."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 3, q, opts.first, opts.second, "Payable GST = ₹$payable", sol))
        }

        val shareCases = listOf(
            intArrayOf(150, 100, 120), intArrayOf(100, 100, 150), intArrayOf(200, 100, 110),
            intArrayOf(250, 100, 140), intArrayOf(50, 100, 160), intArrayOf(300, 100, 130),
            intArrayOf(400, 100, 125), intArrayOf(500, 100, 120)
        )
        shareCases.forEach { s ->
            val count = s[0]; val fv = s[1]; val mv = s[2]
            val shareVal = count * mv
            val brokerage = shareVal * 0.002 // 0.2%
            val gstOnBrok = brokerage * 0.18 // 18%
            val totalInv = shareVal + brokerage + gstOnBrok
            val brokStr = "%.2f".format(brokerage)
            val gstStr = "%.2f".format(gstOnBrok)
            val totStr = "%.2f".format(totalInv)
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका गुंतवणूकदाराने ₹$fv दर्शनी किमतीचे $count शेअर्स ₹$mv बाजारभावाने खरेदी केले. दलाली 0.2% व दलालीवर 18% GST असल्यास एकूण गुंतवणूक काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] एक निवेशक ने ₹$fv अंकित मूल्य वाले $count शेयर ₹$mv बाजार मूल्य पर खरीदे। यदि दलाली 0.2% और दलाली पर 18% GST है, तो कुल निवेश ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] An investor bought $count shares of FV ₹$fv at MV ₹$mv with 0.2% brokerage and 18% GST on brokerage. Calculate the total investment."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "शेअर्सची किंमत ₹$shareVal + दलाली ₹$brokStr + दलालीवरील GST ₹$gstStr अशी एकूण गुंतवणूक ₹$totStr मिळते.",
                    "शेअर्सची किंमत बाजारभावाऐवजी दर्शनी किमतीने (FV ₹$fv) मोजल्याने गुंतवणूक ₹${count * fv} इतकी चुकीची येते.",
                    "संपूर्ण गुंतवणुकीवर 18% GST लावल्याने अवास्तव मोठी कर रक्कम जोडली जाते.",
                    "खरेदीत दलाली व GST जोडण्याऐवजी वजा केल्याने चुकीचे उत्तर येते."
                )
                Medium.HINDI -> listOf(
                    "शेयर मूल्य ₹$shareVal + दलाली ₹$brokStr + दलाली पर GST ₹$gstStr जोड़ने पर कुल निवेश ₹$totStr प्राप्त होता है।",
                    "शेयर मूल्य MV के बजाय FV (₹$fv) से गिनने पर गलत निवेश ₹${count * fv} प्राप्त होता है।",
                    "दलाली के बजाय पूरे ₹$shareVal पर 18% GST जोड़ने की बड़ी गलती होती है।",
                    "खरीद के समय दलाली व GST को जोड़ने के बजाय घटा दिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "Share value ₹$shareVal + 0.2% brokerage ₹$brokStr + 18% GST on brokerage ₹$gstStr sums to ₹$totStr total investment.",
                    "Evaluating shares at FV ₹$fv instead of MV ₹$mv wrongly yields ₹${count * fv}.",
                    "Applying 18% GST on the entire share value ₹$shareVal instead of brokerage grossly inflates the cost.",
                    "Subtracting brokerage and GST during purchase reduces the investment below share value erroneously."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = count + mv)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  शेअर्स = $count, FV = ₹$fv, MV = ₹$mv, दलाली = 0.2%, GST = 18%\n**पायरी-पायरीने हल:**\n  १) शेअर्सची खरेदी किंमत = $count × $mv = ₹$shareVal\n  २) दलाली (0.2%) = ₹$shareVal × (0.2/100) = ₹$brokStr\n  ३) दलालीवरील GST (18%) = ₹$brokStr × (18/100) = ₹$gstStr\n  ४) एकूण गुंतवणूक = $shareVal + $brokStr + $gstStr = ₹$totStr\n**अंतिम उत्तर:**\n  एकूण गुंतवणूक ₹$totStr आहे."
                Medium.HINDI -> "**दिया है:**\n  शेयर = $count, MV = ₹$mv, दलाली = 0.2%, GST = 18%\n**चरणबद्ध हल:**\n  1) शेयर मूल्य = ₹$shareVal\n  2) दलाली = ₹$brokStr ; GST = ₹$gstStr\n  3) कुल निवेश = $shareVal + $brokStr + $gstStr = ₹$totStr\n**अंतिम उत्तर:**\n  कुल निवेश ₹$totStr है।"
                Medium.ENGLISH -> "**Given:**\n  Shares = $count, FV = ₹$fv, MV = ₹$mv, Brokerage = 0.2%, GST = 18%\n**Step-by-step Calculation:**\n  1) Cost of $count shares = $count × $mv = ₹$shareVal\n  2) Brokerage = 0.2% of $shareVal = ₹$brokStr\n  3) GST on brokerage = 18% of $brokStr = ₹$gstStr\n  4) Total Investment = $shareVal + $brokStr + $gstStr = ₹$totStr\n**Final Answer Statement:**\n  Total investment is ₹$totStr."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 5, q, opts.first, opts.second, "Investment = ₹$totStr", sol))
        }

        // =========================================================================
        // CHAPTER 5: Probability (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val ticketProbCases = listOf(
            Triple(10, 2, "1/2"), Triple(15, 3, "1/3"), Triple(20, 4, "1/4"), Triple(25, 5, "1/5"),
            Triple(30, 6, "1/6"), Triple(18, 3, "1/3"), Triple(24, 6, "1/6"), Triple(12, 4, "1/4"),
            Triple(16, 4, "1/4"), Triple(28, 7, "1/7")
        )
        ticketProbCases.forEach { (n, div, frac) ->
            val fav = n / div
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] १ ते $n क्रमांकाच्या तिकिटांमधून एक तिकीट यादृच्छिकपणे काढले तर ते $div च्या पटीतील असण्याची संभाव्यता नमुना अवकाशासह काढा."
                Medium.HINDI -> "[2 अंक] 1 से $n तक अंकित टिकटों में से एक टिकट यादृच्छिक निकाला गया। $div का गुणज आने की संभाव्यता प्रतिदर्श समष्टि सहित ज्ञात करें।"
                Medium.ENGLISH -> "[2 Marks] A ticket is drawn at random from tickets numbered 1 to $n. Write n(S), event A (multiple of $div), and calculate P(A)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "नमुना अवकाश n(S) = $n आणि $div च्या पटीतील तिकिटे n(A) = $fav असल्याने P(A) = $fav/$n = $frac मिळते.",
                    "n(S) व n(A) उलटे घेऊन P(A) = $n/$fav मिळते, जे संभाव्यता ≤ 1 या नियमाविरुद्ध आहे.",
                    "अनुकूल घटकात स्वतः $div ही संख्या वगळल्याने n(A) = ${fav - 1} अशी मोजणी चूक होते.",
                    "फक्त पहिल्या व शेवटच्या तिकिटाची मोजणी केल्याने 2/$n अशी चुकीची संभाव्यता येते."
                )
                Medium.HINDI -> listOf(
                    "कुल परिणाम n(S) = $n और $div के गुणज n(A) = $fav होने से P(A) = $fav/$n = $frac प्राप्त होता है।",
                    "अनुपात उलटकर $n/$fav लेने से संभाव्यता 1 से अधिक हो जाती है जो असंभव है।",
                    "स्वयं $div को न गिनने से अनुकूल परिणाम ${fav - 1} कम रह जाते हैं।",
                    "संभाव्यता को सीधे 1/$n लिखकर सभी गुणजों की उपेक्षा की गई है।"
                )
                Medium.ENGLISH -> listOf(
                    "Since n(S) = $n and multiples of $div give n(A) = $fav, formula P(A) = n(A)/n(S) yields $fav/$n = $frac.",
                    "Inverting to n(S)/n(A) gives $n/$fav, which violates 0 ≤ P(A) ≤ 1.",
                    "Excluding $div itself reduces n(A) wrongly to ${fav - 1}.",
                    "Assuming only one favourable ticket gives an incorrect probability of 1/$n."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = n * 13 + div)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  नमुना अवकाश S = {1, 2, ..., $n} ⇒ n(S) = $n\n**सूत्र:**\n  P(A) = n(A) / n(S)\n**पायरी-पायरीने हल:**\n  १) घटना A: काढलेले तिकीट $div च्या पटीत असणे\n  २) एकूण अनुकूल घटक n(A) = $n / $div = $fav\n  ३) P(A) = $fav / $n = $frac\n**अंतिम उत्तर:**\n  आवश्यक संभाव्यता P(A) = $frac आहे."
                Medium.HINDI -> "**दिया है:**\n  n(S) = $n\n**सूत्र:**\n  P(A) = n(A) / n(S)\n**चरणबद्ध हल:**\n  1) $div के गुणजों की संख्या n(A) = $fav\n  2) P(A) = $fav / $n = $frac\n**अंतिम उत्तर:**\n  संभाव्यता P(A) = $frac है।"
                Medium.ENGLISH -> "**Given:**\n  Sample space S = {1, 2, ..., $n} ⇒ n(S) = $n\n**Formula:**\n  P(A) = n(A) / n(S)\n**Step-by-step Calculation:**\n  1) Favourable multiples of $div: n(A) = $fav\n  2) P(A) = $fav / $n = $frac\n**Final Answer Statement:**\n  Required probability P(A) = $frac."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 2, q, opts.first, opts.second, "P(A) = $frac", sol))
        }

        val ballBagCases = listOf(
            3 to 5, 4 to 6, 5 to 7, 6 to 4, 2 to 6, 4 to 8, 5 to 5, 7 to 5
        )
        ballBagCases.forEach { (red, blue) ->
            val total = red + blue
            val g = gcd(red, total)
            val ans = "${red / g}/${total / g}"
            val blueAns = "${blue / gcd(blue, total)}/${total / gcd(blue, total)}"
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] एका पिशवीत $red लाल आणि $blue निळे चेंडू आहेत. त्यातून एक चेंडू काढला असता तो लाल चेंडू असण्याची संभाव्यता P(A) आणि लाल नसण्याची संभाव्यता P(Ā) काढा."
                Medium.HINDI -> "[3 अंक] एक थैले में $red लाल और $blue नीली गेंदें हैं। एक गेंद निकालने पर लाल गेंद होने की संभाव्यता P(A) तथा लाल न होने की संभाव्यता ज्ञात करें।"
                Medium.ENGLISH -> "[3 Marks] A bag contains $red red and $blue blue balls. One ball is drawn at random. Find P(red ball) and P(not red ball)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "n(S) = $total व n(A) = $red असल्याने P(लाल) = $ans आणि P(लाल नसणे) = 1 - $ans = $blueAns मिळते.",
                    "लाल आणि निळ्या चेंडूंचे गुणोत्तर $red/$blue घेतल्याने नमुना अवकाश n(S) = $total दुर्लक्षित होतो.",
                    "P(लाल) आणि P(निळा) उलट लिहिल्याने लाल चेंडूची संभाव्यता $blueAns दर्शवली आहे.",
                    "चेंडूंची वजाबाकी केल्याने n(S) = ${abs(blue - red)} अशी चुकीची मांडणी होते."
                )
                Medium.HINDI -> listOf(
                    "n(S) = $total व n(A) = $red होने से P(लाल) = $ans और पूरक घटना P(Ā) = 1 - $ans = $blueAns प्राप्त होती है।",
                    "कुल संख्या की बजाय $red/$blue लेने से सूत्र-त्रुटि होती है।",
                    "लाल के स्थान पर नीली गेंदों का अनुपात $blueAns लिखा गया है।",
                    "पूरक संभाव्यता 1 + $ans करने पर मान 1 से बड़ा आता है जो गलत है।"
                )
                Medium.ENGLISH -> listOf(
                    "With n(S) = $total and n(A) = $red, P(red) = $ans and complementary P(not red) = 1 - $ans = $blueAns.",
                    "Taking ratio $red/$blue ignores the total sample space n(S) = $total.",
                    "Swapping ball counts assigns blue's probability $blueAns to red mistakenly.",
                    "Adding $ans + 1 gives a complementary probability exceeding 1."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = red * 17 + blue)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  लाल चेंडू = $red, निळे चेंडू = $blue ⇒ n(S) = $red + $blue = $total\n**सूत्र:**\n  P(A) = n(A)/n(S) ; P(Ā) = 1 - P(A)\n**पायरी-पायरीने हल:**\n  १) P(लाल) = $red / $total = $ans\n  २) P(लाल नाही) = 1 - ($ans) = $blueAns\n**अंतिम उत्तर:**\n  P(लाल) = $ans आणि P(लाल नाही) = $blueAns."
                Medium.HINDI -> "**दिया है:**\n  n(S) = $red + $blue = $total, n(A) = $red\n**चरणबद्ध हल:**\n  1) P(लाल) = $red/$total = $ans\n  2) P(लाल नहीं) = 1 - $ans = $blueAns\n**अंतिम उत्तर:**\n  P(A) = $ans तथा P(Ā) = $blueAns."
                Medium.ENGLISH -> "**Given:**\n  Red = $red, Blue = $blue ⇒ Total n(S) = $total\n**Formula:**\n  P(A) = n(A) / n(S) and P(Ā) = 1 - P(A)\n**Step-by-step Calculation:**\n  1) P(red) = $red / $total = $ans\n  2) P(not red) = 1 - ($ans) = $blueAns\n**Final Answer Statement:**\n  P(red) = $ans and P(not red) = $blueAns."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 3, q, opts.first, opts.second, "P=$ans, P'=$blueAns", sol))
        }

        val twoDiceCases = listOf(
            Triple("sum is 7", 6, "1/6"),
            Triple("sum is at least 10", 6, "1/6"),
            Triple("sum is a multiple of 5", 7, "7/36"),
            Triple("same digit appears on both dice (doublet)", 6, "1/6"),
            Triple("sum is 9", 4, "1/9"),
            Triple("sum is less than or equal to 4", 6, "1/6"),
            Triple("sum is 11", 2, "1/18"),
            Triple("digit on first die is greater than second die", 15, "5/12")
        )
        twoDiceCases.forEach { (condEn, fav, ans) ->
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] दोन फासे एकाच वेळी फेकले असता n(S) = 36 मिळते. वरच्या पृष्ठभागावरील अंकांबाबत अट '$condEn' पूर्ण होण्याची संभाव्यता काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] दो पासे एक साथ फेंकने पर n(S) = 36 है। शर्त '$condEn' की संभाव्यता चरणबद्ध ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] Two dice are rolled simultaneously (n(S) = 36). Find the probability that '$condEn'."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "एकूण जोड्या n(S) = 36 पैकी अनुकूल जोड्या n(A) = $fav मिळतात; म्हणून P(A) = $fav/36 = $ans ही अचूक संभाव्यता आहे.",
                    "दोन फाशांसाठी n(S) = 12 घेतल्याने चुकीची संभाव्यता $fav/12 मिळते.",
                    "अनुकूल घटक न मोजता फक्त 1/36 घेतल्याने सर्व जोड्या सुटतात.",
                    "n(A) मोजताना क्रमवार जोड्या (a,b) व (b,a) वेगळ्या न धरल्याने उत्तर अर्धे चुकते."
                )
                Medium.HINDI -> listOf(
                    "कुल परिणाम n(S) = 36 में से अनुकूल युग्म n(A) = $fav हैं; अतः P(A) = $fav/36 = $ans सही संभाव्यता है।",
                    "दो पासों के लिए n(S) = 6 + 6 = 12 लेने से उत्तर $fav/12 गलत आता है।",
                    "अनुकूल परिणाम केवल 1 मानने से संभाव्यता 1/36 प्राप्त होती है।",
                    "(a, b) और (b, a) को एक ही मानने से अनुकूल युग्म कम रह जाते हैं।"
                )
                Medium.ENGLISH -> listOf(
                    "Out of n(S) = 36 ordered pairs, $fav pairs satisfy the condition; hence P(A) = $fav/36 = $ans.",
                    "Taking n(S) = 6 + 6 = 12 instead of 6×6 produces an invalid probability $fav/12.",
                    "Counting (a,b) and (b,a) as a single outcome undercounts n(A) erroneously.",
                    "Assuming only 1 favourable pair gives 1/36 instead of $ans."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = fav * 29 + ans.hashCode())
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  दोन फासे फेकले ⇒ n(S) = 6 × 6 = 36\n**सूत्र:**\n  P(A) = n(A) / n(S)\n**पायरी-पायरीने हल:**\n  १) अट '$condEn' साठी अनुकूल जोड्यांची संख्या n(A) = $fav\n  २) P(A) = $fav / 36 = $ans\n**अंतिम उत्तर:**\n  आवश्यक संभाव्यता $ans आहे."
                Medium.HINDI -> "**दिया है:**\n  n(S) = 6 × 6 = 36\n**चरणबद्ध हल:**\n  1) अनुकूल युग्म n(A) = $fav\n  2) P(A) = $fav / 36 = $ans\n**अंतिम उत्तर:**\n  संभाव्यता $ans है।"
                Medium.ENGLISH -> "**Given:**\n  Sample space for two dice: n(S) = 6 × 6 = 36\n**Formula:**\n  P(A) = n(A) / n(S)\n**Step-by-step Calculation:**\n  1) Favourable ordered pairs for '$condEn': n(A) = $fav\n  2) P(A) = $fav / 36 = $ans\n**Final Answer Statement:**\n  Required probability is $ans."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 5, q, opts.first, opts.second, "P(A) = $fav/36 = $ans", sol))
        }

        // =========================================================================
        // CHAPTER 6: Statistics (26 unique: 10×2M, 8×3M, 8×5M)
        // =========================================================================
        val pieAngleCases = listOf(
            Triple(120, 360, 120), Triple(90, 360, 90), Triple(60, 360, 60), Triple(100, 400, 90),
            Triple(50, 200, 90), Triple(45, 180, 90), Triple(60, 180, 120), Triple(30, 180, 60),
            Triple(80, 400, 72), Triple(150, 500, 108)
        )
        pieAngleCases.forEach { (comp, tot, angle) ->
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] एका वृत्तालेखात (Pie Diagram) सर्व घटकांची एकूण बेरीज $tot असून त्यापैकी एका घटकाचे मूल्य $comp आहे, तर त्याचा केंद्रीय कोन (θ) सूत्रानुसार काढा."
                Medium.HINDI -> "[2 अंक] एक वृत्तालेख (Pie Diagram) में सभी घटकों का कुल योग $tot और एक घटक का मान $comp है। इसका केंद्रीय कोण (θ) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] In a pie diagram, total value of all components is $tot and a specific component is $comp. Calculate its central angle (θ)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "सूत्र θ = (घटक / एकूण) × 360° वापरून ($comp/$tot) × 360° = ${angle}° हा केंद्रीय कोन मिळतो.",
                    "360° ऐवजी 100 ने गुणल्याने टक्केवारी ${(comp * 100) / tot}% ही अंश म्हणून चुकून घेतली जाते.",
                    "180° अर्धवर्तुळ कोनाने गुणल्याने निम्मा कोन ${angle / 2}° मिळतो.",
                    "गुणोत्तर उलटे ($tot/$comp) घेतल्याने 360° पेक्षा मोठा अशक्य कोन येतो."
                )
                Medium.HINDI -> listOf(
                    "सूत्र θ = (घटक/कुल योग) × 360° से ($comp/$tot) × 360° = ${angle}° केंद्रीय कोण प्राप्त होता है।",
                    "360° के स्थान पर 100 से गुणा करने पर केवल प्रतिशत ${(comp * 100) / tot} प्राप्त होता है, कोण नहीं।",
                    "180° से गुणा करने के कारण आधा कोण ${angle / 2}° आता है।",
                    "अनुपात उलटने पर 360° से अधिक मान आता है जो वृत्तालेख में असंभव है।"
                )
                Medium.ENGLISH -> listOf(
                    "Applying θ = (component / total) × 360° computes ($comp / $tot) × 360° = ${angle}° central angle.",
                    "Multiplying by 100 instead of 360° gives the percentage ${(comp * 100) / tot}% rather than degrees.",
                    "Using 180° instead of 360° halves the true central angle to ${angle / 2}°.",
                    "Inverting the ratio to ($tot / $comp) × 360° yields an impossible angle over 360°."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = comp + tot)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  घटकाचे मूल्य = $comp, एकूण मूल्य = $tot\n**सूत्र:**\n  केंद्रीय कोन θ = (घटकाचे मूल्य / एकूण मूल्य) × 360°\n**पायरी-पायरीने हल:**\n  १) θ = ($comp / $tot) × 360°\n  २) θ = ${angle}°\n**अंतिम उत्तर:**\n  संबंधित घटकाचा केंद्रीय कोन ${angle}° असेल."
                Medium.HINDI -> "**दिया है:**\n  घटक = $comp, कुल योग = $tot\n**सूत्र:**\n  θ = (घटक / कुल) × 360°\n**चरणबद्ध हल:**\n  1) θ = ($comp / $tot) × 360° = ${angle}°\n**अंतिम उत्तर:**\n  केंद्रीय कोण ${angle}° है।"
                Medium.ENGLISH -> "**Given:**\n  Component = $comp, Total = $tot\n**Formula:**\n  Central angle θ = (Component / Total) × 360°\n**Step-by-step Calculation:**\n  1) θ = ($comp / $tot) × 360° = ${angle}°\n**Final Answer Statement:**\n  Central angle of the component is ${angle}°."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 2, q, opts.first, opts.second, "θ = ${angle}°", sol))
        }

        val statMeanCases = listOf(
            intArrayOf(10, 20, 30, 40, 50), intArrayOf(12, 18, 24, 30, 36),
            intArrayOf(15, 25, 35, 45, 55), intArrayOf(20, 30, 40, 50, 60),
            intArrayOf(8, 16, 24, 32, 40), intArrayOf(14, 21, 28, 35, 42),
            intArrayOf(25, 35, 45, 55, 65), intArrayOf(11, 22, 33, 44, 55)
        )
        statMeanCases.forEach { arr ->
            val sum = arr.sum()
            val mean = sum / arr.size
            val dataStr = arr.joinToString(", ")
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] ५ विद्यार्थ्यांनी मिळवलेले गुण $dataStr आहेत. सूत्र वापरून त्या गुणांचा मध्य (Mean x̄) व मध्यक (Median) काढा."
                Medium.HINDI -> "[3 अंक] 5 विद्यार्थियों के प्राप्तांक $dataStr हैं। सूत्र द्वारा इनका माध्य (Mean) व माध्यिका (Median) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] Five students scored $dataStr marks. Calculate the Mean (x̄) and Median of these scores."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "एकूण बेरीज Σxᵢ = $sum व N = 5 असल्याने मध्य x̄ = $sum/5 = $mean आणि चढत्या क्रमातील मधले पद (मध्यक) देखील $mean मिळते.",
                    "बेरीज $sum ला N = 5 ने न भागता थेट $sum हाच मध्य मानला आहे.",
                    "N = 5 ऐवजी 4 ने भागल्यामुळे चुकीचा मध्य ${sum / 4} मिळतो.",
                    "मध्यक काढताना चढत्या क्रमाशिवाय शेवटचे पद ${arr.last()} निवडले आहे."
                )
                Medium.HINDI -> listOf(
                    "कुल योग Σxᵢ = $sum और N = 5 होने से माध्य x̄ = $sum/5 = $mean तथा मध्य पद (माध्यिका) = $mean प्राप्त होता है।",
                    "माध्य निकालने के लिए N = 5 से भाग न देकर योग $sum ही उत्तर लिखा गया है।",
                    "5 के बजाय 4 से भाग देने पर गलत माध्य ${sum / 4} आता है।",
                    "अंतिम पद ${arr.last()} को ही माध्यिका मान लिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "With Σxᵢ = $sum and N = 5, Mean x̄ = $sum/5 = $mean, and the middle ordered observation gives Median = $mean.",
                    "Omitting division by N = 5 reports total sum $sum instead of Mean.",
                    "Dividing $sum by 4 instead of 5 computes an inaccurate mean of ${sum / 4}.",
                    "Selecting the highest value ${arr.last()} as the Median ignores middle-rank ordering."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = sum)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  निरीक्षणे (चढत्या क्रमाने): $dataStr ; N = 5\n**सूत्र:**\n  मध्य x̄ = Σxᵢ / N\n**पायरी-पायरीने हल:**\n  १) Σxᵢ = $sum\n  २) x̄ = $sum / 5 = $mean\n  ३) N = 5 विषम असल्याने मध्यक = 3रे पद = $mean\n**अंतिम उत्तर:**\n  मध्य = $mean आणि मध्यक = $mean."
                Medium.HINDI -> "**दिया है:**\n  आँकड़े: $dataStr, N = 5\n**चरणबद्ध हल:**\n  1) Σxᵢ = $sum ⇒ x̄ = $sum / 5 = $mean\n  2) मध्य पद (3रा पद) = $mean\n**अंतिम उत्तर:**\n  माध्य = $mean एवं माध्यिका = $mean."
                Medium.ENGLISH -> "**Given:**\n  Scores (ascending): $dataStr ; N = 5\n**Formula:**\n  Mean x̄ = Σxᵢ / N\n**Step-by-step Calculation:**\n  1) Σxᵢ = $sum ⇒ x̄ = $sum / 5 = $mean\n  2) Median = 3rd ordered term = $mean\n**Final Answer Statement:**\n  Mean = $mean and Median = $mean."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 3, q, opts.first, opts.second, "Mean = Median = $mean", sol))
        }

        val groupedCases = listOf(
            intArrayOf(40, 20, 50, 25, 10),
            intArrayOf(30, 10, 40, 20, 10),
            intArrayOf(50, 25, 60, 30, 10),
            intArrayOf(20, 15, 40, 20, 10),
            intArrayOf(60, 30, 70, 25, 10),
            intArrayOf(30, 20, 50, 20, 10),
            intArrayOf(40, 10, 45, 25, 10),
            intArrayOf(50, 20, 60, 25, 10)
        )
        groupedCases.forEach { g ->
            val l = g[0]; val f0 = g[1]; val f1 = g[2]; val f2 = g[3]; val h = g[4]
            val num = (f1 - f0).toDouble()
            val den = (2 * f1 - f0 - f2).toDouble()
            val mode = l + (num / den) * h
            val modeStr = "%.2f".format(mode)
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका वर्गीकृत वारंवारता सारणीत बहुलक वर्ग ${l}-${l + h} असून L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2 आणि h = $h आहे. सूत्राद्वारे बहुलक (Mode) काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] एक वर्गीकृत बारंबारता बंटन में बहुलक वर्ग ${l}-${l + h} है जहाँ L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2 तथा h = $h है। बहुलक (Mode) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] For a grouped frequency table, the modal class is ${l}-${l + h} with L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2, and h = $h. Find the Mode."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "सूत्र Mode = L + [(f₁ - f₀) / (2f₁ - f₀ - f₂)] × h वापरून $l + [(${f1 - f0}) / ${2 * f1 - f0 - f2}] × $h = $modeStr हा अचूक बहुलक मिळतो.",
                    "छेदात 2f₁ ऐवजी फक्त f₁ घेतल्याने अपूर्णांक चुकून बहुलक वर्गाबाहेरचे उत्तर येते.",
                    "अंशात (f₁ + f₀) अशी बेरीज केल्याने चुकीचा मोठा बहुलक मिळतो.",
                    "वर्गांतर h = $h ने गुणणे विसरल्याने उत्तर जवळजवळ $l जवळच राहते."
                )
                Medium.HINDI -> listOf(
                    "सूत्र Mode = L + [(f₁ - f₀)/(2f₁ - f₀ - f₂)] × h से $l + [(${f1 - f0})/${2 * f1 - f0 - f2}] × $h = $modeStr प्राप्त होता है।",
                    "हर में 2f₁ के बजाय f₁ रखने से मान बहुलक वर्ग से बाहर चला जाता है।",
                    "अंश में f₁ + f₀ जोड़ने से गलत उच्च मान प्राप्त होता है।",
                    "वर्ग अंतराल h = $h से गुणा न करने पर त्रुटिपूर्ण उत्तर आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Using Mode = L + [(f₁ - f₀)/(2f₁ - f₀ - f₂)] × h gives $l + (${f1 - f0}/${2 * f1 - f0 - f2}) × $h = $modeStr.",
                    "Using f₁ instead of 2f₁ in the denominator distorts the fraction outside the modal class.",
                    "Adding (f₁ + f₀) in the numerator produces an overstated value above ${l + h}.",
                    "Omitting the class width multiplier h = $h severely underestimates the Mode."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = l + f1 + f0)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2, h = $h\n**सूत्र:**\n  बहुलक = L + [(f₁ - f₀) / (2f₁ - f₀ - f₂)] × h\n**पायरी-पायरीने हल:**\n  १) अंश = $f1 - $f0 = ${f1 - f0}\n  २) छेद = 2($f1) - $f0 - $f2 = ${2 * f1 - f0 - f2}\n  ३) बहुलक = $l + (${f1 - f0}/${2 * f1 - f0 - f2}) × $h = $modeStr\n**अंतिम उत्तर:**\n  दिलेल्या माहितीचा बहुलक $modeStr आहे."
                Medium.HINDI -> "**दिया है:**\n  L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2, h = $h\n**सूत्र:**\n  Mode = L + [(f₁ - f₀)/(2f₁ - f₀ - f₂)] × h\n**चरणबद्ध हल:**\n  1) Mode = $l + [${f1 - f0}/${2 * f1 - f0 - f2}] × $h = $modeStr\n**अंतिम उत्तर:**\n  बहुलक = $modeStr है।"
                Medium.ENGLISH -> "**Given:**\n  L = $l, f₁ = $f1, f₀ = $f0, f₂ = $f2, h = $h\n**Formula:**\n  Mode = L + [(f₁ - f₀) / (2f₁ - f₀ - f₂)] × h\n**Step-by-step Calculation:**\n  1) Numerator = $f1 - $f0 = ${f1 - f0}\n  2) Denominator = 2($f1) - $f0 - $f2 = ${2 * f1 - f0 - f2}\n  3) Mode = $l + (${f1 - f0}/${2 * f1 - f0 - f2}) × $h = $modeStr\n**Final Answer Statement:**\n  The Mode of the distribution is $modeStr."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 5, q, opts.first, opts.second, "Mode = $modeStr", sol))
        }

        return list
    }

    private fun gcd(a: Int, b: Int): Int {
        var x = a
        var y = b
        while (y != 0) {
            val t = y
            y = x % y
            x = t
        }
        return x.coerceAtLeast(1)
    }
}
