package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.LocalizedStrings
import com.example.data.pyq.OfficialBoardQuestionPaper
import com.example.data.pyq.PyqPaperSection
import com.example.ui.components.ProtectedPaidContentContainer
import com.example.ui.components.WindowSecureFlagEffect
import com.example.ui.components.rememberFormattedSolution
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SaffronOrange

private val PaperInk = Color(0xFF0F172A)
private val PaperInkSecondary = Color(0xFF334155)
private val PaperBorder = Color(0xFF1E293B)
private val PaperSoftBg = Color(0xFFF8FAFC)
private val PaperSoftBorder = Color(0xFFCBD5E1)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PyqPaperViewerDialog(
    paper: OfficialBoardQuestionPaper,
    studentWatermark: String = "",
    onDownloadPdf: () -> Unit,
    onDismiss: () -> Unit
) {
    val strings = LocalizedStrings.forMedium(paper.effectiveMedium)
    val hasExternalPdf = paper.pdfUrl.isNotBlank()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        WindowSecureFlagEffect(enabled = true)
        ProtectedPaidContentContainer(
            isProtected = true,
            watermarkText = studentWatermark
        ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color(0xFFE2E8F0),
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = RoyalBlue,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("pyq_viewer_close")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = strings.backButton
                            )
                        }
                    },
                    title = {
                        Column {
                            Text(
                                text = paper.subjectDisplayTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${paper.year.displayLabel.get(paper.effectiveMedium)} • ${strings.pyqMarksFormat(paper.totalMarks)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = AcademicGold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    },
                    actions = {
                        Button(
                            onClick = onDownloadPdf,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SaffronOrange,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .testTag("pyq_viewer_download_pdf")
                        ) {
                            Icon(
                                imageVector = if (hasExternalPdf) Icons.Default.Download else Icons.Default.Print,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = strings.pyqDownloadPdfButton,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                )
            }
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
                        .widthIn(max = 760.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        OfficialBoardPaperSheet(
                            paper = paper,
                            strings = strings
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
private fun OfficialBoardPaperSheet(
    paper: OfficialBoardQuestionPaper,
    strings: com.example.data.model.AppStrings
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pyq_official_paper_sheet"),
        color = Color.White,
        shape = RoundedCornerShape(6.dp),
        shadowElevation = 4.dp,
        border = BorderStroke(1.5.dp, PaperBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top Meta Row: Paper Set Code + Seat No Box
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = paper.paperSetCode,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = PaperInk
                )
                Box(
                    modifier = Modifier
                        .border(1.2.dp, PaperBorder, RoundedCornerShape(3.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "${strings.pyqSeatNoLabel} : [              ]",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = PaperInk
                    )
                }
            }

            // Official Board Header Block
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, PaperBorder)
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = paper.boardName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PaperInk,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = paper.examBanner,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = PaperInkSecondary,
                    textAlign = TextAlign.Center
                )
                if (paper.year.isBoardCancelledPractice) {
                    Surface(
                        color = Color(0xFFFEF3C7),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0xFFD97706))
                    ) {
                        Text(
                            text = strings.pyqBoardCancelledBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = paper.subjectDisplayTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = PaperInk,
                    textAlign = TextAlign.Center
                )
            }

            // Time & Max Marks Bar
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.pyqTimeFormat(paper.durationHours),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = PaperInk
                    )
                    Text(
                        text = strings.pyqMarksFormat(paper.totalMarks),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = PaperInk
                    )
                }
                HorizontalDivider(thickness = 1.2.dp, color = PaperBorder)
            }

            // General Instructions Box
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PaperSoftBg, RoundedCornerShape(4.dp))
                    .border(1.dp, PaperSoftBorder, RoundedCornerShape(4.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = paper.instructionsHeading,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PaperInk
                )
                paper.instructions.forEachIndexed { idx, instruction ->
                    Text(
                        text = "${idx + 1}. $instruction",
                        style = MaterialTheme.typography.bodySmall,
                        color = PaperInkSecondary
                    )
                }
            }

            // Question Sections (Strictly NO Answer Keys, Options, or Hints)
            paper.sections.forEach { section ->
                OfficialPaperSectionBlock(section = section)
            }

            HorizontalDivider(thickness = 1.dp, color = PaperSoftBorder)

            // Footer Notice: Question Paper Only (No Answer Key)
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = paper.rightMarksNote,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = PaperInkSecondary,
                    textAlign = TextAlign.Center
                )
                Surface(
                    color = Color(0xFFF1F5F9),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, PaperSoftBorder)
                ) {
                    Text(
                        text = strings.pyqNoAnswerKeyNotice,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = PaperInk,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun OfficialPaperSectionBlock(section: PyqPaperSection) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, PaperSoftBorder, RoundedCornerShape(4.dp))
                .background(PaperSoftBg, RoundedCornerShape(4.dp))
                .padding(horizontal = 10.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${section.questionNumberLabel} : ${section.heading}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = PaperInk,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "[${section.sectionMarks}]",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color = PaperInk
            )
        }

        Text(
            text = section.directive,
            style = MaterialTheme.typography.bodySmall,
            fontStyle = FontStyle.Italic,
            color = PaperInkSecondary,
            modifier = Modifier.padding(horizontal = 2.dp)
        )

        section.questions.forEach { item ->
            val formattedPrompt = rememberFormattedSolution(item.promptText)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = PaperInk
                    )
                    Text(
                        text = formattedPrompt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = PaperInk,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "[${item.marks}]",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PaperInk
                )
            }
        }
    }
}
