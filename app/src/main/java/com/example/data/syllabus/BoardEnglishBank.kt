package com.example.data.syllabus

import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.SubjectDef
import com.example.data.syllabus.BoardLanguageBankGenerator.langQ
import com.example.data.syllabus.MathParametricGenerator.shuffledDescriptiveOptions

/**
 * Generates 116+ unique MSBSHSE Class 10 (2026-27 Balbharati) English Kumarbharati / Coursebook
 * Board-Standard questions (2M, 3M, 5M, 10M, 15M) strictly in English.
 * Zero 1M or 1-word trivia. >= 28 unique questions per chapter (0..3).
 */
internal object BoardEnglishBank {

    private data class EnSpec(
        val chIdx: Int,
        val marks: Int,
        val question: String,
        val correct: String,
        val wrongs: List<String>,
        val summary: String,
        val solution: String
    )

    fun generate(subject: SubjectDef): List<McqQuestion> {
        val m = Medium.ENGLISH
        val subj = subject.name.get(m)
        fun ch(i: Int) = MaharashtraSscSyllabus.formatChapterLabel(subject, subject.chapters[i], m)
        val list = mutableListOf<McqQuestion>()

        // =========================================================================
        // 1. PROSE (Ch 0) — 28 Unique Board Questions (2M, 3M, 5M, 10M)
        // =========================================================================
        val proseSpecs = listOf(
            EnSpec(
                0, 2,
                "[2 Marks - Personal Response] In 'His First Flight', why did the young seagull's parents scold and threaten to starve him instead of bringing food directly to his ledge?",
                "His parents wanted him to overcome irrational fear and discover his innate strength; necessity forced him to dive for food and unlock the joy of independent flight.",
                listOf(
                    "His parents lacked sufficient fish in the sea and simply forgot about their youngest chick on the cliff.",
                    "The parents wanted the young seagull to stay permanently on the rocky ledge without ever using his wings.",
                    "The older brothers had already eaten the young seagull's share and pushed him into the ocean out of anger."
                ),
                "Tough love forced the timid bird to trust his wings and conquer self-doubt.",
                "**Board Model Answer (2 Marks):**\n• **1) Purpose of Tough Love:** The parents knew the young seagull had strong wings but lacked courage.\n• **2) Catalyst:** Seeing his mother tear a piece of fish across the gap awakened desperate hunger; he dived, spread his wings instinctively, and soared effortlessly."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Complex Factual] In 'An Encounter of a Special Kind' by Tapan Mukerji, what shocking disturbance broke the afternoon silence, and how did the narrator rescue the baby langur?",
                "A dominant male langur violently attacked a mother and her newborn infant to assert supremacy; the narrator hurled stones to drive the aggressor away and tenderly nursed the bleeding baby.",
                listOf(
                    "A pack of stray dogs chased a flock of peacocks into the narrator's kitchen during lunch.",
                    "A violent thunderstorm flooded the compound, forcing the narrator to climb onto the roof.",
                    "A wild leopard entered the veranda and destroyed all the Diwali festival magazines."
                ),
                "Courageous quick action saved the injured baby langur from the cruel alpha male.",
                "**Board Model Answer (2 Marks):**\n• **1) The Attack:** Following grim animal clan customs, a furious male langur bit the baby langur and tossed it onto the tiled roof.\n• **2) Rescue & Care:** The boy scared the attacker away with a stick and stones, cleaned the baby's wounds with first-aid, and restored it to its waiting mother."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Personal Response] How did the silent glance of the mother langur at the end of 'An Encounter of a Special Kind' transform the narrator's view of communication?",
                "Her eyes radiated profound gratitude and maternal trust without uttering a single word, proving that empathy and love form a universal language transcending species.",
                listOf(
                    "The mother langur angrily glared at the narrator and chased him away from the garden forever.",
                    "The narrator realized that animals only understand spoken English commands and whistles.",
                    "The mother abandoned her baby near the compound wall and climbed into the forest alone."
                ),
                "Compassion communicates silently across species through emotion, trust, and mutual kindness.",
                "**Board Model Answer (2 Marks):**\n• **1) Silent Gratitude:** As she cradled her healed infant, the mother sat silently in front of the boy, looking straight into his eyes.\n• **2) Lesson:** Even fifty-five years later, the narrator remembers that moment as proof that inter-species bonds run deeper than human speech."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Analytical] In 'Be SMART', why must every student's goal satisfy the 'Specific' and 'Measurable' criteria instead of remaining vague wishful thinking?",
                "A vague goal like 'I want good marks' gives no clear action plan, whereas a Specific & Measurable goal (e.g., 'scoring 92% in Math by solving 2 papers weekly') lets you track progress accurately.",
                listOf(
                    "'Specific' means copying another classmate's exact timetable without modifying anything.",
                    "'Measurable' suggests buying a tall ruler to check the thickness of textbooks every Sunday.",
                    "Goals should always stay secret and flexible so that nobody can verify whether they succeeded."
                ),
                "Clarity (Specific) and quantifiable benchmarks (Measurable) turn dreams into trackable steps.",
                "**Board Model Answer (2 Marks):**\n• **1) Specific (S):** Defines exact area and target (what, why, how).\n• **2) Measurable (M):** Quantifies milestones (percentages, daily hours, completed chapters) so you know when the goal is achieved."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Analytical] According to 'Be SMART', how do the 'Achievable' and 'Realistic' steps prevent burnout while keeping ambition high?",
                "'Achievable' sets targets within realistic capability so you stay motivated rather than discouraged, while 'Realistic' aligns plans with genuine resources, time, and step-by-step skill growth.",
                listOf(
                    "'Achievable' encourages students to aim only for the lowest possible passing grade.",
                    "'Realistic' warns students never to dream of careers in science, art, or engineering.",
                    "Both terms recommend studying continuously for 22 hours a day without sleeping."
                ),
                "Stretching abilities sensibly builds steady confidence instead of unrealistic frustration.",
                "**Board Model Answer (2 Marks):**\n• **1) Achievable:** Stepping stones that challenge you without setting impossible overnight leaps.\n• **2) Realistic:** Grounded in available time, health, and honest self-assessment."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Complex Factual] In Steve Jobs' speech 'Connecting the Dots', how did attending an unplanned Calligraphy class after dropping out later transform Apple computers?",
                "Ten years later while designing the first Macintosh computer, Jobs integrated beautiful typography and multiple proportionally spaced fonts inspired directly by that calligraphy course.",
                listOf(
                    "He sold handwritten calligraphy posters outside his college dorm to buy computer microchips.",
                    "Calligraphy taught him advanced electrical circuit soldering techniques for mobile screens.",
                    "He regretted taking the art class because typography was never used in personal computers."
                ),
                "Seemingly unrelated passions ('dots') connect meaningfully when you look backward later in life.",
                "**Board Model Answer (2 Marks):**\n• **1) Curiosity First:** Dropping out freed Jobs to sit in on calligraphy classes purely out of curiosity about serif and sans-serif typefaces.\n• **2) Breakthrough:** That artistic instinct made Mac the first computer with rich, elegant typography — copied globally afterward."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Personal Response] What profound lesson did Steve Jobs draw from being fired from Apple — the very company he co-founded?",
                "Being fired lifted the heavy burden of success and restored the lightness of being a beginner again, freeing him to enter his most creative period founding NeXT and Pixar.",
                listOf(
                    "He decided to retire permanently from all technology businesses and move to a quiet farm.",
                    "He realized that failure meant he was unfit for leadership and abandoned innovation.",
                    "He sued his colleagues and refused to ever work with personal computers or animation again."
                ),
                "Setbacks strip away ego and reopen space for bold creativity when you love what you do.",
                "**Board Model Answer (2 Marks):**\n• **1) Bitter Medicine:** Though devastating initially, failure acted as awful-tasting medicine the patient truly needed.\n• **2) Advice:** Don't lose faith; keep searching until you find work that you genuinely love."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Analytical] In 'The Alchemy of Nature' by Raksha Bharadia, what contrasting wisdom do the hibiscus flower and rocks beside the ocean teach human beings?",
                "The hibiscus blooms fully for a single day in full splendor, reminding us to live every fleeting moment joyfully, while patient water carves hard rocks, proving perseverance conquers rigid obstacles.",
                listOf(
                    "Hibiscus flowers teach us to sleep until noon, whereas rocks prove water is powerless against stone.",
                    "Both nature metaphors prove that humans can never change their habits once established.",
                    "The author recommends planting only hibiscus bushes along coastal highways to prevent erosion."
                ),
                "Live fully like the day-blooming hibiscus, and stay persistent like water sculpting solid rock.",
                "**Board Model Answer (2 Marks):**\n• **1) Hibiscus Lesson:** Even a 24-hour lifespan can be vibrant, purposeful, and splendid.\n• **2) Water & Rock:** Gentle, consistent effort overcomes massive resistance over time."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Complex Factual] In 'The Alchemy of Nature', what qualities do ants, caterpillars, and bare winter trees exemplify in nature's grand workshop?",
                "Tiny ants display extraordinary teamwork lifting heavy loads; caterpillars transform patiently into graceful butterflies; bare winter trees trust spring will return to clothe them in green.",
                listOf(
                    "Ants fight alone over scraps, caterpillars destroy forests, and winter trees never bloom again.",
                    "These examples demonstrate how animals survive without any cooperation or adaptation.",
                    "The lesson compares insects to industrial robots used inside modern electronics factories."
                ),
                "Teamwork (ants), metamorphosis (butterflies), and patient hope (winter trees) guide life.",
                "**Board Model Answer (2 Marks):**\n• **1) Teamwork:** An ant lugging a fly ten times its weight teaches collective effort.\n• **2) Patience & Hope:** Winter's bare branches hold quiet faith in spring's renewal."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Historical Drama] In George Bernard Shaw's 'Joan of Arc', why did Captain Robert de Baudricourt finally agree to send the peasant girl Joan to Chinon?",
                "Joan's fearless conviction, natural leadership, and Poulengey's sudden willingness to trust her inspired Robert enough to give her armour, a horse, and an escort to the Dauphin.",
                listOf(
                    "Joan offered Robert a chest full of royal gold coins in exchange for his horses and soldiers.",
                    "The English army voluntarily surrendered Orleans before Joan even spoke to the Captain.",
                    "Robert wanted to punish Joan by sending her into an impossible ambush near Chinon."
                ),
                "Unshakeable faith and infectious courage turned a skeptical commander into Joan's supporter.",
                "**Board Model Answer (2 Marks):**\n• **1) Fearless Aura:** Despite being a 17-year-old country girl, Joan spoke with calm military clarity.\n• **2) Contagious Faith:** Even hardened soldier Bertrand de Poulengey declared her 'a bit of a miracle', convincing Robert to yield."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Social Justice] In Kailash Satyarthi's Nobel Lecture 'Let's March', what fundamental contradiction does he highlight regarding child slavery?",
                "He condemns a world that builds rockets to Mars yet fails to rescue millions of children from hazardous child labour, trafficking, and denial of childhood, books, and play.",
                listOf(
                    "He claims modern countries have already eliminated every form of poverty and illiteracy globally.",
                    "He suggests children should begin factory work at age eight to support family income quickly.",
                    "He argues that technological progress is completely irrelevant to education and human rights."
                ),
                "True human progress demands replacing tools of child exploitation with pens, books, and freedom.",
                "**Board Model Answer (2 Marks):**\n• **1) Moral Contrast:** Humanity conquers outer space while tolerating children deprived of light inside mines and brick kilns.\n• **2) Call to Action:** Replace silence with collective action to restore every child's right to dream."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Satire / Factual] In Ruskin Bond's 'The Boy Who Broke the Bank', how did an innocent complaint by Nathu the sweeper snowball into the bank's collapse?",
                "Nathu complained to Sitaram about delayed wages; Sitaram misstated the bank had no money, Mrs. Srivastava exaggerated it into bankruptcy, and frantic rumour-mongering caused a fatal bank run.",
                listOf(
                    "Nathu secretly stole all the cash from Seth Govind Ram's safe and fled by morning train.",
                    "The bank manager printed a newspaper notice inviting everyone to close their accounts immediately.",
                    "Heavy monsoon floods washed away the bank building before employees arrived."
                ),
                "Unchecked gossip and panic distort half-truths into catastrophic real-world crises.",
                "**Board Model Answer (2 Marks):**\n• **1) Rumour Chain:** Delayed ₹2-increment/salary frustration -> 'Bank has no money' -> 'Bank is going bankrupt' -> 'Seth ran away!'\n• **2) Lesson:** Verify facts calmly before believing or spreading unverified gossip."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Sports Biography] In 'Unbeatable Super Mom — Mary Kom', what initial hardships in Manipur shaped Mary's legendary fighting spirit?",
                "Born to poor tenant farmers, Mary balanced farm chores and sibling care with secret boxing practice, overcoming parental disapproval and societal bias against female boxers.",
                listOf(
                    "She was born into a wealthy royal family that built an indoor boxing stadium in her backyard.",
                    "She began boxing only after retiring from a long career in international swimming.",
                    "Her village banned all outdoor sports, forcing her to study only classical music."
                ),
                "Poverty, agricultural toil, and sheer willpower forged India's six-time World Champion.",
                "**Board Model Answer (2 Marks):**\n• **1) Humble Roots:** Helped parents in paddy fields while secretly training inspired by Dingko Singh.\n• **2) Resilience:** Won Manipur State Boxing Championship in 2000 and kept training fiercely even after motherhood."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Inspiration] In 'Science and Spirituality', how did Dr. A.P.J. Abdul Kalam explain the complementary roles of scientific innovation and spiritual values?",
                "Science unlocks material solutions and technological progress, while spirituality provides ethical compass, inner peace, humility, and compassion so inventions serve humanity peacefully.",
                listOf(
                    "Dr. Kalam stated that scientists must completely reject ethics, kindness, and spiritual reflection.",
                    "He believed spiritual values automatically build bridges and satellites without engineering knowledge.",
                    "He concluded that science and spirituality cannot coexist in a modern democratic nation."
                ),
                "Science gives capability, while spirituality gives conscience and direction ('Science + Values = Peace').",
                "**Board Model Answer (2 Marks):**\n• **1) Complementary Pillars:** Inspired by Father Pereira and Dr. Vikram Sarabhai, Kalam saw faith and inquiry working in harmony.\n• **2) Goal:** Technology coupled with compassion eradicates poverty and fosters global harmony."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Personal Response] Why does Swami Vivekananda's 1893 Chicago address still resonate with global youth over a century later?",
                "Opening with 'Sisters and Brothers of America', he rejected narrow religious fanaticism and proclaimed universal tolerance, acceptance, and human brotherhood as the true spirit of civilization.",
                listOf(
                    "He demanded that every country abolish traditional heritage and adopt one uniform dress code.",
                    "He criticized scientific progress and advised young people to avoid international conferences.",
                    "He spoke exclusively about ancient shipping routes between Asia and Europe."
                ),
                "His call for harmony, mutual respect, and end to bigotry remains timelessly relevant.",
                "**Board Model Answer (2 Marks):**\n• **1) Inclusive Greeting:** Addressing strangers as 'Sisters and Brothers' won an immediate two-minute standing ovation.\n• **2) Philosophy:** Acceptance — not mere tolerance — of diverse faiths builds lasting world peace."
            ),
            EnSpec(
                0, 2,
                "[2 Marks - Prose Craft] In 'The Night I Met Einstein', what creative method did Albert Einstein use to help the narrator appreciate classical music?",
                "Recognizing the narrator was 'tone-deaf' to complex symphonies, Einstein played simple, familiar tunes like Bing Crosby first and gradually guided him toward Bach step by step.",
                listOf(
                    "Einstein scolded the narrator harshly for lacking musical talent and asked him to leave the party.",
                    "Einstein handed him a thick physics textbook instead of allowing him to listen to records.",
                    "Einstein insisted the narrator perform a violin solo before two hundred music critics."
                ),
                "Great teachers start at the learner's current level and patiently build upward.",
                "**Board Model Answer (2 Marks):**\n• **1) Empathy:** Einstein compared learning music to learning arithmetic — start with addition before tackling calculus.\n• **2) Insight:** Opening one's mind to a new horizon creates lifelong joy."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Character & Theme] Trace the emotional journey of the young seagull in 'His First Flight' from paralyzing fear to triumphant mastery of the sky.",
                "Initially terrified that his wings would not support him over the vast sea, he watched his family fly; driven mad by hunger for a fish scrap, he dived, felt wind beneath his feathers, and joyfully conquered fear.",
                listOf(
                    "He mastered flying instantly on day one without hesitation, then taught his elder brothers how to fish.",
                    "He refused to jump until a passing fisherman carried him across the ocean in a wooden boat.",
                    "He stayed on the cliff until winter and walked inland instead of ever flying over water."
                ),
                "Fear -> Hunger -> Leap of faith -> Instinctive flight -> Family celebration.",
                "**Board Model Answer (3 Marks):**\n• **1) Paralyzing Fear:** Looking down at the dizzying expanse of ocean, he shrank back into his hole despite taunts.\n• **2) Turning Point:** Left starving for 24 hours, he saw his mother pause mid-air with fish; desperate hunger pushed him off the brink.\n• **3) Triumph:** After a brief terrifying fall, his wings spread outward automatically, turning terror into exhilaration as his family cheered."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Analytical] Explain the significance of all five letters in the 'SMART' goal-setting framework with one practical student example.",
                "Specific (clear subject target), Measurable (score/chapter count), Achievable (within effort reach), Realistic (aligned with time/resources), and Time-bound (fixed exam deadline).",
                listOf(
                    "Simple, Magical, Automatic, Random, and Temporary — goals that work without any daily study.",
                    "Silent, Monetary, Aggressive, Rapid, and Traditional — focused strictly on quick profits.",
                    "Short, Memorable, Artistic, Recreational, and Trivial — meant purely for holiday hobbies."
                ),
                "SMART transforms broad ambitions into structured, deadline-driven daily execution.",
                "**Board Model Answer (3 Marks):**\n• **1) S & M (Specific & Measurable):** 'Improve Geometry score from 70% to 92% by solving 30 theorem proofs.'\n• **2) A & R (Achievable & Realistic):** Dedicate 1 focused hour daily rather than claiming 14 hours overnight.\n• **3) T (Time-bound):** Complete full revision before the January pre-board exams."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Speech Analysis] Summarize the three core life stories ('dots') Steve Jobs shared at Stanford and their unified message for students.",
                "(1) Dropping out & calligraphy taught trusting intuition, (2) Getting fired from Apple & starting Pixar taught resilience and love for work, (3) Facing cancer taught living authentically without fearing failure.",
                listOf(
                    "(1) Winning a lottery, (2) Avoiding all college subjects, (3) Accumulating wealth without taking risks.",
                    "Steve Jobs described only the hardware specifications of early desktop printers and keyboards.",
                    "He advised students to obey other people's expectations blindly rather than trust inner passion."
                ),
                "Trust intuition (dots connect), love what you do after setbacks, and live authentically ('Stay Hungry, Stay Foolish').",
                "**Board Model Answer (3 Marks):**\n• **1) Connecting Dots:** Every seemingly odd experience builds invisible skills useful in the future.\n• **2) Love & Loss:** Rejection can redirect you toward truer creativity if you don't settle.\n• **3) Mortality:** Remembering time is finite strips away fear of embarrassment — follow your own voice."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Character Sketch] Describe three sterling qualities of Joan of Arc as revealed in Bernard Shaw's play that turned defeatist soldiers into confident victors.",
                "(1) Unflinching courage and absence of fear of death, (2) Sharp practical wit and clear strategic clarity, and (3) Contagious spiritual conviction that rallied tired officers around France's freedom.",
                listOf(
                    "(1) Blind arrogance, (2) Greed for noble titles and castles, (3) Dependence on expensive mercenaries.",
                    "Joan acted purely as a silent messenger who avoided speaking to military captains.",
                    "She surrendered Orleans peacefully to avoid any disagreement with Robert de Baudricourt."
                ),
                "Boldness, common-sense persuasion, and fearless faith inspired an entire demoralized nation.",
                "**Board Model Answer (3 Marks):**\n• **1) Fearless Directness:** Joan stood unwaveringly before Captain Robert, never begging, demanding horses and armor as a rightful duty.\n• **2) Persuasive Conviction:** She proved her soldiers would fight not out of magic, but because she awakened courage in their hearts.\n• **3) Pragmatic Vision:** She understood morale and unity mattered more than aristocratic birth."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Social Awareness] In 'Let's March', what concrete challenges do children face in conflict zones and workshops, and what 'three Ds' or steps does Satyarthi urge youth to adopt?",
                "Millions of children are forced into mines, domestic servitude, and armed militias without schooling; Satyarthi calls for Dreaming big, Discovering possibilities, and Doing compassionate action right now.",
                listOf(
                    "Satyarthi asserts that modern youth should wait until age fifty before participating in social service.",
                    "He claims only international armies can solve school dropout rates through strict fines.",
                    "He focuses exclusively on adult unemployment inside automated car factories."
                ),
                "From passive sympathy to active 'Dream, Discover, Do' — youth power must end child exploitation.",
                "**Board Model Answer (3 Marks):**\n• **1) Stolen Childhood:** Children denied classrooms carry bricks, sew footballs, or become child soldiers.\n• **2) Power of One Voice:** Recall the enslaved boy who asked: 'Why wasn't I born free like birds?'\n• **3) Call to March:** Walk from ignorance to awakening, from exploitation to compulsory quality education for all."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Literary Analysis] How does Ruskin Bond build gentle comic irony in 'The Boy Who Broke the Bank' using small-town characters?",
                "While the actual bank owner Seth Govind Ram is calmly holidaying in Kashmir, Pipalnagar residents invent wild rumours ('no cash', 'Seth fled'), smash the bank window, and force a genuine financial collapse.",
                listOf(
                    "Bond turns the story into a violent crime thriller involving masked train robbers.",
                    "Nathu wins a sweepstake lottery and buys the entire Pipalnagar bank by noon.",
                    "All townspeople verify the rumour calmly with the bank manager before withdrawing a single rupee."
                ),
                "Irony shines when Nathu — who accidentally triggered the panic — returns next morning wondering who broke 'his' bank!",
                "**Board Model Answer (3 Marks):**\n• **1) Snowballing Gossip:** A minor salary complaint becomes national bankruptcy through careless hearsay (Sitaram -> Mrs. Srivastava -> Mrs. Bhushan -> crowd).\n• **2) Herd Mentality:** Nobody checks facts; even people without accounts join the panic!\n• **3) Comic Irony:** Sweeping up broken glass next morning, Nathu innocently sighs about who could have ruined the bank."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Character Comparison] Compare the persistence shown by Mary Kom in boxing with the persistence described in 'The Alchemy of Nature'.",
                "Just as soft water gradually carves stubborn rock and oyster shells turn irritating sand into pearls, Mary Kom transformed poverty, early setbacks, and societal doubt into six historic world titles.",
                listOf(
                    "Mary Kom succeeded effortlessly because boxing required zero physical struggle or sacrifice.",
                    "Nature shows that only giant rocks survive while persistent effort accomplishes nothing.",
                    "Both prove that immediate overnight results are the only proof of talent."
                ),
                "Consistent daily resilience converts raw hardship ('grain of sand') into priceless excellence ('pearl').",
                "**Board Model Answer (3 Marks):**\n• **1) Unyielding Effort:** Mary trained barefoot, slept late to manage family & ring, and rose stronger after every loss.\n• **2) Nature's Parallel:** Like blades of grass breaking concrete and water sculpting granite, quiet grit breaks rigid barriers.\n• **3) Takeaway:** Greatness grows from steady persistence rather than privileged comfort."
            ),
            EnSpec(
                0, 3,
                "[3 Marks - Analytical] Explain why 'connecting with nature' (The Alchemy of Nature) is essential for stressed Class 10 students in the smartphone era.",
                "Observing dawn skies, blooming hibiscus, and coordinated ants lowers exam anxiety, restores mindfulness, sparks creativity, and offers perspective beyond digital noise and marks.",
                listOf(
                    "Nature walks should replace all textbooks completely so students stop writing board exams.",
                    "Staring continuously at social media reels relaxes the brain more effectively than green parks.",
                    "Nature only benefits agricultural scientists and has no impact on human mental health."
                ),
                "Spending mindful minutes outdoors recharges focus, patience, and emotional resilience.",
                "**Board Model Answer (3 Marks):**\n• **1) Mental Reset:** Stepping away from screens into quiet greenery clears exam fatigue.\n• **2) Perspective:** Seeing vast oceans and resilient trees reminds us setbacks are temporary.\n• **3) Joy in Small Wonders:** Cultivating curiosity keeps learning joyful and balanced."
            ),
            EnSpec(
                0, 5,
                "[5 Marks - Long Analytical] 'Empathy and courage know no boundaries of age or species.' Substantiate this statement using 'An Encounter of a Special Kind' and 'Joan of Arc'.",
                "In 'An Encounter...', a young teenager risked injury to shield a helpless baby langur and earned its mother's deep trust; in 'Joan of Arc', a 17-year-old village girl united hesitant French soldiers to reclaim Orleans.",
                listOf(
                    "Both texts argue that teenagers are too young to help anyone and should leave crises strictly to elderly rulers.",
                    "Both stories demonstrate that financial wealth alone resolves social violence and military crises.",
                    "The authors show that wild animals and frightened soldiers never respond to human bravery."
                ),
                "Moral courage in youth inspires compassion across species and heroism across nations.",
                "**Complete 5-Mark Board Model Answer:**\n• **1) Compassion Beyond Words ('An Encounter...'):** When adults stood paralyzed or indifferent, a 15-year-old boy intervened boldly against a fierce male langur to rescue an infant.\n• **2) Mutual Trust:** The boy's tender care evoked silent, unforgettable gratitude in the mother langur's eyes.\n• **3) Fearless Conviction ('Joan of Arc'):** Barely seventeen and unlettered, Joan stood firm against mocking courtiers and revived hope in war-weary soldiers.\n• **4) Shared Core Value:** Neither youth possessed money or rank, yet both wielded empathy and fearless moral clarity.\n• **5) Conclusion:** Age never limits goodness; one courageous, compassionate heart can change lives."
            ),
            EnSpec(
                0, 5,
                "[5 Marks - Long Analytical] Discuss how 'Be SMART' and Steve Jobs' 'Connecting the Dots' together create a complete blueprint for a teenager's academic and career journey.",
                "'Be SMART' supplies practical daily structure (Specific, Measurable, Achievable, Realistic, Time-bound steps), while Steve Jobs supplies inner passion, intuition, and courage to bounce back when plans fail.",
                listOf(
                    "Steve Jobs warns against planning anything at all, making SMART goals completely useless.",
                    "SMART goals focus strictly on making money within one week without learning new skills.",
                    "Both lessons conclude that high school students should copy famous billionaires' exact careers."
                ),
                "Structured SMART discipline combined with curious passion and resilience builds fulfilling success.",
                "**Complete 5-Mark Board Model Answer:**\n• **1) Execution Needs Structure ('Be SMART'):** Dreams turn real only when broken into Specific milestones, Measurable weekly targets, and strict Time-bound deadlines.\n• **2) Vision Needs Curiosity ('Connecting the Dots'):** Numbers alone can feel mechanical unless fuelled by genuine curiosity (like Jobs' calligraphy) and love for your craft.\n• **3) Handling Failure:** SMART 'Realistic' checkpoints help adjust course early, while Jobs' 'Stay Hungry, Stay Foolish' prevents quitting after rejections.\n• **4) Practical Integration:** Use SMART daily timetables for Board preparation while nurturing authentic creative strengths.\n• **5) Conclusion:** Strategy keeps you steady; passion keeps you inspired."
            ),
            EnSpec(
                0, 5,
                "[5 Marks - Long Analytical] Write a detailed character study of 'Unbeatable Super Mom — Mary Kom', highlighting her sacrifices, training mindset, and message for Indian girls.",
                "Born in rural Kangathei, Manipur, Mary hid her boxing training initially to avoid worrying her farmer father, trained relentlessly across continents while raising twin sons, and proved motherhood and global gold medals triumph together.",
                listOf(
                    "Mary Kom grew up with endless luxury, avoided hard physical workouts, and retired immediately after her first match.",
                    "She discouraged Indian women from choosing combat sports like wrestling, boxing, or weightlifting.",
                    "Her career succeeded without support from coaches, family discipline, or national training camps."
                ),
                "Mary Kom's grit, humility, and fearless ambition shattered gender barriers across Indian sports.",
                "**Complete 5-Mark Board Model Answer:**\n• **1) Against All Odds:** Coming from modest agricultural roots without boxing infrastructure, Mary worked fields before dawn and ran miles to train.\n• **2) Breaking Stereotypes:** Critics claimed boxing wasn't feminine; Mary answered with six World Amateur Boxing Championships and an Olympic Bronze.\n• **3) Balancing Roles:** Becoming a mother of twins didn't pause her dream — she balanced diet, sleep, and world tours with unmatched focus.\n• **4) Mentorship & Humility:** She founded an academy in Manipur to uplift underprivileged youth.\n• **5) Inspiration:** Mary proves poverty and prejudice bow down before fierce determination."
            ),
            EnSpec(
                0, 10,
                "[10 Marks - Prose Passage Comprehension Guide] When solving a 10-Mark SSC Board Textual/Non-Textual Prose Passage (A1 Simple Factual, A2 Complex Factual, A3 Vocabulary, A4 Grammar, A5 Personal Response), what ensures full 10/10 marks?",
                "Answer A1-A2 directly from the passage in complete sentences/webs (with boxes), match exact contextual meanings in A3, apply exact grammar transformations in A4, and write 5-6 well-reasoned original lines in A5.",
                listOf(
                    "Copy the entire printed passage verbatim under A1 and leave A5 completely blank to save time.",
                    "Write single-word fragments without drawing web diagrams and guess random antonyms unrelated to the passage.",
                    "Treat A4 Grammar as an essay question and replace A3 vocabulary with personal opinions."
                ),
                "Accurate passage facts (A1-A2) + exact vocabulary & grammar (A3-A4) + thoughtful Personal Response (A5) = 10/10.",
                "**Complete 10-Mark Board Prose Comprehension Strategy:**\n• **1) A1 & A2 (2+2 Marks):** Read questions before the passage so keywords jump out. Draw clean pen-boxes for Web Diagrams/Flowcharts and write crisp factual reasons in your own sentences.\n• **2) A3 Vocabulary (2 Marks):** Match part of speech! (If passage word is an adjective like *'determined'*, synonym/antonym must also be an adjective).\n• **3) A4 Grammar (2 Marks):** Carefully check tense, auxiliary inversion ('did + V1' for *No sooner*), and correct question-tag polarity.\n• **4) A5 Personal Response (2 Marks):** Never copy lines mechanically from the passage here! Give a balanced 4-5 sentence personal viewpoint backed by one real-life example (e.g., *'Yes, empathy matters today because...'*)."
            )
        )
        proseSpecs.forEachIndexed { i, s ->
            val (opts, cIdx) = shuffledDescriptiveOptions(s.correct, s.wrongs, seed = 9000L + i)
            list.add(langQ(m, subj, ch(s.chIdx), s.marks, s.question, opts, cIdx, s.summary, s.solution))
        }

        // =========================================================================
        // 2. POETRY & APPRECIATION (Ch 1) — 28 Unique Board Questions (2M, 3M, 5M, 10M)
        // =========================================================================
        val poetrySpecs = listOf(
            EnSpec(
                1, 2,
                "[2 Marks - Poetic Meaning] In Rabindranath Tagore's 'Where the Mind is Without Fear', what do the metaphors 'clear stream of reason' and 'dreary desert sand of dead habit' represent?",
                "'Clear stream of reason' stands for logical, scientific, unprejudiced thinking, while 'dreary desert sand of dead habit' symbolizes blind superstitions and rigid obsolete customs that choke progress.",
                listOf(
                    "The poem describes building irrigation canals across Rajasthan's Thar Desert for farmers.",
                    "Tagore compares morning rivers to ocean tides and praises blind repetition of old rituals.",
                    "Both phrases literally explain coastal sand mining and river pollution laws."
                ),
                "Reason is life-giving water; outdated superstition is barren desert sand.",
                "**Board Model Answer (2 Marks):**\n• **1) Clear Stream of Reason:** Fresh, transparent rational thinking that keeps society vibrant and progressive.\n• **2) Dead Habit:** Lifeless blind customs and dogma that dry up creativity just like desert sand swallows water."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Poetic Analysis] What does Tagore mean by praying 'Where the world has not been broken up into fragments by narrow domestic walls'?",
                "He prays for an undivided society free from caste barriers, religious intolerance, linguistic bias, and regional hostility so every citizen treats fellow humans with dignity.",
                listOf(
                    "He asks architects to design modern homes without brick walls or wooden interior doors.",
                    "He wants nations to abolish all schools, hospitals, and municipal boundaries immediately.",
                    "He refers to broken ceramic dishes inside an ancient royal kitchen."
                ),
                "'Narrow domestic walls' represent divisive prejudice of caste, creed, class, and bigotry.",
                "**Board Model Answer (2 Marks):**\n• **1) Metaphor:** 'Walls' are invisible psychological and social divisions separating neighbours.\n• **2) Vision:** True national freedom thrives only when hearts are united across differences."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Shakespeare] In 'All the World's a Stage', how does William Shakespeare depict the contrast between the 'schoolboy' stage and the 'soldier' stage?",
                "The schoolboy walks reluctantly like a snail with a shining morning face, whereas the young bearded soldier is hot-tempered, jealous in honour, and chases fragile fame even into a cannon's mouth.",
                listOf(
                    "The schoolboy eagerly sprints to school before sunrise, while the soldier sleeps peacefully indoors.",
                    "Both stages describe retired elderly judges giving wise legal speeches in court.",
                    "The soldier refuses to fight for honour and instead studies algebra like the schoolboy."
                ),
                "Reluctant innocence (schoolboy) shifts sharply into fiery ambition for fleeting reputation (soldier).",
                "**Board Model Answer (2 Marks):**\n• **1) Stage 2 (Schoolboy):** Whining, carrying his satchel slowly, creeping 'like snail unwillingly to school'.\n• **2) Stage 4 (Soldier):** Quick to quarrel, risking life for 'the bubble reputation' — brief and fragile fame."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Poetic Meaning] Why does Shakespeare call the seventh and final stage of human life 'second childishness and mere oblivion'?",
                "In extreme old age, human memory fades, eyesight, teeth, and taste gradually disappear, and the person depends once more on others' care just like a helpless newborn infant.",
                listOf(
                    "Because elderly people always return to primary school to retake Class 1 exams.",
                    "Because old age magically restores youthful athletic strength and deep baritone voices.",
                    "Because every person forgets their native language and speaks only poetry at age eighty."
                ),
                "Life completes a full circle: helpless infancy -> vibrant prime -> dependent second childhood.",
                "**Board Model Answer (2 Marks):**\n• **1) Circle of Life:** 'Sans teeth, sans eyes, sans taste, sans everything' — complete dependence returns.\n• **2) Philosophical Tone:** Shakespeare reminds us gently of human mortality and humility."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Walt Whitman] Why does poet Walt Whitman wish he could 'turn and live with animals' in his poem 'Animals'?",
                "Animals are placid and self-contained; unlike humans, they never whine over failures, stay awake worrying about sins, get obsessed with owning things, or kneel in false flattery.",
                listOf(
                    "Because animals run faster than trains and own luxurious mansions inside dense jungles.",
                    "Because Whitman disliked reading poetry and wanted to avoid speaking to human friends forever.",
                    "Because animals hoard gold coins and argue furiously over status and fashion."
                ),
                "Animals preserve pure contentment, honesty, and equality that greed-driven humans lost.",
                "**Board Model Answer (2 Marks):**\n• **1) Simplicity & Peace:** Animals live naturally in the present without hypocrisy or material greed ('mania of owning things').\n• **2) Tokens of Virtue:** Innocence and kindness are qualities humanity sadly dropped along civilization's path."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Robert Frost] Explain the deep symbolic contrast in Robert Frost's closing lines: 'The woods are lovely, dark and deep, / But I have promises to keep...'",
                "The tranquil snowy woods tempt the traveller to pause and escape life's pressures, yet his sense of moral duty ('promises') compels him to keep travelling steadily before death ('sleep').",
                listOf(
                    "The horse wants to stay in the forest to eat wild apples before returning to a loud city carnival.",
                    "The speaker forgot his winter coat inside the village farmhouse and fears catching a cold.",
                    "The poet promises to cut down the lovely dark forest to build a wooden cabin before dawn."
                ),
                "Temptation of peaceful rest ('woods') yields to duty and responsibility ('miles to go').",
                "**Board Model Answer (2 Marks):**\n• **1) Allure of Beauty:** The quiet snowfall invites pause, rest, and escape.\n• **2) Moral Resolve:** Repetition of *'And miles to go before I sleep'* underscores duty and purposeful living before life ends."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Humour / Satire] In 'The Twins' by Henry Sambrooke Leigh, what hilarious lifelong mix-ups occurred because the narrator and his twin brother John looked identical?",
                "From getting switched in the cradle bath and whipped for each other's mischief at school, to the narrator's own bride marrying brother John — even in death, the wrong twin got buried!",
                listOf(
                    "John and the narrator looked completely different and lived happily on separate continents.",
                    "Their twin resemblance helped them win international chess tournaments and Olympic medals.",
                    "Only their school principal mixed up their exam roll numbers once in third grade."
                ),
                "Exaggerated comic mix-ups (cradle, classroom, wedding, grave) highlight humorous twin identity crises.",
                "**Board Model Answer (2 Marks):**\n• **1) Youth & School:** One twin committed pranks while the innocent twin received daily flogging.\n• **2) Climax of Absurdity:** Even when the narrator died, the neighbours mistakenly buried brother John!"
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Empathy / Social] In 'Basketful of Moonlight', why does the village child earnestly ask the moon for 'one or two basketsful of moonlight' on loan?",
                "Because the dark, dangerous village path has snakes and scorpions with no street lights; the child wants to sow seeds of moonlight along the road so his father returns safely and tells bedtime stories.",
                listOf(
                    "The child plans to sell glowing moon-baskets at the city market to buy expensive toys.",
                    "He wants to stay awake playing cricket outside with village boys past midnight.",
                    "His father works as an astronomer studying lunar craters from the city observatory."
                ),
                "Tender filial love motivates the child's magical wish to light his hard-working father's dark road home.",
                "**Board Model Answer (2 Marks):**\n• **1) Rural Hardship:** City buses return late along unlit, snake-infested village tracks.\n• **2) Innocent Love:** Sowing moonlight seeds reflects deep concern for his father's safety and yearning for family time."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Inspirational Poetry] According to Pablo Neruda's 'You Start Dying Slowly', when does a living person spiritually begin 'dying slowly'?",
                "When someone stops travelling, avoids reading, refuses to change rigid daily habits, fears risking passion, rejects honest love, or settles for comfort without pursuing dreams.",
                listOf(
                    "When a student sleeps eight hours every night and drinks warm milk before exams.",
                    "Only after reaching eighty years of age and retiring from a corporate job.",
                    "Whenever someone tries a new hobby, listens to music, or wears bright colours."
                ),
                "Routine apathy, fear of change, and emotional numbness kill true vitality while we are alive.",
                "**Board Model Answer (2 Marks):**\n• **1) Mental Stagnation:** Avoiding curiosity, books, and unfamiliar conversations kills growth.\n• **2) Remedy:** Stay curious, take courageous risks, listen to heartbeats, and celebrate living actively."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Moral Values] In 'A Teenager's Prayer' by J. Morse, what daily guidance does the young speaker seek from God at the crossroads of life?",
                "The speaker prays for wisdom to choose the right path daily, courage to resist peer pressure and evil temptations, and pure character so his teenage years bring no regret later.",
                listOf(
                    "The teenager prays only to skip school homework and win cash prizes effortlessly.",
                    "He asks God to choose every career path for him so he never has to make decisions.",
                    "He requests extra pocket money and luxury vehicles to impress older classmates."
                ),
                "Moral clarity, self-control against temptation, and integrity guide healthy adolescent choices.",
                "**Board Model Answer (2 Marks):**\n• **1) Crossroads Metaphor:** Teenage choices determine future happiness or ruin.\n• **2) Prayer:** Strength to say 'no' to negative peer pressure and walk proudly on righteous paths."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Metaphysical Poetry] In George Herbert's 'The Pulley', why did God withhold 'Rest' from the glass of blessings poured upon mankind?",
                "God foresaw that if humans possessed complete contentment ('Rest'), they would worship nature's gifts instead of remembering the Creator; gentle restlessness draws humanity back to God.",
                listOf(
                    "Because God accidentally dropped the golden glass and broke the blessing of Rest on Earth.",
                    "Because God wanted humans to stay physically exhausted for twenty-four hours daily.",
                    "Because beauty, wisdom, honour, and pleasure were considered unimportant by Heaven."
                ),
                "Weariness / restlessness acts as a spiritual 'pulley' lifting human hearts back toward Divine grace.",
                "**Board Model Answer (2 Marks):**\n• **1) The Dilemma:** Giving Rest would make man love the gift more than the Giver.\n• **2) The Pulley:** If goodness fails to lead man to God, inner restlessness eventually pulls him home."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Poetic Devices] Identify and explain the two distinct Figures of Speech in: 'And I shall have some peace there, for peace comes dropping slow' OR 'The world's a stage'.",
                "'All the world's a stage' is a Metaphor (implicit comparison equating life to a theatre stage), while 'peace comes dropping slow' uses Repetition/Personification (giving slow movement to abstract peace).",
                listOf(
                    "Both lines use only Hyperbole to exaggerate the physical size of wooden theatre buildings.",
                    "'All the world's a stage' is a Simile because it uses the word 'like' between world and stage.",
                    "These lines contain Oxymoron because opposite adjectives appear side by side."
                ),
                "Direct identification without 'like/as' = Metaphor; repeated keywords or human actions = Repetition/Personification.",
                "**Board Model Answer (2 Marks):**\n• **1) Metaphor:** *'All the world's a stage'* directly equates the world with a theatrical stage without 'like' or 'as'.\n• **2) Repetition & Personification:** *'peace... peace'* adds lyrical emphasis, while *'dropping'* gives peacefulness tangible motion."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Rhyme & Free Verse] Contrast 'Free Verse' (used in 'Where the Mind is Without Fear' and 'Animals') with 'Rhymed Quatrains' (used in 'Stopping by Woods' and 'The Twins').",
                "Free Verse has no fixed rhyme scheme or rigid meter, flowing like natural spoken thought, whereas Rhymed Quatrains follow structured four-line stanzas with predictable end rhymes (e.g., aaba or abab).",
                listOf(
                    "Free Verse must always contain exact 14 lines with rhyming couplets at every end.",
                    "Rhymed Quatrains strictly prohibit punctuation marks, metaphors, or stanzas.",
                    "There is no structural difference; both require identical syllable counts in every line."
                ),
                "Free Verse prioritizes organic emotional rhythm; Rhymed Quatrains use musical end-rhymes (aaba / abab).",
                "**Board Model Answer (2 Marks):**\n• **1) Free Verse:** Tagore & Whitman avoid artificial rhyme to focus directly on bold ideas.\n• **2) Rhymed Quatrains:** Frost uses interlocking *aaba bbcb* rhyme to create hypnotic snowy melody."
            ),
            EnSpec(
                1, 2,
                "[2 Marks - Personal Response] Why is Oliver Wendell Holmes' 'The Height of the Ridiculous' considered a lighthearted warning to poets who take themselves too seriously?",
                "When the poet wrote ten insanely funny lines expecting mild chuckles, his solemn servant laughed uncontrollably until buttons popped and waistband split — proving humour's unpredictable power!",
                listOf(
                    "Because the servant threw the poetry manuscript into the fireplace without reading a single word.",
                    "Because the poet lost all his money after printing a dull, unreadable science book.",
                    "Because Holmes demanded that readers maintain complete silence while reading comic verse."
                ),
                "The poem humorously exaggerates laughter's physical shock so the poet vows 'never to write as funny as I can'.",
                "**Board Model Answer (2 Marks):**\n• **1) Hyperbolic Comedy:** The quiet, sober servant laughed so hard he tumbled into a fit for ten whole days!\n• **2) Comic Twist:** Fearing tragedy from excess mirth, the poet humorously swears off writing overly hilarious lines."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Analysis] Explain the imagery of 'dawn', 'clear stream', and 'ever-widening thought and action' in 'Where the Mind is Without Fear' as a blueprint for New India.",
                "Tagore envisions an awakened nation ('heaven of freedom') guided by truthful words, fearless dignity, rational scientific inquiry ('clear stream'), tireless excellence, and open-minded universal action.",
                listOf(
                    "Tagore depicts a medieval kingdom relying solely on blind obedience and rigid isolation from neighbours.",
                    "The poet limits 'heaven of freedom' strictly to wealthy merchants trading across seas.",
                    "The imagery describes only seasonal flood control and river bridges across Bengal."
                ),
                "Truthfulness, rational clarity, unity, and tireless pursuit of perfection form Tagore's ideal nation.",
                "**Board Model Answer (3 Marks):**\n• **1) Fearless Dignity:** Citizens hold their heads high, speaking honestly from deep conviction.\n• **2) Rational Stream:** Logic and science replace stagnant superstition ('desert sand of dead habit').\n• **3) Awakening ('Awake'):** God acts as the loving Father leading mind and action into continuous global progress."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Shakespeare] Outline three contrasting stages from Jacques' 'Seven Ages of Man' speech in 'All the World's a Stage', showing how human priorities shift.",
                "(1) Infant — helpless dependence ('mewling and puking'), (2) Lover — emotional sighs and romantic ballads, and (3) Justice — dignified maturity, plump prosperity, and wise proverbs.",
                listOf(
                    "Every single stage involves identical calm wisdom without any physical aging or emotional change.",
                    "Shakespeare describes seven types of wooden theatre curtains rather than human ages.",
                    "Humans grow progressively stronger and sharper in eyesight from infancy up to age ninety."
                ),
                "Each 'act' carries distinct costumes, desires, and vulnerabilities from cradle to oblivion.",
                "**Board Model Answer (3 Marks):**\n• **1) Infancy & Youth:** Dependent infancy -> reluctant schoolboy -> passionate lover writing sad songs.\n• **2) Middle Prime:** Ambitious soldier risking life -> prosperous, worldly-wise judge.\n• **3) Decline:** Shrinking Pantaloon ('shrunk shank') -> second childhood losing memory and senses."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Analysis] In 'Animals', list three human flaws Walt Whitman criticizes by contrasting them with animal behaviour.",
                "(1) Endless complaining and whining about their condition, (2) Hypocritical obsession with guilt ('lie awake in the dark and weep for sins'), and (3) Greedy 'mania of owning things' and false worship of power.",
                listOf(
                    "(1) Reading scientific journals, (2) Planting trees along highways, and (3) Helping injured animals.",
                    "Whitman praises human greed and blames animals for being overly selfish and materialistic.",
                    "The poem criticizes astronauts and classical musicians for practicing too carefully."
                ),
                "Whining, self-righteous guilt, materialism, and social inequality contrast sharply with animal serenity.",
                "**Board Model Answer (3 Marks):**\n• **1) Discontent:** Humans endlessly complain, whereas animals accept life calmly.\n• **2) Material Mania:** No animal is 'demented with the mania of owning things' or kneels before ancestors.\n• **3) Equality:** Among animals, none is 'respectable or unhappy over the whole earth' — urging humans to reclaim inner honesty."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Comparison] Compare the speaker's attitude toward 'sleep/rest' in 'Stopping by Woods on a Snowy Evening' and 'The Pulley'.",
                "In Frost's poem, 'sleep' signifies tempting escape (and eventual death) resisted until life's duties are fulfilled; in Herbert's poem, 'Rest' is the precious gift God withholds so healthy restlessness keeps souls seeking Heaven.",
                listOf(
                    "Both poets advise students to sleep fourteen hours daily and ignore promises or spiritual growth.",
                    "In both poems, winter snowstorms destroy village inns and prevent anyone from sleeping.",
                    "Both poems treat sleep strictly as a medical disorder needing herbal tea."
                ),
                "Duty overrides premature rest (Frost), while creative restlessness prevents spiritual complacency (Herbert).",
                "**Board Model Answer (3 Marks):**\n• **1) Frost's Promise:** Beauty invites pause, yet integrity demands continuing 'miles to go' before final sleep.\n• **2) Herbert's Pulley:** Total earthly contentment ('Rest') breeds forgetfulness; gentle longing pulls humanity upward.\n• **3) Synthesis:** True fulfillment comes from purposeful motion rather than passive ease."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Meaning] How does Pablo Neruda use concrete everyday verbs in 'You Start Dying Slowly' to inspire teenagers toward vibrant living?",
                "Using repeated warnings ('If you do not travel, do not read, do not listen to sounds of life, do not appreciate yourself'), he urges teens to break safe inertia, risk new paths, and embrace passion.",
                listOf(
                    "Neruda orders teenagers to avoid every school field trip, library book, and musical instrument.",
                    "The poem uses technical banking formulas to teach stock-market risk management.",
                    "He claims dying slowly means walking carefully across busy city intersections."
                ),
                "Anaphora ('If you do not...') builds rhythmic urgency against stagnation, cowardice, and routine.",
                "**Board Model Answer (3 Marks):**\n• **1) Break Monotony:** Change routine routes, wear brighter colours, and engage with strangers.\n• **2) Emotional Courage:** Don't avoid passion or fear honest tears — feeling deeply means truly living.\n• **3) Self-Worth:** Appreciate yourself rather than becoming a slave to habit."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Social Sensitivity] Explain the child's imagination and the harsh rural reality hidden inside 'Basketful of Moonlight' by Sunil Sharma.",
                "Behind charming fairy-tale imagery ('sow small moons along the city-to-village path') lies a painful rural reality: lack of transport, dangerous unlit roads, and exhausted fathers returning too late to bond with their children.",
                listOf(
                    "The poem celebrates ultra-modern expressways and streetlamps already illuminating every Indian village.",
                    "The child secretly fears sleeping alone because he dislikes his father's bedtime fairy tales.",
                    "The poem teaches astronomical distance formulas between Earth and the full Moon."
                ),
                "Whimsical childlike metaphor ('seeds of moonlight') exposes rural darkness and longing for fatherly warmth.",
                "**Board Model Answer (3 Marks):**\n• **1) Hard Work vs Family Time:** Fathers leave before dawn and return long after children sleep.\n• **2) Path Hazards:** Scorpions and snakes lurk on dark, unpaved village roads.\n• **3) Tender Solution:** If the child lights up the road with moonlight seeds, his father returns early and safe."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Appreciation Guide] What are the 5 essential scoring blocks in MSBSHSE Class 10 Poetry Appreciation, and how should Figures of Speech be presented?",
                "(1) Title, (2) Poet, (3) Rhyme Scheme (fixed pattern like 'abcb' or 'Free Verse'), (4) Figures of Speech — name + exact quoted line + brief reason, and (5) Theme/Central Idea in 5-6 clear sentences.",
                listOf(
                    "Write only the poem's total word count and skip mentioning the poet's name or theme.",
                    "Copy the entire poem from question paper word-for-word without explaining any poetic device.",
                    "Guess any random rhyme scheme like 'xyz' without checking end words of stanza 1."
                ),
                "Exact Title/Poet (1M) + Rhyme (1M) + Quoted Figure of Speech (1M) + Clear Theme (2M) = full 5/5.",
                "**Board Appreciation Scoring Breakdown (3/5 Marks):**\n• **1) Title & Poet (1/2 + 1/2):** Quote exact textbook title and spelling of poet's name.\n• **2) Rhyme Scheme (1 Mark):** Check last word sounds of Stanza 1 carefully (*aabb / abab / aaba* or *Free Verse*).\n• **3) Figure of Speech (1 Mark):** Never write only a name! Always quote the line: *e.g. Personification — 'Tireless striving stretches its arms...'*\n• **4) Central Idea (2 Marks):** State message clearly in crisp third-person prose."
            ),
            EnSpec(
                1, 3,
                "[3 Marks - Poetic Devices] Quote and analyze three different Figures of Speech used in 'Stopping by Woods on a Snowy Evening' or 'The Pulley'.",
                "(1) Alliteration ('Whose woods', 'watch his woods' — /w/ sound), (2) Personification ('My little horse must think it queer' — human thought attributed to horse), and (3) Repetition ('And miles to go before I sleep' repeated twice).",
                listOf(
                    "Both poems avoid all sound devices and use only scientific mathematical equations.",
                    "'My little horse' is an Oxymoron because horses are always silent and blue.",
                    "Repetition means copying unrelated stanzas from another textbook chapter."
                ),
                "Alliteration (sound), Personification (human traits), and Repetition (emotional weight) enrich meaning.",
                "**Board Model Answer (3 Marks):**\n• **1) Personification:** *'My little horse must think it queer'* — gives human reasoning to an animal.\n• **2) Alliteration:** *'The only other sound's the sweep'* — soft repeated /s/ mimics gentle falling snow.\n• **3) Repetition:** Final double line *'And miles to go before I sleep'* deepens moral resolve."
            ),
            EnSpec(
                1, 5,
                "[5 Marks - Poem Appreciation] Write a complete 5-Mark Board Model Appreciation of Rabindranath Tagore's 'Where the Mind is Without Fear'.",
                "Title: Where the Mind is Without Fear; Poet: Rabindranath Tagore; Rhyme Scheme: Free Verse; Figures: Personification ('Tireless striving stretches its arms'), Metaphor ('Clear stream of reason'); Theme: Prayer for a free, rational, united India.",
                listOf(
                    "Title: Stopping by Woods; Poet: Robert Frost; Rhyme Scheme: aaba; Theme: Winter carriage ride through dark forest.",
                    "A short 2-line summary claiming Tagore asks citizens to stop reading books and stay fearful.",
                    "A biographical essay on Shakespeare's theatre career in London without naming Tagore."
                ),
                "Nobel Laureate Tagore's Free Verse prayer combines Personification & Metaphor for an awakened India.",
                "**Complete 5-Mark Board Model Appreciation:**\n• **1) Title of the Poem:** Where the Mind is Without Fear\n• **2) Poet:** Rabindranath Tagore (translated from Bengali *'Chitto Jetha Bhayshunyo'*)\n• **3) Rhyme Scheme:** Written in **Free Verse** (no fixed end-rhyme scheme; rhythmic prose flow).\n• **4) Figures of Speech:**\n  - **Metaphor:** *'Clear stream of reason'* (rationality compared to pure flowing water) & *'dreary desert sand of dead habit'*.\n  - **Personification:** *'Tireless striving stretches its arms towards perfection'* (human action given to striving).\n  - **Alliteration:** *'Where the world'*, *'head is held high'*.\n• **5) Theme / Central Idea:** The poem is a heartfelt prayer to Almighty God for an awakened, truly free India where citizens live with dignity, speak truth, reject narrow caste/creed walls, pursue scientific reason, and strive tirelessly toward human perfection."
            ),
            EnSpec(
                1, 5,
                "[5 Marks - Poem Appreciation] Write a complete 5-Mark Board Model Appreciation of William Shakespeare's 'All the World's a Stage'.",
                "Title: All the World's a Stage; Poet: William Shakespeare; Rhyme Scheme: Blank Verse (unrhymed iambic pentameter); Figures: Metaphor ('All the world's a stage'), Simile ('creeping like snail'); Theme: Cycle of seven stages of human life.",
                listOf(
                    "Title: Animals; Poet: Walt Whitman; Rhyme Scheme: aabbcc; Theme: Praising zoo animals over sports.",
                    "Claims Shakespeare uses strict aabb nursery rhymes to describe seven circus clowns.",
                    "Omits Blank Verse and asserts human life ends permanently at stage three (lover)."
                ),
                "Unrhymed Blank Verse from 'As You Like It' uses Metaphor & Simile to map life's seven acts.",
                "**Complete 5-Mark Board Model Appreciation:**\n• **1) Title:** All the World's a Stage (monologue from *As You Like It*)\n• **2) Poet:** William Shakespeare\n• **3) Rhyme Scheme:** **Blank Verse** (unrhymed lines written in steady iambic pentameter).\n• **4) Figures of Speech:**\n  - **Metaphor:** *'All the world's a stage, And all the men and women merely players'*.\n  - **Simile:** *'creeping like snail unwillingly to school'*, *'bearded like the pard'*.\n  - **Repetition / Alliteration:** *'Sans teeth, sans eyes, sans taste, sans everything'*.\n• **5) Theme / Central Idea:** Life is portrayed as a grand drama where every person plays seven distinct roles — helpless infant, reluctant schoolboy, passionate lover, fiery soldier, wise judge, aging pantaloon, and finally 'second childishness' — reminding us of time's passage and mortality."
            ),
            EnSpec(
                1, 5,
                "[5 Marks - Poem Appreciation] Write a complete 5-Mark Board Model Appreciation of Robert Frost's 'Stopping by Woods on a Snowy Evening'.",
                "Title: Stopping by Woods on a Snowy Evening; Poet: Robert Frost; Rhyme Scheme: aaba bbcb ccdc dddd; Figures: Personification ('horse must think it queer'), Repetition ('miles to go'); Theme: Choosing moral duty over tempting rest.",
                listOf(
                    "Title: Basketful of Moonlight; Poet: Sunil Sharma; Rhyme Scheme: Free Verse; Theme: Urban streetlamp repair.",
                    "Incorrectly marks the rhyme scheme as Free Verse and omits Robert Frost's name.",
                    "Explains only the biological habitat of black horses during summer drought."
                ),
                "Interlocking 'aaba' stanzas, Personification & closing Repetition honor responsibility before rest.",
                "**Complete 5-Mark Board Model Appreciation:**\n• **1) Title:** Stopping by Woods on a Snowy Evening\n• **2) Poet:** Robert Frost\n• **3) Rhyme Scheme:** Interlocking Rubaiyat stanza pattern: **aaba, bbcb, ccdc, dddd**.\n• **4) Figures of Speech:**\n  - **Personification:** *'He gives his harness bells a shake / To ask if there is some mistake'*.\n  - **Alliteration:** *'The only other sound's the sweep'*.\n  - **Repetition:** *'And miles to go before I sleep'* (repeated at closing for solemn weight).\n• **5) Theme / Central Idea:** On the darkest winter evening, a weary traveller pauses mesmerized by quiet, snow-filled woods. Though tempted to linger in serene peace, his strong sense of commitment ('promises to keep') urges him onward to fulfill life's duties before death."
            ),
            EnSpec(
                1, 5,
                "[5 Marks - Poem Appreciation] Write a complete 5-Mark Board Model Appreciation of Walt Whitman's 'Animals'.",
                "Title: Animals; Poet: Walt Whitman; Rhyme Scheme: Free Verse; Figures: Repetition ('Not one...'), Metaphor ('tokens of myself'), Alliteration; Theme: Praising animal innocence and simplicity over human greed and hypocrisy.",
                listOf(
                    "Title: The Pulley; Poet: George Herbert; Rhyme Scheme: ababa; Theme: Agricultural machinery inventions.",
                    "Claims Whitman advocates strict rhyming couplets and praises humans for material greed.",
                    "Describes animals complaining continuously and hoarding wealth in forest caves."
                ),
                "Free Verse & bold Repetition contrast serene, honest animals with restless, greedy humans.",
                "**Complete 5-Mark Board Model Appreciation:**\n• **1) Title:** Animals\n• **2) Poet:** Walt Whitman\n• **3) Rhyme Scheme:** **Free Verse** (flowing conversational rhythm without end rhymes).\n• **4) Figures of Speech:**\n  - **Repetition:** *'They do not sweat... They do not lie awake... Not one is dissatisfied'*.\n  - **Metaphor:** *'tokens of myself'* (innate virtues like kindness, simplicity, contentment).\n  - **Alliteration:** *'long and long'*, *'wonder where'*.\n• **5) Theme / Central Idea:** Whitman expresses deep admiration for animals' calm, honest, self-contained nature. Unlike humans tortured by guilt, status pride, and 'the mania of owning things', animals live naturally in harmony, reminding humanity of lost virtues."
            ),
            EnSpec(
                1, 5,
                "[5 Marks - Poem Appreciation] Write a complete 5-Mark Board Model Appreciation of 'A Teenager's Prayer' by J. Morse OR 'The Pulley' by George Herbert.",
                "For 'A Teenager's Prayer': Poet J. Morse, Rhyme 'abcb', Metaphor ('road of life'), Theme: Seeking divine strength for righteous teen choices. For 'The Pulley': Poet George Herbert, Rhyme 'ababa', Metaphor ('pulley'), Theme: Restlessness turns humanity toward God.",
                listOf(
                    "Assigns 'A Teenager's Prayer' to Ruskin Bond and asserts the rhyme scheme is irregular unrhymed prose.",
                    "Claims 'The Pulley' explains mechanical elevator gears inside tall factory buildings.",
                    "Leaves out the central idea and focuses purely on listing random rhyming words."
                ),
                "Clear rhyme ('abcb' / 'ababa'), apt Metaphor ('road of life' / 'pulley'), and moral theme earn full marks.",
                "**Complete 5-Mark Board Model Appreciation ('A Teenager's Prayer'):**\n• **1) Title:** A Teenager's Prayer\n• **2) Poet:** J. Morse\n• **3) Rhyme Scheme:** **abcb** in every four-line stanza.\n• **4) Figures of Speech:**\n  - **Metaphor:** *'Travel down the darkened road'* (wrong/harmful choices in life).\n  - **Alliteration:** *'Each day brings new beginnings'*, *'see my very best'*.\n  - **Apostrophe:** Direct address to God (*'Please open up my eyes, dear Lord'*).\n• **5) Theme / Central Idea:** Standing at youth's crucial crossroads, a teenager prays sincerely for clear judgment to choose the noble path, say 'no' to peer temptations, and walk honourably toward a proud adulthood."
            ),
            EnSpec(
                1, 10,
                "[10 Marks - Comparative Poetics & Theme Essay] Compare how nature and human choices intersect across 'Where the Mind is Without Fear', 'Animals', and 'Stopping by Woods on a Snowy Evening'.",
                "Tagore uses 'clear stream' and 'desert sand' to call for rational national awakening; Whitman contrasts serene creatures with greedy civilization; Frost uses quiet snowy woods to test moral commitment over escapism.",
                listOf(
                    "All three poems describe only terrifying volcanic eruptions and discourage people from protecting forests.",
                    "All three poets assert that humans have zero responsibility toward society or personal truth.",
                    "These three poems are technical manuals about mountain climbing, dairy farming, and urban bridge building."
                ),
                "Nature serves as mirror (Whitman), metaphor for reason (Tagore), and test of duty (Frost).",
                "**Complete 10-Mark Board Comparative Poetics Analysis:**\n• **1) Reason & Awakening (Tagore):** Water ('clear stream') represents progressive scientific inquiry washing away stagnant bigotry ('desert sand').\n• **2) Authenticity & Simplicity (Whitman):** Watching calm animals exposes human artificiality, greed, and status obsession — calling us back to innate dignity.\n• **3) Beauty vs Duty (Frost):** Snow-laden woods symbolize peace and temptation to rest early, yet our conscious 'promises' summon moral endurance.\n• **4) Craft Synthesis:** From Free Verse declarations (Tagore, Whitman) to musical Rubaiyat rhymes (Frost), poetic form reinforces meaning.\n• **5) Conclusion:** Together, these three classics challenge students to live fearlessly, simply, and purposefully."
            )
        )
        poetrySpecs.forEachIndexed { i, s ->
            val (opts, cIdx) = shuffledDescriptiveOptions(s.correct, s.wrongs, seed = 10000L + i)
            list.add(langQ(m, subj, ch(s.chIdx), s.marks, s.question, opts, cIdx, s.summary, s.solution))
        }

        // =========================================================================
        // 3. RAPID READING & NON-TEXTUAL SKILLS (Ch 2) — 28 Unique Questions (2M..15M)
        // =========================================================================
        val rapidSpecs = listOf(
            EnSpec(
                2, 2,
                "[2 Marks - Rapid Reading / Comprehension] When solving an Unseen (Non-Textual) Comprehension passage in the Board Exam, what is the smartest reading sequence to save time and boost accuracy?",
                "Skim the 5 comprehension questions FIRST to spot key concepts, then read the passage carefully once while underlining exact factual answers and vocabulary words.",
                listOf(
                    "Read the passage slowly ten times without looking at the questions until five minutes before the bell.",
                    "Skip reading the passage altogether and invent creative answers solely from your imagination.",
                    "Write every line of the passage into your answer booklet before answering A1."
                ),
                "Question-first scanning cuts search time in half and improves factual precision.",
                "**Board Strategy (2 Marks):**\n• **1) Questions First:** Glance at A1-A3 prompts so your eyes automatically catch dates, names, and causes.\n• **2) Active Underlining:** Mark facts lightly with a pencil while reading the passage once."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Information Transfer] When converting a Non-Verbal Tree Diagram or Pie Chart into a Verbal Paragraph (5 Marks), which essential steps prevent mark deduction?",
                "Provide a crisp Title, cover ALL branches/percentages logically using cohesive linkers ('whereas', 'furthermore', 'constitutes'), and avoid adding unverified outside statistics.",
                listOf(
                    "Redraw the exact empty diagram again instead of writing complete English sentences.",
                    "Mention only the first two boxes and invent imaginary extra categories not in the chart.",
                    "Write bullet fragments lacking verbs, punctuation, or a heading."
                ),
                "Title + complete accurate coverage of every chart node in fluent prose = full marks.",
                "**Board Model Answer (2 Marks):**\n• **1) Title (1M):** Write a clear, concise heading at the top.\n• **2) Full Coverage (2-3M):** Convert every single sub-branch and numeric percentage accurately into smooth sentences."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Information Transfer] When converting a Verbal Passage into a Non-Verbal Table or Flow-Chart, why must entries inside cells stay concise and parallel?",
                "Visual charts aim for rapid scannability: crisp noun phrases or key points in uniform rows/columns (with a boxed layout and Title) display structure clearly without dense walls of text.",
                listOf(
                    "Copy entire 50-word sentences inside tiny table cells overflowing past page margins.",
                    "Draw random decorative cartoons without column headings or title.",
                    "Omit numerical dates and key differences so the table looks blank."
                ),
                "Short parallel keywords + clear column headers + neat pencil borders make non-verbal data crystal clear.",
                "**Board Model Answer (2 Marks):**\n• **1) Clean Box & Headers:** Always title the table and draw neat pencil rows/columns.\n• **2) Crisp Phrases:** Condense long sentences into exact parallel phrases (e.g., *'Cause' vs 'Impact'*)."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Dialogue Writing] In the Board Exam's 3-Part Dialogue Writing activity (Jumbled sentences -> Complete dialogue -> Meaningful 6-exchange dialogue), what breaks natural flow?",
                "Jumping abruptly off-topic, ignoring polite greetings/closings, or writing robotic one-word replies ('Yes', 'Ok') instead of realistic conversational responses.",
                listOf(
                    "Using natural greetings, follow-up questions, and polite closing remarks suited to the speakers.",
                    "Keeping speaker names aligned on the left followed by a colon before each turn.",
                    "Focusing specifically on the prompt's given topic like 'Importance of Tree Plantation'."
                ),
                "Realistic tone, relevant follow-up questions, and clear greeting-body-closing flow earn full credit.",
                "**Board Model Answer (2 Marks):**\n• **1) Structure:** Start with greeting, develop 3-4 substantive exchanges on the topic, end naturally.\n• **2) Tone:** Match formality (e.g., polite with a teacher/doctor; warm and casual with a friend)."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Interview Framing] What makes an 8-question Board Interview script truly effective when interviewing an 'ISRO Scientist' or 'Paralympic Gold Medallist'?",
                "Begin with a warm introductory greeting, follow a logical arc (early inspiration -> struggles -> daily discipline -> breakthrough -> youth advice), and include open-ended 'How/What' questions.",
                listOf(
                    "Ask eight repetitive 'Yes/No' questions focusing solely on the guest's favourite breakfast dishes.",
                    "Write detailed imaginary answers from the guest instead of framing clear interview questions.",
                    "Skip introductory welcome and ask rude personal questions about salary immediately."
                ),
                "Chronological open-ended questions (Inspiration -> Struggles -> Success -> Message) without writing answers.",
                "**Board Model Answer (2 Marks):**\n• **1) Do NOT write answers:** Only frame respectful intro, 8 logical questions, and brief closing thanks.\n• **2) Open-ended Prompts:** Use *'What inspired...'*, *'How did you overcome...'*, *'What message...'*."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Speech Writing] When drafting a Board Speech on 'Say No to Single-Use Plastic', what opening grabs the audience's attention most effectively?",
                "Formal salutation ('Honourable Principal, respected teachers, and dear friends') immediately followed by a striking fact, rhetorical question, or vivid quote introducing the urgency of the issue.",
                listOf(
                    "Sender's residential address, PIN code, date, and 'To, The Municipal Commissioner'.",
                    "Starting abruptly with 'This is a story about a lazy woodcutter in an ancient forest.'",
                    "Ending the speech with 'Yours obediently' and a signature stamp."
                ),
                "Salutation + engaging hook/rhetorical question + clear thesis builds instant audience connection.",
                "**Board Model Answer (2 Marks):**\n• **1) Opening:** *'Respected Principal, teachers, and my dear friends — did you know a single plastic bottle takes over 400 years to decompose?'*\n• **2) Body & Closing:** Present 2-3 clear solutions and close with *'Thank you!'*."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - View-Counterview] In the 'View vs Counterview' Board writing task, what is the golden rule if the prompt asks you to write the Counterview to 'Online Gaming Improves Reflexes'?",
                "Strictly oppose the given View using logical, balanced arguments (eye strain, addiction, reduced outdoor play, sleep loss) under a sharp opposing Title without switching back to praise the View.",
                listOf(
                    "Agree completely with the given View and repeat all four bullet points verbatim.",
                    "Insult gamers aggressively using slang words instead of presenting evidence-based points.",
                    "Write a neutral narrative poem about mountain trekking instead of arguing the counter-side."
                ),
                "Take a consistent opposing stance backed by concrete health, social, and academic counter-arguments.",
                "**Board Model Answer (2 Marks):**\n• **1) Clear Title:** e.g., *'Excessive Online Gaming: More Harm Than Gain'*.\n• **2) Logical Refutation:** Address each View bullet logically (e.g., *While reflexes sharpen momentarily, screen addiction harms sleep and focus*)."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Appeal Writing] When designing a 5-Mark Board 'Appeal / Leaflet' for a Blood Donation Camp or Water Conservation Drive, which visual and verbal elements score highest?",
                "A clean boxed layout, catchy rhyming slogans, persuasive imperative verbs ('Donate today! Save a life!'), brief bulleted benefits, and clear Date-Time-Venue details at the bottom.",
                listOf(
                    "Dense five-paragraph academic essays crammed without slogans, boxes, or event venue.",
                    "A private apology letter to a school friend lacking any public call to action.",
                    "Technical chemical formulas describing blood plasma centrifugation."
                ),
                "Persuasive slogans + clean box layout + bulleted reasons + exact Date/Venue = impactful Appeal.",
                "**Board Model Answer (2 Marks):**\n• **1) Persuasive Hook:** *'A drop of your blood is an ocean of life for someone in need!'*\n• **2) Clarity:** Use short bullet points reassuring donors (safe, quick, ages 18+) plus Venue/Date."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Report Writing] When writing a Newspaper or School Magazine Report on 'Science Exhibition 2026', what tense and tone are strictly required?",
                "Objective third-person Past Tense ('was inaugurated', 'demonstrated'), starting with a strong Headline, By-line, Place & Date, followed by key highlights and chief guest remarks.",
                listOf(
                    "First-person future promises ('Next month we might invite friends for snacks').",
                    "Informal diary chat using emojis and exclamation marks in every sentence.",
                    "Dramatic fictional dialogues between imaginary kings and ministers."
                ),
                "Headline + Dateline + objective Past Tense facts ensure authentic journalistic tone.",
                "**Board Model Answer (2 Marks):**\n• **1) Format:** Bold Headline -> *'By Student Reporter | Pune, 28th Feb:'*\n• **2) Grammar Rule:** Strictly Past Tense (*'Over 45 working models on solar irrigation and AI waste-sorting were showcased.'*)."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Tourist Leaflet] What core sections must appear in a Board 'Tourist Leaflet' inviting travellers to Mahabaleshwar or Lonar Crater?",
                "Attractive Banner Headline, 'How to Reach' (Air/Rail/Road), 'Best Season to Visit', 'Major Attractions / Sightseeing', 'Where to Stay & Local Cuisine', and polite closing invitation.",
                listOf(
                    "Only a formal complaint demanding road repairs from the local municipality.",
                    "Three pages of historical dates of European wars unrelated to Maharashtra tourism.",
                    "A single sentence telling tourists not to visit due to crowded hotels."
                ),
                "Travel connectivity + season + key spots + accommodation/food create a practical, tempting leaflet.",
                "**Board Model Answer (2 Marks):**\n• **1) Essential Blocks:** Title -> How to Reach -> Best Time -> Top 4 Spots -> Stay & Food.\n• **2) Tone:** Inviting descriptive adjectives (*'mist-clad hills'*, *'heritage caves'*)."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Note-Making] When converting a long factual prose passage into 'Notes' (Note-Making / Tree Diagram), why do we omit articles ('a, an, the') and auxiliary verbs?",
                "Note-making aims at rapid revision memory triggers: crisp headings, numbered sub-points (1.1, 1.2), key nouns/verbs, and standard abbreviations compress maximum facts into minimum space.",
                listOf(
                    "To intentionally make the passage confusing and unreadable during exam revision.",
                    "Because grammar rules prohibit articles inside any textbook or newspaper.",
                    "Because note-making requires writing double the words of the original passage."
                ),
                "Structured hierarchy (Main Heading -> Sub-points) with concise phrases boosts instant recall.",
                "**Board Model Answer (2 Marks):**\n• **1) Hierarchy:** Title -> 1. Main Point -> (a) Sub-point / Detail.\n• **2) Brevity:** Use crisp phrases (*'Causes: deforestation, emissions'*) rather than lengthy prose."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Unseen Vocabulary] In Board Comprehension A3, how do you distinguish whether 'bank' or 'fair' is used as a Noun, Verb, or Adjective before finding its synonym?",
                "Check its grammatical position in the passage sentence: after 'the/a' = Noun (e.g., *river bank*, *book fair*); showing action with tense = Verb (*bank on you*); describing a noun = Adjective (*fair decision*).",
                listOf(
                    "Pick the very first dictionary meaning alphabetically regardless of sentence meaning.",
                    "Assume every word ending in '-s' is always an adjective and every other word is a verb.",
                    "Replace the passage word with its exact opposite word to confuse the examiner."
                ),
                "Context + grammatical role determine exact word sense and part-of-speech matching.",
                "**Board Model Answer (2 Marks):**\n• **1) Context Check:** *'You can bank on my support'* -> Verb ('rely'); *'muddy bank'* -> Noun ('shore').\n• **2) Match POS:** Answer must preserve the same part of speech."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Fact File / Biography] When preparing a 'Fact File' of an inspiring personality (e.g., Dr. Vikram Sarabhai or Kalpana Chawla) from a passage, which fields are standard?",
                "Full Name, Birth/Place, Early Education, Major Field of Work, Landmark Achievements, Awards/Honours, and Legacy/Message.",
                listOf(
                    "Only random guesses about their favourite childhood cartoon characters.",
                    "Unformatted three-page poetry without dates, awards, or professional milestones.",
                    "An unrelated recipe for making traditional snacks."
                ),
                "Structured biographical labels with verified dates, milestones, and honours form a crisp Fact File.",
                "**Board Model Answer (2 Marks):**\n• **1) Box Layout:** Present key labels cleanly on the left and exact facts on the right.\n• **2) Accuracy:** Double-check spelling of awards (e.g., *Padma Bhushan*) and years from the passage."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Personal Response Writing] Why do Board examiners deduct marks when students copy passage sentences directly into A5 (Personal Response)?",
                "A5 specifically tests independent critical thinking, empathy, and original expression beyond the text; mechanical copying proves lack of reflection rather than personal insight.",
                listOf(
                    "Because examiners prefer only single-word 'Yes' or 'No' answers in A5.",
                    "Because copying lines from the text automatically adds bonus creativity points.",
                    "Because A5 must be answered in Marathi or Hindi rather than English."
                ),
                "Original voice + clear moral stance + real-world illustration earn full 2/2 in A5.",
                "**Board Model Answer (2 Marks):**\n• **1) Formula:** Clear Stand (*'I completely agree that...'*) + 2 logical reasons + 1 brief everyday example.\n• **2) Length:** 4 to 6 clean, grammatically sound sentences."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Rapid Reading Skill] When summarizing an unseen article on 'Cyber Safety for Teenagers' for a 10-Mark Summary block, what must be strictly excluded?",
                "Lengthy anecdotal stories, repeated examples, statistical sub-tables, direct dialogue quotes, and your own personal advice — retaining strictly the author's core ideas in 1/3rd length.",
                listOf(
                    "The article's main central problem and core safety preventive measures.",
                    "A crisp, relevant 3-to-5 word Title placed prominently at the top.",
                    "Clear third-person connecting phrases linking major points smoothly."
                ),
                "Drop anecdotes, quotes, and personal commentary; keep Title + condensed 1/3rd core argument.",
                "**Board Model Answer (2 Marks):**\n• **1) Trim Excess:** Convert 5 examples (*phishing links, fake calls, OTP scams...*) into one phrase (*'digital frauds'*).\n• **2) Stay Objective:** Summarize what the author wrote, not your personal wish list."
            ),
            EnSpec(
                2, 2,
                "[2 Marks - Non-Textual Critical Thinking] How does practicing 'Non-Textual Comprehension & Rapid Reading' prepare Class 10 students beyond textbook memorization?",
                "It builds real-world literacy to interpret editorials, scientific reports, graphs, and workplace notices independently, sharpening analytical reading speed and structured summarization.",
                listOf(
                    "It encourages students to memorize twenty whole essays word-for-word without reading questions.",
                    "It restricts reading exclusively to one textbook so unfamiliar articles feel impossible.",
                    "It eliminates the need for vocabulary knowledge and punctuation accuracy."
                ),
                "Independent reading agility, data interpretation, and concise synthesis prepare students for higher studies.",
                "**Board Model Answer (2 Marks):**\n• **1) Real-World Readiness:** Empowers reading unseen newspapers, forms, and STEM articles confidently.\n• **2) Analytical Speed:** Trains identifying main thesis versus supporting examples rapidly."
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Speech Writing] Draft a complete 3-Mark Board Speech on 'Importance of Reading Books in the Digital Era' using proper salutation, arguments, and closing.",
                "Formal Salutation ('Respected Principal, Teachers & Friends'), crisp opening quote, 2-3 clear arguments (focus, rich vocabulary, calm mind vs screen fatigue), practical daily habit call, and 'Thank you'.",
                listOf(
                    "Sender's postal address, 'Subject: Book Order', and 'Yours faithfully'.",
                    "A purely negative rant telling students to smash all computers and burn textbooks.",
                    "Only disconnected bullet headlines with no audience greeting or concluding remark."
                ),
                "Salutation + relatable hook + 3 logical points + inspiring pledge + Thank you = 3/3 speech.",
                "**Complete 3-Mark Board Model Speech:**\n*'A room without books is like a body without a soul.'*\nRespected Principal, teachers, and my dear friends,\nToday, I wish to share my thoughts on **'Importance of Reading Books in the Digital Era'**. While short social-media reels give instant dopamine, they scatter our attention span. Reading physical or digital books, by contrast, builds deep concentration, rich vocabulary, empathy, and creative imagination. Leaders like Dr. A.P.J. Abdul Kalam credited biographies and science books for shaping their extraordinary vision. Let us pledge to switch off notifications for twenty minutes nightly and enter the magical world of books.\nThank you!"
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Verbal to Non-Verbal] Convert the following data into a clear Board-style Non-Verbal summary structure: 'Indian Soils: Alluvial (fertile river plains, rice/wheat); Black (volcanic Deccan, cotton); Laterite (heavy rain hills, tea/cashew)'.",
                "Title: 'Major Soil Types of India' -> 3-Column Table (Soil Type | Origin/Region | Major Crops) or 3-branch Tree Diagram neatly listing Alluvial, Black, and Laterite entries.",
                listOf(
                    "A long unstructured poem describing rainy afternoons without mentioning any crop or region.",
                    "Copying the exact paragraph again without drawing boxes, columns, or category labels.",
                    "Drawing a random pie chart with invented percentages totaling 250%."
                ),
                "Categorized Table/Tree with Title and exact 3 columns (Soil, Feature/Region, Crops) presents facts cleanly.",
                "**Complete 3-Mark Board Model Table:**\n**Title: Major Soil Types of India**\n| **Soil Type** | **Origin / Region** | **Major Crops** |\n|---|---|---|\n| Alluvial Soil | Fertile river plains | Rice, Wheat |\n| Black (Regur) Soil | Volcanic Deccan plateau | Cotton |\n| Laterite Soil | Heavy rainfall hill slopes | Tea, Cashew |"
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Interview Script] Frame a structured 3-Mark Interview Question Set (6 questions) for an Environmentalist leading a River Cleaning Campaign.",
                "Greeting + (1) Early inspiration to save rivers, (2) Worst pollution threats found, (3) Challenges convincing factories/citizens, (4) Role of student volunteers, (5) Memorable success moment, (6) Urgent message for youth.",
                listOf(
                    "Write an imaginary 3-page biography ignoring questions altogether.",
                    "Ask 6 identical questions asking only 'What is the name of the river?' in different words.",
                    "Include rude sarcastic remarks questioning why anyone cares about clean water."
                ),
                "Logical arc: Origin -> Obstacles -> Strategy -> Youth Involvement -> Success -> Message.",
                "**Complete 3-Mark Board Model Interview Questions:**\n*Welcome, Sir/Madam! Our school Eco-Club is honoured to interview you today.*\n1. What specific incident inspired you to launch this river cleaning mission?\n2. What were the most alarming pollutants you encountered during the first clean-up?\n3. How did you persuade local residents and industries to stop dumping waste?\n4. What memorable transformation brought tears of joy to your volunteers?\n5. How can Class 10 students actively support river conservation in daily life?\n6. What is your vision for India's rivers over the next decade?\n*Thank you very much for your inspiring time!*"
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Dialogue Writing] Write a meaningful 3-Mark Board Dialogue (6 substantive turns) between two friends, Aarav and Kabir, planning to replace plastic bags with cloth bags in their housing society.",
                "Natural greeting -> Aarav notes drainage clogging from plastic -> Kabir suggests stitching old cotton sarees into bags -> distribution plan on Sunday -> involving elders -> enthusiastic wrap-up.",
                listOf(
                    "Two lines saying 'Hi', 'Bye' with zero discussion of plastic or society action.",
                    "A formal complaint letter addressed to a bank manager.",
                    "An academic list of plastic polymer formulas lacking any conversational exchange."
                ),
                "Natural turn-taking + specific practical problem-solving + realistic teen voices = full marks.",
                "**Complete 3-Mark Board Model Dialogue:**\n**Aarav:** Hi Kabir! Did you see how plastic bags choked our society's storm drains yesterday?\n**Kabir:** Yes, Aarav! It's awful. Talking isn't enough — we should start a 'Cloth Bag Sunday' drive!\n**Aarav:** Brilliant idea! My grandmother has dozens of clean old cotton sarees she can help stitch into sturdy tote bags.\n**Kabir:** Great! I'll ask three neighbours and design small catchy tags explaining why single-use plastic harms street animals.\n**Aarav:** Let's set up a stall near the society gate this Sunday at 9 a.m. and distribute them free!\n**Kabir:** Count me in! Let's get the whole youth group excited today!"
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Counterview Essay] Draft a sharp 3-Mark Counterview paragraph opposing the view: 'Social Media is the Only Best Platform for Student Learning'.",
                "Title: 'Pitfalls of Relying Solely on Social Media' -> argues algorithm distractions, unverified misinformation, shallow attention spans, eye strain, and irreplaceable depth of teachers & textbooks.",
                listOf(
                    "Title: 'Why Social Media Replaces Schools' -> endorses watching entertainment reels during class hours.",
                    "Repeats the prompt sentence ten times without offering a single counter-argument.",
                    "Writes an unrelated travel leaflet about coastal beaches."
                ),
                "Clear opposing Title + 4 evidence-based objections (distraction, accuracy, health, depth) win 3/3.",
                "**Complete 3-Mark Board Model Counterview:**\n**Title: Pitfalls of Relying Solely on Social Media for Learning**\nWhile educational videos offer quick visuals, treating social media as the *sole* or *best* learning platform is seriously misleading. First, addictive algorithms pull students away from math proofs toward mindless reels within seconds. Second, unverified creators often spread factual errors without peer review, unlike Balbharati textbooks. Third, prolonged screen scrolling triggers eye strain, anxiety, and sleeplessness before exams. True mastery still thrives through structured reading, active problem-solving, and guided classroom dialogue with teachers."
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Appeal Writing] Prepare a compelling 3-Mark Board Appeal encouraging citizens to join a 'Tree Plantation & Water Harvesting Drive' in your town.",
                "Boxed heading ('PLANT A TREE, SAVE TOMORROW!'), urgent appeal on rising summer heat & falling groundwater, 3 easy ways to join (sapling adoption, rainwater pit, volunteer), Date-Time-Venue & Organizer contact.",
                listOf(
                    "An unboxed formal invoice listing prices of cement bags and bricks.",
                    "A personal letter thanking a cousin for a birthday gift.",
                    "A short note telling citizens that planting trees is unnecessary in urban areas."
                ),
                "Catchy slogan + urgent reason + actionable steps + Date/Venue inside neat borders = persuasive Appeal.",
                "**Complete 3-Mark Board Model Appeal:**\n[ Neat Pencil Box ]\n**GREEN EARTH — SAFE WATER CAMPAIGN!**\n*'Each sapling planted today is clean oxygen and cool shade tomorrow!'*\nRising heatwaves and drying borewells warn us to act NOW! Join our **Monsoon Eco-Drive**:\n• Adopt & nurture 2 native saplings (Neem, Banyan, Peepal)\n• Support community rooftop rainwater harvesting pits\n• Free saplings & organic compost provided to every participant!\n**Date:** Sunday, 14th July 2026 | **Time:** 7:30 AM – 10:30 AM\n**Venue:** Municipal Park Ground, Nashik.\n*Organized by: Youth Nature Brigade*"
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Fact File / Tourist Leaflet] Create a concise 3-Mark Tourist Leaflet for 'Ajanta & Ellora Caves (Chhatrapati Sambhajinagar)' covering essential visitor blocks.",
                "Catchy Title ('Timeless Stone Marvels of Maharashtra'), How to Reach (Air/Rail/Road), Best Season (Oct–Mar), Key Highlights (Kailasa Temple Cave 16, Ajanta Murals, Bibi Ka Maqbara), Stay & Tip.",
                listOf(
                    "Only describes coastal fishing boats in Goa without mentioning caves or transport.",
                    "Omits travel routes and advises tourists never to visit historical monuments.",
                    "Writes a dialogue between two shopkeepers arguing about train tickets."
                ),
                "Headline + Connectivity + Season + Attractions + Hospitality in scannable subheadings = full 3/3.",
                "**Complete 3-Mark Board Model Tourist Leaflet:**\n**DISCOVER AJANTA & ELLORA: TIMELESS HERITAGE**\n• **How to Reach:** Well connected via Chhatrapati Sambhajinagar Airport (IXU), Central Railway Station, and smooth Samruddhi Mahamarg highways.\n• **Best Time to Visit:** Pleasant weather from October to March.\n• **Must-See Marvels:** Monolithic **Kailasa Temple (Cave 16)** carved top-down from single basalt rock; intricate Buddhist Jatakas murals at **Ajanta**; Daulatabad Fort & Bibi Ka Maqbara.\n• **Stay & Food:** MTDC resorts, budget lodges; savour authentic *Naan Qalia* and local *Himroo* weaves."
            ),
            EnSpec(
                2, 3,
                "[3 Marks - Non-Textual Data Interpretation] Interpret why 'Pie Charts' and 'Bar Graphs' are vital tools in English Information Transfer tasks and how students avoid misreading values.",
                "Visual charts reveal proportions and comparative trends at a glance; students must read axis units/legend carefully, rank highest vs lowest values accurately, and synthesize comparisons rather than listing raw numbers mechanically.",
                listOf(
                    "Students should ignore the legend completely and swap bar heights randomly.",
                    "Charts contain purely fictional poetry lines unrelated to numeric percentages.",
                    "Listing only two random numbers without mentioning what the X and Y axes measure."
                ),
                "Check units + compare extremes (highest/lowest) + group similar trends smoothly.",
                "**Board Model Strategy (3 Marks):**\n• **1) Read Axes & Units:** Verify whether values are in %, crores, or hours.\n• **2) Compare Extremes:** Highlight top and bottom categories cleanly (*'Hydro dominates at 45%, while Solar trails at 12%'*).\n• **3) Logical Grouping:** Summarize overall pattern in a crisp closing insight."
            ),
            EnSpec(
                2, 5,
                "[5 Marks - Non-Verbal to Verbal] Write a cohesive 5-Mark Paragraph based on a Tree Diagram titled 'Sources of Renewable Energy': Solar (Panels/Heaters — inexhaustible), Wind (Turbines — coastal/open plains), Hydro (Dams — clean, irrigates crops).",
                "Title + 2 well-linked paragraphs explaining why fossil-fuel exhaustion requires shifting to clean Solar, Wind, and Hydro power, describing each mechanism, geographic suitability, and shared eco-benefits.",
                listOf(
                    "Redraw the tree diagram boxes identically without writing any complete sentences.",
                    "Write an essay praising coal and diesel pollution while omitting Solar, Wind, and Hydro.",
                    "Copy only the six words inside parentheses separated by commas."
                ),
                "Strong Title + smooth narrative integrating all 3 branches + eco-conclusion = 5/5.",
                "**Complete 5-Mark Board Model Non-Verbal to Verbal:**\n**Title: Harnessing Clean Power — Sources of Renewable Energy**\nAs conventional fossil fuels like coal and petroleum steadily deplete while warming our planet, transitioning to sustainable renewable energy has become essential for survival.\nThe primary pillar is **Solar Energy**, captured through photovoltaic panels and solar water heaters to generate endless, pollution-free electricity. Second, **Wind Energy** utilizes giant wind turbines installed across breezy coastal belts and open plateaus to convert natural wind motion into reliable grid power. Finally, **Hydroelectric Energy** channels stored river water through dams to spin turbines, simultaneously producing clean power and supporting agricultural irrigation. Together, these three inexhaustible green sources illuminate homes while protecting Earth for future generations."
            ),
            EnSpec(
                2, 5,
                "[5 Marks - Report Writing] Draft a complete 5-Mark Newspaper/School Report on 'Annual Science & Robotics Exhibition Held at Saraswati Vidyalaya'.",
                "Headline -> By-line & Dateline -> Lead paragraph (Who, What, When, Where) -> Highlights (40+ working models, solar purifier, Chief Guest Dr. Deshmukh's speech) -> Prize distribution & Vote of Thanks in Past Tense.",
                listOf(
                    "Informal letter to an uncle asking for birthday gifts written in present continuous tense.",
                    "A short 3-line notice warning students not to touch laboratory microscopes.",
                    "An essay complaining about heavy school bags without mentioning any science exhibition."
                ),
                "Headline + Dateline + objective Past Tense + Lead/Body/Closing structure earns 5/5.",
                "**Complete 5-Mark Board Model Report:**\n**INNOVATION SHINES AT SARASWATI VIDYALAYA SCIENCE EXPO**\n*By Student Correspondent | Pune, 28th February 2026:*\nNational Science Day was celebrated with remarkable creativity yesterday as Saraswati Vidyalaya hosted its Annual Science & Robotics Exhibition in the school auditorium. Noted astrophysicist Dr. Arvind Deshmukh inaugurated the expo alongside Principal Mrs. Kulkarni.\nOver 45 working prototypes crafted by Classes 8 to 10 drew enthusiastic parents and judges. Highlights included an automated rainwater-harvesting sensor, a low-cost solar water purifier, and an AI waste-segregation bin. Dr. Deshmukh applauded students for applying classroom physics to real rural and urban challenges. Following prize distribution for the top three teams, the Science Club coordinator proposed a warm vote of thanks."
            ),
            EnSpec(
                2, 5,
                "[5 Marks - Developing a Story] Write a complete 5-Mark Story ending with: '...and that small act of honesty changed his entire life forever.' Include a fitting title and clear moral.",
                "Fitting Title ('The Lost Envelope') -> Past Tense setup (poor boy finding lost cash/exam envelope) -> inner conflict vs integrity -> returning it to grateful owner -> life-changing scholarship/trust -> clear concluding moral.",
                listOf(
                    "Write only the final prompt line twice without inventing characters, conflict, or plot.",
                    "Change the ending completely into a humorous science fiction comedy about aliens.",
                    "List 10 disconnected bullet points lacking dialogue, flow, or a title."
                ),
                "Title + engaging Past Tense narrative + clear turning point + required closing line = 5/5.",
                "**Complete 5-Mark Board Model Story:**\n**Title: The Envelope That Paid Back**\nSixteen-year-old Sameer worked after school delivering milk to pay his Class 10 tuition fees. One rainy evening near the railway bridge, his bicycle tyre brushed against a thick brown envelope soaked near a bench. Opening it carefully, Sameer gasped — inside lay crisp fifty-thousand rupees in cash beside a hospital receipt and a phone number.\nFor a fleeting moment, Sameer thought of his mother's unpaid medical bills. Yet his grandfather's voice echoed firmly: *'Earned bread brings peace; stolen gold brings fear.'* Trembling in the drizzle, Sameer dialled the number from a nearby shop. Within twenty minutes, a panicked gentleman named Mr. Verma rushed there — the cash was meant for his daughter's urgent surgery. Overwhelmed by tears of gratitude, Mr. Verma discovered Sameer's quiet struggle, paid his full high-school scholarship, and mentored him to become a surgeon **— and that small act of honesty changed his entire life forever.**\n**Moral:** Integrity never goes unrewarded; true character shines brightest under temptation."
            ),
            EnSpec(
                2, 10,
                "[10 Marks - Comprehensive Unseen & Summary Mastery] Explain the complete 10-Mark Board blueprint for Section IV (Unseen Passage + Summary Writing + Personal Response) to maximize accuracy under exam time pressure.",
                "Allocate 25 mins total: 15 mins for Unseen Passage (A1-A2 boxes/sentences, A3 exact POS vocab, A4 precise grammar, A5 original 5-line Personal Response) + 10 mins for Title & 1/3rd third-person Summary based on the SAME passage.",
                listOf(
                    "Write the Summary on a completely unrelated invented topic rather than the given Unseen Passage.",
                    "Spend 90 minutes decorating borders while leaving A3, A4, and Summary completely unanswered.",
                    "Copy the full unseen passage verbatim twice into the answer sheet as your summary."
                ),
                "Read once deeply -> nail A1-A5 (10M) -> condense exact core thesis into Title + 1/3rd Summary (5M).",
                "**Complete 10-Mark Board Mastery Guide:**\n• **1) Smart Single Read:** Preview A1-A5 questions first; underline factual anchors and key ideas simultaneously.\n• **2) Precision in A1-A4:** Match verb tenses in factual answers and exact parts of speech in A3 vocabulary.\n• **3) Authentic A5 (2M):** State your clear opinion + reason + real example in 4-5 fresh sentences.\n• **4) Seamless Summary (5M):** Because you already underlined main points for A1-A2, group those central points into 1 compact paragraph (approx. 1/3rd length), strip examples/quotes, and crown it with a crisp **Title**."
            )
        )
        rapidSpecs.forEachIndexed { i, s ->
            val (opts, cIdx) = shuffledDescriptiveOptions(s.correct, s.wrongs, seed = 11000L + i)
            list.add(langQ(m, subj, ch(s.chIdx), s.marks, s.question, opts, cIdx, s.summary, s.solution))
        }

        // =========================================================================
        // 4. GRAMMAR & WRITING SKILLS (Ch 3) — 32 Unique Questions (2M..15M)
        // =========================================================================
        val grammarSpecs = listOf(
            // Grammar Multi-Step Transformations (21 x 2M)
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: No sooner...than] Rewrite using 'No sooner ... than': 'As soon as the bell rang, the students rushed out of the classroom.'",
                "No sooner did the bell ring than the students rushed out of the classroom. (Past simple 'rang' inverts into 'did + subject + base verb ring' followed by 'than'.)",
                listOf(
                    "No sooner the bell rang when the students rushed out of the classroom.",
                    "No sooner had the bell ring than the students rush out of the classroom.",
                    "No sooner did the bell rang than the students rushed out of the classroom."
                ),
                "No sooner + auxiliary ('did') + subject + base verb ('ring') + 'than' + second clause.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1)** Replace *'As soon as'* with *'No sooner'*.\n• **2)** Invert past tense *'rang'* -> **did the bell ring** (never keep 'rang' after 'did'!).\n• **3)** Replace comma with **than** (never 'when').\n• **Answer:** **No sooner did the bell ring than the students rushed out of the classroom.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Hardly...when] Rewrite using 'Hardly ... when': 'As soon as the captain blew the whistle, the players sprinted forward.'",
                "Hardly had the captain blown the whistle when the players sprinted forward. ('Hardly' pairs strictly with Past Perfect 'had + V3 blown' and conjunction 'when'.)",
                listOf(
                    "Hardly the captain blew the whistle than the players sprinted forward.",
                    "Hardly had the captain blew the whistle when the players sprint forward.",
                    "Hardly did the captain blown the whistle then the players sprinted forward."
                ),
                "Hardly + had + subject + V3 ('blown') + 'when' (not 'than') + second clause.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1)** Start with *'Hardly had'* + subject -> *'Hardly had the captain'*.\n• **2)** Convert verb *'blew'* to past participle (**blown**).\n• **3)** Connect second clause with **when**.\n• **Answer:** **Hardly had the captain blown the whistle when the players sprinted forward.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Not only...but also] Combine using 'Not only ... but also': 'Dr. Kalam was an eminent aerospace scientist and a compassionate teacher.'",
                "Dr. Kalam was not only an eminent aerospace scientist but also a compassionate teacher. (Place 'not only' right before the first parallel noun phrase and 'but also' before the second.)",
                listOf(
                    "Not only Dr. Kalam was an eminent aerospace scientist also a compassionate teacher.",
                    "Dr. Kalam not only was an eminent aerospace scientist but a compassionate teacher too.",
                    "Dr. Kalam was both not only an aerospace scientist and but also a teacher."
                ),
                "Maintain parallel structure: 'not only [Noun Phrase 1] but also [Noun Phrase 2]'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1)** Spot the two parallel qualities: *'an eminent aerospace scientist'* and *'a compassionate teacher'*.\n• **2)** Insert *'not only'* before the first and replace *'and'* with *'but also'*.\n• **Answer:** **Dr. Kalam was not only an eminent aerospace scientist but also a compassionate teacher.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Degree of Comparison] Change into Positive and Comparative degrees without altering meaning: 'Mount Everest is the highest peak in the world.'",
                "Positive: 'No other peak in the world is as high as Mount Everest.' | Comparative: 'Mount Everest is higher than any other peak in the world.'",
                listOf(
                    "Positive: 'Very few peaks are higher as Mount Everest.' | Comparative: 'Everest is more higher than all.'",
                    "Positive: 'No other peaks in the world are high as Everest.' | Comparative: 'Everest is higher than most other peaks.'",
                    "Positive: 'Every peak in the world is as high as Everest.' | Comparative: 'Everest is the higher peak.'"
                ),
                "Unique Superlative ('the -est') -> 'No other [singular]... as [pos] as' and '[comp] than any other [singular]'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Positive:** Start with **No other** + singular noun (*peak in the world*) + *is as high as Mount Everest*.\n• **2) Comparative:** *Mount Everest is* **higher than any other** *peak in the world*."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Degree ('One of the...')] Transform into Positive and Comparative degrees: 'Maharashtra is one of the most progressive states in India.'",
                "Positive: 'Very few states in India are as progressive as Maharashtra.' | Comparative: 'Maharashtra is more progressive than most other states in India.'",
                listOf(
                    "Positive: 'No other state in India is as progressive as Maharashtra.' | Comparative: 'more progressive than any other state.'",
                    "Positive: 'Many states are most progressive than Maharashtra.' | Comparative: 'more progressiver than other states.'",
                    "Positive: 'Very few state is as progressive as Maharashtra.' | Comparative: 'progressive than most states.'"
                ),
                "'One of the + superlative' -> Positive uses 'Very few [plural] are as...as' & Comparative uses 'than most other [plural]'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Trap Alert:** Never use 'No other' for *'one of the'* — that changes the meaning!\n• **2) Positive:** **Very few** states in India **are as progressive as** Maharashtra.\n• **3) Comparative:** Maharashtra is **more progressive than most other** states in India."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Active to Passive Voice] Change the Voice accurately: 'The municipal volunteers have planted five hundred neem saplings today.'",
                "Five hundred neem saplings have been planted by the municipal volunteers today. (Present Perfect 'have + V3' transforms to 'have/has + been + V3' with plural agreement.)",
                listOf(
                    "Five hundred neem saplings were planted by the municipal volunteers today.",
                    "Five hundred neem saplings has been planting by the municipal volunteers today.",
                    "The municipal volunteers were being planted by five hundred neem saplings today."
                ),
                "Object ('five hundred neem saplings') becomes plural subject -> 'have been planted by...'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Subject <-> Object:** Move *'Five hundred neem saplings'* to the front.\n• **2) Tense Formula:** Present Perfect Active (*have planted*) -> Passive (**have been planted**).\n• **Answer:** **Five hundred neem saplings have been planted by the municipal volunteers today.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Passive Imperative / Double Object] Change the Voice of: (1) 'Respect your elders.' and (2) 'The teacher gave us an interesting project.'",
                "(1) 'Let your elders be respected.' (or 'You are advised to respect your elders.'); (2) 'We were given an interesting project by the teacher.'",
                listOf(
                    "(1) 'Your elders are respecting you.' ; (2) 'The teacher was given an interesting project by us.'",
                    "(1) 'Let your elders respected.' ; (2) 'We are given an interesting project by the teacher.'",
                    "(1) 'Respecting elders is let.' ; (2) 'An interesting project is gave to us.'"
                ),
                "Imperative takes 'Let + Obj + be + V3'; Past Simple takes 'was/were + V3'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Imperative Formula:** *Let + Object + be + V3* -> **Let your elders be respected.**\n• **2) Double Object:** Promote indirect object *'us'* -> **We were given an interesting project by the teacher.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Direct to Indirect Speech] Convert into Reported Speech: The coach said to Meera, \"Did you practise the relay race yesterday?\"",
                "The coach asked Meera if/whether she had practised the relay race the previous day / the day before. (Interrogative Yes/No uses 'if/whether', shifts Simple Past to Past Perfect, removes inversion.)",
                listOf(
                    "The coach told Meera that did she practised the relay race yesterday.",
                    "The coach asked Meera if had she practised the relay race the next day.",
                    "The coach said Meera whether she practises the relay race the previous day."
                ),
                "Reporting verb 'asked' + 'if/whether' + Subject + had V3 + 'the previous day' + full stop.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Reporting Verb & Connector:** *said to* -> **asked**; Yes/No question -> **if / whether**.\n• **2) Tense & Pronoun:** *Did you practise* -> **she had practised** (statement order, no '?' at end).\n• **3) Time Adverb:** *yesterday* -> **the previous day**."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Indirect Speech (Imperative/Exclamatory)] Convert: (a) Father said, \"Don't waste water.\" (b) Riya said, \"How scenic the sunset looks!\"",
                "(a) Father advised/warned not to waste water. (b) Riya exclaimed that the sunset looked very scenic.",
                listOf(
                    "(a) Father asked that don't waste water. (b) Riya asked how scenic did the sunset look!",
                    "(a) Father said to not wasting water. (b) Riya exclaimed what a scenic sunset looks.",
                    "(a) Father requested to waste water. (b) Riya shouted how scenic the sunset looked!"
                ),
                "Negative command -> 'advised/warned not to + V1'; Exclamation -> 'exclaimed that... very + adj + full stop'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Negative Imperative:** *Don't + V1* changes to **not to + V1** (*advised not to waste water*).\n• **2) Exclamatory:** Remove *'How'*, convert to assertive Past Tense using **very**: *Riya exclaimed that the sunset looked very scenic.*"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Question Tag & Negative Rewrite] Add an accurate Question Tag and also make it negative without changing meaning: 'Everyone appreciated her brave speech.'",
                "Question Tag: '...speech, didn't they?' ('Everyone' takes plural 'they' + past auxiliary 'didn't'); Negative rewrite: 'No one failed to appreciate her brave speech.'",
                listOf(
                    "Question Tag: '...speech, didn't he?' ; Negative: 'Everyone did not appreciate her brave speech.'",
                    "Question Tag: '...speech, isn't it?' ; Negative: 'Nobody liked her brave speech.'",
                    "Question Tag: '...speech, did they?' ; Negative: 'Someone did not praise her speech.'"
                ),
                "'Everyone/Everybody' takes plural tag pronoun 'they'; preserve meaning in negative via 'No one failed to / Nobody disliked'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Tag Rule:** Positive Past Simple (*appreciated*) -> negative past auxiliary *didn't*; pronoun for *Everyone* is **they** -> **didn't they?**\n• **2) Meaning-Preserving Negative:** **No one failed to appreciate her brave speech.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Remove 'too' / Use 'so...that'] Rewrite removing 'too': 'The science puzzle was too complex for the beginners to solve without hints.'",
                "The science puzzle was so complex that the beginners could not solve it without hints. (Past tense 'was' requires 'could not', and transitive 'solve' requires object pronoun 'it'.)",
                listOf(
                    "The science puzzle was very complex for beginners to solve.",
                    "The science puzzle was so complex that the beginners cannot solve without hints.",
                    "The science puzzle was too complex that beginners solved it easily."
                ),
                "too + adj + for X + to V1 -> 'so + adj + that + X + cannot/could not + V1 + object pronoun'.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1)** Replace *'too'* with **so** -> *so complex*.\n• **2)** Replace *'for the beginners to solve'* with **that the beginners could not solve it** (match past tense *was* -> *could not* and add *it*!)."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Unless / If...not] Rewrite using 'Unless': 'If you do not water the saplings regularly, they will wither in May.'",
                "Unless you water the saplings regularly, they will wither in May. ('Unless' itself means 'If...not', so drop both 'do not' and 'If' while keeping verb agreement.)",
                listOf(
                    "Unless you do not water the saplings regularly, they will wither in May.",
                    "Unless you water the saplings regularly, they will not wither in May.",
                    "Unless you watered the saplings regularly, they would have withered."
                ),
                "Unless = If + not: remove 'do not' after Unless and keep the second result clause unchanged.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1)** Replace *'If ... do not'* cleanly with **Unless**.\n• **2)** Keep main clause unchanged -> **Unless you water the saplings regularly, they will wither in May.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Clause Identification] Pick out the Subordinate Clause and name its exact type: 'The student who won the state debate championship lives next door.'",
                "Subordinate Clause: 'who won the state debate championship' — Adjective (Relative) Clause qualifying the antecedent noun 'The student'.",
                listOf(
                    "Subordinate Clause: 'lives next door' — Adverb Clause of Place modifying the verb 'won'.",
                    "Subordinate Clause: 'The student lives next door' — Noun Clause acting as subject.",
                    "Subordinate Clause: 'who won the state debate championship' — Adverb Clause of Reason."
                ),
                "Clause beginning with 'who/which/that' immediately describing a preceding noun = Adjective Clause.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Main Clause:** *The student lives next door.*\n• **2) Subordinate Clause:** **who won the state debate championship**.\n• **3) Kind:** **Adjective Clause** (answers *'Which student?'* qualifying *'student'*)."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Noun vs Adverb Clause] Distinguish the Subordinate Clauses in: (a) 'I know that honesty pays.' and (b) 'Wait here until the train arrives.'",
                "(a) 'that honesty pays' is a **Noun Clause** (Object of verb 'know'); (b) 'until the train arrives' is an **Adverb Clause of Time** (modifies verb 'Wait').",
                listOf(
                    "(a) Adverb Clause of Reason; (b) Adjective Clause qualifying the noun 'here'.",
                    "Both clauses are Noun Clauses acting as subjects of their sentences.",
                    "(a) Adjective Clause modifying 'I'; (b) Noun Clause object of 'train'."
                ),
                "Answers 'What?' after verb = Noun Clause; answers 'When?' with 'until/when' = Adverb Clause of Time.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Sentence (a):** *I know WHAT?* -> **that honesty pays** (**Noun Clause**, Object of *know*).\n• **2) Sentence (b):** *Wait WHEN?* -> **until the train arrives** (**Adverb Clause of Time**)."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Simple, Compound & Complex] Identify and transform: 'Although he was exhausted, he completed the marathon.' -> Compound & Simple.",
                "Original: Complex ('Although' subordinate clause). Compound: 'He was exhausted, yet/but he completed the marathon.' Simple: 'In spite of / Despite being exhausted, he completed the marathon.'",
                listOf(
                    "Original: Simple. Compound: 'Because he was exhausted, so he stopped.'",
                    "Compound: 'Although he was exhausted and completed.' Simple: 'He was exhausted, therefore he completed.'",
                    "Simple: 'He completed the marathon and was exhausted.' Compound: 'Despite his exhaustion, yet he completed.'"
                ),
                "Although (Complex) <-> but/yet (Compound) <-> In spite of / Despite + Gerund/Noun (Simple).",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Compound (Coordinating):** **He was exhausted, yet he completed the marathon.**\n• **2) Simple (1 Finite Verb):** **In spite of his exhaustion, he completed the marathon.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Modal Auxiliaries] State the exact modal function in: (a) 'You must wear a helmet while riding.' and (b) 'He could swim across the river in his youth.'",
                "(a) 'must' expresses **Compulsion / Strict Obligation**; (b) 'could' expresses **Past Ability**.",
                listOf(
                    "(a) 'must' expresses Polite Permission; (b) 'could' expresses Future Possibility.",
                    "(a) 'must' expresses Past Habit; (b) 'could' expresses Moral Duty.",
                    "Both modals express mere wishful thinking without any obligation or ability."
                ),
                "must = Obligation/Compulsion; could (with 'in his youth') = Past Ability.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Sentence (a):** **must** = **Compulsion / Obligation** (safety rule).\n• **2) Sentence (b):** **could** = **Past Ability** (capable in the past)."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Infinitive, Gerund & Participle] Identify the underlined non-finite forms: (a) '**Swimming** is healthy.' (b) 'She likes **to read**.' (c) 'He comforted the **crying** child.'",
                "(a) 'Swimming' = **Gerund** (verbal noun, subject); (b) 'to read' = **Infinitive** (to + base verb); (c) 'crying' = **Present Participle** (verbal adjective describing 'child').",
                listOf(
                    "(a) Present Participle; (b) Finite Main Verb; (c) Gerund.",
                    "All three words are finite Past Continuous verbs.",
                    "(a) Infinitive; (b) Gerund; (c) Adjective Clause."
                ),
                "V-ing as Noun = Gerund; to + V1 = Infinitive; V-ing modifying Noun = Present Participle.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Swimming:** Acts as subject Noun -> **Gerund**.\n• **2) to read:** 'to + base verb' -> **Infinitive**.\n• **3) crying:** Describes noun *'child'* -> **Present Participle**."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Though / Even though] Rewrite using 'Though': 'She had a severe sprain, yet she finished her classical dance performance gracefully.'",
                "Though she had a severe sprain, she finished her classical dance performance gracefully. (Drop 'yet' when using 'Though' at the beginning — never write 'Though ... yet/but' together!)",
                listOf(
                    "Though she had a severe sprain, yet she finished her classical dance performance gracefully.",
                    "Though she had a severe sprain, but she finished her classical dance performance gracefully.",
                    "Though having a severe sprain, yet she finish her dance gracefully."
                ),
                "Never pair 'Though' with 'but/yet' in standard English; separate clauses cleanly with a comma.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Common Mistake Avoided:** Never keep *'yet'* or *'but'* when starting with *'Though'*.\n• **2) Correct Sentence:** **Though she had a severe sprain, she finished her classical dance performance gracefully.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Used to / Would] Rewrite using 'used to' correctly for a past discontinued habit: 'During summer vacations, our grandfather often narrated folktales under the neem tree.'",
                "During summer vacations, our grandfather used to narrate folktales under the neem tree. (Replace 'often + Past Tense' with 'used to + base verb narrate'.)",
                listOf(
                    "During summer vacations, our grandfather is used to narrated folktales under the neem tree.",
                    "During summer vacations, our grandfather used to narrated folktales under the neem tree.",
                    "During summer vacations, our grandfather use to narrating folktales under the neem tree."
                ),
                "Past habit takes 'used to + base verb (V1)' — never 'used to + past tense' or 'is used to' here.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Formula:** *Subject + used to + Base Verb (narrate)*.\n• **2) Drop 'often':** *'used to'* already conveys habitual repetition.\n• **Answer:** **During summer vacations, our grandfather used to narrate folktales under the neem tree.**"
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: Figures of Speech] Distinguish the Figures of Speech in: (a) 'Life is a bittersweet symphony.' and (b) 'The camel is the ship of the desert.'",
                "(a) **Oxymoron** ('bittersweet' places two opposite qualities side by side) + Metaphor; (b) **Metaphor** (indirect comparison equating camel to ship without 'like/as').",
                listOf(
                    "(a) Simile because it compares two drinks; (b) Personification because ships sail on oceans.",
                    "(a) Hyperbole exaggerating sound; (b) Antithesis showing two opposite deserts.",
                    "Both sentences use strictly Onomatopoeia imitating natural sounds."
                ),
                "Contradictory terms fused together = Oxymoron ('bittersweet'); implied equation = Metaphor.",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Oxymoron:** *'bittersweet'* pairs opposite ideas ('bitter' + 'sweet') in one word.\n• **2) Metaphor:** *'camel is the ship of the desert'* implicitly compares their role across sand/waves."
            ),
            EnSpec(
                3, 2,
                "[2 Marks - Grammar: As well as / Subject-Verb Agreement] Join using 'as well as' correctly: 'The school principal and the senior teachers were present at the Science Fair.'",
                "The school principal, as well as the senior teachers, was present at the Science Fair. (With 'as well as', the verb MUST agree with the FIRST subject 'The school principal' -> singular 'was'.)",
                listOf(
                    "The school principal as well as the senior teachers were present at the Science Fair.",
                    "The school principal, as well as the senior teachers, are present at the Science Fair.",
                    "As well as the school principal, the senior teachers was present at the Science Fair."
                ),
                "Verb with 'A as well as B' agrees strictly with A ('The school principal' -> singular 'was').",
                "**Step-by-Step Grammar Solution (2 Marks):**\n• **1) Grammar Trap:** Unlike *'and'*, *'as well as'* takes verb agreement with the **first subject** (*The school principal* = singular).\n• **2) Answer:** **The school principal, as well as the senior teachers, was present at the Science Fair.**"
            ),

            // 3-Mark Language Study & Punctuation / Error Correction (3)
            EnSpec(
                3, 3,
                "[3 Marks - Punctuation & Spot the Error] Correct ALL errors in grammar, spelling, and punctuation: \"did you saw the rainbow yesterday asked ramesh excitedly\"",
                "\"Did you see the rainbow yesterday?\" asked Ramesh excitedly. (Capitalize 'Did'/'Ramesh', base verb 'see' after 'Did', enclose speech in quotes, place '?' inside closing quote, end with '.').",
                listOf(
                    "\"Did you saw the rainbow yesterday,\" asked ramesh excitedly?",
                    "Did you see the rainbow yesterday? asked Ramesh excitedly.",
                    "\"did you see the rainbow yesterday!\" Asked Ramesh excitedly,"
                ),
                "Quotes + Capital 'Did'/'Ramesh' + 'see' after 'Did' + '?' inside quotes + final period.",
                "**Step-by-Step Correction (3 Marks):**\n• **1) Grammar Fix:** After *'Did'*, always use base verb **see** (never *saw*).\n• **2) Capitalization:** **D**id and proper noun **R**amesh.\n• **3) Punctuation:** **\"Did you see the rainbow yesterday?\" asked Ramesh excitedly.**"
            ),
            EnSpec(
                3, 3,
                "[3 Marks - Word Chain & Prefix/Suffix Synthesis] In SSC Language Study, how do you earn full marks on (a) Word Register (4 words for 'Environment'), (b) Word Chain of Verbs (4 steps from 'write'), and (c) Double Prefix/Suffix?",
                "(a) Word Register: ecosystem, biodiversity, conservation, afforestation; (b) Verb Chain: write -> educate -> explore -> examine -> encourage; (c) Comfort -> uncomfortable (prefix) & comfortable (suffix).",
                listOf(
                    "Mix nouns, adjectives, and random unrelated words inside a Verb Word Chain.",
                    "Write words starting with any random letter instead of matching the previous word's final letter.",
                    "Use only single-letter symbols or invented spellings that do not exist in standard English."
                ),
                "Match exact Part of Speech in Word Chains and follow ending-letter links strictly.",
                "**Complete 3-Mark Language Study Model:**\n• **1) Word Register ('Environment'):** *ecosystem, recycling, biodiversity, climate*.\n• **2) Verb Chain from 'write':** *write -> **e**xplore -> **e**ducate -> **e**ncourage -> **e**volve* (every word MUST be a Verb!).\n• **3) Prefix/Suffix ('happy' / 'care'):** *unhappy, happiness*; *careless, carefully*."
            ),
            EnSpec(
                3, 3,
                "[3 Marks - Synthesis (Do as Directed)] Combine into ONE meaningful Complex sentence and also state its Clause: 'The rain stopped abruptly. The children ran outside immediately to float paper boats.'",
                "Complex Sentence: 'As soon as / When the rain stopped abruptly, the children ran outside immediately to float paper boats.' (Adverb Clause of Time: 'As soon as the rain stopped abruptly').",
                listOf(
                    "Compound Sentence: 'The rain stopped abruptly and therefore so the children ran outside.'",
                    "The rain stopped abruptly, so children ran outside immediately (this is Compound, not Complex).",
                    "Running outside when rain stopped abruptly children floated boats without any finite verb."
                ),
                "Subordinating conjunction ('When / As soon as') converts two simple sentences into one Complex sentence.",
                "**Step-by-Step Synthesis (3 Marks):**\n• **1) Relationship:** Immediate time sequence.\n• **2) Complex Form:** **As soon as the rain stopped abruptly, the children ran outside immediately to float paper boats.**\n• **3) Clause:** *As soon as the rain stopped abruptly* = **Adverb Clause of Time**."
            ),

            // 5-Mark Writing Skills: Expansion of Idea, Appreciation, Newsletter/Report (3)
            EnSpec(
                3, 5,
                "[5 Marks - Expansion of Idea] Expand the proverb 'A Stitch in Time Saves Nine' into a full 5-Mark Board composition with Title, literal/symbolic meaning, real examples, and conclusion.",
                "Catchy Title + literal tailoring analogy (one timely stitch prevents nine) + metaphorical truth (preventing small problems before crisis) + student & health examples + crisp moral conclusion.",
                listOf(
                    "Repeat the proverb word-for-word five times without explaining its practical meaning.",
                    "Write a technical instruction manual solely about operating electric sewing machines.",
                    "Draft a formal complaint letter to a municipal tailor requesting a refund."
                ),
                "Title -> Literal & Metaphorical Meaning -> Real-Life Examples (Studies/Health) -> Moral Conclusion.",
                "**Complete 5-Mark Board Model Expansion of Idea:**\n**Title: A Stitch in Time Saves Nine**\nLiterally, if a small tear in a garment is repaired immediately, a single stitch suffices; if neglected, it widens and demands nine stitches later. Metaphorically, this timeless proverb highlights the wisdom of prompt action and timely prevention.\nIn student life, revising each chapter weekly takes calm effort, whereas postponing all preparation until the final Board week triggers panic and careless mistakes. Similarly, fixing a dripping tap early prevents huge water wastage, and treating a mild fever promptly avoids severe hospitalization. Procrastination magnifies minor inconveniences into major crises.\nTherefore, wise individuals act decisively at the first warning sign — truly, prevention is always wiser, cheaper, and easier than cure."
            ),
            EnSpec(
                3, 5,
                "[5 Marks - Expansion of Idea] Expand the theme 'Knowledge is Power' (or 'Where There is a Will, There is a Way') into a structured 5-Mark Board composition.",
                "Engaging Title + clear contrast between physical brute force and enduring intellectual power + historical/modern breakthroughs (medicine, space, civic rights) + ethical responsibility + memorable ending.",
                listOf(
                    "List random electricity equations calculating wattage and power in watts.",
                    "Argue that uneducated luck is more valuable than lifelong scientific study and literacy.",
                    "Write an informal picnic invitation to friends skipping the proverb completely."
                ),
                "Contrast force vs wisdom + cite real human progress + pair knowledge with character.",
                "**Complete 5-Mark Board Model Expansion of Idea:**\n**Title: Knowledge is Power**\nTrue strength is measured not merely by physical muscle or material wealth, but by the illuminating power of knowledge. Brute force conquers temporarily, whereas wisdom transforms civilizations permanently.\nThroughout history, human knowledge unlocked miracles once thought impossible — vaccines eradicated deadly plagues, agricultural science fed billions, and Indian scientists placed satellites around Mars. In everyday life too, an educated citizen cannot be easily cheated; literacy opens doors to dignified careers, digital safety, and informed civic rights.\nHowever, knowledge without compassion can become destructive. Therefore, when intellectual curiosity is paired with humility and ethical values, knowledge becomes the noblest power capable of uplifting all humanity."
            ),
            EnSpec(
                3, 5,
                "[5 Marks - Writing Skills: Appreciation/Review] When writing a 5-Mark Book Review / Speech on 'A Book That Inspired Me Most' (e.g., 'Wings of Fire'), what five structured sections guarantee top marks?",
                "(1) Title, Author & Genre, (2) Central Theme/Synopsis without spoiling everything, (3) Inspiring Incidents/Characters, (4) Writing Style & Language Simplicity, and (5) Why I Recommend It to Youth.",
                listOf(
                    "Write only the book's retail price, cover colour, and ISBN barcode number.",
                    "Summarize an unrelated fictional horror movie instead of reviewing a book.",
                    "Copy the index page chapter numbers without mentioning theme or personal takeaway."
                ),
                "Book Details + Synopsis + Key Inspiration + Style + Personal Recommendation = 5/5 Review.",
                "**Complete 5-Mark Board Model Book Review ('Wings of Fire'):**\n• **1) Book & Author:** *Wings of Fire* — autobiography of Bharat Ratna **Dr. A.P.J. Abdul Kalam** (with Arun Tiwari).\n• **2) Core Theme:** Chronicles a boat-owner's son from Rameswaram rising through relentless perseverance to lead India's space and missile missions.\n• **3) Memorable Highlight:** His teacher Sivasubramania Iyer inspiring dreams by showing soaring seagulls on the shore, and learning resilience after early SLV-3 setbacks.\n• **4) Language & Style:** Simple, deeply humble, hopeful English enriched with inspiring poetry.\n• **5) Recommendation:** A must-read compass for every student proving humble roots never limit sky-high dreams."
            ),

            // 10-Mark Formal/Informal Letter & Summary Writing (3)
            EnSpec(
                3, 10,
                "[10 Marks - Formal Letter (Block Format)] Write a complete 10-Mark Formal Letter in MSBSHSE Block Format requesting 100 free native saplings from the Municipal Garden Superintendent for your school's Tree Plantation Drive.",
                "Every section aligned strictly flush left: Sender's Address -> Date -> To (Receiver) -> Subject -> Salutation ('Respected Sir/Madam') -> 3 crisp Body paragraphs -> 'Yours faithfully' & Signature.",
                listOf(
                    "Place Sender's address at top-right, omit Subject line completely, and sign 'Your loving buddy'.",
                    "Address the Municipal Officer as 'Dear Uncle' and discuss family vacation plans.",
                    "Write the entire letter inside a single unpunctuated sentence lacking date or receiver title."
                ),
                "Flush-left Block Format + crisp Subject + polite formal request + 'Yours faithfully' scores full marks.",
                "**Complete 10-Mark Board Model Formal Letter (Block Format):**\nRohan Deshmukh\n104, Vidya Vihar Colony,\nPune - 411004.\n12th July, 2026\n\nTo,\nThe Garden Superintendent,\nPune Municipal Corporation,\nPune - 411005.\n\n**Subject:** Request for 100 native saplings for School Eco-Club Plantation Drive.\n\nRespected Sir/Madam,\nI am writing as the Eco-Club Secretary of Vidya Bhavan High School. Our school is organizing a **'Green Neighbourhood Drive'** on 25th July 2026 to combat rising urban heat and foster environmental stewardship among Class 10 students.\nWe kindly request your department to sanction 100 native saplings (Neem, Peepal, Banyan, and Gulmohar) along with protective tree guards. Our student volunteers have already dug pits along the campus boundary and arranged regular watering rosters to ensure 100% survival.\nWe earnestly hope for your generous support in making our locality greener and healthier.\n\nThanking you,\n\nYours faithfully,\nRohan Deshmukh\n(Secretary, School Eco-Club)"
            ),
            EnSpec(
                3, 10,
                "[10 Marks - Informal Letter (Block Format)] Write a 10-Mark Informal Letter congratulating your younger cousin on winning a District Science Talent Gold Medal and encouraging balanced study habits.",
                "Flush-left Block Format: Sender Address -> Date -> Warm Salutation ('Dear Ananya,') -> NO Subject line -> heartfelt opening, proud praise, friendly study/health tips, warm regards to Aunt/Uncle -> 'Yours lovingly'.",
                listOf(
                    "Include a formal 'Subject: Request for Science Medal Certificate' and sign 'Yours faithfully, Citizen'.",
                    "Scold your cousin for winning a gold medal and advise quitting science immediately.",
                    "Send only two text-message slang acronyms without address, date, or salutation."
                ),
                "Warm personal tone + NO Subject line + flush-left Block layout + 'Yours lovingly' = 10/10 Informal Letter.",
                "**Complete 10-Mark Board Model Informal Letter (Block Format):**\nA-12, Sahyadri Apartments,\nThane - 400602.\n18th August, 2026\n\nDear Ananya,\nI was overjoyed when Auntie called last evening with the wonderful news that your solar desalination model won the **District Science Talent Gold Medal**! Heartiest congratulations on this brilliant achievement!\nI still remember how patiently you sketched diagrams and tested prototypes during summer holidays instead of idling away on video games. Your curiosity and perseverance truly deserved this honour. As you now prepare for the State Round alongside Class 9 exams, remember to balance project passion with regular revision, healthy meals, and proper sleep.\nWe are all deeply proud of you! Please convey my warm pranams to Uncle and Auntie. Can't wait to celebrate together during Diwali!\n\nYours lovingly,\nVikram"
            ),
            EnSpec(
                3, 10,
                "[10 Marks - Summary Writing] When condensing a 150-word passage on 'Self-Discipline & Time Management' into a 10-Mark Board Summary, what layout and content earn maximum credit?",
                "Place a crisp 3-5 word **Title** on top, summarize strictly main ideas into ~50 words (1/3rd length) using smooth third-person sentences, and exclude anecdotes, direct speech, and personal advice.",
                listOf(
                    "Copy the first three lines and final three lines verbatim without adding a Title.",
                    "Expand the 150-word passage into a 300-word creative fictional short story.",
                    "Write bulleted single words missing verbs and punctuation."
                ),
                "Title + 1/3rd length cohesive third-person summary (no outside opinions or copied chunks) = 10/10.",
                "**Complete 10-Mark Board Model Summary:**\n[ Condensed from 150-word Unseen Passage on Self-Discipline ]\n\n**Title: The Quiet Power of Self-Discipline**\n\n**Summary:**\nSelf-discipline serves as the true bedrock of lasting academic and personal achievement. Rather than relying on fleeting bursts of motivation, disciplined individuals cultivate steady daily habits, prioritize vital responsibilities, and resist digital distractions. Although building consistent willpower demands initial effort, it gradually reduces examination anxiety, sharpens mental clarity, and transforms ordinary potential into enduring excellence."
            ),

            // 15-Mark Full Model Essays (2)
            EnSpec(
                3, 15,
                "[15 Marks - Essay Writing] Write a 250-word 15-Mark Board Essay on 'Role of Youth in Building a Clean and Digital India' using clear paragraph architecture.",
                "Inspiring quote hook -> Swachhata & everyday civic responsibility -> Digital empowerment & bridging literacy gaps -> Cyber ethics & balanced screen use -> visionary conclusion.",
                listOf(
                    "Write one chaotic run-on paragraph lacking punctuation, examples, or conclusion.",
                    "Compose a grocery shopping list and informal weekend chat unrelated to youth or India.",
                    "Repeat solely the essay prompt on ten consecutive lines."
                ),
                "Quote Hook -> Civic Duty -> Digital Innovation -> Ethical Balance -> Inspiring Conclusion = 15/15.",
                "**Complete 15-Mark Board Model Essay:**\n**Title: Role of Youth in Building a Clean and Digital India**\n\n*'Arise, awake, and stop not till the goal is reached.'* — Swami Vivekananda's timeless call echoes vibrantly in the energy of India's youth today, who stand uniquely positioned to unite environmental cleanliness with digital progress.\n\n• **Champions of Cleanliness & Green Living:**\nCleanliness never begins solely with municipal sweepers; it starts inside every citizen's daily habit. Young students can lead school zero-waste drives, segregate wet and dry garbage at home, refuse single-use plastics, and nurture native saplings across neighbourhoods. When youth treat streets with the same pride as their living rooms, entire cities transform naturally.\n\n• **Architects of Inclusive Digital Empowerment:**\nIndia's young innovators are propelling global leadership in UPI payments, telemedicine, ed-tech, and space missions like Chandrayaan. Equally vital, tech-savvy teenagers can bridge the digital divide by patiently teaching grandparents, rural vendors, and farmers how to access verified online services safely and spot cyber scams.\n\n• **Ethics Before Speed:**\nReal progress pairs sharp technological skill with civic conscience — rejecting fake news, guarding online privacy, and recycling e-waste responsibly.\n\n• **Conclusion:**\nArmed with clean surroundings and ethical digital mastery, India's youth possess the exact spark needed to shape a sustainable, prosperous, and globally admired nation."
            ),
            EnSpec(
                3, 15,
                "[15 Marks - Narrative / Reflective Essay] Write a 250-word 15-Mark Board Essay on 'An Unforgettable Act of Kindness I Witnessed' (or 'If Books Could Speak — Autobiography of a School Library Book').",
                "Vivid opening scene setting -> chronological build-up with sensory imagery & dialogue -> central moral turning point showing compassion or wisdom -> lingering personal reflection and concluding takeaway.",
                listOf(
                    "Write five disconnected bullet points listing highway toll prices without any narrative.",
                    "Draft a formal demand letter asking for examination timetable changes.",
                    "Abruptly end the essay after three sentences stating 'I forgot what happened next.'"
                ),
                "Sensory setting + smooth chronological flow + emotional turning point + lasting reflection = 15/15.",
                "**Complete 15-Mark Board Model Autobiography Essay:**\n**Title: Autobiography of a School Library Book**\n\nLook closely at the top shelf beside the sunny window — yes, that faded blue hardcover with slightly dog-eared pages is me, *'Tales of Courage'*, resident of Vidya Mandir Library for twelve eventful years!\n\n• **My Birth & Joyful Prime:**\nBorn inside a bustling printing press in Pune, I beamed with pride the day fresh ink dried across my crisp white pages. Soon our librarian stamped my spine and placed me gently in the hands of bright-eyed students. My happiest memory belongs to Meera, a shy eighth-grader who borrowed me every Friday, tracing lines silently and growing bold enough to win the district elocution trophy.\n\n• **Bruises & Quiet Neglect:**\nLife wasn't always gentle. Careless borrowers bent my spine backward, scribbled ink doodles along my margins, and once left me forgotten under damp rain outside a bus stop. Worse still, in recent years, glowing smartphones tempted many children away, leaving me gathering silent dust for months.\n\n• **My Fondest Hope:**\nYet whenever a curious student still pulls me off the shelf and turns my fragrant paper pages with wonder, my ink comes alive again! Technology refreshes quickly, but books build patient wisdom. Hold me kindly, read me deeply, and pass my stories forward!"
            )
        )
        grammarSpecs.forEachIndexed { i, s ->
            val (opts, cIdx) = shuffledDescriptiveOptions(s.correct, s.wrongs, seed = 12000L + i)
            list.add(langQ(m, subj, ch(s.chIdx), s.marks, s.question, opts, cIdx, s.summary, s.solution))
        }

        return list
    }
}
