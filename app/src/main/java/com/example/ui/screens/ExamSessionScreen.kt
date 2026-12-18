package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.OfflineBolt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ExamMode
import com.example.data.model.ExamTier
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.QuestionSource
import com.example.ui.components.GurukulPlatformFooter
import com.example.ui.components.ProtectedPaidContentContainer
import com.example.ui.components.rememberFormattedSolution
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.BrightCorrectGreen
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CrimsonWrong
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldCorrect
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDark
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.ui.theme.SaffronOrange
import com.example.viewmodel.ActiveExamSession
import com.example.viewmodel.ExamFlowState

@Composable
fun ExamGeneratingScreen(
    state: ExamFlowState.Generating,
    onCancel: () -> Unit
) {
    BackHandler(onBack = onCancel)
    val strings = LocalizedStrings.forMedium(state.medium)

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.widthIn(max = 460.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(RoyalBlueContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    CircularProgressIndicator(color = SaffronOrange, strokeWidth = 3.5.dp)
                    Text(
                        text = strings.generatingExamTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "${state.subject.name.get(state.medium)} • ${strings.examSpecFormat(state.tier.questionCount, state.tier.maxMarks.toInt(), state.tier.durationMinutes)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlue,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = strings.generatingExamSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    OutlinedButton(
                        onClick = onCancel,
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text(strings.cancelButton)
                    }
                }
            }
        }
    }
}

@Composable
fun ExamGenerationErrorScreen(
    state: ExamFlowState.GenerationError,
    onRetry: () -> Unit,
    onUseOfflinePreview: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val strings = LocalizedStrings.forMedium(state.medium)

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.widthIn(max = 460.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = null,
                        tint = CrimsonWrong,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = state.subject.name.get(state.medium),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Surface(
                        color = CrimsonContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = state.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = CrimsonWrong,
                            modifier = Modifier.padding(12.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                    Button(
                        onClick = onRetry,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("retry_ai_exam_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.retryButton)
                    }
                    OutlinedButton(
                        onClick = onUseOfflinePreview,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("fallback_offline_preview_button")
                    ) {
                        Icon(Icons.Default.OfflineBolt, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.offlinePreview)
                    }
                    TextButton(onClick = onBack) {
                        Text(strings.backButton)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExamSessionScreen(
    session: ActiveExamSession,
    studentWatermark: String = "",
    onSelectOption: (Int, Int) -> Unit,
    onToggleFlag: (Int) -> Unit,
    onNavigateQuestion: (Int) -> Unit,
    onGenerateFreshPaper: () -> Unit,
    onSubmitExam: () -> Unit,
    onExitExam: () -> Unit
) {
    val strings = LocalizedStrings.forMedium(session.medium)
    var showSubmitDialog by remember { mutableStateOf(false) }
    var showExitDialog by remember { mutableStateOf(false) }
    var showPaletteSheet by remember { mutableStateOf(false) }

    BackHandler { showExitDialog = true }

    val question = session.questions.getOrNull(session.currentIndex) ?: return
    val selectedOpt = session.selectedAnswers[session.currentIndex]
    val hasAnswered = selectedOpt != null
    val isCorrectSelection = hasAnswered && selectedOpt == question.correctIndex
    val isBoardPattern = session.tier.mode == ExamMode.BOARD_PATTERN
    val isPaidOrProtected = session.tier.requiresPro || isBoardPattern
    val feedbackStrings = LocalizedStrings.forMedium(session.subject.contentMedium(session.medium))
    val isFlagged = session.flaggedIndices.contains(session.currentIndex)
    val isLowTime = session.remainingSeconds <= 120
    val optionLetters = listOf("A", "B", "C", "D")
    var manualModelAnswerOverride by remember(session.currentIndex) { mutableStateOf<Boolean?>(null) }
    val isModelAnswerExpanded = manualModelAnswerOverride ?: hasAnswered

    ProtectedPaidContentContainer(
        isProtected = isPaidOrProtected,
        watermarkText = studentWatermark
    ) {
        Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                color = RoyalBlue,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = { showExitDialog = true },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = strings.exitButton,
                                tint = Color.White
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = session.subject.name.get(session.subject.contentMedium(session.medium)),
                                color = Color.White,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            val headerSpec = when {
                                session.tier == ExamTier.CHAPTER_WISE -> when (session.medium) {
                                    Medium.MARATHI -> "२५ गुण | २५ प्रश्न • ३० मिनिटे"
                                    Medium.HINDI -> "25 अंक | 25 प्रश्न • 30 मिनट"
                                    Medium.ENGLISH -> "25 Marks | 25 Questions • 30 Min"
                                }
                                isBoardPattern -> {
                                    val totalBoardMarks = session.questions.sumOf { it.marks }
                                    strings.examSpecFormat(
                                        session.questions.size,
                                        totalBoardMarks,
                                        session.tier.durationMinutes
                                    )
                                }
                                else -> strings.examSpecFormat(
                                    session.questions.size,
                                    session.tier.maxMarks.toInt(),
                                    session.tier.durationMinutes
                                )
                            }
                            Text(
                                text = headerSpec,
                                color = AcademicGold,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                        }

                        // Countdown Timer Pill
                        Surface(
                            color = if (isLowTime) CrimsonWrong else Color.White.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("exam_timer_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Timer,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = formatTimer(session.remainingSeconds),
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    val progress = (session.currentIndex + 1).toFloat() / session.questions.size.coerceAtLeast(1)
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = SaffronOrange,
                        trackColor = Color.White.copy(alpha = 0.25f)
                    )
                }
            }
        },
        bottomBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 6.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { onNavigateQuestion(session.currentIndex - 1) },
                            enabled = session.currentIndex > 0,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("exam_prev_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(strings.previousButton)
                        }

                        if (session.currentIndex < session.questions.lastIndex) {
                            Button(
                                onClick = { onNavigateQuestion(session.currentIndex + 1) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("exam_next_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                            ) {
                                Text(strings.nextButton)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        } else {
                            Button(
                                onClick = { showSubmitDialog = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("exam_submit_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldCorrect)
                            ) {
                                Text(strings.submitExamButton, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                GurukulPlatformFooter(applyNavigationBarsPadding = true)
            }
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val useSidePalette = maxWidth >= 840.dp

            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    // Always-visible Top Question Number Palette (1..10, 1..20, 1..50, or 1..100) on compact/medium screens
                    if (!useSidePalette) {
                        TopQuestionPaletteStrip(
                            session = session,
                            onNavigateQuestion = onNavigateQuestion,
                            onOpenFullGrid = { showPaletteSheet = true }
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 760.dp)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            // Status row: Question number, answered count, flag, fresh paper & submit
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = strings.questionCounterFormat(session.currentIndex + 1, session.questions.size),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = RoyalBlue
                                    )
                                    Text(
                                        text = strings.answeredSummaryFormat(session.selectedAnswers.size, session.questions.size),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = { onToggleFlag(session.currentIndex) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("flag_question_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Flag,
                                            contentDescription = strings.flagForReview,
                                            tint = if (isFlagged) SaffronOrange else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (session.tier != ExamTier.MOCK_10) {
                                        IconButton(
                                            onClick = onGenerateFreshPaper,
                                            modifier = Modifier
                                                .size(48.dp)
                                                .testTag("session_generate_fresh_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Refresh,
                                                contentDescription = strings.generateFreshPaperButton,
                                                tint = RoyalBlue
                                            )
                                        }
                                    }
                                    TextButton(
                                        onClick = { showSubmitDialog = true },
                                        modifier = Modifier.testTag("top_submit_exam_button")
                                    ) {
                                        Text(
                                            text = strings.submitExamButton,
                                            color = EmeraldCorrect,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                // Chapter Tag & Question Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (isBoardPattern || question.marks >= 2) {
                                Surface(
                                    color = RoyalBlueContainer,
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.testTag("question_marks_badge")
                                ) {
                                    Text(
                                        text = feedbackStrings.marksBadgeFormat(question.marks),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = RoyalBlueDark,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            if (question.sectionLabel.isNotBlank()) {
                                Surface(
                                    color = AcademicGold.copy(alpha = 0.24f),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.testTag("question_section_badge")
                                ) {
                                    Text(
                                        text = question.sectionLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF713F12),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                color = SaffronContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = question.chapter,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF9A3412),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                color = EmeraldContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = strings.zeroNegativeMarking,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldCorrect,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // 4 Answer Options with Instant Green/Red Highlighting & Lock on First Click
                question.options.forEachIndexed { idx, optionText ->
                    val isSelected = selectedOpt == idx
                    val isCorrectOption = idx == question.correctIndex
                    val showAsCorrect = hasAnswered && isCorrectOption
                    val showAsWrong = hasAnswered && isSelected && !isCorrectOption

                    val containerColor = when {
                        showAsCorrect -> BrightCorrectGreen
                        showAsWrong -> CrimsonWrong
                        hasAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val borderColor = when {
                        showAsCorrect -> BrightCorrectGreen
                        showAsWrong -> CrimsonWrong
                        hasAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
                    }
                    val contentColor = when {
                        showAsCorrect || showAsWrong -> Color.White
                        hasAnswered -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                    val badgeBg = when {
                        showAsCorrect || showAsWrong -> Color.White.copy(alpha = 0.22f)
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val badgeTextColor = when {
                        showAsCorrect || showAsWrong -> Color.White
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !hasAnswered) {
                                onSelectOption(session.currentIndex, idx)
                            }
                            .testTag("exam_option_$idx"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = containerColor),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = if (showAsCorrect || showAsWrong) 3.dp else 0.dp
                        ),
                        border = BorderStroke(
                            width = if (showAsCorrect || showAsWrong) 2.dp else 1.dp,
                            color = borderColor
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = optionLetters.getOrElse(idx) { "${idx + 1}" },
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeTextColor
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyMedium,
                                lineHeight = 22.sp,
                                fontWeight = if (showAsCorrect || showAsWrong) FontWeight.Bold else FontWeight.Normal,
                                color = contentColor,
                                modifier = Modifier.weight(1f)
                            )
                            if (showAsCorrect) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = feedbackStrings.correctAnswerLabel,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(22.dp)
                                )
                            } else if (showAsWrong) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.Cancel,
                                    contentDescription = feedbackStrings.wrongFeedbackTitle,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(22.dp)
                                )
                            }
                        }
                    }
                }

                // Show / Hide Full Board Model Answer toggle (auto-expanded when answered in any mode)
                if (question.detailedSolution.isNotBlank() && (isBoardPattern || hasAnswered)) {
                    OutlinedButton(
                        onClick = { manualModelAnswerOverride = !isModelAnswerExpanded },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("toggle_model_answer_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, RoyalBlue)
                    ) {
                        Icon(
                            imageVector = if (isModelAnswerExpanded) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isModelAnswerExpanded) feedbackStrings.hideFullModelAnswer else feedbackStrings.showFullModelAnswer,
                            color = RoyalBlue,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Instant Explanation & Board Model Answer Sheet immediately below options
                AnimatedVisibility(
                    visible = hasAnswered || isModelAnswerExpanded,
                    enter = fadeIn() + expandVertically()
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (hasAnswered) {
                            val accentColor = if (isCorrectSelection) BrightCorrectGreen else CrimsonWrong
                            val boxBg = if (isCorrectSelection) EmeraldContainer else CrimsonContainer
                            val explanationBody = question.explanation.ifBlank {
                                "${feedbackStrings.correctAnswerLabel}: ${question.options.getOrElse(question.correctIndex) { "" }}"
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("instant_explanation_box"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = boxBg),
                                border = BorderStroke(1.5.dp, accentColor)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isCorrectSelection) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                            contentDescription = null,
                                            tint = accentColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Text(
                                            text = if (isCorrectSelection) {
                                                feedbackStrings.correctFeedbackTitle
                                            } else {
                                                feedbackStrings.wrongFeedbackTitle
                                            },
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = accentColor
                                        )
                                    }
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Lightbulb,
                                            contentDescription = null,
                                            tint = RoyalBlue,
                                            modifier = Modifier
                                                .padding(top = 2.dp)
                                                .size(16.dp)
                                        )
                                        Text(
                                            text = "${feedbackStrings.explanationLabel}: $explanationBody",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        if (question.detailedSolution.isNotBlank() && isModelAnswerExpanded) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("board_model_solution_card"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.5.dp, RoyalBlue.copy(alpha = 0.7f)),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Description,
                                                contentDescription = null,
                                                tint = RoyalBlue,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Text(
                                                text = feedbackStrings.boardModelSolutionHeading,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = RoyalBlueDark
                                            )
                                        }
                                        Surface(
                                            color = SaffronContainer,
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = feedbackStrings.marksBadgeFormat(question.marks),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = SaffronDark,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                    Surface(
                                        color = RoyalBlueContainer.copy(alpha = 0.45f),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = rememberFormattedSolution(question.detailedSolution),
                                            style = MaterialTheme.typography.bodyMedium,
                                            lineHeight = 22.sp,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }

                // Always-visible Side Question Number Palette Panel on wide/tablet screens (>= 840.dp)
                if (useSidePalette) {
                    SideQuestionPalettePanel(
                        session = session,
                        strings = strings,
                        onNavigateQuestion = onNavigateQuestion,
                        onGenerateFreshPaper = onGenerateFreshPaper
                    )
                }
            }
        }
    }
    }

    if (showPaletteSheet) {
        ModalBottomSheet(onDismissRequest = { showPaletteSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = strings.answeredSummaryFormat(session.selectedAnswers.size, session.questions.size),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    session.questions.indices.forEach { qIdx ->
                        val ans = session.selectedAnswers[qIdx]
                        val answered = ans != null
                        val answeredCorrect = answered && session.questions.getOrNull(qIdx)?.correctIndex == ans
                        val flagged = session.flaggedIndices.contains(qIdx)
                        val isCurrent = qIdx == session.currentIndex
                        val bg = when {
                            isCurrent -> RoyalBlue
                            answered && answeredCorrect -> BrightCorrectGreen
                            answered && !answeredCorrect -> CrimsonWrong
                            flagged -> SaffronOrange
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val fg = if (isCurrent || flagged || answered) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(42.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(bg)
                                .clickable {
                                    onNavigateQuestion(qIdx)
                                    showPaletteSheet = false
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${qIdx + 1}",
                                color = fg,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showSubmitDialog) {
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            title = { Text(strings.submitConfirmTitle, fontWeight = FontWeight.Bold) },
            text = { Text(strings.submitConfirmBody(session.selectedAnswers.size, session.questions.size)) },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitExam()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldCorrect),
                    modifier = Modifier.testTag("confirm_submit_exam_button")
                ) {
                    Text(strings.confirmSubmitButton)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitDialog = false }) {
                    Text(strings.cancelButton)
                }
            }
        )
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text(strings.exitExamTitle, fontWeight = FontWeight.Bold) },
            text = { Text(strings.exitExamBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showExitDialog = false
                        onExitExam()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonWrong)
                ) {
                    Text(strings.exitButton)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(strings.cancelButton)
                }
            }
        )
    }
}

private fun formatTimer(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}

@Composable
private fun TopQuestionPaletteStrip(
    session: ActiveExamSession,
    onNavigateQuestion: (Int) -> Unit,
    onOpenFullGrid: () -> Unit
) {
    val listState = rememberLazyListState()
    LaunchedEffect(session.currentIndex) {
        val target = (session.currentIndex - 2).coerceAtLeast(0)
        listState.animateScrollToItem(target)
    }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("top_question_palette_strip")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 1..N Range Pill that opens the full grid sheet
            Surface(
                onClick = onOpenFullGrid,
                color = RoyalBlueContainer,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .height(38.dp)
                    .testTag("question_palette_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "Question Palette",
                        tint = RoyalBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "1–${session.questions.size}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlue
                    )
                }
            }

            LazyRow(
                state = listState,
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(end = 6.dp)
            ) {
                items(session.questions.size) { qIdx ->
                    QuestionPalettePill(
                        session = session,
                        qIdx = qIdx,
                        onClick = { onNavigateQuestion(qIdx) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SideQuestionPalettePanel(
    session: ActiveExamSession,
    strings: com.example.data.model.AppStrings,
    onNavigateQuestion: (Int) -> Unit,
    onGenerateFreshPaper: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 4.dp,
        modifier = Modifier
            .width(280.dp)
            .fillMaxHeight()
            .testTag("side_question_palette_panel")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1–${session.questions.size}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = RoyalBlue
                )
                Surface(
                    color = EmeraldContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = strings.answeredSummaryFormat(session.selectedAnswers.size, session.questions.size),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldCorrect,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            FlowRow(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                session.questions.indices.forEach { qIdx ->
                    QuestionPalettePill(
                        session = session,
                        qIdx = qIdx,
                        onClick = { onNavigateQuestion(qIdx) }
                    )
                }
            }

            if (session.tier != ExamTier.MOCK_10) {
                OutlinedButton(
                    onClick = onGenerateFreshPaper,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("side_generate_fresh_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.generateFreshPaperButton, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
private fun QuestionPalettePill(
    session: ActiveExamSession,
    qIdx: Int,
    onClick: () -> Unit
) {
    val ans = session.selectedAnswers[qIdx]
    val answered = ans != null
    val answeredCorrect = answered && session.questions.getOrNull(qIdx)?.correctIndex == ans
    val flagged = session.flaggedIndices.contains(qIdx)
    val isCurrent = qIdx == session.currentIndex

    val bg = when {
        isCurrent -> RoyalBlue
        answered && answeredCorrect -> BrightCorrectGreen
        answered && !answeredCorrect -> CrimsonWrong
        flagged -> SaffronOrange
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val fg = if (isCurrent || flagged || answered) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .size(38.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .testTag("palette_q_${qIdx + 1}"),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${qIdx + 1}",
            color = fg,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

