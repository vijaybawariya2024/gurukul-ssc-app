package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppStrings
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.pyq.OfficialBoardQuestionPaper
import com.example.data.pyq.PyqPaperGenerator
import com.example.data.pyq.PyqPaperListItem
import com.example.data.pyq.PyqPapersConfig
import com.example.data.pyq.PyqPdfDispatchResult
import com.example.data.pyq.PyqPdfExporter
import com.example.data.pyq.PyqYear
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
fun PyqArchiveScreen(
    selectedMedium: Medium,
    isProUnlocked: Boolean,
    studentWatermark: String = "",
    onRequirePro: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var filterMedium by remember { mutableStateOf(selectedMedium) }
    var filterSubjectId by remember { mutableStateOf<String?>(null) }
    var filterYear by remember { mutableStateOf<PyqYear?>(null) }
    var activePaper by remember { mutableStateOf<OfficialBoardQuestionPaper?>(null) }

    LaunchedEffect(selectedMedium) {
        filterMedium = selectedMedium
    }

    LaunchedEffect(isProUnlocked) {
        if (!isProUnlocked) {
            activePaper = null
        }
    }

    val strings = LocalizedStrings.forMedium(filterMedium)
    val paperItems = remember(filterMedium, filterSubjectId, filterYear, isProUnlocked) {
        PyqPapersConfig.buildListItems(
            filterMedium = filterMedium,
            subjectFilterId = filterSubjectId,
            yearFilter = filterYear,
            isProUnlocked = isProUnlocked
        )
    }

    val dispatchPdf: (OfficialBoardQuestionPaper) -> Unit = { paper ->
        when (PyqPdfExporter.exportOrOpenPdf(context, paper, studentWatermark)) {
            PyqPdfDispatchResult.ExternalDownloadQueued,
            PyqPdfDispatchResult.ExternalUrlOpened -> onShowMessage(strings.pyqExternalPdfMsg)
            PyqPdfDispatchResult.PrintSheetLaunched -> onShowMessage(strings.pyqPdfPrintReadyMsg)
            PyqPdfDispatchResult.Failed -> onShowMessage(strings.pyqPdfErrorMsg)
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 64.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 1. Archive Header Card
            item {
                PyqHeaderCard(
                    strings = strings,
                    totalCount = paperItems.size
                )
            }

            // 2. Medium, Subject & Year Filters
            item {
                PyqFilterSection(
                    strings = strings,
                    filterMedium = filterMedium,
                    filterSubjectId = filterSubjectId,
                    filterYear = filterYear,
                    onSelectMedium = { filterMedium = it },
                    onSelectSubjectId = { filterSubjectId = it },
                    onSelectYear = { filterYear = it }
                )
            }

            // 3. Official Question Paper Cards (Strictly No Answer Key)
            items(
                items = paperItems,
                key = { it.id }
            ) { item ->
                PyqPaperCard(
                    item = item,
                    strings = strings,
                    onViewPaper = {
                        if (!isProUnlocked || item.isLocked) {
                            onRequirePro()
                        } else {
                            activePaper = PyqPaperGenerator.generatePaper(
                                filterMedium = item.filterMedium,
                                subject = item.subject,
                                year = item.year
                            )
                        }
                    },
                    onDownloadPdf = {
                        if (!isProUnlocked || item.isLocked) {
                            onRequirePro()
                        } else {
                            val generated = PyqPaperGenerator.generatePaper(
                                filterMedium = item.filterMedium,
                                subject = item.subject,
                                year = item.year
                            )
                            dispatchPdf(generated)
                        }
                    }
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    if (isProUnlocked) {
        activePaper?.let { openedPaper ->
            PyqPaperViewerDialog(
                paper = openedPaper,
                studentWatermark = studentWatermark,
                onDownloadPdf = { dispatchPdf(openedPaper) },
                onDismiss = { activePaper = null }
            )
        }
    }
}

@Composable
private fun PyqHeaderCard(
    strings: AppStrings,
    totalCount: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pyq_archive_header_card"),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(RoyalBlueDark, RoyalBlue, Color(0xFF1D4ED8))
                    )
                )
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = AcademicGold.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = strings.pyqWithoutAnswerKeyBadge,
                            color = AcademicGold,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = strings.pyqPapersFoundFormat(totalCount),
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color.White.copy(alpha = 0.16f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = null,
                            tint = AcademicGold,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.pyqCardTitle,
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = strings.pyqCardSubtitle,
                            color = Color.White.copy(alpha = 0.9f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PyqFilterSection(
    strings: AppStrings,
    filterMedium: Medium,
    filterSubjectId: String?,
    filterYear: PyqYear?,
    onSelectMedium: (Medium) -> Unit,
    onSelectSubjectId: (String?) -> Unit,
    onSelectYear: (PyqYear?) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 1. Medium Filter Row
            Text(
                text = strings.pyqFilterMediumLabel,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Medium.entries.forEach { m ->
                    val selected = filterMedium == m
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectMedium(m) },
                        label = { Text(m.nativeTitle, fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RoyalBlueContainer,
                            selectedLabelColor = RoyalBlue
                        ),
                        modifier = Modifier.testTag("pyq_filter_medium_${m.code}")
                    )
                }
            }
            Text(
                text = strings.pyqNativeLanguageNote,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // 2. Subject Filter Row
            Text(
                text = strings.pyqFilterSubjectLabel,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = filterSubjectId == null,
                    onClick = { onSelectSubjectId(null) },
                    label = { Text(strings.pyqAllSubjects, fontWeight = FontWeight.SemiBold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = RoyalBlueContainer,
                        selectedLabelColor = RoyalBlue
                    ),
                    modifier = Modifier.testTag("pyq_filter_subject_all")
                )
                MaharashtraSscSyllabus.subjects.forEach { subject ->
                    val selected = filterSubjectId == subject.id
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectSubjectId(subject.id) },
                        label = {
                            Text(
                                text = subject.name.get(filterMedium),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RoyalBlueContainer,
                            selectedLabelColor = RoyalBlue
                        ),
                        modifier = Modifier.testTag("pyq_filter_subject_${subject.id}")
                    )
                }
            }

            // 3. Year Filter Row
            Text(
                text = strings.pyqFilterYearLabel,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = filterYear == null,
                    onClick = { onSelectYear(null) },
                    label = { Text(strings.pyqAllYears, fontWeight = FontWeight.SemiBold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SaffronContainer,
                        selectedLabelColor = SaffronDark
                    ),
                    modifier = Modifier.testTag("pyq_filter_year_all")
                )
                PyqYear.newestFirst.forEach { year ->
                    val selected = filterYear == year
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectYear(year) },
                        label = {
                            Text(
                                text = year.displayLabel.get(filterMedium),
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = if (year.isBoardCancelledPractice) Color(0xFFFEF3C7) else SaffronContainer,
                            selectedLabelColor = if (year.isBoardCancelledPractice) Color(0xFF92400E) else SaffronDark
                        ),
                        modifier = Modifier.testTag("pyq_filter_year_${year.code}")
                    )
                }
            }
        }
    }
}

@Composable
private fun PyqPaperCard(
    item: PyqPaperListItem,
    strings: AppStrings,
    onViewPaper: () -> Unit,
    onDownloadPdf: () -> Unit
) {
    val effectiveStrings = LocalizedStrings.forMedium(item.effectiveMedium)
    val subjectTitle = item.subject.name.get(item.effectiveMedium)
    val yearTitle = item.year.displayLabel.get(item.effectiveMedium)
    val isFreePreview = !item.isLocked && item.year in PyqPapersConfig.FREE_PREVIEW_YEARS

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pyq_paper_card_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (item.isLocked) SaffronOrange.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(
                                color = if (item.isLocked) SaffronContainer else RoyalBlueContainer,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (item.isLocked) Icons.Default.Lock else Icons.Default.Description,
                            contentDescription = null,
                            tint = if (item.isLocked) SaffronDark else RoyalBlue,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = subjectTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$yearTitle • ${item.paperSetCode}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (item.isLocked) {
                        Surface(
                            color = SaffronContainer,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, SaffronOrange.copy(alpha = 0.6f)),
                            modifier = Modifier.testTag("pyq_lock_pro_badge_${item.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = strings.lockedBadge,
                                    tint = SaffronDark,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = strings.proBadge,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SaffronDark
                                )
                            }
                        }
                    } else if (isFreePreview) {
                        Surface(
                            color = EmeraldContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = strings.pyqFreePreviewBadge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldCorrect,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // Metadata pills row: Marks, Duration, 2021 Cancelled badge if applicable
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = effectiveStrings.pyqMarksFormat(item.totalMarks),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = effectiveStrings.pyqTimeFormat(item.durationHours),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                if (item.year.isBoardCancelledPractice) {
                    Surface(
                        color = Color(0xFFFEF3C7),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0xFFD97706))
                    ) {
                        Text(
                            text = effectiveStrings.pyqBoardCancelledBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Two primary 48dp-compliant action buttons: View Paper & Download PDF
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onViewPaper,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("pyq_view_paper_${item.id}")
                ) {
                    Icon(
                        imageVector = if (item.isLocked) Icons.Default.Lock else Icons.Default.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.pyqViewPaperButton,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = onDownloadPdf,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (item.isLocked) SaffronOrange else RoyalBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("pyq_download_pdf_${item.id}")
                ) {
                    Icon(
                        imageVector = if (item.isLocked) Icons.Default.Lock else Icons.Default.Download,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.pyqDownloadPdfButton,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
