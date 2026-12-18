package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardMathBankGenerator.buildBoardQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions
import kotlin.math.abs
import kotlin.math.sqrt

/**
 * Generates 175 unique MSBSHSE Class 10 (2026-27) Descriptive Board Questions (2M, 3M, 5M)
 * across all 7 chapters of Mathematics Part - 2 (Geometry) — 25 unique Board sums per chapter.
 * Every question includes 4 multi-line descriptive analytical options and a complete
 * Given -> Formula -> Step-by-step Calculation -> Final Answer Statement solution.
 */
internal object BoardMath2Bank {

    fun generate(medium: Medium, subject: SubjectDef): List<McqQuestion> {
        val subj = subject.name.get(medium)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i], medium)
        val list = mutableListOf<McqQuestion>()

        // =========================================================================
        // CHAPTER 1: Similarity (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val simAreaCases = listOf(
            2 to 3, 3 to 4, 3 to 5, 4 to 5, 2 to 5, 5 to 6, 4 to 7, 3 to 7, 5 to 8
        )
        simAreaCases.forEach { (s1, s2) ->
            val a1 = s1 * s1
            val a2 = s2 * s2
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] जर △ABC ~ △PQR आणि त्यांच्या संगत बाजूंचे गुणोत्तर $s1 : $s2 असेल, तर 'समरूप त्रिकोणांच्या क्षेत्रफळांचे प्रमेय' वापरून A(△ABC) : A(△PQR) काढा."
                Medium.HINDI -> "[2 अंक] यदि △ABC ~ △PQR और उनकी संगत भुजाओं का अनुपात $s1 : $s2 है, तो 'समरूप त्रिभुजों के क्षेत्रफलों के प्रमेय' से क्षेत्रफलों का अनुपात ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] If △ABC ~ △PQR and the ratio of their corresponding sides is $s1 : $s2, apply the Theorem of Areas of Similar Triangles to find A(△ABC) : A(△PQR)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "समरूप त्रिकोणांच्या क्षेत्रफळांचे गुणोत्तर संगत बाजूंच्या वर्गांच्या गुणोत्तराएवढे असते: $s1² : $s2² = $a1 : $a2.",
                    "क्षेत्रफळांचे गुणोत्तर संगत बाजूंच्याच गुणोत्तराएवढे मानून $s1 : $s2 असे चुकीचे गुणोत्तर लिहिले आहे.",
                    "बाजूंचा वर्ग न करता दुप्पट केल्याने ${s1 * 2} : ${s2 * 2} हे अयोग्य गुणोत्तर येते.",
                    "गुणोत्तराचा क्रम उलटा केल्याने A(△PQR) चे क्षेत्रफळ मोठे असताना $a2 : $a1 अशी चूक होते."
                )
                Medium.HINDI -> listOf(
                    "समरूप त्रिभुजों के क्षेत्रफलों का अनुपात संगत भुजाओं के वर्गों के अनुपात के बराबर होता है: $s1² : $s2² = $a1 : $a2.",
                    "भुजाओं का वर्ग न करने से गलत अनुपात $s1 : $s2 प्राप्त होता है।",
                    "वर्ग के बजाय दोगुना करने से त्रुटिपूर्ण अनुपात ${s1 * 2} : ${s2 * 2} आता है।",
                    "अनुपात उलटने से $a2 : $a1 मिलता है जो क्रम के विपरीत है।"
                )
                Medium.ENGLISH -> listOf(
                    "By the Theorem of Areas of Similar Triangles, A(△ABC)/A(△PQR) = (s₁/s₂)² = $s1² : $s2² = $a1 : $a2.",
                    "Equating areas directly to the side ratio omits squaring and incorrectly gives $s1 : $s2.",
                    "Doubling the side ratio instead of squaring produces the invalid ratio ${s1 * 2} : ${s2 * 2}.",
                    "Inverting the ratio gives $a2 : $a1, contradicting the smaller-to-larger triangle order."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = s1 * 17 + s2)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  △ABC ~ △PQR आणि AB : PQ = $s1 : $s2\n**सूत्र / प्रमेय:**\n  समरूप त्रिकोणांच्या क्षेत्रफळांचे प्रमेय: A(△ABC) / A(△PQR) = AB² / PQ²\n**पायरी-पायरीने हल:**\n  १) A(△ABC) / A(△PQR) = ($s1 / $s2)²\n  २) = $a1 / $a2\n**अंतिम उत्तर:**\n  क्षेत्रफळांचे गुणोत्तर A(△ABC) : A(△PQR) = $a1 : $a2 आहे."
                Medium.HINDI -> "**दिया है:**\n  △ABC ~ △PQR, संगत भुजा अनुपात = $s1 : $s2\n**प्रमेय:**\n  A(△ABC) / A(△PQR) = ($s1/$s2)² = $a1 : $a2\n**अंतिम उत्तर:**\n  क्षेत्रफलों का अनुपात $a1 : $a2 है।"
                Medium.ENGLISH -> "**Given:**\n  △ABC ~ △PQR and side ratio AB : PQ = $s1 : $s2\n**Theorem:**\n  A(△ABC) / A(△PQR) = AB² / PQ²\n**Step-by-step Calculation:**\n  1) A(△ABC) / A(△PQR) = ($s1 / $s2)² = $a1 / $a2\n**Final Answer Statement:**\n  Ratio of areas A(△ABC) : A(△PQR) = $a1 : $a2."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 2, q, opts.first, opts.second, "Area ratio = $a1 : $a2", sol))
        }

        val bptCases = listOf(
            Triple(2.4, 3.6, 3.0), Triple(3.0, 4.5, 4.0), Triple(2.0, 4.0, 3.5), Triple(1.5, 3.0, 2.2),
            Triple(3.2, 4.8, 4.0), Triple(2.5, 5.0, 3.2), Triple(4.0, 6.0, 5.0), Triple(1.8, 5.4, 2.1)
        )
        bptCases.forEachIndexed { idx, (ad, db, ae) ->
            val ec = (ae * db) / ad
            val ecStr = "%.1f cm".format(ec)
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] △ABC मध्ये रेख DE || बाजू BC. जर AD = $ad cm, DB = $db cm आणि AE = $ae cm असेल, तर प्रमाणाच्या मूलभूत प्रमेयावरून (BPT) EC काढा."
                Medium.HINDI -> "[3 अंक] △ABC में रेख DE || भुजा BC है। यदि AD = $ad cm, DB = $db cm तथा AE = $ae cm हो, तो BPT प्रमेय से EC ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] In △ABC, segment DE || side BC. If AD = $ad cm, DB = $db cm, and AE = $ae cm, find EC using Basic Proportionality Theorem."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "प्रमाणाच्या मूलभूत प्रमेयानुसार AD / DB = AE / EC ⇒ $ad / $db = $ae / EC वरून EC = $ecStr अचूक लांबी मिळते.",
                    "व्यस्त गुणोत्तर AD/DB = EC/AE वापरल्याने %.1f cm हे चुकीचे उत्तर मिळते.".format((ad * ae) / db),
                    "बेरीज AD + DB = AE + EC केल्याने %.1f cm ही अयोग्य लांबी येते.".format(ad + db - ae),
                    "फक्त DB चीच किंमत EC मानल्याने $db cm अशी चूक होते."
                )
                Medium.HINDI -> listOf(
                    "समानुपात के मूलभूत प्रमेय से AD/DB = AE/EC रखने पर EC = ($ae × $db)/$ad = $ecStr प्राप्त होता है।",
                    "अनुपात उलटकर AD/DB = EC/AE लेने से गलत मान %.1f cm आता है।".format((ad * ae) / db),
                    "खंडों को जोड़कर AD + DB = AE + EC करने से %.1f cm त्रुटिपूर्ण उत्तर मिलता है।".format(ad + db - ae),
                    "EC को सीधे DB = $db cm के बराबर मान लिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "By BPT, AD / DB = AE / EC gives $ad / $db = $ae / EC ⇒ EC = ($ae × $db) / $ad = $ecStr.",
                    "Inverting one ratio to AD/DB = EC/AE incorrectly produces %.1f cm.".format((ad * ae) / db),
                    "Equating sums AD + DB = AE + EC instead of ratios gives %.1f cm.".format(ad + db - ae),
                    "Assuming segments are equal (EC = DB) gives $db cm wrongly."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = idx * 31 + 7)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  △ABC मध्ये DE || BC, AD = $ad cm, DB = $db cm, AE = $ae cm\n**प्रमेय:**\n  प्रमाणाचे मूलभूत प्रमेय (BPT): AD / DB = AE / EC\n**पायरी-पायरीने हल:**\n  १) $ad / $db = $ae / EC\n  २) EC = ($ae × $db) / $ad = $ecStr\n**अंतिम उत्तर:**\n  EC = $ecStr."
                Medium.HINDI -> "**दिया है:**\n  DE || BC, AD = $ad cm, DB = $db cm, AE = $ae cm\n**प्रमेय (BPT):**\n  AD / DB = AE / EC ⇒ EC = ($ae × $db)/$ad = $ecStr\n**अंतिम उत्तर:**\n  EC = $ecStr."
                Medium.ENGLISH -> "**Given:**\n  DE || BC, AD = $ad cm, DB = $db cm, AE = $ae cm\n**Theorem (BPT):**\n  AD / DB = AE / EC\n**Step-by-step Calculation:**\n  1) $ad / $db = $ae / EC\n  2) EC = ($ae × $db) / $ad = $ecStr\n**Final Answer Statement:**\n  EC = $ecStr."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 3, q, opts.first, opts.second, "EC = $ecStr", sol))
        }

        val simHotsCases = listOf(
            Triple(4, 5, 80), Triple(3, 4, 45), Triple(2, 5, 24), Triple(5, 7, 100),
            Triple(3, 5, 54), Triple(4, 7, 64), Triple(2, 3, 36), Triple(5, 6, 75)
        )
        simHotsCases.forEach { (s1, s2, a1) ->
            val a2 = (a1 * s2 * s2) / (s1 * s1)
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] दोन समरूप त्रिकोणांच्या संगत बाजू $s1 : $s2 प्रमाणात आहेत. लहान त्रिकोणाचे क्षेत्रफळ $a1 sq.cm असल्यास मोठ्या त्रिकोणाचे क्षेत्रफळ काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] दो समरूप त्रिभुजों की संगत भुजाएँ $s1 : $s2 अनुपात में हैं। छोटे त्रिभुज का क्षेत्रफल $a1 वर्ग सेमी हो, तो बड़े त्रिभुज का क्षेत्रफल ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] Two similar triangles have corresponding sides in ratio $s1 : $s2. If the area of the smaller triangle is $a1 sq.cm, find the area of the larger triangle."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "समरूप त्रिकोणांच्या क्षेत्रफळांच्या प्रमेयानुसार $a1 / A₂ = ($s1/$s2)² वापरून A₂ = $a1 × ${s2 * s2} / ${s1 * s1} = $a2 sq.cm मिळते.",
                    "बाजूंचा वर्ग न केल्याने $a1 / A₂ = $s1 / $s2 वरून कमी क्षेत्रफळ ${(a1 * s2) / s1} sq.cm मिळते.",
                    "मोठ्या त्रिकोणाऐवजी लहान मूल्य गृहीत धरल्याने ${(a1 * s1 * s1) / (s2 * s2)} sq.cm अशी चूक होते.",
                    "फक्त बाजूंच्या वर्गांची बेरीज केल्याने अयोग्य क्षेत्रफळ मिळते."
                )
                Medium.HINDI -> listOf(
                    "प्रमेय $a1 / A₂ = ($s1/$s2)² से हल करने पर बड़े त्रिभुज का क्षेत्रफल A₂ = $a2 वर्ग सेमी प्राप्त होता है।",
                    "वर्ग न करने से $a1 × ($s2/$s1) = ${(a1 * s2) / s1} वर्ग सेमी त्रुटिपूर्ण उत्तर आता है।",
                    "अनुपात उलट लेने पर छोटे मान ${(a1 * s1 * s1) / (s2 * s2)} की गलती होती है।",
                    "क्षेत्रफलों का अंतर शून्य मानने से $a1 वर्ग सेमी गलत निष्कर्ष निकलता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Applying A₁/A₂ = ($s1/$s2)², cross-multiplying gives A₂ = $a1 × (${s2 * s2}/${s1 * s1}) = $a2 sq.cm.",
                    "Omitting the square gives A₂ = $a1 × ($s2/$s1) = ${(a1 * s2) / s1} sq.cm erroneously.",
                    "Inverting the side ratio yields ${(a1 * s1 * s1) / (s2 * s2)} sq.cm, smaller than the given area.",
                    "Multiplying by 2 instead of squaring produces an inaccurate area value."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = s1 * 41 + s2 + a1)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  संगत बाजू गुणोत्तर = $s1 : $s2, लहान त्रिकोणाचे क्षेत्रफळ A₁ = $a1 sq.cm\n**प्रमेय:**\n  A₁ / A₂ = (s₁ / s₂)²\n**पायरी-पायरीने हल:**\n  १) $a1 / A₂ = ${s1 * s1} / ${s2 * s2}\n  २) A₂ = ($a1 × ${s2 * s2}) / ${s1 * s1} = $a2 sq.cm\n**अंतिम उत्तर:**\n  मोठ्या त्रिकोणाचे क्षेत्रफळ $a2 sq.cm आहे."
                Medium.HINDI -> "**दिया है:**\n  A₁ = $a1 वर्ग सेमी, s₁:s₂ = $s1:$s2\n**चरणबद्ध हल:**\n  1) $a1 / A₂ = ${s1 * s1} / ${s2 * s2} ⇒ A₂ = $a2 वर्ग सेमी\n**अंतिम उत्तर:**\n  बड़े त्रिभुज का क्षेत्रफल $a2 वर्ग सेमी है।"
                Medium.ENGLISH -> "**Given:**\n  Side ratio s₁:s₂ = $s1:$s2, Smaller area A₁ = $a1 sq.cm\n**Theorem:**\n  A₁ / A₂ = (s₁ / s₂)²\n**Step-by-step Calculation:**\n  1) $a1 / A₂ = ${s1 * s1} / ${s2 * s2}\n  2) A₂ = ($a1 × ${s2 * s2}) / ${s1 * s1} = $a2 sq.cm\n**Final Answer Statement:**\n  Area of the larger triangle is $a2 sq.cm."
            }
            list.add(buildBoardQ(medium, subj, ch(0), 5, q, opts.first, opts.second, "Area = $a2 sq.cm", sol))
        }

        // =========================================================================
        // CHAPTER 2: Pythagoras Theorem (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val pythTriplets = listOf(
            Triple(3, 4, 5), Triple(6, 8, 10), Triple(5, 12, 13), Triple(8, 15, 17),
            Triple(7, 24, 25), Triple(9, 12, 15), Triple(12, 16, 20), Triple(10, 24, 26),
            Triple(20, 21, 29)
        )
        pythTriplets.forEach { (a, b, c) ->
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] एका काटकोन त्रिकोणाच्या काटकोन करणाऱ्या बाजू $a cm व $b cm आहेत. पायथागोरस प्रमेय वापरून कर्णाची लांबी काढा व त्रिकूट तपासा."
                Medium.HINDI -> "[2 अंक] एक समकोण त्रिभुज की समकोण बनाने वाली भुजाएँ $a cm व $b cm हैं। पाइथागोरस प्रमेय से कर्ण ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] The sides forming the right angle of a right triangle are $a cm and $b cm. Apply Pythagoras Theorem to find the hypotenuse."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "पायथागोरस प्रमेयानुसार कर्ण² = $a² + $b² = ${a * a} + ${b * b} = ${c * c} मिळते; वर्गमूळ घेऊन कर्ण = $c cm येतो.",
                    "दोन्ही बाजूंची थेट बेरीज केल्याने $a + $b = ${a + b} cm अशी चूक होते (त्रिकोण असमानता नियमाविरुद्ध).",
                    "बाजूंच्या वर्गांची बेरीज करण्याऐवजी वजाबाकी केल्याने कर्ण लहान बाजूंपेक्षा लहान येतो.",
                    "कर्ण² = ${c * c} वर वर्गमूळ न घेता ${c * c} cm हीच कर्णाची लांबी घेतली आहे."
                )
                Medium.HINDI -> listOf(
                    "पाइथागोरस प्रमेय से कर्ण² = $a² + $b² = ${c * c} ⇒ वर्गमूल लेने पर कर्ण = $c cm प्राप्त होता है।",
                    "दोनों भुजाओं को सीधे जोड़कर $a + $b = ${a + b} cm गलत उत्तर दिया गया है।",
                    "वर्गों का अंतर लेने से कर्ण अन्य भुजाओं से छोटा आता है जो असंभव है।",
                    "अंतिम चरण में वर्गमूल न निकालकर ${c * c} cm ही लिख दिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "By Pythagoras Theorem, Hypotenuse² = $a² + $b² = ${a * a + b * b} = ${c * c}; taking square root gives $c cm.",
                    "Simply adding the two perpendicular sides yields ${a + b} cm, violating the triangle inequality.",
                    "Subtracting squares instead of adding produces an impossible hypotenuse shorter than $b cm.",
                    "Forgetting to take the square root of ${c * c} leaves the hypotenuse wrongly as ${c * c} cm."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a * 13 + b + c)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  काटकोन करणाऱ्या बाजू: a = $a cm, b = $b cm\n**प्रमेय:**\n  कर्ण² = पाया² + उंची²\n**पायरी-पायरीने हल:**\n  १) कर्ण² = $a² + $b² = ${a * a} + ${b * b} = ${c * c}\n  २) कर्ण = √${c * c} = $c cm\n**अंतिम उत्तर:**\n  कर्णाची लांबी $c cm असून ($a, $b, $c) हे पायथागोरसचे त्रिकूट आहे."
                Medium.HINDI -> "**दिया है:**\n  a = $a cm, b = $b cm\n**चरणबद्ध हल:**\n  1) कर्ण² = $a² + $b² = ${c * c} ⇒ कर्ण = $c cm\n**अंतिम उत्तर:**\n  कर्ण की लंबाई $c cm है।"
                Medium.ENGLISH -> "**Given:**\n  Perpendicular sides = $a cm and $b cm\n**Theorem (Pythagoras):**\n  Hypotenuse² = Side₁² + Side₂²\n**Step-by-step Calculation:**\n  1) Hypotenuse² = $a² + $b² = ${a * a} + ${b * b} = ${c * c}\n  2) Hypotenuse = √${c * c} = $c cm\n**Final Answer Statement:**\n  Hypotenuse length is $c cm."
            }
            list.add(buildBoardQ(medium, subj, ch(1), 2, q, opts.first, opts.second, "Hypotenuse = $c cm", sol))
        }

        val geomMeanCases = listOf(
            4 to 9, 9 to 16, 4 to 25, 9 to 25, 2 to 8, 3 to 12, 8 to 18, 4 to 16
        )
        geomMeanCases.forEach { (pm, mq) ->
            val qn = sqrt((pm * mq).toDouble()).toInt()
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] काटकोन △PQR मध्ये ∠Q = 90°, रेख QN ⊥ कर्ण PR. जर PN = $pm आणि NR = $mq असेल, तर भूमितीमध्याच्या प्रमेयाने QN तसेच PQ काढा."
                Medium.HINDI -> "[3 अंक] समकोण △PQR में ∠Q = 90°, QN ⊥ PR है। यदि PN = $pm तथा NR = $mq हो, तो ज्यामितीय माध्य प्रमेय से QN ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] In right-angled △PQR, ∠PQR = 90° and seg QN ⊥ hypotenuse PR. If PN = $pm and NR = $mq, apply Geometric Mean Theorem to find QN."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "भूमितीमध्याच्या प्रमेयानुसार QN² = PN × NR = $pm × $mq = ${pm * mq} मिळते; म्हणून QN = $qn एकक अचूक किंमत आहे.",
                    "QN काढण्यासाठी दोन्ही भागांची बेरीज PN + NR = ${pm + mq} घेतल्याने चुकीचे उत्तर मिळते.",
                    "सरासरी (PN + NR)/2 = ${(pm + mq) / 2.0} ही भूमितीमध्य न मानता अंकगणिती मध्य म्हणून चूक केली आहे.",
                    "QN² = ${pm * mq} वर वर्गमूळ न घेताच लांबी ${pm * mq} दिली आहे."
                )
                Medium.HINDI -> listOf(
                    "ज्यामितीय माध्य प्रमेय से QN² = PN × NR = ${pm * mq} होता है; वर्गमूल लेने पर QN = $qn इकाई प्राप्त होता है।",
                    "दोनों खंडों का योग $pm + $mq = ${pm + mq} ही QN के बराबर मान लिया गया है।",
                    "गुणा के स्थान पर औसत ($pm + $mq)/2 लेना सूत्र के विरुद्ध है।",
                    "अंतिम उत्तर में वर्गमूल निकालना भूलकर ${pm * mq} लिख दिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "By Theorem of Geometric Mean, QN² = PN × NR = $pm × $mq = ${pm * mq}, which yields QN = $qn units.",
                    "Adding the segments PN + NR = ${pm + mq} finds PR (hypotenuse), not altitude QN.",
                    "Taking arithmetic average (PN + NR)/2 instead of √(PN × NR) gives an inaccurate result.",
                    "Forgetting the square root step reports ${pm * mq} instead of $qn units."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = pm * 31 + mq)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  ∠PQR = 90°, रेख QN ⊥ कर्ण PR, PN = $pm, NR = $mq\n**प्रमेय:**\n  भूमितीमध्याचे प्रमेय: QN² = PN × NR\n**पायरी-पायरीने हल:**\n  १) QN² = $pm × $mq = ${pm * mq}\n  २) QN = √${pm * mq} = $qn\n**अंतिम उत्तर:**\n  QN = $qn एकक."
                Medium.HINDI -> "**दिया है:**\n  PN = $pm, NR = $mq\n**प्रमेय:**\n  QN² = PN × NR\n**चरणबद्ध हल:**\n  1) QN² = ${pm * mq} ⇒ QN = $qn\n**अंतिम उत्तर:**\n  QN = $qn इकाई।"
                Medium.ENGLISH -> "**Given:**\n  ∠PQR = 90°, seg QN ⊥ PR, PN = $pm, NR = $mq\n**Theorem (Geometric Mean):**\n  QN² = PN × NR\n**Step-by-step Calculation:**\n  1) QN² = $pm × $mq = ${pm * mq}\n  2) QN = √${pm * mq} = $qn\n**Final Answer Statement:**\n  Length QN = $qn units."
            }
            list.add(buildBoardQ(medium, subj, ch(1), 3, q, opts.first, opts.second, "QN = $qn", sol))
        }

        val apolloniusCases = listOf(
            Triple(6, 8, 12), Triple(7, 9, 10), Triple(9, 13, 14), Triple(10, 12, 16),
            Triple(8, 10, 12), Triple(11, 13, 16), Triple(5, 7, 8), Triple(10, 14, 18)
        )
        apolloniusCases.forEach { (ab, ac, bc) ->
            val bm = bc / 2
            val twoAmSq = ab * ab + ac * ac - 2 * bm * bm
            val amSq = twoAmSq / 2
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] △ABC मध्ये रेख AM ही मध्यगा आहे. जर AB = $ab, AC = $ac आणि पाया BC = $bc असेल, तर अपोलोनियस प्रमेय वापरून AM² काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] △ABC में रेख AM माध्यिका है। यदि AB = $ab, AC = $ac तथा BC = $bc हो, तो अपोलोनियस प्रमेय से AM² ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] In △ABC, segment AM is the median to side BC. If AB = $ab, AC = $ac, and BC = $bc, apply Apollonius Theorem to find AM²."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "BM = BC/2 = $bm असल्याने अपोलोनियस प्रमेय AB² + AC² = 2AM² + 2BM² नुसार 2AM² = $twoAmSq ⇒ AM² = $amSq मिळते.",
                    "BM ऐवजी संपूर्ण BC = $bc ठेवल्याने 2BM² खूप मोठा होऊन AM² चुकतो.",
                    "अपोलोनियस सूत्रात AM² च्या जागी 2AM² चे भागणे विसरल्याने दुप्पट किंमत $twoAmSq येते.",
                    "फक्त सरळ पायथागोरस वापरल्याने मध्यगा नसलेला चुकीचा आकडा येतो."
                )
                Medium.HINDI -> listOf(
                    "BM = BC/2 = $bm लेने पर प्रमेय AB² + AC² = 2AM² + 2BM² से 2AM² = $twoAmSq ⇒ AM² = $amSq प्राप्त होता है।",
                    "BM के स्थान पर पूरा BC = $bc रखने से गणना अमान्य हो जाती है।",
                    "2 से भाग देना भूलने के कारण AM² का मान $twoAmSq प्राप्त होता है।",
                    "सूत्र में चिह्न +2BM² की जगह -2BM² करने से उत्तर बढ़ जाता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Taking BM = BC/2 = $bm in Apollonius Theorem AB² + AC² = 2AM² + 2BM² gives 2AM² = $twoAmSq ⇒ AM² = $amSq.",
                    "Substituting full BC = $bc instead of half-side BM = $bm distorts the equation.",
                    "Omitting the division by 2 in 2AM² wrongly yields AM² = $twoAmSq.",
                    "Adding +2BM² instead of subtracting on RHS overestimates AM²."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = ab * 13 + ac + bc)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  AB = $ab, AC = $ac, BC = $bc ⇒ BM = BC/2 = $bm\n**प्रमेय (अपोलोनियस प्रमेय):**\n  AB² + AC² = 2AM² + 2BM²\n**पायरी-पायरीने हल:**\n  १) $ab² + $ac² = 2AM² + 2($bm)²\n  २) ${ab * ab} + ${ac * ac} = 2AM² + ${2 * bm * bm}\n  ३) ${ab * ab + ac * ac} - ${2 * bm * bm} = 2AM² ⇒ 2AM² = $twoAmSq\n  ४) AM² = $amSq\n**अंतिम उत्तर:**\n  AM² = $amSq."
                Medium.HINDI -> "**दिया है:**\n  AB = $ab, AC = $ac, BM = $bm\n**प्रमेय (अपोलोनियस):**\n  AB² + AC² = 2AM² + 2BM²\n**चरणबद्ध हल:**\n  1) ${ab * ab + ac * ac} = 2AM² + ${2 * bm * bm} ⇒ 2AM² = $twoAmSq ⇒ AM² = $amSq\n**अंतिम उत्तर:**\n  AM² = $amSq."
                Medium.ENGLISH -> "**Given:**\n  AB = $ab, AC = $ac, BC = $bc ⇒ BM = BC/2 = $bm\n**Theorem (Apollonius):**\n  AB² + AC² = 2AM² + 2BM²\n**Step-by-step Calculation:**\n  1) $ab² + $ac² = 2AM² + 2($bm)²\n  2) ${ab * ab + ac * ac} = 2AM² + ${2 * bm * bm} ⇒ 2AM² = $twoAmSq\n  3) AM² = $amSq\n**Final Answer Statement:**\n  AM² = $amSq."
            }
            list.add(buildBoardQ(medium, subj, ch(1), 5, q, opts.first, opts.second, "AM² = $amSq", sol))
        }

        // =========================================================================
        // CHAPTER 3: Circle (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val cyclicCases = listOf(58, 65, 72, 78, 84, 96, 104, 112, 122)
        cyclicCases.forEach { angA ->
            val angC = 180 - angA
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] चक्रीय चौकोन □ABCD मध्ये ∠A = ${angA}° आहे. 'चक्रीय चौकोनाचे प्रमेय' वापरून संमुख कोन ∠C चे माप काढा."
                Medium.HINDI -> "[2 अंक] चक्रीय चतुर्भुज □ABCD में ∠A = ${angA}° है। 'चक्रीय चतुर्भुज प्रमेय' से सम्मुख कोण ∠C का माप ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] In cyclic quadrilateral □ABCD, ∠A = ${angA}°. Use the Cyclic Quadrilateral Theorem to determine the measure of ∠C."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "चक्रीय चौकोनाचे संमुख कोन परस्परांचे पूरक असतात (∠A + ∠C = 180°); म्हणून ∠C = 180° - ${angA}° = ${angC}° मिळते.",
                    "संमुख कोन एकरूप मानल्याने ∠C = ${angA}° मिळते, जे केवळ समांतरभुज चौकोनातच शक्य असते.",
                    "पूरक ऐवजी कोटिकोन (90°) मानल्याने ${abs(90 - angA)}° असा चुकीचा कोन येतो.",
                    "360° मधून वजाबाकी केल्याने चौकोनातील कोन ${360 - angA}° असा अशक्य मोठा मिळतो."
                )
                Medium.HINDI -> listOf(
                    "चक्रीय चतुर्भुज के सम्मुख कोण संपूरक होते हैं (∠A + ∠C = 180°); अतः ∠C = 180° - ${angA}° = ${angC}° प्राप्त होता है।",
                    "सम्मुख कोणों को बराबर मानने पर ∠C = ${angA}° लिख दिया गया है जो गलत है।",
                    "90° में से घटाने पर गलत कोटिपूरक मान ${abs(90 - angA)}° आता है।",
                    "360° से घटाकर ${360 - angA}° का असंभव कोण निकाला गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "Opposite angles of a cyclic quadrilateral are supplementary (∠A + ∠C = 180°), yielding ∠C = 180° - ${angA}° = ${angC}°.",
                    "Assuming opposite angles are equal wrongly sets ∠C = ${angA}°.",
                    "Subtracting from 90° instead of 180° yields complementary value ${abs(90 - angA)}°.",
                    "Subtracting from 360° produces an impossible interior angle of ${360 - angA}°."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = angA)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  □ABCD हा चक्रीय चौकोन असून ∠A = ${angA}°\n**प्रमेय:**\n  चक्रीय चौकोनाचे संमुख कोन पूरक असतात.\n**पायरी-पायरीने हल:**\n  १) ∠A + ∠C = 180°\n  २) ${angA}° + ∠C = 180° ⇒ ∠C = ${angC}°\n**अंतिम उत्तर:**\n  ∠C = ${angC}°."
                Medium.HINDI -> "**दिया है:**\n  ∠A = ${angA}°\n**प्रमेय:**\n  ∠A + ∠C = 180°\n**चरणबद्ध हल:**\n  1) ∠C = 180° - ${angA}° = ${angC}°\n**अंतिम उत्तर:**\n  ∠C = ${angC}°."
                Medium.ENGLISH -> "**Given:**\n  Cyclic quadrilateral □ABCD with ∠A = ${angA}°\n**Theorem:**\n  Opposite angles of a cyclic quadrilateral are supplementary.\n**Step-by-step Calculation:**\n  1) ∠A + ∠C = 180°\n  2) ∠C = 180° - ${angA}° = ${angC}°\n**Final Answer Statement:**\n  ∠C = ${angC}°."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 2, q, opts.first, opts.second, "∠C = ${angC}°", sol))
        }

        val chordSegCases = listOf(
            Triple(4, 6, 3), Triple(6, 8, 4), Triple(5, 12, 6), Triple(3, 8, 4),
            Triple(6, 10, 5), Triple(8, 9, 6), Triple(4, 15, 5), Triple(10, 12, 8)
        )
        chordSegCases.forEach { (ae, eb, ce) ->
            val ed = (ae * eb) / ce
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] एका वर्तुळाच्या जीवा AB आणि जीवा CD परस्परांना वर्तुळाच्या अंतर्भागात E बिंदूत छेदतात. जर AE = $ae, EB = $eb आणि CE = $ce असेल, तर ED ची लांबी काढा."
                Medium.HINDI -> "[3 अंक] एक वृत्त की जीवाएँ AB और CD वृत्त के अंतर्भाग में बिंदु E पर प्रतिच्छेदित करती हैं। यदि AE = $ae, EB = $eb और CE = $ce हो, तो ED ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] Chords AB and CD of a circle intersect internally at point E. If AE = $ae, EB = $eb, and CE = $ce, find the length of ED."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "जीवांच्या आंतरछेदनाच्या प्रमेयानुसार AE × EB = CE × ED ⇒ $ae × $eb = $ce × ED वरून ED = $ed एकक मिळते.",
                    "खंडांची बेरीज समान धरल्याने $ae + $eb = $ce + ED ⇒ ED = ${ae + eb - ce} ही चुकीची लांबी येते.",
                    "अंश-छेद उलट घेतल्याने वेगळेच उत्तर ${(ae * ce) / eb} मिळते.",
                    "दोन्ही जीवांची लांबी समान मानल्याने ED = ${ae + eb} असे अयोग्य उत्तर मिळते."
                )
                Medium.HINDI -> listOf(
                    "जीवाओं के अंतःछेदन प्रमेय से AE × EB = CE × ED ⇒ ($ae × $eb)/$ce = $ed इकाई प्राप्त होता है।",
                    "गुणा के स्थान पर जोड़ने से $ae + $eb - $ce = ${ae + eb - ce} गलत लंबाई आती है।",
                    "गलत युग्म गुणा करने से उत्तर त्रुटिपूर्ण निकलता है।",
                    "ED को सीधे AE = $ae के बराबर मान लिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "By Theorem of Internal Division of Chords, AE × EB = CE × ED ⇒ ED = ($ae × $eb)/$ce = $ed units.",
                    "Equating sums AE + EB = CE + ED incorrectly yields ${ae + eb - ce} units.",
                    "Pairing segments from different chords wrongly computes AE × CE = EB × ED.",
                    "Assuming segments are symmetric sets ED = $eb erroneously."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = ae * 17 + eb + ce)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  जीवा AB व CD अंतर्भागात E मध्ये छेदतात; AE = $ae, EB = $eb, CE = $ce\n**प्रमेय:**\n  AE × EB = CE × ED\n**पायरी-पायरीने हल:**\n  १) $ae × $eb = $ce × ED ⇒ ${ae * eb} = $ce × ED\n  २) ED = ${ae * eb} / $ce = $ed\n**अंतिम उत्तर:**\n  ED = $ed एकक."
                Medium.HINDI -> "**दिया है:**\n  AE = $ae, EB = $eb, CE = $ce\n**प्रमेय:**\n  AE × EB = CE × ED\n**चरणबद्ध हल:**\n  1) ED = ${ae * eb} / $ce = $ed\n**अंतिम उत्तर:**\n  ED = $ed इकाई।"
                Medium.ENGLISH -> "**Given:**\n  AE = $ae, EB = $eb, CE = $ce\n**Theorem (Internal Division of Chords):**\n  AE × EB = CE × ED\n**Step-by-step Calculation:**\n  1) $ae × $eb = $ce × ED ⇒ ${ae * eb} = $ce × ED\n  2) ED = ${ae * eb} / $ce = $ed\n**Final Answer Statement:**\n  ED = $ed units."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 3, q, opts.first, opts.second, "ED = $ed", sol))
        }

        val cyclicAlgCases = listOf(
            intArrayOf(5, -13, 4, 4), intArrayOf(3, 10, 2, 20), intArrayOf(6, -15, 3, 15), intArrayOf(7, -10, 2, 10),
            intArrayOf(5, 5, 4, 13), intArrayOf(8, -12, 2, 12), intArrayOf(6, 12, 3, 6), intArrayOf(4, 15, 5, -15)
        )
        cyclicAlgCases.forEach { t ->
            val a1 = t[0]; val b1 = t[1]; val a2 = t[2]; val b2 = t[3]
            val x = (180 - b1 - b2) / (a1 + a2)
            val angR = a1 * x + b1
            val angN = a2 * x + b2
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] चक्रीय चौकोन □MRPN मध्ये ∠R = (${a1}x ${if (b1 >= 0) "+ $b1" else "- ${abs(b1)}"})° आणि ∠N = (${a2}x ${if (b2 >= 0) "+ $b2" else "- ${abs(b2)}"})° आहे, तर x ची किंमत व ∠R, ∠N ची मापे काढा."
                Medium.HINDI -> "[HOTS • 5 अंक] चक्रीय चतुर्भुज □MRPN में ∠R = (${a1}x ${if (b1 >= 0) "+ $b1" else "- ${abs(b1)}"})° तथा ∠N = (${a2}x ${if (b2 >= 0) "+ $b2" else "- ${abs(b2)}"})° है। x का मान व दोनों कोण ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] In cyclic quadrilateral □MRPN, ∠R = (${a1}x ${if (b1 >= 0) "+ $b1" else "- ${abs(b1)}"})° and ∠N = (${a2}x ${if (b2 >= 0) "+ $b2" else "- ${abs(b2)}"})°. Find x, ∠R, and ∠N."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "संमुख कोन पूरक असल्याने ∠R + ∠N = 180° समीकरण सोडवून x = $x मिळते; त्यामुळे ∠R = ${angR}° आणि ∠N = ${angN}° अचूक मापे येतात.",
                    "संमुख कोनांची बेरीज 360° मानल्याने x चे मूल्य दुप्पट होऊन चुकीचे विशालकोन मिळतात.",
                    "∠R = ∠N मानून दोन्ही कोन समान धरल्याने 180° अटीचा भंग होतो.",
                    "चिन्हे उलटी केल्याने x = ${x - 2} मिळून ∠R + ∠N ची बेरीज 180° येत नाही."
                )
                Medium.HINDI -> listOf(
                    "सम्मुख कोण संपूरक होने से ∠R + ∠N = 180° द्वारा x = $x प्राप्त होता है; अतः ∠R = ${angR}° तथा ∠N = ${angN}° है।",
                    "संपूरक के बजाय दोनों कोणों का योग 360° लेने से कोण 180° से अधिक आते हैं।",
                    "दोनों कोणों को बराबर मानने पर गलत मान प्राप्त होता है।",
                    "पक्षांतर में चिह्न त्रुटि होने से ∠R + ∠N ≠ 180° आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Since opposite angles of a cyclic quadrilateral sum to 180°, solving gives x = $x, ∠R = ${angR}°, and ∠N = ${angN}°.",
                    "Setting ∠R + ∠N = 360° doubles x erroneously and makes angles exceed 180°.",
                    "Equating ∠R = ∠N treats a cyclic quadrilateral incorrectly as a parallelogram.",
                    "A transposition sign mistake yields x = ${x - 2} so ∠R + ∠N fails to equal 180°."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = a1 * 17 + x)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  ∠R = (${a1}x + ($b1))°, ∠N = (${a2}x + ($b2))°\n**प्रमेय:**\n  ∠R + ∠N = 180°\n**पायरी-पायरीने हल:**\n  १) ${a1 + a2}x + (${b1 + b2}) = 180\n  २) ${a1 + a2}x = ${180 - b1 - b2} ⇒ x = $x\n  ३) ∠R = ${angR}°, ∠N = ${angN}°\n**अंतिम उत्तर:**\n  x = $x, ∠R = ${angR}° आणि ∠N = ${angN}°."
                Medium.HINDI -> "**दिया है:**\n  □MRPN चक्रीय चतुर्भुज है\n**प्रमेय:**\n  ∠R + ∠N = 180°\n**चरणबद्ध हल:**\n  1) ${a1 + a2}x + (${b1 + b2}) = 180 ⇒ x = $x\n  2) ∠R = ${angR}°, ∠N = ${angN}°\n**अंतिम उत्तर:**\n  x = $x, ∠R = ${angR}°, ∠N = ${angN}°."
                Medium.ENGLISH -> "**Given:**\n  Cyclic quadrilateral □MRPN with ∠R = (${a1}x + $b1)°, ∠N = (${a2}x + $b2)°\n**Theorem:**\n  Opposite angles sum to 180°: ∠R + ∠N = 180°\n**Step-by-step Calculation:**\n  1) (${a1}x + $b1) + (${a2}x + $b2) = 180\n  2) ${a1 + a2}x = ${180 - b1 - b2} ⇒ x = $x\n  3) ∠R = ${angR}° and ∠N = ${angN}°\n**Final Answer Statement:**\n  x = $x, ∠R = ${angR}°, and ∠N = ${angN}°."
            }
            list.add(buildBoardQ(medium, subj, ch(2), 5, q, opts.first, opts.second, "x=$x, ∠R=${angR}°, ∠N=${angN}°", sol))
        }

        // =========================================================================
        // CHAPTER 4: Geometric Constructions (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val const2mRadii = listOf(3.0, 3.2, 3.5, 3.8, 4.0, 4.2, 4.5, 4.8, 5.0)
        const2mRadii.forEach { r ->
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] $r cm त्रिज्या असलेले वर्तुळ काढून त्यावरील कोणत्याही बिंदू P मधून स्पर्शिका काढताना कोणती भौमितिक रचना व प्रमेय वापरतात?"
                Medium.HINDI -> "[2 अंक] $r cm त्रिज्या वाले वृत्त की परिधि पर स्थित बिंदु P से स्पर्शरेखा खींचने के लिए किस प्रमेय व रचना विधि का उपयोग होता है?"
                Medium.ENGLISH -> "[2 Marks] Explain the construction rule and theorem used to draw a tangent at point P on a circle of radius $r cm using its centre O."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "किरण OP काढून बिंदू P वर किरण OP ला लंब (90°) रेषा काढली जाते; ही स्पर्शिका-त्रिज्या प्रमेयावर आधारित अचूक रचना आहे.",
                    "किरण OP ला 60° कोनात रेषा काढल्याने ती वर्तुळाला दोन बिंदूंत छेदणारी छेदिका बनते.",
                    "किरण OP चा लंबदुभाजक काढल्याने ती रेषा वर्तुळाच्या केंद्रातून जाते आणि स्पर्शिका होत नाही.",
                    "त्रिज्येला समांतर रेषा काढल्याने ती स्पर्शबिंदूवर 0° कोनात राहते."
                )
                Medium.HINDI -> listOf(
                    "किरण OP खींचकर बिंदु P पर किरण OP पर 90° का लंब खींचा जाता है; यह स्पर्शरेखा-त्रिज्या प्रमेय पर आधारित सटीक रचना है।",
                    "किरण OP से 60° कोण बनाने पर रेखा वृत्त को दो बिंदुओं पर काटती हुई छेदिका बन जाती है।",
                    "त्रिज्या OP का लंब समद्विभाजक वृत्त के मध्य से जाता है और स्पर्शरेखा नहीं बन सकता।",
                    "बिंदु P से केवल जीवा खींचने से स्पर्शरेखा प्राप्त नहीं होती।"
                )
                Medium.ENGLISH -> listOf(
                    "Draw ray OP through centre O and construct a perpendicular line (90°) to ray OP at point P using Tangent-Radius Theorem.",
                    "Constructing a line at 60° to ray OP creates a secant intersecting the circle at two distinct points.",
                    "Drawing the perpendicular bisector of radius OP places the line inside the circle instead of on P.",
                    "Joining P to another random point on the circle produces a chord, not a tangent."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = (r * 10).toInt())
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  त्रिज्या r = $r cm\n**तत्त्व / प्रमेय:**\n  स्पर्शिका-त्रिज्या प्रमेय (स्पर्शिका स्पर्शबिंदूशी त्रिज्येला लंब असते)\n**रचनेच्या पायऱ्या:**\n  १) O केंद्र व $r cm त्रिज्येचे वर्तुळ काढा.\n  २) वर्तुळावर कोणताही बिंदू P घेऊन किरण OP काढा.\n  ३) बिंदू P वर किरण OP ला 90° लंब रेषा काढल्यास ती अपेक्षित स्पर्शिका मिळते.\n**अंतिम उत्तर:**\n  स्पर्शबिंदू P पाशी किरण OP ला लंब (90°) रेषा हीच अचूक स्पर्शिका आहे."
                Medium.HINDI -> "**दिया है:**\n  त्रिज्या = $r cm\n**रचना चरण:**\n  1) केंद्र O लेकर $r cm का वृत्त खींचें।\n  2) किरण OP बढ़ाकर P पर 90° का लंब खींचें।\n**अंतिम उत्तर:**\n  स्पर्शरेखा त्रिज्या पर सदैव 90° (लंब) होती है।"
                Medium.ENGLISH -> "**Given:**\n  Circle with centre O and radius r = $r cm\n**Theorem:**\n  Tangent-Radius Theorem (Tangent is perpendicular to radius at contact point)\n**Construction Steps:**\n  1) Draw circle(O, $r cm) and take point P on circumference.\n  2) Draw ray OP.\n  3) Construct a line perpendicular (90°) to ray OP at P.\n**Final Answer Statement:**\n  The line drawn at 90° to ray OP at P is the required tangent."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 2, q, opts.first, opts.second, "Tangent ⟂ Radius (90°)", sol))
        }

        val simConstRatios = listOf(
            3 to 5, 5 to 4, 7 to 5, 4 to 7, 2 to 3, 5 to 7, 3 to 4, 7 to 4
        )
        simConstRatios.forEach { (p, qNum) ->
            val maxParts = maxOf(p, qNum)
            val larger = if (p > qNum) "△ABC" else "△PQR"
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] △ABC ~ △PQR असून AB / PQ = $p / $qNum आहे. △ABC चा पाया BC दिलेला असताना समरूप △PQR रचना करण्यासाठी किरण BX वर किती समान भाग करावेत व कोणता त्रिकोण मोठा असेल?"
                Medium.HINDI -> "[3 अंक] △ABC ~ △PQR में AB / PQ = $p / $qNum है। समरूप त्रिभुज की रचना हेतु किरण BX पर कितने समान भाग किए जाएँगे और कौन-सा त्रिभुज बड़ा होगा?"
                Medium.ENGLISH -> "[3 Marks] △ABC ~ △PQR with side ratio AB / PQ = $p / $qNum. When constructing △PQR from given △ABC, how many equal arcs are marked on the ray and which triangle is larger?"
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "किरण BX वर $p व $qNum यांपैकी मोठी संख्या म्हणजेच $maxParts समान कंस काढावेत आणि गुणोत्तर $p/$qNum नुसार $larger हा त्रिकोण आकाराने मोठा असेल.",
                    "किरणावर एकूण $p + $qNum = ${p + qNum} समान कंस काढावेत, जे केवळ रेषाखंडाच्या अंतर्विभाजनातच वापरले जाते.",
                    "कमी संख्या म्हणजे ${minOf(p, qNum)} भाग पुरेसे असतात आणि दोन्ही त्रिकोणांचा आकार समान राहतो.",
                    "फक्त $p × $qNum = ${p * qNum} कंस काढून समांतर रेषा न काढता जोडले जाते."
                )
                Medium.HINDI -> listOf(
                    "किरण पर $p और $qNum में से बड़ी संख्या अर्थात् $maxParts समान चाप बनाए जाते हैं और अनुपात $p/$qNum के कारण $larger बड़ा त्रिभुज होगा।",
                    "दोनों संख्याओं का योग ${p + qNum} भाग केवल रेखाखंड विभाजन में होता है, समरूप त्रिभुज रचना में नहीं।",
                    "केवल छोटी संख्या ${minOf(p, qNum)} चाप बनाने से बड़ा त्रिभुज नहीं बन पाता।",
                    "गुणा करके ${p * qNum} समान चाप बनाने की आवश्यकता होती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Mark max($p, $qNum) = $maxParts equal arcs on the acute ray from the common vertex; since AB/PQ = $p/$qNum, $larger is the larger triangle.",
                    "Marking $p + $qNum = ${p + qNum} arcs applies to internal segment division, not similar triangle construction.",
                    "Marking only min($p, $qNum) = ${minOf(p, qNum)} arcs fails to provide the outer vertex for scaling.",
                    "Both triangles remain congruent regardless of the ratio $p : $qNum."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = p * 19 + qNum)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  △ABC ~ △PQR, बाजू गुणोत्तर = $p : $qNum\n**रचना नियम:**\n  जेव्हा दोन समरूप त्रिकोणांत कोणताही शिरोबिंदू सामाईक नसतो तेव्हा स्वतंत्र बाजू मोजून काढतात; सामाईक शिरोबिंदूत max($p, $qNum) = $maxParts भाग करतात.\n**पायरी-पायरीने स्पष्टीकरण:**\n  १) गुणोत्तर $p : $qNum मध्ये $maxParts ही मोठी संख्या असल्याने किरण BX वर $maxParts समान भाग करावेत.\n  २) $p / $qNum मध्ये मोठा अंश/छेद पाहता $larger हा त्रिकोण मोठा आहे.\n**अंतिम उत्तर:**\n  $maxParts समान भाग करावेत व $larger त्रिकोण मोठा असेल."
                Medium.HINDI -> "**दिया है:**\n  AB/PQ = $p/$qNum\n**चरणबद्ध हल:**\n  1) समान चापों की संख्या = max($p, $qNum) = $maxParts\n  2) अनुपात से $larger बड़ा है।\n**अंतिम उत्तर:**\n  $maxParts समान भाग व $larger बड़ा त्रिभुज है।"
                Medium.ENGLISH -> "**Given:**\n  △ABC ~ △PQR, AB / PQ = $p / $qNum\n**Construction Rule:**\n  Number of equal arcs on ray = max($p, $qNum) = $maxParts.\n**Step-by-step Reasoning:**\n  1) Mark $maxParts equal parts along the acute ray.\n  2) Comparing $p and $qNum, $larger has longer corresponding sides.\n**Final Answer Statement:**\n  $maxParts equal parts are marked on the ray and $larger is larger."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 3, q, opts.first, opts.second, "$maxParts parts; $larger larger", sol))
        }

        val extTangentCases = listOf(
            3 to 5, 4 to 5, 5 to 13, 6 to 10, 8 to 17, 7 to 25, 3 to 4, 6 to 8
        )
        extTangentCases.forEach { (r, d) ->
            val lenStr = if (d * d - r * r == 16 || d * d - r * r == 9 || d * d - r * r == 144 || d * d - r * r == 64 || d * d - r * r == 225 || d * d - r * r == 576) {
                "${sqrt((d * d - r * r).toDouble()).toInt()} cm"
            } else {
                "√${d * d - r * r} cm"
            }
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] केंद्र O व त्रिज्या $r cm असलेल्या वर्तुळाच्या केंद्रापासून $d cm अंतरावरील बाह्यबिंदू P मधून वर्तुळाला स्पर्शिका काढल्यास, स्पर्शिकाखंडाची लांबी व अचूक रचना क्रम कोणता?"
                Medium.HINDI -> "[HOTS • 5 अंक] केंद्र O व त्रिज्या $r cm वाले वृत्त के केंद्र से $d cm दूरी पर स्थित बाह्य बिंदु P से स्पर्शरेखा खींचने पर स्पर्शरेखाखंड की लंबाई व रचना चरण क्या होंगे?"
                Medium.ENGLISH -> "[HOTS • 5 Marks] From point P at distance $d cm from centre O of a circle of radius $r cm, tangents PA and PB are constructed. Find tangent segment length PA and the exact construction method."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "रेख OP चा लंबदुभाजक काढून मध्यबिंदू M केंद्र मानून MO त्रिज्येचे कंस काढावेत; पायथागोरस प्रमेयानुसार स्पर्शिकाखंड PA = √($d² - $r²) = $lenStr मिळतो.",
                    "किरण OP पुढे वाढवून सरळ $r cm चे कंस काढावेत आणि स्पर्शिका लांबी $d + $r = ${d + r} cm मिळते.",
                    "फक्त केंद्र O मधून वर्तुळ काढून बिंदू P वर कोनमापकाने 45° चा कोन काढावा.",
                    "स्पर्शिकाखंडाची लांबी वर्तुळाच्या त्रिज्येपेक्षा दुप्पट म्हणजे ${2 * r} cm सदैव असते."
                )
                Medium.HINDI -> listOf(
                    "रेख OP का लंब समद्विभाजक खींचकर मध्यबिंदु M से MO त्रिज्या का वृत्त/चाप खींचते हैं; स्पर्शरेखाखंड PA = √($d² - $r²) = $lenStr होता है।",
                    "स्पर्शरेखा की लंबाई √($d² + $r²) सूत्र से निकालने पर $d cm से अधिक आती है जो गलत है।",
                    "बिंदु P पर चाँदे से 60° कोण बनाकर स्पर्शरेखा खींची जाती है।",
                    "बाह्य बिंदु से केवल एक ही स्पर्शरेखा खींची जा सकती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Draw the perpendicular bisector of OP to find midpoint M, draw arc(M, MO) to cut the circle at A, B; by Pythagoras, PA = √($d² - $r²) = $lenStr.",
                    "Adding squares √($d² + $r²) wrongly makes the tangent segment longer than hypotenuse OP = $d cm.",
                    "Drawing an equilateral triangle on OP locates tangent points without bisecting OP.",
                    "Extending diameter directly to P sets tangent segment equal to $d - $r = ${d - r} cm."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = r * 23 + d)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  त्रिज्या OA = $r cm, केंद्रापासून अंतर OP = $d cm\n**पायरी-पायरीने रचना:**\n  १) $r cm त्रिज्येचे O केंद्र वर्तुळ काढा व OP = $d cm घ्या.\n  २) रेख OP चा लंबदुभाजक काढून मध्यबिंदू M मिळवा.\n  ३) M केंद्र व MO त्रिज्या घेऊन वर्तुळाला A व B मध्ये छेदणारा कंस काढा.\n  ४) किरण PA व किरण PB जोडा (∠OAP = 90°).\n**गणना:**\n  PA = √(OP² - OA²) = √($d² - $r²) = $lenStr\n**अंतिम उत्तर:**\n  स्पर्शिकाखंडाची लांबी $lenStr आहे."
                Medium.HINDI -> "**दिया है:**\n  r = $r cm, OP = $d cm\n**रचना व गणना:**\n  1) OP का लंब समद्विभाजक मध्यबिंदु M पर खींचें और त्रिज्या MO का चाप काटें।\n  2) PA = √($d² - $r²) = $lenStr\n**अंतिम उत्तर:**\n  स्पर्शरेखाखंड की लंबाई $lenStr है।"
                Medium.ENGLISH -> "**Given:**\n  Radius OA = $r cm, Distance OP = $d cm\n**Construction Steps:**\n  1) Draw circle(O, $r cm) and locate P at $d cm from O.\n  2) Draw perpendicular bisector of OP to locate midpoint M.\n  3) With centre M and radius MO, draw arcs cutting the circle at A and B.\n  4) Draw tangents PA and PB.\n**Calculation:**\n  Since ∠OAP = 90°, PA = √($d² - $r²) = $lenStr.\n**Final Answer Statement:**\n  Length of each tangent segment is $lenStr."
            }
            list.add(buildBoardQ(medium, subj, ch(3), 5, q, opts.first, opts.second, "PA = $lenStr", sol))
        }

        // =========================================================================
        // CHAPTER 5: Co-ordinate Geometry (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val distPts = listOf(
            intArrayOf(2, 3, 5, 7), intArrayOf(1, 2, 7, 10), intArrayOf(0, 0, 5, 12),
            intArrayOf(1, 1, 9, 7), intArrayOf(3, 4, 6, 8), intArrayOf(0, 0, 8, 15),
            intArrayOf(2, 5, 10, 11), intArrayOf(1, 4, 6, 16), intArrayOf(4, 1, 11, 25)
        )
        distPts.forEach { p ->
            val dx = p[2] - p[0]; val dy = p[3] - p[1]
            val dist = sqrt((dx * dx + dy * dy).toDouble()).toInt()
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] अंतराचे सूत्र वापरून बिंदू A(${p[0]}, ${p[1]}) आणि बिंदू B(${p[2]}, ${p[3]}) यांमधील अंतर d(A, B) काढा."
                Medium.HINDI -> "[2 अंक] दूरी सूत्र का उपयोग करके बिंदु A(${p[0]}, ${p[1]}) और B(${p[2]}, ${p[3]}) के बीच की दूरी d(A, B) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] Using the Distance Formula, calculate the distance d(A, B) between A(${p[0]}, ${p[1]}) and B(${p[2]}, ${p[3]})."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "अंतर सूत्र √[(x₂ - x₁)² + (y₂ - y₁)²] मध्ये मान ठेवून √($dx² + $dy²) = √${dist * dist} = $dist एकक हे अचूक अंतर मिळते.",
                    "अंतराऐवजी निर्देशकांची बेरीज घेतल्याने √(${(p[2] + p[0]) * (p[2] + p[0])}) अशी चुकीची किंमत येते.",
                    "वर्ग करून बेरीज करण्याऐवजी वजाबाकी केल्याने वर्गमूळात ऋणात्मक संख्या मिळते.",
                    "सरळ dx + dy = ${dx + dy} एकक असे अंतर गृहीत धरल्याने पायथागोरसचा नियम चुकतो."
                )
                Medium.HINDI -> listOf(
                    "दूरी सूत्र √[(x₂ - x₁)² + (y₂ - y₁)²] में मान रखने पर √($dx² + $dy²) = √${dist * dist} = $dist इकाई प्राप्त होता है।",
                    "अंतर के स्थान पर निर्देशांकों को जोड़ देने से गलत मान आता है।",
                    "वर्गमूल के भीतर $dx² - $dy² घटाने पर अमान्य मान प्राप्त होता है।",
                    "सीधे |x₂-x₁| + |y₂-y₁| = ${dx + dy} जोड़ना दूरी सूत्र के विरुद्ध है।"
                )
                Medium.ENGLISH -> listOf(
                    "Applying d(A, B) = √[(x₂ - x₁)² + (y₂ - y₁)²] computes √($dx² + $dy²) = √${dist * dist} = $dist units.",
                    "Adding coordinates instead of subtracting (x₂ - x₁) inflates the distance incorrectly.",
                    "Using (x₂ - x₁)² - (y₂ - y₁)² inside the square root gives an invalid negative value.",
                    "Adding |dx| + |dy| = ${dx + dy} calculates Manhattan sum rather than Euclidean distance."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = p[0] + p[2] * 11 + dist)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  A(${p[0]}, ${p[1]}), B(${p[2]}, ${p[3]})\n**सूत्र:**\n  d(A, B) = √[(x₂ - x₁)² + (y₂ - y₁)²]\n**पायरी-पायरीने हल:**\n  १) d(A, B) = √[$dx² + $dy²] = √[${dx * dx} + ${dy * dy}] = √${dist * dist} = $dist\n**अंतिम उत्तर:**\n  d(A, B) = $dist एकक."
                Medium.HINDI -> "**दिया है:**\n  A(${p[0]}, ${p[1]}), B(${p[2]}, ${p[3]})\n**सूत्र:**\n  d(A,B) = √[(x₂ - x₁)² + (y₂ - y₁)²]\n**चरणबद्ध हल:**\n  1) √[$dx² + $dy²] = √${dist * dist} = $dist\n**अंतिम उत्तर:**\n  दूरी = $dist इकाई।"
                Medium.ENGLISH -> "**Given:**\n  A(x₁, y₁) = (${p[0]}, ${p[1]}), B(x₂, y₂) = (${p[2]}, ${p[3]})\n**Formula:**\n  d(A, B) = √[(x₂ - x₁)² + (y₂ - y₁)²]\n**Step-by-step Calculation:**\n  1) d(A, B) = √[$dx² + $dy²] = √${dist * dist} = $dist\n**Final Answer Statement:**\n  Distance d(A, B) = $dist units."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 2, q, opts.first, opts.second, "d = $dist", sol))
        }

        val sectionCases = listOf(
            intArrayOf(1, 2, 6, 7, 2, 3), intArrayOf(2, 4, 7, 9, 3, 2),
            intArrayOf(0, 5, 5, 10, 2, 3), intArrayOf(3, 1, 9, 7, 1, 2),
            intArrayOf(4, 2, 10, 8, 1, 2), intArrayOf(1, 3, 9, 11, 3, 1),
            intArrayOf(2, 1, 6, 9, 1, 3), intArrayOf(0, 0, 10, 15, 2, 3)
        )
        sectionCases.forEach { s ->
            val x1 = s[0]; val y1 = s[1]; val x2 = s[2]; val y2 = s[3]; val m = s[4]; val n = s[5]
            val px = (m * x2 + n * x1) / (m + n)
            val py = (m * y2 + n * y1) / (m + n)
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] बिंदू A($x1, $y1) व बिंदू B($x2, $y2) यांना जोडणाऱ्या रेषाखंड AB चे $m : $n गुणोत्तरात विभाजन करणाऱ्या बिंदू P चे निर्देशक विभाजन सूत्राने काढा."
                Medium.HINDI -> "[3 अंक] बिंदु A($x1, $y1) और B($x2, $y2) को जोड़ने वाले रेखाखंड को $m : $n के अनुपात में विभाजित करने वाले बिंदु P के निर्देशांक ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] Find the coordinates of point P dividing line segment AB joining A($x1, $y1) and B($x2, $y2) internally in the ratio $m : $n."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "विभाजन सूत्र x = (mx₂ + nx₁)/(m + n) व y = (my₂ + ny₁)/(m + n) वापरून P($px, $py) हे अचूक निर्देशक मिळतात.",
                    "m व n चे तिरकस गुणोत्तर चुकवून (mx₁ + nx₂) घेतल्याने बिंदू P चुकीचा येतो.",
                    "केवळ मध्यबिंदू सूत्र (x₁+x₂)/2 वापरल्याने $m : $n गुणोत्तर दुर्लक्षित होते.",
                    "अंशामध्ये वजाबाकी (mx₂ - nx₁) वापरल्याने बाह्यविभाजनाचे चुकीचे निर्देशक मिळतात."
                )
                Medium.HINDI -> listOf(
                    "विभाजन सूत्र x = (mx₂ + nx₁)/(m + n) तथा y = (my₂ + ny₁)/(m + n) से बिंदु P($px, $py) प्राप्त होता है।",
                    "m से x₁ और n से x₂ गुणा करने से विपरीत बिंदु प्राप्त होने की त्रुटि होती है।",
                    "सीधे मध्यबिंदु सूत्र लगाने से $m : $n अनुपात की उपेक्षा होती है।",
                    "प्लस के बजाय माइनस लेने से निर्देशांक गलत हो जाते हैं।"
                )
                Medium.ENGLISH -> listOf(
                    "Using Section Formula x = (mx₂ + nx₁)/(m + n) and y = (my₂ + ny₁)/(m + n) yields exact coordinates P($px, $py).",
                    "Pairing m with x₁ and n with x₂ swaps the section weights incorrectly.",
                    "Applying midpoint formula ignores the unequal $m : $n division ratio.",
                    "Subtracting (mx₂ - nx₁) in the numerator computes external division instead of internal."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = x1 + y2 + m * 17)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  A($x1, $y1), B($x2, $y2), गुणोत्तर m : n = $m : $n\n**सूत्र (विभाजन सूत्र):**\n  x = (mx₂ + nx₁)/(m + n) ; y = (my₂ + ny₁)/(m + n)\n**पायरी-पायरीने हल:**\n  १) x = ($m×$x2 + $n×$x1) / ($m + $n) = ${m * x2 + n * x1} / ${m + n} = $px\n  २) y = ($m×$y2 + $n×$y1) / ($m + $n) = ${m * y2 + n * y1} / ${m + n} = $py\n**अंतिम उत्तर:**\n  विभाजन करणाऱ्या बिंदू P चे निर्देशक ($px, $py) आहेत."
                Medium.HINDI -> "**दिया है:**\n  A($x1, $y1), B($x2, $y2), m:n = $m:$n\n**सूत्र:**\n  x = (mx₂ + nx₁)/(m + n), y = (my₂ + ny₁)/(m + n)\n**चरणबद्ध हल:**\n  1) x = $px, y = $py\n**अंतिम उत्तर:**\n  P($px, $py)."
                Medium.ENGLISH -> "**Given:**\n  A($x1, $y1), B($x2, $y2), ratio m : n = $m : $n\n**Formula (Section Formula):**\n  x = (mx₂ + nx₁)/(m + n) ; y = (my₂ + ny₁)/(m + n)\n**Step-by-step Calculation:**\n  1) x = ($m×$x2 + $n×$x1) / ${m + n} = $px\n  2) y = ($m×$y2 + $n×$y1) / ${m + n} = $py\n**Final Answer Statement:**\n  Coordinates of P are ($px, $py)."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 3, q, opts.first, opts.second, "P($px, $py)", sol))
        }

        val centroidCases = listOf(
            intArrayOf(1, 4, 2, 5, 6, 3), intArrayOf(3, 2, 4, 7, 5, 6), intArrayOf(0, 3, 4, 5, 8, 4),
            intArrayOf(2, 1, 5, 4, 8, 7), intArrayOf(1, 2, 3, 5, 8, 5), intArrayOf(4, 3, 5, 6, 6, 9),
            intArrayOf(2, 6, 4, 8, 6, 4), intArrayOf(1, 5, 7, 3, 4, 10)
        )
        centroidCases.forEach { c ->
            val x1 = c[0]; val y1 = c[1]; val x2 = c[2]; val y2 = c[3]; val x3 = c[4]; val y3 = c[5]
            val gx = (x1 + x2 + x3) / 3; val gy = (y1 + y2 + y3) / 3
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] △ABC चे शिरोबिंदू A($x1, $y1), B($x2, $y2) आणि C($x3, $y3) आहेत, तर मध्यगासंपात बिंदू G (Centroid) चे निर्देशक व मध्यगा गुणोत्तर नियम लिहा."
                Medium.HINDI -> "[HOTS • 5 अंक] △ABC के शीर्ष A($x1, $y1), B($x2, $y2) व C($x3, $y3) हैं। इसके केंद्रक (Centroid G) के निर्देशांक सूत्र सहित ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] Vertices of △ABC are A($x1, $y1), B($x2, $y2), and C($x3, $y3). Apply the Centroid Formula to find G and state the median division ratio."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "मध्यगासंपात सूत्राने G = ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3) = ($gx, $gy) मिळतो आणि G प्रत्येक मध्यगेचे 2 : 1 प्रमाणात विभाजन करतो.",
                    "मध्यगासंपात काढताना 3 ने भागण्याऐवजी 2 ने भागल्याने G चे निर्देशक त्रिकोणाच्या बाहेर जातात.",
                    "केंद्रक प्रत्येक मध्यगेचे 1 : 1 प्रमाणात समद्विभाजन करतो असा चुकीचा नियम दिला आहे.",
                    "केवळ बाजू AB चा मध्यबिंदू घेऊन शिरोबिंदू C दुर्लक्षित केला आहे."
                )
                Medium.HINDI -> listOf(
                    "केंद्रक सूत्र G = ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3) से G($gx, $gy) मिलता है और केंद्रक प्रत्येक माध्यिका को 2 : 1 अनुपात में विभाजित करता है।",
                    "3 के बजाय 2 से भाग देने पर निर्देशांक त्रुटिपूर्ण हो जाते हैं।",
                    "केंद्रक माध्यिका को 1 : 1 अनुपात में बाँटता है जो गलत नियम है।",
                    "केवल x और y को जोड़कर छोड़ देने से (x₁+x₂+x₃) ही उत्तर लिखा गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "By Centroid Formula G = ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3), we get G($gx, $gy); also the centroid divides every median in ratio 2 : 1.",
                    "Dividing the coordinate sums by 2 instead of 3 gives incorrect points outside the triangle.",
                    "Stating that the centroid bisects every median in ratio 1 : 1 contradicts triangle geometry.",
                    "Summing only two vertices omits the third vertex C($x3, $y3)."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = x1 + y2 + x3 * 7)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  A($x1, $y1), B($x2, $y2), C($x3, $y3)\n**सूत्र (मध्यगासंपात सूत्र):**\n  G = ((x₁ + x₂ + x₃)/3, (y₁ + y₂ + y₃)/3) ; गुणोत्तर = 2 : 1\n**पायरी-पायरीने हल:**\n  १) x = ($x1 + $x2 + $x3)/3 = ${x1 + x2 + x3}/3 = $gx\n  २) y = ($y1 + $y2 + $y3)/3 = ${y1 + y2 + y3}/3 = $gy\n**अंतिम उत्तर:**\n  मध्यगासंपात बिंदू G = ($gx, $gy) आणि गुणोत्तर 2 : 1 आहे."
                Medium.HINDI -> "**दिया है:**\n  A($x1, $y1), B($x2, $y2), C($x3, $y3)\n**चरणबद्ध हल:**\n  1) G_x = ($x1+$x2+$x3)/3 = $gx ; G_y = ($y1+$y2+$y3)/3 = $gy\n**अंतिम उत्तर:**\n  केंद्रक G($gx, $gy) है तथा अनुपात 2 : 1 होता है।"
                Medium.ENGLISH -> "**Given:**\n  A($x1, $y1), B($x2, $y2), C($x3, $y3)\n**Formula (Centroid):**\n  G(x, y) = ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3); Median ratio = 2 : 1\n**Step-by-step Calculation:**\n  1) x = ($x1 + $x2 + $x3)/3 = $gx\n  2) y = ($y1 + $y2 + $y3)/3 = $gy\n**Final Answer Statement:**\n  Centroid G is ($gx, $gy) and divides each median in ratio 2 : 1."
            }
            list.add(buildBoardQ(medium, subj, ch(4), 5, q, opts.first, opts.second, "G($gx, $gy), 2:1", sol))
        }

        // =========================================================================
        // CHAPTER 6: Trigonometry (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val trigIdCases = listOf(
            Triple("3/5", "4/5", "sin θ"), Triple("5/13", "12/13", "sin θ"), Triple("8/17", "15/17", "sin θ"),
            Triple("7/25", "24/25", "sin θ"), Triple("12/13", "5/13", "cos θ"), Triple("15/17", "8/17", "cos θ"),
            Triple("24/25", "7/25", "cos θ"), Triple("9/41", "40/41", "sin θ"), Triple("4/5", "3/5", "cos θ")
        )
        trigIdCases.forEach { (givenVal, ansVal, givenFn) ->
            val targetFn = if (givenFn == "sin θ") "cos θ" else "sin θ"
            val parts = givenVal.split("/").map { it.toInt() }
            val num = parts[0]; val den = parts[1]
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] जर $givenFn = $givenVal (θ हा लघुकोन) असेल, तर त्रिकोणमितीय नित्यसमानता sin²θ + cos²θ = 1 वापरून $targetFn काढा."
                Medium.HINDI -> "[2 अंक] यदि $givenFn = $givenVal (θ न्यूनकोण) है, तो सर्वसमिका sin²θ + cos²θ = 1 से $targetFn ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] If $givenFn = $givenVal (where θ is acute), apply the identity sin²θ + cos²θ = 1 to find $targetFn."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "sin²θ + cos²θ = 1 मध्ये मान ठेवून ${targetFn.replace(" θ", "²θ")} = 1 - ($num/$den)² मिळते; वर्गमूळ घेऊन $targetFn = $ansVal येते.",
                    "नित्यसमानतेत वजाबाकीऐवजी बेरीज केल्याने $targetFn चे मूल्य 1 पेक्षा मोठे मिळते.",
                    "फक्त व्यस्त गुणोत्तर $den/$num घेतल्याने cosec/sec चे मूल्य चुकून घेतले गेले.",
                    "वर्गमूळ घेणे विसरल्याने वर्गित मूल्य वापरून अयोग्य अपूर्णांक दिला आहे."
                )
                Medium.HINDI -> listOf(
                    "सर्वसमिका से $targetFn² = 1 - ($num/$den)² हल करके वर्गमूल लेने पर $targetFn = $ansVal प्राप्त होता है।",
                    "1 + ($num/$den)² जोड़ने से मान 1 से बड़ा प्राप्त होता है जो न्यूनकोण के लिए असंभव है।",
                    "व्युत्क्रम $den/$num लिखने से त्रुटि होती है।",
                    "सीधे 1 - $givenVal घटाने से वर्ग किए बिना गलत उत्तर आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Substituting into sin²θ + cos²θ = 1 gives ${targetFn.replace(" θ", "²θ")} = 1 - ($num/$den)²; taking positive square root yields $targetFn = $ansVal.",
                    "Adding 1 + ($num/$den)² exceeds 1, impossible for sine or cosine ratios.",
                    "Taking the reciprocal $den/$num finds cosec/sec instead of $targetFn.",
                    "Subtracting 1 - $givenVal directly without squaring yields an invalid ratio."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = num * 19 + den)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  $givenFn = $givenVal\n**सूत्र (त्रिकोणमितीय नित्यसमानता):**\n  sin²θ + cos²θ = 1\n**पायरी-पायरीने हल:**\n  १) ${targetFn.replace(" θ", "²θ")} = 1 - ($givenVal)² = 1 - ${num * num}/${den * den} = ${(den * den) - (num * num)}/${den * den}\n  २) वर्गमूळ घेऊन: $targetFn = $ansVal\n**अंतिम उत्तर:**\n  $targetFn = $ansVal."
                Medium.HINDI -> "**दिया है:**\n  $givenFn = $givenVal\n**सर्वसमिका:**\n  sin²θ + cos²θ = 1 ⇒ $targetFn = √(1 - ($givenVal)²) = $ansVal\n**अंतिम उत्तर:**\n  $targetFn = $ansVal."
                Medium.ENGLISH -> "**Given:**\n  $givenFn = $givenVal\n**Identity:**\n  sin²θ + cos²θ = 1\n**Step-by-step Calculation:**\n  1) ${targetFn.replace(" θ", "²θ")} = 1 - ($num/$den)² = ${(den * den) - (num * num)}/${den * den}\n  2) Taking positive square root: $targetFn = $ansVal\n**Final Answer Statement:**\n  $targetFn = $ansVal."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 2, q, opts.first, opts.second, "$targetFn = $ansVal", sol))
        }

        val heightDistCases = listOf(
            30 to 45, 50 to 45, 40 to 60, 25 to 45, 60 to 60, 45 to 45, 20 to 60, 80 to 45
        )
        heightDistCases.forEach { (dist, ang) ->
            val ans = if (ang == 45) "$dist m" else "${dist}√3 m"
            val tanVal = if (ang == 45) "1" else "√3"
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] एक निरीक्षक इमारतीच्या तळापासून $dist m अंतरावर उभा आहे. इमारतीच्या टोकाचा उन्नत कोन ${ang}° असल्यास त्रिकोणमितीय गुणोत्तराने इमारतीची उंची काढा."
                Medium.HINDI -> "[3 अंक] एक प्रेक्षक मीनार से $dist m दूर खड़ा है तथा शिखर का उन्नयन कोण ${ang}° है। त्रिकोणमितीय अनुपात द्वारा मीनार की ऊँचाई ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] An observer stands $dist m away from a building and observes its top at an angle of elevation of ${ang}°. Find the height of the building."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "tan ${ang}° = उंची / $dist आणि tan ${ang}° = $tanVal असल्याने इमारतीची उंची = $ans अचूक मिळते.",
                    "sin गुणोत्तर वापरल्याने कर्ण व उंची गल्लत होऊन चुकीची उंची येते.",
                    "tan ऐवजी cot घेतल्याने उंची = $dist/$tanVal अशी व्यस्त किंमत मिळते.",
                    "उन्नत कोन 90° मानल्याने उंची अनंत किंवा अपूर्ण येते."
                )
                Medium.HINDI -> listOf(
                    "tan ${ang}° = ऊँचाई / $dist तथा tan ${ang}° = $tanVal रखने से मीनार की ऊँचाई $ans प्राप्त होती है।",
                    "tan के बजाय cot ${ang}° लेने से व्युत्क्रम मान प्राप्त होता है।",
                    "पाइथागोरस लगाने का प्रयास करने से अधूरी जानकारी के कारण हल नहीं मिलता।",
                    "दूरी का आधा लेने से ${dist / 2} m गलत उत्तर आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Applying tan ${ang}° = height / $dist with tan ${ang}° = $tanVal yields building height = $ans.",
                    "Using cot ${ang}° wrongly divides instead of multiplying by $tanVal.",
                    "Applying sin ${ang}° assumes $dist m is the hypotenuse rather than the horizontal base.",
                    "Taking half the base distance yields ${dist / 2} m inaccurately."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = dist * 13 + ang)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  पाया = $dist m, उन्नत कोन θ = ${ang}°\n**सूत्र:**\n  tan θ = समोरील बाजू (उंची h) / लगतची बाजू (पाया)\n**पायरी-पायरीने हल:**\n  १) tan ${ang}° = h / $dist\n  २) $tanVal = h / $dist ⇒ h = $ans\n**अंतिम उत्तर:**\n  इमारतीची उंची $ans आहे."
                Medium.HINDI -> "**दिया है:**\n  आधार = $dist m, कोण = ${ang}°\n**सूत्र:**\n  tan θ = ऊँचाई / आधार ⇒ h = $dist × $tanVal = $ans\n**अंतिम उत्तर:**\n  ऊँचाई = $ans."
                Medium.ENGLISH -> "**Given:**\n  Horizontal distance = $dist m, Angle of elevation θ = ${ang}°\n**Formula:**\n  tan θ = Height / Base\n**Step-by-step Calculation:**\n  1) tan ${ang}° = h / $dist\n  2) $tanVal = h / $dist ⇒ h = $ans\n**Final Answer Statement:**\n  Height of the building is $ans."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 3, q, opts.first, opts.second, "h = $ans", sol))
        }

        val brokenTreeCases = listOf(10, 12, 14, 16, 18, 20, 22, 24)
        brokenTreeCases.forEach { base ->
            // Tree bent at 60°: tan 60° = h_stand / base => h_stand = base√3; cos 60° = base / hyp => hyp = 2*base
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] वादळामुळे एक झाड मोडून त्याचा वरचा भाग मुळापासून $base m अंतरावर जमिनीशी 60° कोन करत टेकला आहे, तर झाडाची मूळ संपूर्ण उंची (उभा भाग + मोडलेला भाग) किती होती?"
                Medium.HINDI -> "[HOTS • 5 अंक] आँधी से एक पेड़ टूटकर जड़ से $base m दूर जमीन पर 60° का कोण बनाते हुए टिक गया है। पेड़ की मूल कुल ऊँचाई ज्ञात कीजिए।"
                Medium.ENGLISH -> "[HOTS • 5 Marks] A storm broke a tree and its top touched the ground $base m from the base making an angle of 60° with the ground. Find the original total height of the tree."
            }
            val ans = "(${base}√3 + ${2 * base}) m"
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "उभा भाग = ${base}√3 m (tan 60°) आणि मोडलेला कर्ण = ${2 * base} m (cos 60°) असल्याने मूळ उंची = $ans मिळते.",
                    "फक्त उभा भाग ${base}√3 m घेतल्याने वरचा मोडलेला भाग जोडायचा राहतो.",
                    "cos 60° ऐवजी sin 60° वापरल्याने कर्ण वेगळा येऊन उंची चुकते.",
                    "झाडाची मूळ उंची फक्त $base + ${2 * base} = ${3 * base} m मानल्याने √3 गुणक सुटतो."
                )
                Medium.HINDI -> listOf(
                    "खड़ा भाग = ${base}√3 m (tan 60°) और टूटा भाग = ${2 * base} m (cos 60°) जोड़कर कुल ऊँचाई $ans प्राप्त होती है।",
                    "केवल ऊर्ध्वाधर भाग ${base}√3 m लिखने से टूटे हुए सिरे की लंबाई छूट जाती है।",
                    "केवल कर्ण ${2 * base} m को ही कुल ऊँचाई मान लिया गया है।",
                    "60° के बजाय 45° कोण लेने से गलत मान आता है।"
                )
                Medium.ENGLISH -> listOf(
                    "Standing height = ${base}√3 m (from tan 60°) and bent hypotenuse = ${2 * base} m (from cos 60°); total original height = $ans.",
                    "Reporting only the standing part ${base}√3 m forgets to add the broken upper section.",
                    "Taking only the bent hypotenuse ${2 * base} m omits the vertical trunk.",
                    "Using tan 30° instead of tan 60° inverts √3 erroneously."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = base * 17)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  झाडाच्या बुंध्यापासून अंतर = $base m, जमिनीशी कोन = 60°\n**पायरी-पायरीने हल:**\n  १) उभा भाग AB: tan 60° = AB / $base ⇒ √3 = AB / $base ⇒ AB = ${base}√3 m\n  २) मोडलेला कर्ण AC: cos 60° = $base / AC ⇒ 1/2 = $base / AC ⇒ AC = ${2 * base} m\n  ३) मूळ उंची = AB + AC = ${base}√3 + ${2 * base} m\n**अंतिम उत्तर:**\n  झाडाची मूळ उंची (${base}√3 + ${2 * base}) m होती."
                Medium.HINDI -> "**दिया है:**\n  आधार = $base m, कोण = 60°\n**चरणबद्ध हल:**\n  1) खड़ा भाग = ${base}√3 m\n  2) टूटा भाग = ${2 * base} m\n  3) कुल ऊँचाई = (${base}√3 + ${2 * base}) m\n**अंतिम उत्तर:**\n  पेड़ की कुल ऊँचाई (${base}√3 + ${2 * base}) m थी।"
                Medium.ENGLISH -> "**Given:**\n  Base distance = $base m, Angle with ground = 60°\n**Formula:**\n  tan θ = opp/adj and cos θ = adj/hyp\n**Step-by-step Calculation:**\n  1) Standing portion = $base × tan 60° = ${base}√3 m\n  2) Bent portion = $base / cos 60° = $base / (1/2) = ${2 * base} m\n  3) Total Height = Standing + Bent = (${base}√3 + ${2 * base}) m\n**Final Answer Statement:**\n  Total original height of the tree was $ans."
            }
            list.add(buildBoardQ(medium, subj, ch(5), 5, q, opts.first, opts.second, ans, sol))
        }

        // =========================================================================
        // CHAPTER 7: Mensuration (25 unique: 9×2M, 8×3M, 8×5M)
        // =========================================================================
        val cubeSides = listOf(3, 4, 5, 6, 7, 8, 9, 10, 12)
        cubeSides.forEach { s ->
            val tsa = 6 * s * s
            val vol = s * s * s
            val q = when (medium) {
                Medium.MARATHI -> "[२ गुण] बाजू $s cm असलेल्या घनाचे एकूण पृष्ठफळ (6l²) व घनफळ (l³) सूत्रानुसार काढा."
                Medium.HINDI -> "[2 अंक] $s cm भुजा वाले घन का संपूर्ण पृष्ठफल (6l²) एवं आयतन (l³) सूत्र से ज्ञात कीजिए।"
                Medium.ENGLISH -> "[2 Marks] Calculate both Total Surface Area (6l²) and Volume (l³) of a cube of side $s cm."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "एकूण पृष्ठफळ = 6 × $s² = $tsa cm² आणि घनफळ = $s³ = $vol cm³ अशी दोन्ही अचूक मूल्ये मिळतात.",
                    "घनाला ६ ऐवजी ४ पृष्ठे मानल्याने पृष्ठफळ ${4 * s * s} cm² चुकून येते.",
                    "घनफळ काढताना $s × 3 = ${3 * s} cm³ घेतल्याने घातांकाची चूक होते.",
                    "पृष्ठफळ व घनफळ यांची एकके (cm² व cm³) तसेच आकडे उलटे लिहिले आहेत."
                )
                Medium.HINDI -> listOf(
                    "संपूर्ण पृष्ठफल = 6 × $s² = $tsa cm² तथा आयतन = $s³ = $vol cm³ प्राप्त होते हैं।",
                    "4 पृष्ठ लेने पर वक्रपृष्ठफल ${4 * s * s} cm² प्राप्त होता है।",
                    "भुजा का घन करने के बजाय $s × 3 = ${3 * s} लिखने की त्रुटि हुई है।",
                    "दोनों मानों को आपस में बदल दिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "Total Surface Area = 6 × $s² = $tsa cm² and Volume = $s³ = $vol cm³.",
                    "Using 4 faces gives lateral area ${4 * s * s} cm² instead of Total Surface Area.",
                    "Multiplying side × 3 gives ${3 * s} cm³ instead of cubing $s³.",
                    "Swapping surface area and volume misstates both measures and units."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = s * 29)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  घनाची बाजू l = $s cm\n**सूत्र:**\n  एकूण पृष्ठफळ = 6l² ; घनफळ = l³\n**पायरी-पायरीने हल:**\n  १) एकूण पृष्ठफळ = 6 × $s² = $tsa cm²\n  २) घनफळ = $s³ = $vol cm³\n**अंतिम उत्तर:**\n  एकूण पृष्ठफळ $tsa cm² आणि घनफळ $vol cm³."
                Medium.HINDI -> "**दिया है:**\n  भुजा l = $s cm\n**चरणबद्ध हल:**\n  1) संपूर्ण पृष्ठफल = 6 × $s² = $tsa cm²\n  2) आयतन = $s³ = $vol cm³\n**अंतिम उत्तर:**\n  TSA = $tsa cm², Volume = $vol cm³."
                Medium.ENGLISH -> "**Given:**\n  Side of cube l = $s cm\n**Formula:**\n  TSA = 6l² and Volume = l³\n**Step-by-step Calculation:**\n  1) TSA = 6 × $s² = $tsa cm²\n  2) Volume = $s³ = $vol cm³\n**Final Answer Statement:**\n  TSA = $tsa cm² and Volume = $vol cm³."
            }
            list.add(buildBoardQ(medium, subj, ch(6), 2, q, opts.first, opts.second, "TSA=$tsa, V=$vol", sol))
        }

        val cyl3mCases = listOf(
            7 to 10, 14 to 20, 7 to 15, 14 to 10, 21 to 10, 7 to 20, 14 to 15, 7 to 12
        )
        cyl3mCases.forEach { (r, h) ->
            val vol = (22 * r * r * h) / 7
            val csa = (2 * 22 * r * h) / 7
            val q = when (medium) {
                Medium.MARATHI -> "[३ गुण] एका वृत्तचितीच्या तळाची त्रिज्या $r cm आणि उंची $h cm आहे, तर (π = 22/7 मानून) तिचे वक्रपृष्ठफळ (2πrh) व घनफळ (πr²h) काढा."
                Medium.HINDI -> "[3 अंक] एक बेलन के आधार की त्रिज्या $r cm और ऊँचाई $h cm है। π = 22/7 लेकर वक्रपृष्ठफल (2πrh) व आयतन (πr²h) ज्ञात कीजिए।"
                Medium.ENGLISH -> "[3 Marks] Find the Curved Surface Area (2πrh) and Volume (πr²h) of a cylinder with radius $r cm and height $h cm (π = 22/7)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "वक्रपृष्ठफळ = 2×(22/7)×$r×$h = $csa cm² आणि घनफळ = (22/7)×$r²×$h = $vol cm³ अचूक मिळते.",
                    "घनफळ काढताना 1/3 ने गुणल्याने शंकूचे घनफळ ${vol / 3} cm³ चुकून येते.",
                    "वक्रपृष्ठफळात 2 चा गुणक विसरल्याने केवळ πrh = ${csa / 2} cm² मिळते.",
                    "त्रिज्येचा वर्ग न करता r वापरल्याने घनफळ कमी येते."
                )
                Medium.HINDI -> listOf(
                    "वक्रपृष्ठफल = 2πrh = $csa cm² और आयतन = πr²h = $vol cm³ प्राप्त होता है।",
                    "आयतन सूत्र में 1/3 लगाने से शंकु का आयतन ${vol / 3} cm³ निकल आता है।",
                    "2πrh में 2 से गुणा न करने पर ${csa / 2} cm² गलत मान आता है।",
                    "दोनों मानों की गणना में त्रिज्या r को दोगुना मानकर व्यास रख दिया गया है।"
                )
                Medium.ENGLISH -> listOf(
                    "Curved Surface Area = 2×(22/7)×$r×$h = $csa cm² and Volume = (22/7)×$r²×$h = $vol cm³.",
                    "Applying (1/3)πr²h gives cone volume ${vol / 3} cm³ instead of cylinder volume.",
                    "Omitting the 2 in 2πrh halves the curved surface area wrongly to ${csa / 2} cm².",
                    "Omitting the square on r inside πr²h reduces volume wrongly to ${csa / 2} cm³."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = r * 17 + h)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  त्रिज्या r = $r cm, उंची h = $h cm, π = 22/7\n**सूत्र:**\n  CSA = 2πrh ; Volume = πr²h\n**पायरी-पायरीने हल:**\n  १) वक्रपृष्ठफळ = 2 × (22/7) × $r × $h = $csa cm²\n  २) घनफळ = (22/7) × $r × $r × $h = $vol cm³\n**अंतिम उत्तर:**\n  CSA = $csa cm² आणि घनफळ = $vol cm³."
                Medium.HINDI -> "**दिया है:**\n  r = $r cm, h = $h cm\n**चरणबद्ध हल:**\n  1) CSA = 2πrh = $csa cm²\n  2) आयतन = πr²h = $vol cm³\n**अंतिम उत्तर:**\n  CSA = $csa cm², Volume = $vol cm³."
                Medium.ENGLISH -> "**Given:**\n  Radius r = $r cm, Height h = $h cm, π = 22/7\n**Formula:**\n  CSA = 2πrh and Volume = πr²h\n**Step-by-step Calculation:**\n  1) CSA = 2 × (22/7) × $r × $h = $csa cm²\n  2) Volume = (22/7) × $r × $r × $h = $vol cm³\n**Final Answer Statement:**\n  CSA = $csa cm² and Volume = $vol cm³."
            }
            list.add(buildBoardQ(medium, subj, ch(6), 3, q, opts.first, opts.second, "CSA=$csa, V=$vol", sol))
        }

        val tankCases = listOf(
            Triple(1.4, 2.1, 3234), Triple(1.4, 1.0, 1540), Triple(1.4, 2.0, 3080), Triple(2.8, 1.0, 6160),
            Triple(1.4, 3.0, 4620), Triple(2.8, 1.5, 9240), Triple(1.4, 1.5, 2310), Triple(2.8, 2.0, 12320)
        )
        tankCases.forEach { (diam, h, litres) ->
            val r = diam / 2.0
            val m3 = litres / 1000.0
            val q = when (medium) {
                Medium.MARATHI -> "[HOTS • ५ गुण] एका वृत्तचितीच्या आकाराच्या पाण्याच्या टाकीचा व्यास $diam m आणि उंची $h m आहे, तर त्या टाकीत किती लिटर पाणी मावेल? (1 m³ = 1000 लिटर)"
                Medium.HINDI -> "[HOTS • 5 अंक] एक बेलनाकार पानी की टंकी का व्यास $diam m तथा ऊँचाई $h m है। टंकी में कितने लीटर पानी आएगा? (1 m³ = 1000 लीटर)"
                Medium.ENGLISH -> "[HOTS • 5 Marks] A cylindrical water tank has diameter $diam m and height $h m. Calculate its capacity in cubic metres and litres (1 m³ = 1000 L)."
            }
            val (correctOpt, w1, w2, w3) = when (medium) {
                Medium.MARATHI -> listOf(
                    "त्रिज्या r = $r m ठेवून V = πr²h = $m3 m³ मिळते; 1000 ने गुणल्यावर टाकीची क्षमता $litres लिटर इतकी अचूक मिळते.",
                    "व्यासाला 2 ने न भागता r = $diam m ठेवल्याने घनफळ ४ पट होऊन ${litres * 4} लिटर येते.",
                    "1 m³ = 100 लिटर घेतल्याने क्षमता कमी होऊन ${litres / 10} लिटर येते.",
                    "घनफळ सूत्रामध्ये 1/3 घेतल्याने क्षमता ${litres / 3} लिटर चुकून येते."
                )
                Medium.HINDI -> listOf(
                    "त्रिज्या r = $r m से आयतन V = $m3 m³ आता है जिसे 1000 से गुणा करने पर $litres लीटर क्षमता प्राप्त होती है।",
                    "व्यास $diam m को ही त्रिज्या मानने से क्षमता 4 गुना ${litres * 4} लीटर आती है।",
                    "100 से गुणा करने पर गलत उत्तर ${litres / 10} लीटर प्राप्त होता है।",
                    "सूत्र में 2πrh का उपयोग करने से धारिता गलत निकलती है।"
                )
                Medium.ENGLISH -> listOf(
                    "Taking radius r = $r m in V = πr²h gives $m3 m³; multiplying by 1000 converts to $litres Litres.",
                    "Substituting full diameter $diam m as radius quadruples the capacity to ${litres * 4} Litres.",
                    "Multiplying by 100 instead of 1000 understates capacity as ${litres / 10} Litres.",
                    "Using CSA (2πrh) instead of Volume produces surface area rather than tank capacity."
                )
            }
            val opts = shuffledDescriptiveOptions(correctOpt, listOf(w1, w2, w3), seed = litres)
            val sol = when (medium) {
                Medium.MARATHI -> "**दिलेले:**\n  व्यास d = $diam m ⇒ त्रिज्या r = $r m, उंची h = $h m\n**सूत्र:**\n  घनफळ V = πr²h ; 1 m³ = 1000 लिटर\n**पायरी-पायरीने हल:**\n  १) V = (22/7) × $r × $r × $h = $m3 m³\n  २) लिटर = $m3 × 1000 = $litres लिटर\n**अंतिम उत्तर:**\n  टाकीत $litres लिटर पाणी मावेल."
                Medium.HINDI -> "**दिया है:**\n  r = $r m, h = $h m\n**चरणबद्ध हल:**\n  1) V = (22/7) × $r × $r × $h = $m3 m³\n  2) धारिता = $m3 × 1000 = $litres लीटर\n**अंतिम उत्तर:**\n  टंकी की क्षमता $litres लीटर है।"
                Medium.ENGLISH -> "**Given:**\n  Diameter = $diam m ⇒ Radius r = $r m, Height h = $h m\n**Formula:**\n  Volume V = πr²h ; 1 m³ = 1000 Litres\n**Step-by-step Calculation:**\n  1) V = (22/7) × $r × $r × $h = $m3 m³\n  2) Capacity in Litres = $m3 × 1000 = $litres L\n**Final Answer Statement:**\n  The cylindrical tank holds $litres Litres of water."
            }
            list.add(buildBoardQ(medium, subj, ch(6), 5, q, opts.first, opts.second, "$litres Litres", sol))
        }

        return list
    }
}
