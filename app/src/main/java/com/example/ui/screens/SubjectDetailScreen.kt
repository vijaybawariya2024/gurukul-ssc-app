package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.OfflineBolt
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterDef
import com.example.data.model.ExamMode
import com.example.data.model.ExamTier
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.SubjectCategory
import com.example.data.model.SubjectDef
import com.example.data.syllabus.MaharashtraSscSyllabus
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldCorrect
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDark
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.ui.theme.SaffronOrange

@Composable
fun SubjectDetailScreen(
    subject: SubjectDef,
    medium: Medium,
    isProUnlocked: Boolean,
    cachedPaperKeys: Set<String>,
    cacheKeyProvider: (SubjectDef, ExamTier, ChapterDef?) -> String,
    onBack: () -> Unit,
    onStartAiExam: (SubjectDef, ExamTier, ChapterDef?, Boolean) -> Unit,
    onStartOfflinePreview: (SubjectDef, ExamTier, ChapterDef?) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val strings = LocalizedStrings.forMedium(medium)
    var selectedMode by rememberSaveable(subject.id) { mutableStateOf(ExamMode.OBJECTIVE_MCQ) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 64.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header with back arrow and subject banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(RoyalBlue, RoyalBlueDark)))
                            .padding(12.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = onBack,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("subject_back_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = strings.backButton,
                                        tint = Color.White
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    val subjectContentMedium = subject.contentMedium(medium)
                                    Text(
                                        text = subject.textbookLabel.get(subjectContentMedium),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = AcademicGold,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = subject.name.get(subjectContentMedium),
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = Color.White.copy(alpha = 0.16f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = strings.chaptersCountFormat(subject.chapters.size),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                                Surface(
                                    color = AcademicGold.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "✓ ${strings.zeroNegativeMarking}",
                                        color = AcademicGold,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Dual Exam Mode Selector (Mode A: Objective MCQ vs Mode B: Board Pattern)
            item {
                DualExamModeSelector(
                    selectedMode = selectedMode,
                    objectiveLabel = strings.modeObjectiveTab,
                    boardPatternLabel = strings.modeBoardPatternTab,
                    onSelectMode = { selectedMode = it }
                )
            }

            if (selectedMode == ExamMode.OBJECTIVE_MCQ) {
                // Full Subject Exam Formats Section (Mode A: Objective MCQ)
                item {
                    Text(
                        text = strings.examTypesHeading,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                // 1. FREE Full Subject Mock Test (10 Marks | 20 Qs | 0.5 each | 20 Min)
                item {
                    val isMockCached = cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.MOCK_10, null))
                    FullSubjectExamCard(
                        title = strings.mock10Title,
                        specLine = strings.examSpecFormat(20, 10, 20),
                        marksEachLine = strings.marksEachFormat("0.5"),
                        isFree = true,
                        isUnlocked = true,
                        isCached = isMockCached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = strings.freeMockBadge,
                        primaryCta = strings.startAiExam,
                        secondaryCta = strings.offlinePreview,
                        freshPaperCta = null,
                        onPrimaryClick = { onStartAiExam(subject, ExamTier.MOCK_10, null, false) },
                        onSecondaryClick = { onStartOfflinePreview(subject, ExamTier.MOCK_10, null) },
                        onFreshPaperClick = null,
                        testTag = "start_mock_10_button"
                    )
                }

                // 2. Full Subject Half-Board Exam (50 Marks | 50 Qs | 1 each | 60 Min) - PRO
                item {
                    val isFull50Cached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.FULL_50, null))
                    FullSubjectExamCard(
                        title = strings.full50Title,
                        specLine = strings.examSpecFormat(50, 50, 60),
                        marksEachLine = strings.marksEachFormat("1"),
                        isFree = false,
                        isUnlocked = isProUnlocked,
                        isCached = isFull50Cached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = if (isProUnlocked) strings.unlockedBadge else strings.lockedBadge,
                        primaryCta = if (isProUnlocked) strings.startAiExam else strings.unlockWithPro,
                        secondaryCta = null,
                        freshPaperCta = if (isFull50Cached) strings.generateFreshPaperButton else null,
                        onPrimaryClick = { onStartAiExam(subject, ExamTier.FULL_50, null, false) },
                        onSecondaryClick = null,
                        onFreshPaperClick = if (isFull50Cached) {
                            { onStartAiExam(subject, ExamTier.FULL_50, null, true) }
                        } else null,
                        testTag = "start_full_50_button"
                    )
                }

                // 3. Full Subject Mega Board Exam (100 Marks | 100 Qs | 1 mark each | 120 Min) - PRO
                item {
                    val isMegaCached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.MEGA_100, null))
                    FullSubjectExamCard(
                        title = strings.mega100Title,
                        specLine = strings.examSpecFormat(100, 100, 120),
                        marksEachLine = strings.marksEachFormat("1"),
                        isFree = false,
                        isUnlocked = isProUnlocked,
                        isCached = isMegaCached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = if (isProUnlocked) strings.unlockedBadge else strings.lockedBadge,
                        primaryCta = if (isProUnlocked) strings.startAiExam else strings.unlockWithPro,
                        secondaryCta = null,
                        freshPaperCta = if (isMegaCached) strings.generateFreshPaperButton else null,
                        onPrimaryClick = { onStartAiExam(subject, ExamTier.MEGA_100, null, false) },
                        onSecondaryClick = null,
                        onFreshPaperClick = if (isMegaCached) {
                            { onStartAiExam(subject, ExamTier.MEGA_100, null, true) }
                        } else null,
                        testTag = "start_mega_100_button"
                    )
                }

                // Chapter-wise Tests Section Heading
                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.chapterListHeading,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = if (isProUnlocked) EmeraldContainer else SaffronContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (isProUnlocked) strings.unlockedBadge else strings.proBadge,
                                color = if (isProUnlocked) EmeraldCorrect else SaffronDark,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    val chapterBadgeText = when (medium) {
                        Medium.MARATHI -> "२५ गुण | २५ प्रश्न • ३० मिनिटे"
                        Medium.HINDI -> "25 अंक | 25 प्रश्न • 30 मिनट"
                        Medium.ENGLISH -> "25 Marks | 25 Questions • 30 Min"
                    }
                    Text(
                        text = "${strings.chapterTestTitle}: $chapterBadgeText (${strings.marksEachFormat("1")})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Complete Official Chapters List (Objective MCQ)
                items(
                    items = subject.chapters,
                    key = { "obj_${it.id}" }
                ) { chapter ->
                    val isChapCached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.CHAPTER_WISE, chapter))
                    val chapterBadgeLabel = when (medium) {
                        Medium.MARATHI -> "२५ गुण | २५ प्रश्न"
                        Medium.HINDI -> "25 अंक | 25 प्रश्न"
                        Medium.ENGLISH -> "25 Marks | 25 Questions"
                    }
                    ChapterItemCard(
                        subject = subject,
                        chapter = chapter,
                        medium = medium,
                        isProUnlocked = isProUnlocked,
                        isCached = isChapCached,
                        cachedBadgeText = strings.instantCachedBadge,
                        chapterTestSpec = "$chapterBadgeLabel • ${ExamTier.CHAPTER_WISE.durationMinutes} ${
                            when (medium) {
                                Medium.MARATHI -> "मिनिटे"
                                Medium.HINDI -> "मिनट"
                                Medium.ENGLISH -> "Min"
                            }
                        }",
                        startAiLabel = if (isProUnlocked) strings.startAiExam else strings.lockedBadge,
                        freshPaperLabel = strings.generateFreshPaperButton,
                        offlinePreviewLabel = strings.offlinePreview,
                        onStartChapterAi = { onStartAiExam(subject, ExamTier.CHAPTER_WISE, chapter, false) },
                        onStartChapterFresh = { onStartAiExam(subject, ExamTier.CHAPTER_WISE, chapter, true) },
                        onStartChapterOffline = { onStartOfflinePreview(subject, ExamTier.CHAPTER_WISE, chapter) }
                    )
                }
            } else {
                // Mode B: Board Exam Pattern & Model Solutions (2M, 3M, 5M, 10M, 15M)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = strings.examTypesHeading,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            color = RoyalBlueContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = strings.boardModeSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = RoyalBlueDark,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                            )
                        }
                    }
                }

                // 1. FREE Official Subject Board Model Paper (40 Marks for Math/Sci/SST, 80 Marks for Languages)
                item {
                    val officialTier = subject.officialBoardTier()
                    val isOfficialCached = cachedPaperKeys.contains(cacheKeyProvider(subject, officialTier, null))
                    val isLang = subject.category == SubjectCategory.LANGUAGE
                    val officialTitle = if (isLang) strings.boardModel80Title else strings.boardModel40Title
                    val weightageLine = if (isLang) "2M / 3M / 5M / 10M / 15M" else "2M / 3M / 5M"

                    FullSubjectExamCard(
                        title = officialTitle,
                        specLine = boardPaperSpecLine(medium, officialTier.maxMarks.toInt(), officialTier.durationMinutes),
                        marksEachLine = weightageLine,
                        isFree = true,
                        isUnlocked = true,
                        isCached = isOfficialCached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = strings.boardModelBadge,
                        primaryCta = strings.startAiExam,
                        secondaryCta = strings.offlinePreview,
                        freshPaperCta = if (isOfficialCached) strings.generateFreshPaperButton else null,
                        onPrimaryClick = { onStartAiExam(subject, officialTier, null, false) },
                        onSecondaryClick = { onStartOfflinePreview(subject, officialTier, null) },
                        onFreshPaperClick = if (isOfficialCached) {
                            { onStartAiExam(subject, officialTier, null, true) }
                        } else null,
                        testTag = "start_board_official_button"
                    )
                }

                // 2. Pro Board Pattern 50-Mark Paper
                item {
                    val isBoard50Cached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.BOARD_50, null))
                    val isLang = subject.category == SubjectCategory.LANGUAGE
                    FullSubjectExamCard(
                        title = strings.board50Title,
                        specLine = boardPaperSpecLine(medium, ExamTier.BOARD_50.maxMarks.toInt(), ExamTier.BOARD_50.durationMinutes),
                        marksEachLine = if (isLang) "2M / 3M / 5M / 10M / 15M" else "2M / 3M / 5M / 10M",
                        isFree = false,
                        isUnlocked = isProUnlocked,
                        isCached = isBoard50Cached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = if (isProUnlocked) strings.unlockedBadge else strings.lockedBadge,
                        primaryCta = if (isProUnlocked) strings.startAiExam else strings.unlockWithPro,
                        secondaryCta = null,
                        freshPaperCta = if (isBoard50Cached) strings.generateFreshPaperButton else null,
                        onPrimaryClick = { onStartAiExam(subject, ExamTier.BOARD_50, null, false) },
                        onSecondaryClick = null,
                        onFreshPaperClick = if (isBoard50Cached) {
                            { onStartAiExam(subject, ExamTier.BOARD_50, null, true) }
                        } else null,
                        testTag = "start_board_50_button"
                    )
                }

                // 3. Pro Mega Board Pattern 100-Mark Paper
                item {
                    val isBoard100Cached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.BOARD_100, null))
                    val isLang = subject.category == SubjectCategory.LANGUAGE
                    FullSubjectExamCard(
                        title = strings.board100Title,
                        specLine = boardPaperSpecLine(medium, ExamTier.BOARD_100.maxMarks.toInt(), ExamTier.BOARD_100.durationMinutes),
                        marksEachLine = if (isLang) "2M / 3M / 5M / 10M / 15M" else "2M / 3M / 5M / 10M",
                        isFree = false,
                        isUnlocked = isProUnlocked,
                        isCached = isBoard100Cached,
                        cachedBadgeText = strings.instantCachedBadge,
                        badgeText = if (isProUnlocked) strings.unlockedBadge else strings.lockedBadge,
                        primaryCta = if (isProUnlocked) strings.startAiExam else strings.unlockWithPro,
                        secondaryCta = null,
                        freshPaperCta = if (isBoard100Cached) strings.generateFreshPaperButton else null,
                        onPrimaryClick = { onStartAiExam(subject, ExamTier.BOARD_100, null, false) },
                        onSecondaryClick = null,
                        onFreshPaperClick = if (isBoard100Cached) {
                            { onStartAiExam(subject, ExamTier.BOARD_100, null, true) }
                        } else null,
                        testTag = "start_board_100_button"
                    )
                }

                // Chapter-wise Board Pattern Sets (25 Marks • 45 Min • 1M/2M/3M/5M)
                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.chapterListHeading,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = if (isProUnlocked) EmeraldContainer else SaffronContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (isProUnlocked) strings.unlockedBadge else strings.proBadge,
                                color = if (isProUnlocked) EmeraldCorrect else SaffronDark,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Text(
                        text = "${strings.boardChapterTitle} • ${boardPaperSpecLine(medium, 25, ExamTier.BOARD_CHAPTER.durationMinutes)} • 2M / 3M / 5M",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(
                    items = subject.chapters,
                    key = { "board_${it.id}" }
                ) { chapter ->
                    val isChapCached = isProUnlocked && cachedPaperKeys.contains(cacheKeyProvider(subject, ExamTier.BOARD_CHAPTER, chapter))
                    ChapterItemCard(
                        subject = subject,
                        chapter = chapter,
                        medium = medium,
                        isProUnlocked = isProUnlocked,
                        isCached = isChapCached,
                        cachedBadgeText = strings.instantCachedBadge,
                        chapterTestSpec = "${boardPaperSpecLine(medium, 25, ExamTier.BOARD_CHAPTER.durationMinutes)} • 2M / 3M / 5M",
                        startAiLabel = if (isProUnlocked) strings.startAiExam else strings.lockedBadge,
                        freshPaperLabel = strings.generateFreshPaperButton,
                        offlinePreviewLabel = strings.offlinePreview,
                        onStartChapterAi = { onStartAiExam(subject, ExamTier.BOARD_CHAPTER, chapter, false) },
                        onStartChapterFresh = { onStartAiExam(subject, ExamTier.BOARD_CHAPTER, chapter, true) },
                        onStartChapterOffline = { onStartOfflinePreview(subject, ExamTier.BOARD_CHAPTER, chapter) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun DualExamModeSelector(
    selectedMode: ExamMode,
    objectiveLabel: String,
    boardPatternLabel: String,
    onSelectMode: (ExamMode) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val isObjective = selectedMode == ExamMode.OBJECTIVE_MCQ
            Button(
                onClick = { onSelectMode(ExamMode.OBJECTIVE_MCQ) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("mode_objective_tab"),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isObjective) RoyalBlue else Color.Transparent,
                    contentColor = if (isObjective) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = if (isObjective) 2.dp else 0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Quiz,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = objectiveLabel,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            val isBoard = selectedMode == ExamMode.BOARD_PATTERN
            Button(
                onClick = { onSelectMode(ExamMode.BOARD_PATTERN) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("mode_board_pattern_tab"),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isBoard) SaffronOrange else Color.Transparent,
                    contentColor = if (isBoard) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = if (isBoard) 2.dp else 0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = boardPatternLabel,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun boardPaperSpecLine(medium: Medium, marks: Int, minutes: Int): String = when (medium) {
    Medium.MARATHI -> "$marks गुण • $minutes मिनिटे"
    Medium.HINDI -> "$marks अंक • $minutes मिनट"
    Medium.ENGLISH -> "$marks Marks • $minutes Min"
}

@Composable
private fun FullSubjectExamCard(
    title: String,
    specLine: String,
    marksEachLine: String,
    isFree: Boolean,
    isUnlocked: Boolean,
    isCached: Boolean,
    cachedBadgeText: String,
    badgeText: String,
    primaryCta: String,
    secondaryCta: String?,
    freshPaperCta: String?,
    onPrimaryClick: () -> Unit,
    onSecondaryClick: (() -> Unit)?,
    onFreshPaperClick: (() -> Unit)?,
    testTag: String
) {
    val borderColor = when {
        isFree -> EmeraldCorrect.copy(alpha = 0.55f)
        isUnlocked -> RoyalBlue.copy(alpha = 0.45f)
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isFree) 3.dp else 1.dp),
        border = BorderStroke(1.2.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "$specLine • $marksEachLine",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Surface(
                        color = when {
                            isFree || isUnlocked -> EmeraldContainer
                            else -> SaffronContainer
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = when {
                                    isFree -> Icons.Default.Bolt
                                    isUnlocked -> Icons.Default.LockOpen
                                    else -> Icons.Default.Lock
                                },
                                contentDescription = null,
                                tint = if (isFree || isUnlocked) EmeraldCorrect else SaffronDark,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isFree || isUnlocked) EmeraldCorrect else SaffronDark
                            )
                        }
                    }
                    if (isCached) {
                        Surface(
                            color = RoyalBlue.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "⚡ $cachedBadgeText",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBlue,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onPrimaryClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag(testTag),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFree || isUnlocked) RoyalBlue else SaffronOrange,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = if (isFree || isUnlocked) Icons.Default.AutoAwesome else Icons.Default.Lock,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = primaryCta,
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }

                if (secondaryCta != null && onSecondaryClick != null) {
                    OutlinedButton(
                        onClick = onSecondaryClick,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("${testTag}_offline"),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, RoyalBlue)
                    ) {
                        Icon(
                            imageVector = Icons.Default.OfflineBolt,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = secondaryCta,
                            color = RoyalBlue,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    }
                }
            }

            if (freshPaperCta != null && onFreshPaperClick != null) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = onFreshPaperClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("${testTag}_fresh"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SaffronOrange)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        tint = SaffronDark,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = freshPaperCta,
                        color = SaffronDark,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ChapterItemCard(
    subject: SubjectDef,
    chapter: ChapterDef,
    medium: Medium,
    isProUnlocked: Boolean,
    isCached: Boolean,
    cachedBadgeText: String,
    chapterTestSpec: String,
    startAiLabel: String,
    freshPaperLabel: String,
    offlinePreviewLabel: String,
    onStartChapterAi: () -> Unit,
    onStartChapterFresh: () -> Unit,
    onStartChapterOffline: () -> Unit
) {
    val effectiveMedium = subject.contentMedium(medium)
    val sectionTag = chapter.sectionLabel?.get(effectiveMedium)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(RoyalBlue.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = chapter.number.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlue
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    if (sectionTag != null) {
                        Text(
                            text = sectionTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = SaffronDark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = MaharashtraSscSyllabus.formatChapterLabel(subject, chapter, medium),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = chapterTestSpec,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (isCached) {
                    Surface(
                        color = RoyalBlue.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "⚡ $cachedBadgeText",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlue,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartChapterAi,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("chapter_ai_${chapter.id}"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isProUnlocked) RoyalBlue else SaffronOrange,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = if (isProUnlocked) Icons.Default.AutoAwesome else Icons.Default.Lock,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = startAiLabel, style = MaterialTheme.typography.labelMedium)
                }

                OutlinedButton(
                    onClick = onStartChapterOffline,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("chapter_offline_${chapter.id}"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = offlinePreviewLabel, style = MaterialTheme.typography.labelMedium)
                }
            }

            if (isCached) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = onStartChapterFresh,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("chapter_fresh_${chapter.id}"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SaffronOrange)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        tint = SaffronDark,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = freshPaperLabel,
                        color = SaffronDark,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
