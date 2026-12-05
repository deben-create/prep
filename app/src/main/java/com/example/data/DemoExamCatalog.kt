package com.example.data

enum class BannerArtworkType {
    CAPITOL_DOC,
    CLIPBOARD_CHECK,
    OPEN_BOOK,
    TECH_GEAR,
    HARDHAT_BLUEPRINT,
    PEOPLE_GROUP,
    NURSE_AVATAR,
    FOREST_DEER
}

enum class HighlightArtworkType {
    TARGET,
    BOOKS,
    GEARS,
    CRANE,
    CLIPBOARD,
    HEART_ECG,
    BINOCULARS
}

data class ExamCategoryInfo(
    val id: String,
    val board: String,
    val shortTitle: String,
    val topBarTitle: String,
    val bannerTag: String,
    val bannerBigTitle: String,
    val bannerSubtitle: String,
    val leftCardSubtitle: String,
    val rightCardTitle: String,
    val rightCardSubtitle: String,
    val highlightHeading: String,
    val highlightBullets: List<String>,
    val bannerArtwork: BannerArtworkType,
    val highlightArtwork: HighlightArtworkType,
    val isForestGreenBanner: Boolean = false,
    val demoPaperId: String
)

data class MockSubjectInfo(
    val id: String,
    val title: String,
    val subtitle: String,
    val topics: List<String>,
    val demoPaperId: String
)

object DemoExamCatalog {

    val subjects: List<MockSubjectInfo> = listOf(
        MockSubjectInfo(
            id = "SUBJ_ENGLISH",
            title = "English",
            subtitle = "Grammar, Comprehension & Vocabulary",
            topics = listOf("Tenses & Active-Passive Voice", "Synonyms, Antonyms & Idioms", "Error Spotting & Reading Comprehension"),
            demoPaperId = "DEMO_SUBJ_ENGLISH"
        ),
        MockSubjectInfo(
            id = "SUBJ_ODIA",
            title = "Odia",
            subtitle = "Odia Grammar (ବ୍ୟାକରଣ) & Literature",
            topics = listOf("Sandhi, Samasa & Karaka", "Odia Rudhi & Lokabani", "Eminent Odia Authors & Works"),
            demoPaperId = "DEMO_SUBJ_ODIA"
        ),
        MockSubjectInfo(
            id = "SUBJ_GK",
            title = "GK",
            subtitle = "National & International General Knowledge",
            topics = listOf("Awards, Books & Authors", "Sports, Science & Space", "International Organizations"),
            demoPaperId = "DEMO_SUBJ_GK"
        ),
        MockSubjectInfo(
            id = "SUBJ_ODISHA_GK",
            title = "Odisha GK",
            subtitle = "Heritage, Culture, Districts & Schemes",
            topics = listOf("Temples, Festivals & Dance Forms", "Districts, Rivers & Wildlife", "State Welfare Schemes & Personalities"),
            demoPaperId = "DEMO_SUBJ_ODISHA_GK"
        ),
        MockSubjectInfo(
            id = "SUBJ_ECONOMICS",
            title = "Economics",
            subtitle = "Indian Economy, Budget & Banking",
            topics = listOf("Five-Year Plans & NITI Aayog", "RBI, Monetary Policy & Inflation", "Union & Odisha State Budget"),
            demoPaperId = "DEMO_SUBJ_ECONOMICS"
        ),
        MockSubjectInfo(
            id = "SUBJ_COMPUTER",
            title = "Computer",
            subtitle = "MS Office, Networking & Fundamentals",
            topics = listOf("Hardware, OS & Shortcut Keys", "MS Word, Excel & PowerPoint", "Internet, Cybersecurity & DBMS"),
            demoPaperId = "DEMO_SUBJ_COMPUTER"
        ),
        MockSubjectInfo(
            id = "SUBJ_HISTORY",
            title = "History",
            subtitle = "Ancient, Medieval, Modern & Odisha History",
            topics = listOf("Kalinga War & Dynasties of Odisha", "Indian Freedom Struggle & Paika Rebellion", "Indus Valley, Mauryan & Mughal Era"),
            demoPaperId = "DEMO_SUBJ_HISTORY"
        ),
        MockSubjectInfo(
            id = "SUBJ_POLITY",
            title = "Polity",
            subtitle = "Indian Constitution & Governance",
            topics = listOf("Fundamental Rights & DPSP", "Parliament, President & Judiciary", "Panchayati Raj & Odisha Assembly"),
            demoPaperId = "DEMO_SUBJ_POLITY"
        ),
        MockSubjectInfo(
            id = "SUBJ_GEOGRAPHY",
            title = "Geography",
            subtitle = "Physical, Indian & Odisha Geography",
            topics = listOf("Mahanadi Basin, Chilika & Coastline", "Monsoon, Soils & Mineral Resources", "National Parks & Mountain Ranges"),
            demoPaperId = "DEMO_SUBJ_GEOGRAPHY"
        )
    )

    fun getSubject(subjectId: String): MockSubjectInfo {
        return subjects.firstOrNull { it.id == subjectId } ?: subjects.first()
    }

    val categories: List<ExamCategoryInfo> = listOf(
        ExamCategoryInfo(
            id = "OPSC_ASO",
            board = "OPSC",
            shortTitle = "ASO",
            topBarTitle = "OPSC – ASO",
            bannerTag = "OPSC",
            bannerBigTitle = "ASO",
            bannerSubtitle = "Assistant Section Officer",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "ASO Preparation",
            highlightBullets = listOf(
                "3,200+ Practice Questions",
                "Latest Exam Pattern",
                "Detailed Explanations"
            ),
            bannerArtwork = BannerArtworkType.CAPITOL_DOC,
            highlightArtwork = HighlightArtworkType.TARGET,
            demoPaperId = "DEMO_OPSC_ASO"
        ),
        ExamCategoryInfo(
            id = "OSSC_CGLRE",
            board = "OSSC",
            shortTitle = "CGLRE",
            topBarTitle = "OSSC – CGLRE",
            bannerTag = "OSSC",
            bannerBigTitle = "CGLRE",
            bannerSubtitle = "Combined Graduate\nLevel Recruitment Examination",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "CGLRE Highlights",
            highlightBullets = listOf(
                "Complete Syllabus Coverage",
                "Exam-like Mock Tests",
                "Solutions with Explanations"
            ),
            bannerArtwork = BannerArtworkType.CLIPBOARD_CHECK,
            highlightArtwork = HighlightArtworkType.BOOKS,
            demoPaperId = "DEMO_OSSC_CGLRE"
        ),
        ExamCategoryInfo(
            id = "OSSC_CHSL",
            board = "OSSC",
            shortTitle = "CHSL",
            topBarTitle = "OSSC – CHSL",
            bannerTag = "OSSC",
            bannerBigTitle = "CHSL",
            bannerSubtitle = "Combined Higher\nSecondary Level",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "CHSL Preparation",
            highlightBullets = listOf(
                "Chapter-wise Practice",
                "Full Length Mock Tests",
                "Previous Year Papers"
            ),
            bannerArtwork = BannerArtworkType.OPEN_BOOK,
            highlightArtwork = HighlightArtworkType.TARGET,
            demoPaperId = "DEMO_OSSC_CHSL"
        ),
        ExamCategoryInfo(
            id = "OSSC_CTSRE",
            board = "OSSC",
            shortTitle = "CTSRE",
            topBarTitle = "OSSC – CTSRE",
            bannerTag = "OSSC",
            bannerBigTitle = "CTSRE",
            bannerSubtitle = "Combined Technical Services\nRecruitment Examination",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "CTSRE Preparation",
            highlightBullets = listOf(
                "Technical & Non-Technical",
                "Mock Tests with Analysis",
                "PYQ with Solutions"
            ),
            bannerArtwork = BannerArtworkType.TECH_GEAR,
            highlightArtwork = HighlightArtworkType.GEARS,
            demoPaperId = "DEMO_OSSC_CTSRE"
        ),
        ExamCategoryInfo(
            id = "OSSC_JE",
            board = "OSSC",
            shortTitle = "JE Civil & Mechanical",
            topBarTitle = "JE Civil & Mechanical",
            bannerTag = "OSSC",
            bannerBigTitle = "JE",
            bannerSubtitle = "Civil & Mechanical",
            leftCardSubtitle = "(JE)",
            rightCardTitle = "PYQ",
            rightCardSubtitle = "(JE)",
            highlightHeading = "JE Preparation",
            highlightBullets = listOf(
                "Civil and Mechanical Papers",
                "Topic-wise & Full Tests",
                "Detailed Solutions"
            ),
            bannerArtwork = BannerArtworkType.HARDHAT_BLUEPRINT,
            highlightArtwork = HighlightArtworkType.CRANE,
            demoPaperId = "DEMO_OSSC_JE"
        ),
        ExamCategoryInfo(
            id = "OSSSC_CRE",
            board = "OSSSC",
            shortTitle = "OSSSC Combined Recruitment Examination",
            topBarTitle = "OSSSC Combined\nRecruitment Examination",
            bannerTag = "OSSSC",
            bannerBigTitle = "Combined Recruitment",
            bannerSubtitle = "Examination",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "Combined Recruitment",
            highlightBullets = listOf(
                "General Studies, Reasoning, Math",
                "Full Length Mock Tests",
                "Explanation & Analysis"
            ),
            bannerArtwork = BannerArtworkType.PEOPLE_GROUP,
            highlightArtwork = HighlightArtworkType.CLIPBOARD,
            demoPaperId = "DEMO_OSSSC_CRE"
        ),
        ExamCategoryInfo(
            id = "OSSSC_NURSING",
            board = "OSSSC",
            shortTitle = "Nursing Officer Recruitment",
            topBarTitle = "OSSSC Nursing Officer\nRecruitment",
            bannerTag = "OSSSC",
            bannerBigTitle = "Nursing Officer",
            bannerSubtitle = "Recruitment",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "Nursing Officer Prep",
            highlightBullets = listOf(
                "Nursing Subject Practice",
                "General Knowledge & Aptitude",
                "PYQ with Explanations"
            ),
            bannerArtwork = BannerArtworkType.NURSE_AVATAR,
            highlightArtwork = HighlightArtworkType.HEART_ECG,
            demoPaperId = "DEMO_OSSSC_NURSING"
        ),
        ExamCategoryInfo(
            id = "OSSSC_FOREST",
            board = "OSSSC",
            shortTitle = "Forest & Excise Field Exams",
            topBarTitle = "Forest & Excise Field Exams",
            bannerTag = "Forest & Excise",
            bannerBigTitle = "Field Exams",
            bannerSubtitle = "Forest Guard • Forester • Excise Constable",
            leftCardSubtitle = "Full Length",
            rightCardTitle = "Previous Year",
            rightCardSubtitle = "Questions (PYQ)",
            highlightHeading = "Field Exams Preparation",
            highlightBullets = listOf(
                "Forest / Excise Specific Topics",
                "Full Length Mock Tests",
                "Detailed Explanations"
            ),
            bannerArtwork = BannerArtworkType.FOREST_DEER,
            highlightArtwork = HighlightArtworkType.BINOCULARS,
            isForestGreenBanner = true,
            demoPaperId = "DEMO_OSSSC_FOREST"
        )
    )

    fun getCategory(categoryId: String): ExamCategoryInfo {
        return categories.firstOrNull { it.id == categoryId } ?: categories[1]
    }

    // One Demo Data Item per section/category as requested by user
    fun initialDemoPapers(): List<ExamPaperEntity> = listOf(
        // 1. OPSC - ASO Demo Paper (1 demo data for OPSC section)
        ExamPaperEntity(
            paperId = "DEMO_OPSC_ASO",
            board = "OPSC",
            categoryId = "OPSC_ASO",
            sectionType = "MOCK",
            filterTag = "ASO",
            title = "OPSC ASO – 2023 (Prelims)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Secretariat Assistant Section Officer Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 148,
            isDownloaded = false
        ),
        // 2. OSSC - CGLRE Demo Paper (Matches Screen 12, 13, 14: "CGLRE – 2023 (Prelims)")
        ExamPaperEntity(
            paperId = "DEMO_OSSC_CGLRE",
            board = "OSSC",
            categoryId = "OSSC_CGLRE",
            sectionType = "PYQ",
            filterTag = "CGLRE",
            title = "CGLRE – 2023 (Prelims)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Combined Graduate Level Recruitment Exam Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 164,
            isDownloaded = false
        ),
        // 3. OSSC - CHSL Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSC_CHSL",
            board = "OSSC",
            categoryId = "OSSC_CHSL",
            sectionType = "MOCK",
            filterTag = "CHSL",
            title = "CHSL – 2023 (Prelims)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Combined Higher Secondary Level Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 142,
            isDownloaded = false
        ),
        // 4. OSSC - CTSRE Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSC_CTSRE",
            board = "OSSC",
            categoryId = "OSSC_CTSRE",
            sectionType = "MOCK",
            filterTag = "CTSRE",
            title = "CTSRE – 2023 (Prelims)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Combined Technical Services Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 156,
            isDownloaded = false
        ),
        // 5. OSSC - JE Civil & Mechanical Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSC_JE",
            board = "OSSC",
            categoryId = "OSSC_JE",
            sectionType = "MOCK",
            filterTag = "JE",
            title = "JE Civil & Mech – 2023 (Main)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Junior Engineer Civil & Mechanical Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 172,
            isDownloaded = false
        ),
        // 6. OSSSC - Combined Recruitment Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSSC_CRE",
            board = "OSSSC",
            categoryId = "OSSSC_CRE",
            sectionType = "MOCK",
            filterTag = "CRE",
            title = "OSSSC CRE – 2023 (Prelims)",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "RI, ARI, Amin & SFS Combined Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 150,
            isDownloaded = false
        ),
        // 7. OSSSC - Nursing Officer Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSSC_NURSING",
            board = "OSSSC",
            categoryId = "OSSSC_NURSING",
            sectionType = "MOCK",
            filterTag = "NURSING",
            title = "Nursing Officer – 2023 Paper",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Clinical Nursing & Odisha GK Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 138,
            isDownloaded = false
        ),
        // 8. OSSSC - Forest & Excise Demo Paper
        ExamPaperEntity(
            paperId = "DEMO_OSSSC_FOREST",
            board = "OSSSC",
            categoryId = "OSSSC_FOREST",
            sectionType = "MOCK",
            filterTag = "FOREST",
            title = "Forest & Excise – 2023 Paper",
            subtitle = "100 Questions • 120 Minutes",
            headlineMeta = "Environment, Forest Rules & GK Demo MCQ Paper",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 144,
            isDownloaded = false
        ),
        // 9. Current Affairs Demo Paper (1 demo data in Current Affairs section)
        ExamPaperEntity(
            paperId = "DEMO_CA_2026",
            board = "CA",
            categoryId = "OSSC_CGLRE",
            sectionType = "CURRENT_AFFAIRS",
            filterTag = "Daily",
            title = "Odisha Announces New Industrial Policy 2026",
            subtitle = "30 Nov 2026 • Current Affairs MCQ Test",
            headlineMeta = "30 Nov 2026",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 60,
            sizeKb = 112,
            isDownloaded = false
        ),
        // 10. Notification Demo Paper (1 demo data in Notifications section)
        ExamPaperEntity(
            paperId = "DEMO_NOTIF_2026",
            board = "OPSC",
            categoryId = "OPSC_ASO",
            sectionType = "NOTIFICATION",
            filterTag = "OPSC",
            title = "OPSC ASO 2026 – Notification Released",
            subtitle = "30 Nov 2026 • Official Pattern MCQ Test",
            headlineMeta = "30 Nov 2026",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 120,
            sizeKb = 126,
            isDownloaded = false
        ),
        // 11. Shop Demo Paper (1 demo data per Shop Subject: ODIA, ENGLISH, GK, MATH)
        ExamPaperEntity(
            paperId = "DEMO_SHOP_ODIA",
            board = "SHOP",
            categoryId = "OSSC_CGLRE",
            sectionType = "SHOP",
            filterTag = "ODIA",
            title = "ODIA",
            subtitle = "Books, eNotes & Practice Sets",
            headlineMeta = "Odia Grammar & Literature Offline MCQ Set",
            totalQuestionsLabel = 100,
            actualMcqCount = 20,
            totalMarks = 100,
            durationMinutes = 90,
            sizeKb = 118,
            isDownloaded = false
        ),
        // 12..20 Subject-wise Mock Practice Sets
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_ENGLISH",
            board = "SUBJECT",
            categoryId = "SUBJ_ENGLISH",
            sectionType = "SUBJECT",
            filterTag = "ENGLISH",
            title = "English – Full Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Grammar, Vocabulary & Comprehension Practice MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 96,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_ODIA",
            board = "SUBJECT",
            categoryId = "SUBJ_ODIA",
            sectionType = "SUBJECT",
            filterTag = "ODIA",
            title = "Odia – Full Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Odia Grammar (ବ୍ୟାକରଣ) & Literature MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 102,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_GK",
            board = "SUBJECT",
            categoryId = "SUBJ_GK",
            sectionType = "SUBJECT",
            filterTag = "GK",
            title = "General Knowledge – Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Static & Current National GK MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 98,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_ODISHA_GK",
            board = "SUBJECT",
            categoryId = "SUBJ_ODISHA_GK",
            sectionType = "SUBJECT",
            filterTag = "ODISHA_GK",
            title = "Odisha GK – Full Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Odisha Culture, Districts, Temples & Schemes MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 104,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_ECONOMICS",
            board = "SUBJECT",
            categoryId = "SUBJ_ECONOMICS",
            sectionType = "SUBJECT",
            filterTag = "ECONOMICS",
            title = "Economics – Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Indian Economy, RBI & State Budget MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 94,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_COMPUTER",
            board = "SUBJECT",
            categoryId = "SUBJ_COMPUTER",
            sectionType = "SUBJECT",
            filterTag = "COMPUTER",
            title = "Computer Awareness – Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "MS Office, Shortcuts, Networking & OS MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 92,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_HISTORY",
            board = "SUBJECT",
            categoryId = "SUBJ_HISTORY",
            sectionType = "SUBJECT",
            filterTag = "HISTORY",
            title = "History – Full Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Odisha & Indian History Exam MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 100,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_POLITY",
            board = "SUBJECT",
            categoryId = "SUBJ_POLITY",
            sectionType = "SUBJECT",
            filterTag = "POLITY",
            title = "Indian Polity – Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Constitution, Parliament & Panchayati Raj MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 98,
            isDownloaded = false
        ),
        ExamPaperEntity(
            paperId = "DEMO_SUBJ_GEOGRAPHY",
            board = "SUBJECT",
            categoryId = "SUBJ_GEOGRAPHY",
            sectionType = "SUBJECT",
            filterTag = "GEOGRAPHY",
            title = "Geography – Full Practice Set",
            subtitle = "50 Questions • 45 Minutes",
            headlineMeta = "Odisha & Indian Physical Geography MCQs",
            totalQuestionsLabel = 50,
            actualMcqCount = 20,
            totalMarks = 50,
            durationMinutes = 45,
            sizeKb = 96,
            isDownloaded = false
        )
    )

    // Generates the 20 exam-style MCQs locally when a user downloads any MCQ pack for offline use.
    // Question 12 is strictly the exact question from Screens 14 & 17:
    // "Q12. Which of the following is the capital of Odisha?" -> (A) Cuttack (B) Bhubaneswar (C) Puri (D) Rourkela
    fun buildQuestionsForPaper(paperId: String): List<McqQuestionEntity> {
        val baseQuestions = listOf(
            McqSeed(
                number = 1,
                subject = "Odisha GK",
                qEn = "Which famous temple in Odisha is also known as the 'Black Pagoda' by early European mariners?",
                qOr = "ଓଡ଼ିଶାର କେଉଁ ପ୍ରସିଦ୍ଧ ମନ୍ଦିରକୁ ଇଉରୋପୀୟ ନାବିକମାନେ 'ବ୍ଲାକ୍ ପାଗୋଡ଼ା' କହୁଥିଲେ?",
                a = "Jagannath Temple, Puri",
                b = "Sun Temple, Konark",
                c = "Lingaraj Temple, Bhubaneswar",
                d = "Mukteshwar Temple, Bhubaneswar",
                correct = 1,
                exp = "The 13th-century Konark Sun Temple built by King Narasimhadeva I was called the Black Pagoda due to its dark stone tower visible from the Bay of Bengal."
            ),
            McqSeed(
                number = 2,
                subject = "Odisha History",
                qEn = "In which year was Odisha formed as a separate province on a linguistic basis during British rule?",
                qOr = "ଭାଷା ଭିତ୍ତିରେ ଓଡ଼ିଶା କେଉଁ ମସିହାରେ ଏକ ସ୍ୱତନ୍ତ୍ର ପ୍ରଦେଶ ଭାବରେ ଗଠିତ ହୋଇଥିଲା?",
                a = "1 April 1936",
                b = "15 August 1947",
                c = "26 January 1950",
                d = "1 April 1912",
                correct = 0,
                exp = "Odisha became the first state in British India created on a linguistic basis on 1 April 1936, celebrated annually as Utkal Divas."
            ),
            McqSeed(
                number = 3,
                subject = "Odisha Geography",
                qEn = "Chilika Lake, the largest coastal lagoon in India, spreads across which three districts of Odisha?",
                qOr = "ଭାରତର ବୃହତ୍ତମ ଉପକୂଳ ହ୍ରଦ ଚିଲିକା ଓଡ଼ିଶାର କେଉଁ ତିନୋଟି ଜିଲ୍ଲାରେ ବିସ୍ତୃତ?",
                a = "Cuttack, Puri and Kendrapara",
                b = "Puri, Khordha and Ganjam",
                c = "Balasore, Bhadrak and Jajpur",
                d = "Ganjam, Gajapati and Rayagada",
                correct = 1,
                exp = "Chilika Lake spans across Puri, Khordha, and Ganjam districts at the mouth of the Daya River."
            ),
            McqSeed(
                number = 4,
                subject = "Odia Literature",
                qEn = "Who was the first Odia writer to receive the prestigious Jnanpith Award?",
                qOr = "ମର୍ଯ୍ୟାଦାଜନକ ଜ୍ଞାନପୀଠ ପୁରସ୍କାର ପାଇଥିବା ପ୍ରଥମ ଓଡ଼ିଆ ସାହିତ୍ୟିକ କିଏ?",
                a = "Fakir Mohan Senapati",
                b = "Gopinath Mohanty",
                c = "Sachidananda Routray",
                d = "Sitakant Mahapatra",
                correct = 1,
                exp = "Gopinath Mohanty won the Jnanpith Award in 1973 for his landmark novel 'Mati Matala'."
            ),
            McqSeed(
                number = 5,
                subject = "Polity & Governance",
                qEn = "How many seats are allocated to Odisha in the Lok Sabha (House of the People)?",
                qOr = "ଲୋକସഭାରେ ଓଡ଼ିଶା ପାଇଁ କେତୋଟି ଆସନ ସଂରକ୍ଷିତ ଅଛି?",
                a = "10 Seats",
                b = "21 Seats",
                c = "147 Seats",
                d = "25 Seats",
                correct = 1,
                exp = "Odisha sends 21 members to the Lok Sabha, 10 members to the Rajya Sabha, and has 147 seats in the State Legislative Assembly."
            ),
            McqSeed(
                number = 6,
                subject = "Odisha Geography",
                qEn = "Which is the highest mountain peak in the state of Odisha?",
                qOr = "ଓଡ଼ିଶାର ସର୍ବୋଚ୍ଚ ପର୍ବତ ଶୃଙ୍ଗର ନାମ କ’ଣ?",
                a = "Mahendragiri",
                b = "Deomali",
                c = "Malayagiri",
                d = "Niyamgiri",
                correct = 1,
                exp = "Deomali in the Koraput district of the Eastern Ghats is the highest mountain peak in Odisha at an elevation of about 1,672 metres."
            ),
            McqSeed(
                number = 7,
                subject = "General Science",
                qEn = "Bhitarkanika National Park in Kendrapara district is globally renowned for the conservation of which species?",
                qOr = "କେନ୍ଦ୍ରାପଡ଼ା ଜିଲ୍ଲାର ଭିତରକନିକା ଜାତୀୟ ଉଦ୍ୟାନ କେଉଁ ପ୍ରାଣୀର ସଂରକ୍ଷଣ ପାଇଁ ବିଶ୍ୱ ప్రସିଦ୍ଧ?",
                a = "Saltwater Crocodile",
                b = "Asiatic Lion",
                c = "One-horned Rhinoceros",
                d = "Snow Leopard",
                correct = 0,
                exp = "Bhitarkanika Mangrove ecosystem is famous for its giant Saltwater Crocodiles (Crocodylus porosus) and adjacent Gahirmatha Olive Ridley turtle rookery."
            ),
            McqSeed(
                number = 8,
                subject = "Quantitative Aptitude",
                qEn = "A train 180 meters long crosses a platform 120 meters long in 15 seconds. What is the speed of the train in km/hr?",
                qOr = "୧୮୦ ମିଟର ଲମ୍ବ ଏକ ଟ୍ରେନ୍ ୧୨୦ ମିଟର ପ୍ଲାଟଫର୍ମକୁ ୧୫ ସେକେଣ୍ଡରେ ଅତିକ୍ରମ କରେ। ଟ୍ରେନର ବେଗ ଘଣ୍ଟା ପ୍ରତି କେତେ କି.ମି.?",
                a = "54 km/hr",
                b = "60 km/hr",
                c = "72 km/hr",
                d = "80 km/hr",
                correct = 2,
                exp = "Total distance = 180 + 120 = 300 m. Speed = 300 / 15 = 20 m/s. Converting to km/hr: 20 × (18/5) = 72 km/hr."
            ),
            McqSeed(
                number = 9,
                subject = "English Grammar",
                qEn = "Choose the correct passive voice of: 'The Commission published the CGLRE merit list yesterday.'",
                qOr = "ସଠିକ୍ Passive Voice ବାଛନ୍ତୁ: 'The Commission published the CGLRE merit list yesterday.'",
                a = "The CGLRE merit list is published by the Commission yesterday.",
                b = "The CGLRE merit list was published by the Commission yesterday.",
                c = "The CGLRE merit list had been published yesterday.",
                d = "The CGLRE merit list has been published by the Commission.",
                correct = 1,
                exp = "Simple past active ('published') converts to 'was/were + past participle' ('was published') in passive voice."
            ),
            McqSeed(
                number = 10,
                subject = "Odisha History",
                qEn = "Who led the Paika Rebellion (Paika Bidroha) of 1817 against the British East India Company in Khurda?",
                qOr = "୧୮୧୭ ମସିହାରେ ଖୋର୍ଦ୍ଧାରେ ଇଂରେଜମାନଙ୍କ ବିରୁଦ୍ଧରେ ପାଇକ ବିଦ୍ରୋହର ନେତୃତ୍ୱ କିଏ ନେଇଥିଲେ?",
                a = "Veer Surendra Sai",
                b = "Buxi Jagabandhu",
                c = "Chakhi Khuntia",
                d = "Jayee Rajguru",
                correct = 1,
                exp = "Buxi Jagabandhu Bidyadhar Mohapatra Bhramarabar Rai led the historic Paika Rebellion of 1817 in Khurda."
            ),
            McqSeed(
                number = 11,
                subject = "Odisha Economy",
                qEn = "Hirakud Dam, the longest earthen dam in the world, is built across which major river of Odisha?",
                qOr = "ବିଶ୍ୱର ଦୀର୍ଘତମ ମାଟି ବନ୍ଧ ହୀରାକୁଦ ଓଡ଼ିଶାର କେଉଁ ପ୍ରମୁଖ ନଦୀ ଉପରେ ନିର୍ମିତ?",
                a = "Brahmani River",
                b = "Mahanadi River",
                c = "Baitarani River",
                d = "Subarnarekha River",
                correct = 1,
                exp = "Hirakud Dam is built across the Mahanadi River near Sambalpur and was inaugurated in 1957."
            ),
            // EXACT QUESTION 12 FROM SCREENSHOTS 14 & 17
            McqSeed(
                number = 12,
                subject = "Odisha GK",
                qEn = "Which of the following is the capital of Odisha?",
                qOr = "ନିମ୍ନଲିଖିତ ମଧ୍ୟରୁ କେଉଁଟି ଓଡ଼ିଶାର ରାଜଧାନୀ ଅଟେ?",
                a = "Cuttack",
                b = "Bhubaneswar",
                c = "Puri",
                d = "Rourkela",
                correct = 1,
                exp = "Bhubaneswar is the capital of Odisha. It is a planned city and the administrative, cultural and educational hub of the state."
            ),
            McqSeed(
                number = 13,
                subject = "Reasoning",
                qEn = "Find the missing number in the series: 4, 9, 19, 39, 79, ?",
                qOr = "କ୍ରମରେ ଲୁଚି ରହିଥିବା ସଂଖ୍ୟାଟି ନିର୍ଣ୍ଣୟ କରନ୍ତୁ: 4, 9, 19, 39, 79, ?",
                a = "149",
                b = "159",
                c = "161",
                d = "158",
                correct = 1,
                exp = "Each term follows the pattern (× 2 + 1): 4×2+1=9, 9×2+1=19, 19×2+1=39, 39×2+1=79, and 79×2+1 = 159."
            ),
            McqSeed(
                number = 14,
                subject = "Odia Grammar",
                qEn = "In Odia grammar (ଓଡ଼ିଆ ବ୍ୟାକରଣ), how many Vibhaktis (ବିଭକ୍ତି) are used in sentence case formations?",
                qOr = "ଓଡ଼ିଆ ବ୍ୟାକରଣରେ ବିଭକ୍ତି କେତେ ପ୍ରକାରର ଅଟେ?",
                a = "5 Types (୫ ପ୍ରକାର)",
                b = "6 Types (୬ ପ୍ରକାର)",
                c = "7 Types (୭ ପ୍ରକାର)",
                d = "8 Types (୮ ପ୍ରକାର)",
                correct = 2,
                exp = "Odia grammar recognizes 7 Vibhaktis: Prathama, Dwitiya, Trutiya, Chaturthi, Panchami, Shashthi, and Saptami."
            ),
            McqSeed(
                number = 15,
                subject = "Computer Awareness",
                qEn = "Which shortcut key combination is used to insert a new slide in a Microsoft PowerPoint presentation?",
                qOr = "ଏମ୍.ଏସ୍. ପାୱାରପଏଣ୍ଟରେ ନୂତନ ସ୍ଲାଇଡ୍ ଯୋଡ଼ିବା ପାଇଁ କେଉଁ ସର୍ଟକଟ୍ କି ବ୍ୟବହୃତ ହୁଏ?",
                a = "Ctrl + N",
                b = "Ctrl + M",
                c = "Ctrl + S",
                d = "Alt + N",
                correct = 1,
                exp = "In MS PowerPoint, Ctrl + M inserts a new blank slide into the current presentation, while Ctrl + N creates a new presentation file."
            ),
            McqSeed(
                number = 16,
                subject = "Odisha Culture",
                qEn = "Sambalpuri Ikat handloom sarees are famous for which traditional tie-and-dye weaving technique?",
                qOr = "ସମ୍ବଲପୁରୀ ଶାଢ଼ୀ କେଉଁ ପାରମ୍ପରିକ ବାନ୍ଧ କଳା ବୁଣା ଶୈଳୀ ପାଇଁ ପ୍ରସିଦ୍ଧ?",
                a = "Bandhakala (Baandha)",
                b = "Chikankari",
                c = "Phulkari",
                d = "Kalamkari",
                correct = 0,
                exp = "Bandhakala (tie-dye before weaving) is the hallmark of Sambalpuri Ikat textiles from Western Odisha."
            ),
            McqSeed(
                number = 17,
                subject = "Current Affairs",
                qEn = "Which major port of Odisha became one of India's top cargo-handling major ports in FY 2025-26?",
                qOr = "ଓଡ଼ିଶାର କେଉଁ ପ୍ରମୁଖ ବନ୍ଦର ଭାରତର ସର୍ବାଧିକ ପଣ୍ୟ କାରବାର କରୁଥିବା ବନ୍ଦର ମଧ୍ୟରୁ ଅନ୍ୟତମ ହୋଇଛି?",
                a = "Paradip Port",
                b = "Gopalpur Port",
                c = "Dhamra Port",
                d = "Astaranga Port",
                correct = 0,
                exp = "Paradip Port in Jagatsinghpur district is Odisha's only Major Port and leads India's coastal cargo handling volume."
            ),
            McqSeed(
                number = 18,
                subject = "Quantitative Aptitude",
                qEn = "If the ratio of cost price to selling price of an article is 5 : 6, what is the profit percentage?",
                qOr = "ଯଦି କ୍ରୟ ମୂଲ୍ୟ ଓ ବିକ୍ରୟ ମୂଲ୍ୟର ଅନୁପାତ 5 : 6 ହୁଏ, ତେବେ ଲାଭ ଶତକଡ଼ା କେତେ?",
                a = "15%",
                b = "20%",
                c = "25%",
                d = "16.67%",
                correct = 1,
                exp = "Profit = (6 - 5) = 1 unit on Cost Price 5. Profit % = (1 / 5) × 100 = 20%."
            ),
            McqSeed(
                number = 19,
                subject = "Odisha Geography",
                qEn = "Similipal Biosphere Reserve, a UNESCO biosphere reserve, is located in which district of Odisha?",
                qOr = "ୟୁନେସ୍କୋ ଜୈବমଣ୍ଡଳ ମାନ୍ୟତା ପାଇଥିବା ଶିମିଳିପାଳ ଓଡ଼ିଶାର କେଉଁ ଜିଲ୍ଲାରେ ଅବସ୍ଥିତ?",
                a = "Mayurbhanj",
                b = "Sundargarh",
                c = "Kandhamal",
                d = "Keonjhar",
                correct = 0,
                exp = "Similipal National Park and Tiger Reserve is located in Mayurbhanj district and is famous for melanistic tigers and Barehipani waterfall."
            ),
            McqSeed(
                number = 20,
                subject = "Odisha History",
                qEn = "Which ancient ruler of Kalinga engraved the famous Hathigumpha Inscription at Udayagiri hills near Bhubaneswar?",
                qOr = "ଭୁବନେଶ୍ୱର ନିକଟସ୍ଥ ଉଦୟଗିରିର ପ୍ରସିଦ୍ଧ ହାତୀଗୁମ୍ଫା ଶିଳାଲେଖ କଳିଙ୍ଗର କେଉଁ ସମ୍ରାଟ ଖୋଦେଇ କରିଥିଲେ?",
                a = "Emperor Kharavela",
                b = "Emperor Ashoka",
                c = "Kapilendra Deva",
                d = "Anantavarman Chodagangadeva",
                correct = 0,
                exp = "Emperor Kharavela of the Mahameghavahana dynasty inscribed the 17-line Prakrit Hathigumpha inscription at Udayagiri in the 1st century BCE."
            )
        )

        return baseQuestions.map { seed ->
            McqQuestionEntity(
                paperId = paperId,
                questionNumber = seed.number,
                subject = seed.subject,
                questionText = seed.qEn,
                questionTextOdia = seed.qOr,
                optionA = seed.a,
                optionB = seed.b,
                optionC = seed.c,
                optionD = seed.d,
                correctOptionIndex = seed.correct,
                explanation = seed.exp,
                isBookmarked = false
            )
        }
    }

    private data class McqSeed(
        val number: Int,
        val subject: String,
        val qEn: String,
        val qOr: String,
        val a: String,
        val b: String,
        val c: String,
        val d: String,
        val correct: Int,
        val exp: String
    )
}
