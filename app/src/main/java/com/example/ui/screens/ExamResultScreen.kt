package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HighlightOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppStrings
import com.example.data.model.ExamMode
import com.example.data.model.ExamTier
import com.example.data.model.LocalizedStrings
import com.example.data.model.McqQuestion
import com.example.ui.components.GurukulPlatformFooter
import com.example.ui.components.ProtectedPaidContentContainer
import com.example.ui.components.formatMarkdownBoldToHtml
import com.example.ui.components.rememberFormattedSolution
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.BrightCorrectGreen
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CrimsonWrong
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDark
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.viewmodel.ExamResultSummary
import java.util.concurrent.atomic.AtomicBoolean

@Composable
fun ExamResultScreen(
    result: ExamResultSummary,
    studentWatermark: String = "",
    onGenerateFreshPaper: () -> Unit,
    onDone: () -> Unit
) {
    BackHandler(onBack = onDone)
    val context = LocalContext.current
    val strings = LocalizedStrings.forMedium(result.medium)
    val contentStrings = LocalizedStrings.forMedium(result.subject.contentMedium(result.medium))
    val isBoardPattern = result.tier.mode == ExamMode.BOARD_PATTERN
    val isPaidOrProtected = result.tier.requiresPro || isBoardPattern

    ProtectedPaidContentContainer(
        isProtected = isPaidOrProtected,
        watermarkText = studentWatermark
    ) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = { GurukulPlatformFooter(applyNavigationBarsPadding = true) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
                    .statusBarsPadding(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Score Hero Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.linearGradient(listOf(RoyalBlue, RoyalBlueDark)))
                                .padding(20.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = AcademicGold,
                                    modifier = Modifier.size(44.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = strings.resultHeading,
                                    color = Color.White,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = result.subject.name.get(result.subject.contentMedium(result.medium)),
                                    color = AcademicGold,
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    ScoreMetricTile(
                                        label = strings.scoreObtainedLabel,
                                        value = "${formatMarks(result.scoreObtained)} / ${formatMarks(result.maxMarks)}",
                                        modifier = Modifier.weight(1f)
                                    )
                                    ScoreMetricTile(
                                        label = strings.accuracyLabel,
                                        value = "${result.accuracyPercent}%",
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    ScoreMetricTile(
                                        label = strings.correctAnswersLabel,
                                        value = "✓ ${result.correctCount}",
                                        tileColor = BrightCorrectGreen.copy(alpha = 0.85f),
                                        modifier = Modifier.weight(1f)
                                    )
                                    ScoreMetricTile(
                                        label = strings.wrongAnswersLabel,
                                        value = "✕ ${result.wrongCount}",
                                        tileColor = CrimsonWrong.copy(alpha = 0.85f),
                                        modifier = Modifier.weight(1f)
                                    )
                                    ScoreMetricTile(
                                        label = strings.timeTakenLabel,
                                        value = formatDurationShort(result.durationSeconds),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }

                // Cloud save error warning if any
                if (result.saveError != null) {
                    item {
                        Surface(
                            color = CrimsonContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = result.saveError,
                                color = CrimsonWrong,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }

                // Weak Chapters Detected Card
                if (result.weakChapters.isNotEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = SaffronContainer)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.WarningAmber,
                                        contentDescription = null,
                                        tint = SaffronDark
                                    )
                                    Text(
                                        text = strings.weakChaptersDetected,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = SaffronDark
                                    )
                                }
                                result.weakChapters.forEach { chap ->
                                    Text(
                                        text = "• $chap",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFF7C2D12)
                                    )
                                }
                            }
                        }
                    }
                }

                // Print / Save PDF Full Board Model Answer Sheet Button
                item {
                    OutlinedButton(
                        onClick = {
                            val printed = printAnswerSheetPdf(context, result, strings, contentStrings, studentWatermark)
                            if (!printed) {
                                launchPlainShareSheet(context, result, strings, contentStrings)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("share_answer_sheet_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, RoyalBlue)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Print,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.shareAnswerSheetLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlue
                        )
                    }
                }

                // Detailed Review Heading
                item {
                    Text(
                        text = strings.detailedReviewHeading,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                itemsIndexed(result.questions) { idx, question ->
                    QuestionReviewCard(
                        index = idx,
                        question = question,
                        selectedOption = result.selectedAnswers[idx],
                        isBoardPattern = isBoardPattern,
                        marksBadgeText = contentStrings.marksBadgeFormat(question.marks),
                        boardModelSolutionHeading = contentStrings.boardModelSolutionHeading,
                        yourAnswerLabel = strings.yourAnswerLabel,
                        correctAnswerLabel = strings.correctAnswerLabel,
                        notAttemptedLabel = strings.notAttemptedLabel,
                        explanationLabel = strings.explanationLabel
                    )
                }

                item {
                    if (result.tier != ExamTier.MOCK_10) {
                        OutlinedButton(
                            onClick = onGenerateFreshPaper,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("result_generate_fresh_button"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.2.dp, RoyalBlue)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = RoyalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = strings.generateFreshPaperButton,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                    Button(
                        onClick = onDone,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("result_done_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                    ) {
                        Text(
                            text = strings.doneReturnHome,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
    }
}

@Composable
private fun ScoreMetricTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    tileColor: Color = Color.White.copy(alpha = 0.14f)
) {
    Surface(
        modifier = modifier,
        color = tileColor,
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                color = Color.White.copy(alpha = 0.9f),
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuestionReviewCard(
    index: Int,
    question: McqQuestion,
    selectedOption: Int?,
    isBoardPattern: Boolean,
    marksBadgeText: String,
    boardModelSolutionHeading: String,
    yourAnswerLabel: String,
    correctAnswerLabel: String,
    notAttemptedLabel: String,
    explanationLabel: String
) {
    val isCorrect = selectedOption == question.correctIndex
    val statusColor = if (isCorrect) BrightCorrectGreen else CrimsonWrong
    val optionLetters = listOf("A", "B", "C", "D")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.2.dp, statusColor.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FlowRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Q${index + 1} • ${question.chapter}",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalBlue,
                        fontWeight = FontWeight.Bold
                    )
                    if (isBoardPattern || question.marks >= 2) {
                        Surface(
                            color = RoyalBlueContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = marksBadgeText,
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalBlueDark,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (question.sectionLabel.isNotBlank()) {
                        Surface(
                            color = AcademicGold.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = question.sectionLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF713F12),
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.HighlightOff,
                    contentDescription = null,
                    tint = statusColor,
                    modifier = Modifier.size(22.dp)
                )
            }

            Text(
                text = question.questionText,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (selectedOption == null) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "$yourAnswerLabel: $notAttemptedLabel",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // Render all 4 descriptive options with clear Green (correct) / Red (wrong selection) highlighting
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                question.options.forEachIndexed { optIdx, optText ->
                    val isOptionCorrect = optIdx == question.correctIndex
                    val isOptionSelected = selectedOption == optIdx
                    val isSelectedWrong = isOptionSelected && !isOptionCorrect

                    val optionBg = when {
                        isOptionCorrect -> BrightCorrectGreen
                        isSelectedWrong -> CrimsonWrong
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    }
                    val optionTextColor = if (isOptionCorrect || isSelectedWrong) {
                        Color.White
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    val badgeBg = if (isOptionCorrect || isSelectedWrong) {
                        Color.White.copy(alpha = 0.22f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                    val statusTag = when {
                        isOptionCorrect && isOptionSelected -> "✓ $yourAnswerLabel • $correctAnswerLabel"
                        isOptionCorrect -> "✓ $correctAnswerLabel"
                        isSelectedWrong -> "✕ $yourAnswerLabel"
                        else -> null
                    }

                    Surface(
                        color = optionBg,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = optionLetters.getOrElse(optIdx) { "${optIdx + 1}" },
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = optionTextColor
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                if (statusTag != null) {
                                    Text(
                                        text = statusTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = optionTextColor
                                    )
                                }
                                Text(
                                    text = optText,
                                    style = MaterialTheme.typography.bodySmall,
                                    lineHeight = 19.sp,
                                    fontWeight = if (isOptionCorrect || isSelectedWrong) FontWeight.SemiBold else FontWeight.Normal,
                                    color = optionTextColor
                                )
                            }
                            if (isOptionCorrect) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = correctAnswerLabel,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(18.dp)
                                )
                            } else if (isSelectedWrong) {
                                Icon(
                                    imageVector = Icons.Default.Cancel,
                                    contentDescription = yourAnswerLabel,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (question.explanation.isNotBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(10.dp))
                        .padding(10.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = RoyalBlue,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp)
                    )
                    Text(
                        text = "$explanationLabel: ${question.explanation}",
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (question.detailedSolution.isNotBlank()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(RoyalBlueContainer.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = boardModelSolutionHeading,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlueDark
                        )
                    }
                    Text(
                        text = rememberFormattedSolution(question.detailedSolution),
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

private fun printAnswerSheetPdf(
    context: Context,
    result: ExamResultSummary,
    uiStrings: AppStrings,
    contentStrings: AppStrings,
    studentWatermark: String
): Boolean {
    return runCatching {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
            ?: return false
        val html = buildPrintableHtmlAnswerSheet(result, uiStrings, contentStrings, studentWatermark)
        val contentMedium = result.subject.contentMedium(result.medium)
        val subjectTitle = result.subject.name.get(contentMedium)
        val jobName = "Gurukul_SSC_${subjectTitle.replace(Regex("[^A-Za-z0-9]+"), "_")}_Answer_Sheet"

        val webView = WebView(context).apply {
            settings.javaScriptEnabled = false
            settings.allowFileAccess = false
            settings.allowContentAccess = false
        }
        val printDispatched = AtomicBoolean(false)
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String?) {
                if (printDispatched.compareAndSet(false, true)) {
                    val adapter = view.createPrintDocumentAdapter(jobName)
                    val attributes = PrintAttributes.Builder()
                        .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                        .build()
                    printManager.print(jobName, adapter, attributes)
                }
            }
        }
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
        true
    }.getOrDefault(false)
}

private fun launchPlainShareSheet(
    context: Context,
    result: ExamResultSummary,
    uiStrings: AppStrings,
    contentStrings: AppStrings
) {
    val sheetText = buildShareableAnswerSheet(result, uiStrings, contentStrings)
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(
            Intent.EXTRA_SUBJECT,
            "${result.subject.name.get(result.subject.contentMedium(result.medium))} - ${uiStrings.resultHeading}"
        )
        putExtra(Intent.EXTRA_TEXT, sheetText)
    }
    runCatching {
        context.startActivity(
            Intent.createChooser(sendIntent, uiStrings.shareAnswerSheetLabel)
        )
    }
}

private fun buildPrintableHtmlAnswerSheet(
    result: ExamResultSummary,
    uiStrings: AppStrings,
    contentStrings: AppStrings,
    studentWatermark: String
): String {
    val contentMedium = result.subject.contentMedium(result.medium)
    val subjectName = formatMarkdownBoldToHtml(result.subject.name.get(contentMedium))
    val safeWatermark = formatMarkdownBoldToHtml(studentWatermark)
    val optionLetters = listOf("A", "B", "C", "D")
    val sb = StringBuilder()
    sb.append(
        """
        <!DOCTYPE html>
        <html>
        <head>
        <meta charset="utf-8"/>
        <meta http-equiv="Content-Security-Policy" content="default-src 'none'; style-src 'unsafe-inline';"/>
        <style>
          body { font-family: sans-serif; color: #111827; padding: 18px; line-height: 1.5; font-size: 12.5px; }
          .header { background: #1E3A8A; color: #FFFFFF; padding: 14px 16px; border-radius: 10px; margin-bottom: 14px; }
          .header h1 { margin: 0 0 4px 0; font-size: 18px; }
          .header p { margin: 2px 0; font-size: 12.5px; color: #FDE68A; }
          .watermark { font-size: 10.5px; color: #475569; margin-bottom: 10px; text-align: right; }
          .card { border: 1px solid #CBD5E1; border-radius: 10px; padding: 12px; margin-bottom: 14px; page-break-inside: avoid; }
          .meta { font-size: 11px; color: #1E40AF; font-weight: bold; margin-bottom: 6px; }
          .qtext { font-weight: bold; font-size: 13.5px; margin-bottom: 8px; }
          .opt { padding: 7px 9px; border-radius: 7px; margin-bottom: 5px; border: 1px solid #E2E8F0; background: #F8FAFC; }
          .opt-correct { background: #DCFCE7; border-color: #16A34A; color: #14532D; font-weight: bold; }
          .opt-wrong { background: #FEE2E2; border-color: #DC2626; color: #7F1D1D; font-weight: bold; }
          .solution { background: #EFF6FF; border-left: 4px solid #1D4ED8; padding: 9px 11px; border-radius: 6px; margin-top: 8px; }
          .sol-title { font-weight: bold; color: #1E3A8A; margin-bottom: 4px; }
        </style>
        </head>
        <body>
          <div class="header">
            <h1>${formatMarkdownBoldToHtml(uiStrings.appTitle)}</h1>
            <p>$subjectName • ${formatMarks(result.scoreObtained)} / ${formatMarks(result.maxMarks)} (${result.accuracyPercent}%)</p>
          </div>
          ${if (safeWatermark.isNotBlank()) "<div class=\"watermark\">Licensed Student Copy: $safeWatermark</div>" else ""}
        """.trimIndent()
    )
    result.questions.forEachIndexed { idx, q ->
        val selected = result.selectedAnswers[idx]
        val sectionPrefix = if (q.sectionLabel.isNotBlank()) " • ${formatMarkdownBoldToHtml(q.sectionLabel)}" else ""
        sb.append("<div class=\"card\">")
        sb.append("<div class=\"meta\">Q${idx + 1} [${formatMarkdownBoldToHtml(contentStrings.marksBadgeFormat(q.marks))}] • ${formatMarkdownBoldToHtml(q.chapter)}$sectionPrefix</div>")
        sb.append("<div class=\"qtext\">${formatMarkdownBoldToHtml(q.questionText)}</div>")
        q.options.forEachIndexed { optIdx, optText ->
            val isOptCorrect = optIdx == q.correctIndex
            val isOptSelectedWrong = selected == optIdx && !isOptCorrect
            val cssClass = when {
                isOptCorrect -> "opt opt-correct"
                isOptSelectedWrong -> "opt opt-wrong"
                else -> "opt"
            }
            val badge = when {
                isOptCorrect && selected == optIdx -> " (${formatMarkdownBoldToHtml(uiStrings.yourAnswerLabel)} • ${formatMarkdownBoldToHtml(uiStrings.correctAnswerLabel)})"
                isOptCorrect -> " (${formatMarkdownBoldToHtml(uiStrings.correctAnswerLabel)})"
                isOptSelectedWrong -> " (${formatMarkdownBoldToHtml(uiStrings.yourAnswerLabel)})"
                else -> ""
            }
            sb.append("<div class=\"$cssClass\"><strong>${optionLetters.getOrElse(optIdx) { "${optIdx + 1}" }}.</strong> ${formatMarkdownBoldToHtml(optText)}$badge</div>")
        }
        val solText = q.detailedSolution.ifBlank { q.explanation }
        if (solText.isNotBlank()) {
            sb.append("<div class=\"solution\"><div class=\"sol-title\">${formatMarkdownBoldToHtml(contentStrings.boardModelSolutionHeading)}</div>${formatMarkdownBoldToHtml(solText)}</div>")
        }
        sb.append("</div>")
    }
    sb.append("</body></html>")
    return sb.toString()
}

private fun buildShareableAnswerSheet(
    result: ExamResultSummary,
    uiStrings: AppStrings,
    contentStrings: AppStrings
): String {
    val contentMedium = result.subject.contentMedium(result.medium)
    val sb = StringBuilder()
    sb.appendLine(uiStrings.appTitle)
    sb.appendLine("${result.subject.name.get(contentMedium)} (${result.tier.code.replace("_", " ")})")
    sb.appendLine("${uiStrings.scoreObtainedLabel}: ${formatMarks(result.scoreObtained)} / ${formatMarks(result.maxMarks)} (${result.accuracyPercent}%)")
    sb.appendLine("----------------------------------------")
    result.questions.forEachIndexed { idx, q ->
        val selected = result.selectedAnswers[idx]?.let { q.options.getOrNull(it) } ?: uiStrings.notAttemptedLabel
        val correct = q.options.getOrElse(q.correctIndex) { "" }
        sb.appendLine("Q${idx + 1} [${contentStrings.marksBadgeFormat(q.marks)}] ${if (q.sectionLabel.isNotBlank()) "(${q.sectionLabel})" else ""}")
        sb.appendLine(q.questionText)
        sb.appendLine("• ${uiStrings.yourAnswerLabel}: $selected")
        sb.appendLine("• ${uiStrings.correctAnswerLabel}: $correct")
        if (q.detailedSolution.isNotBlank()) {
            sb.appendLine("• ${contentStrings.boardModelSolutionHeading}:")
            sb.appendLine(q.detailedSolution)
        } else if (q.explanation.isNotBlank()) {
            sb.appendLine("• ${uiStrings.explanationLabel}: ${q.explanation}")
        }
        sb.appendLine()
    }
    return sb.toString()
}

private fun formatMarks(value: Double): String =
    if (value % 1.0 == 0.0) value.toInt().toString() else "%.1f".format(value)

private fun formatDurationShort(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return if (mins > 0) "${mins}m ${secs}s" else "${secs}s"
}
