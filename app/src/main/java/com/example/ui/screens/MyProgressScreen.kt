package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppStrings
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamTier
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.ProgressAnalytics
import com.example.data.model.WeakChapterInsight
import com.example.ui.components.WhatsAppFeedbackHighlightCard
import com.example.util.SupportLinks
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CrimsonWrong
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldCorrect
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.ui.theme.SaffronOrange
import com.example.viewmodel.DataUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MyProgressScreen(
    medium: Medium,
    attemptsState: DataUiState<List<ExamAttempt>>,
    analytics: ProgressAnalytics,
    onPracticeSubject: (String) -> Unit,
    onStartFirstMock: () -> Unit,
    onDeleteAttempt: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val strings = LocalizedStrings.forMedium(medium)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        when (attemptsState) {
            is DataUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = RoyalBlue)
                }
            }

            is DataUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        color = CrimsonContainer,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = attemptsState.message,
                            color = CrimsonWrong,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(16.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            is DataUiState.Success -> {
                val attempts = attemptsState.data
                if (attempts.isEmpty()) {
                    EmptyProgressView(
                        strings = strings,
                        title = strings.emptyProgressTitle,
                        body = strings.emptyProgressBody,
                        ctaLabel = strings.startFirstMockButton,
                        onCtaClick = onStartFirstMock,
                        onFeedbackClick = { SupportLinks.openWhatsAppFeedback(context) }
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 720.dp),
                        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 64.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = strings.progressHeading,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }

                        // KPI Summary Grid (2x2)
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    AnalyticsKpiCard(
                                        icon = Icons.Default.Quiz,
                                        iconBg = RoyalBlueContainer,
                                        iconTint = RoyalBlue,
                                        value = analytics.totalTests.toString(),
                                        label = strings.attemptedTestsLabel,
                                        modifier = Modifier.weight(1f)
                                    )
                                    AnalyticsKpiCard(
                                        icon = Icons.Default.Analytics,
                                        iconBg = EmeraldContainer,
                                        iconTint = EmeraldCorrect,
                                        value = "${analytics.averageAccuracy}%",
                                        label = strings.avgAccuracyLabel,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    AnalyticsKpiCard(
                                        icon = Icons.Default.CheckCircle,
                                        iconBg = SaffronContainer,
                                        iconTint = SaffronDark,
                                        value = analytics.totalQuestionsSolved.toString(),
                                        label = strings.questionsSolvedLabel,
                                        modifier = Modifier.weight(1f)
                                    )
                                    AnalyticsKpiCard(
                                        icon = Icons.Default.EmojiEvents,
                                        iconBg = Color(0xFFFEF9C3),
                                        iconTint = Color(0xFFA16207),
                                        value = "${analytics.bestPercentage}%",
                                        label = strings.bestScoreLabel,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        // Accuracy Trend Chart
                        if (analytics.recentAccuracies.isNotEmpty()) {
                            item {
                                AccuracyTrendChartCard(
                                    heading = strings.accuracyTrendHeading,
                                    values = analytics.recentAccuracies
                                )
                            }
                        }

                        // Weak Chapters Focus Section
                        item {
                            WeakChaptersCard(
                                heading = strings.weakChaptersHeading,
                                emptyMessage = strings.noWeakChaptersMsg,
                                practiceLabel = strings.practiceNowButton,
                                weakChapters = analytics.weakChapters,
                                onPracticeSubject = onPracticeSubject
                            )
                        }

                        // Score History Section
                        item {
                            Text(
                                text = strings.scoreHistoryHeading,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }

                        items(
                            items = attempts,
                            key = { it.id.ifBlank { "${it.subjectId}_${it.createdAtMillis}" } }
                        ) { attempt ->
                            ScoreHistoryCard(
                                attempt = attempt,
                                deleteLabel = strings.deleteAttemptLabel,
                                onDelete = {
                                    if (attempt.id.isNotBlank()) onDeleteAttempt(attempt.id)
                                }
                            )
                        }

                        item {
                            WhatsAppFeedbackHighlightCard(
                                strings = strings,
                                onFeedbackClick = { SupportLinks.openWhatsAppFeedback(context) }
                            )
                        }

                        item { Spacer(modifier = Modifier.height(16.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyProgressView(
    strings: AppStrings,
    title: String,
    body: String,
    ctaLabel: String,
    onCtaClick: () -> Unit,
    onFeedbackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 520.dp)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_empty_progress_1797339233334),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(22.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = onCtaClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("empty_progress_start_mock"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
        ) {
            Text(text = ctaLabel, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(20.dp))
        WhatsAppFeedbackHighlightCard(
            strings = strings,
            onFeedbackClick = onFeedbackClick
        )
    }
}

@Composable
private fun AnalyticsKpiCard(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
            }
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AccuracyTrendChartCard(
    heading: String,
    values: List<Double>
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = heading,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(14.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            ) {
                val padX = 18f
                val padY = 18f
                val chartW = (size.width - padX * 2).coerceAtLeast(1f)
                val chartH = (size.height - padY * 2).coerceAtLeast(1f)

                // Horizontal reference grid lines (0%, 50%, 100%)
                listOf(0f, 0.5f, 1f).forEach { ratio ->
                    val y = padY + chartH * (1f - ratio)
                    drawLine(
                        color = Color(0xFFCBD5E1),
                        start = Offset(padX, y),
                        end = Offset(padX + chartW, y),
                        strokeWidth = 2f
                    )
                }

                val points = values.mapIndexed { idx, pct ->
                    val x = if (values.size == 1) {
                        padX + chartW / 2f
                    } else {
                        padX + (idx.toFloat() / (values.size - 1)) * chartW
                    }
                    val clamped = (pct.toFloat() / 100f).coerceIn(0f, 1f)
                    val y = padY + chartH * (1f - clamped)
                    Offset(x, y)
                }

                if (points.size > 1) {
                    val path = Path().apply {
                        moveTo(points.first().x, points.first().y)
                        points.drop(1).forEach { pt -> lineTo(pt.x, pt.y) }
                    }
                    drawPath(
                        path = path,
                        color = RoyalBlue,
                        style = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }

                points.forEach { pt ->
                    drawCircle(color = SaffronOrange, radius = 9f, center = pt)
                    drawCircle(color = Color.White, radius = 4f, center = pt)
                }
            }
        }
    }
}

@Composable
private fun WeakChaptersCard(
    heading: String,
    emptyMessage: String,
    practiceLabel: String,
    weakChapters: List<WeakChapterInsight>,
    onPracticeSubject: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, SaffronOrange.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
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
                    text = heading,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            if (weakChapters.isEmpty()) {
                Text(
                    text = emptyMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = EmeraldCorrect
                )
            } else {
                weakChapters.forEach { insight ->
                    Surface(
                        color = SaffronContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = insight.chapterName,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = insight.subjectName,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(
                                onClick = { onPracticeSubject(insight.subjectId) },
                                modifier = Modifier.testTag("practice_weak_${insight.subjectId}")
                            ) {
                                Text(
                                    text = practiceLabel,
                                    color = RoyalBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScoreHistoryCard(
    attempt: ExamAttempt,
    deleteLabel: String,
    onDelete: () -> Unit
) {
    val tier = ExamTier.fromCode(attempt.examType)
    val medium = Medium.fromCode(attempt.medium)
    val scoreStr = if (attempt.scoreObtained % 1.0 == 0.0) {
        attempt.scoreObtained.toInt().toString()
    } else {
        "%.1f".format(attempt.scoreObtained)
    }
    val maxStr = if (attempt.maxMarks % 1.0 == 0.0) {
        attempt.maxMarks.toInt().toString()
    } else {
        "%.1f".format(attempt.maxMarks)
    }
    val displayDate = formatAttemptDate(
        attempt.updatedAtMillis.takeIf { it > 0L } ?: attempt.createdAtMillis
    )
    val accColor = when {
        attempt.accuracyPercent >= 75.0 -> EmeraldCorrect
        attempt.accuracyPercent >= 50.0 -> SaffronDark
        else -> CrimsonWrong
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = RoyalBlueContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = medium.nativeTitle,
                            color = RoyalBlue,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Surface(
                        color = AcademicGold.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = tier.code.replace("_", " "),
                            color = Color(0xFF713F12),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = attempt.subjectName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                if (attempt.chapterName.isNotBlank()) {
                    Text(
                        text = attempt.chapterName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$scoreStr / $maxStr • ${attempt.accuracyPercent}% • $displayDate",
                    style = MaterialTheme.typography.labelMedium,
                    color = accColor,
                    fontWeight = FontWeight.SemiBold
                )
            }

            IconButton(
                onClick = onDelete,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = deleteLabel,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun formatAttemptDate(epochMillis: Long): String {
    val formatter = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    val safeMillis = epochMillis.takeIf { it > 0L } ?: System.currentTimeMillis()
    return formatter.format(Date(safeMillis))
}
