package com.example.data.pyq

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.data.model.LocalizedStrings
import com.example.ui.components.formatMarkdownBoldToHtml
import java.util.concurrent.atomic.AtomicBoolean

sealed interface PyqPdfDispatchResult {
    data object ExternalDownloadQueued : PyqPdfDispatchResult
    data object ExternalUrlOpened : PyqPdfDispatchResult
    data object PrintSheetLaunched : PyqPdfDispatchResult
    data object Failed : PyqPdfDispatchResult
}

/**
 * Handles "Download PDF" for any 2020–March 2026 PYQ paper:
 * - If [paper.pdfUrl] is configured, downloads/opens the real external PDF directly.
 * - Otherwise, generates crisp print-ready A4 HTML with @media print CSS (question paper only,
 *   no answer key) and dispatches Android PrintManager ("Save as PDF").
 */
object PyqPdfExporter {

    fun exportOrOpenPdf(
        context: Context,
        paper: OfficialBoardQuestionPaper,
        studentWatermark: String = ""
    ): PyqPdfDispatchResult {
        val url = paper.pdfUrl.trim()
        if (url.isNotEmpty()) {
            return openOrDownloadExternalPdf(context, paper, url)
        }
        return if (launchFormattedPaperPrint(context, paper, studentWatermark)) {
            PyqPdfDispatchResult.PrintSheetLaunched
        } else {
            PyqPdfDispatchResult.Failed
        }
    }

    private fun openOrDownloadExternalPdf(
        context: Context,
        paper: OfficialBoardQuestionPaper,
        rawUrl: String
    ): PyqPdfDispatchResult {
        val uri = runCatching { Uri.parse(rawUrl) }.getOrNull()
        val scheme = uri?.scheme?.lowercase()
        if (uri == null || (scheme != "https" && scheme != "http")) {
            return PyqPdfDispatchResult.Failed
        }

        val isDirectPdfDownload = rawUrl.contains(".pdf", ignoreCase = true) ||
            rawUrl.contains("export=download", ignoreCase = true)

        if (isDirectPdfDownload) {
            val queued = runCatching {
                val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as? DownloadManager
                    ?: return@runCatching false
                val fileName = "Gurukul_SSC_${paper.subject.code}_${paper.year.yearInt}.pdf"
                val request = DownloadManager.Request(uri).apply {
                    setTitle("${paper.subjectDisplayTitle} (${paper.year.displayLabel.get(paper.effectiveMedium)})")
                    setDescription(paper.boardName)
                    setMimeType("application/pdf")
                    setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
                }
                dm.enqueue(request)
                true
            }.getOrDefault(false)
            if (queued) return PyqPdfDispatchResult.ExternalDownloadQueued
        }

        val opened = runCatching {
            val viewIntent = Intent(Intent.ACTION_VIEW, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(viewIntent)
            true
        }.getOrDefault(false)

        return if (opened) PyqPdfDispatchResult.ExternalUrlOpened else PyqPdfDispatchResult.Failed
    }

    private fun launchFormattedPaperPrint(
        context: Context,
        paper: OfficialBoardQuestionPaper,
        studentWatermark: String
    ): Boolean {
        return runCatching {
            val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
                ?: return false
            val html = buildOfficialQuestionPaperHtml(paper, studentWatermark)
            val jobName = "Gurukul_SSC_${paper.subject.code}_${paper.year.yearInt}_Paper"
            val webView = WebView(context).apply {
                settings.javaScriptEnabled = false
                settings.allowFileAccess = false
                settings.allowContentAccess = false
            }
            val dispatched = AtomicBoolean(false)
            webView.webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView, url: String?) {
                    if (dispatched.compareAndSet(false, true)) {
                        val adapter = view.createPrintDocumentAdapter(jobName)
                        val attrs = PrintAttributes.Builder()
                            .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                            .build()
                        printManager.print(jobName, adapter, attrs)
                    }
                }
            }
            webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
            true
        }.getOrDefault(false)
    }

    /**
     * Generates clean official Maharashtra SSC Question Paper HTML with `@media print` CSS.
     * Hides non-paper controls on print and strictly omits any answer keys or hints.
     */
    fun buildOfficialQuestionPaperHtml(
        paper: OfficialBoardQuestionPaper,
        studentWatermark: String = ""
    ): String {
        val strings = LocalizedStrings.forMedium(paper.effectiveMedium)
        val safeWatermark = formatMarkdownBoldToHtml(studentWatermark)
        val sb = StringBuilder()
        sb.append(
            """
            <!DOCTYPE html>
            <html>
            <head>
            <meta charset="utf-8"/>
            <meta http-equiv="Content-Security-Policy" content="default-src 'none'; style-src 'unsafe-inline';"/>
            <style>
              @page { size: A4; margin: 14mm 15mm; }
              @media print {
                .no-print { display: none !important; }
                body { padding: 0; background: #FFFFFF; }
                .paper-sheet { border: 1.5px solid #111827; box-shadow: none; }
              }
              body {
                font-family: 'Noto Sans Devanagari', 'Noto Sans', Arial, sans-serif;
                color: #111827;
                background: #FFFFFF;
                margin: 0;
                padding: 12px;
                font-size: 13px;
                line-height: 1.52;
              }
              .paper-sheet {
                border: 2px solid #0F172A;
                padding: 16px 18px;
              }
              .top-meta {
                display: flex;
                justify-content: space-between;
                align-items: center;
                font-size: 11.5px;
                font-weight: bold;
                margin-bottom: 8px;
              }
              .seat-box {
                border: 1.5px solid #0F172A;
                padding: 3px 10px;
                letter-spacing: 1px;
              }
              .board-header {
                text-align: center;
                border-top: 2px solid #0F172A;
                border-bottom: 2px solid #0F172A;
                padding: 10px 6px;
                margin-bottom: 10px;
              }
              .board-name {
                font-size: 14px;
                font-weight: bold;
                text-transform: uppercase;
                margin-bottom: 3px;
              }
              .exam-banner {
                font-size: 12.5px;
                font-weight: bold;
                color: #1E293B;
                margin-bottom: 4px;
              }
              .subject-title {
                font-size: 16px;
                font-weight: bold;
                color: #0F172A;
              }
              .time-marks-row {
                display: flex;
                justify-content: space-between;
                font-weight: bold;
                font-size: 13px;
                padding: 6px 4px;
                border-bottom: 1px solid #475569;
                margin-bottom: 10px;
              }
              .instructions {
                background: #F8FAFC;
                border: 1px solid #CBD5E1;
                padding: 8px 12px;
                margin-bottom: 14px;
                font-size: 12px;
              }
              .instructions-title {
                font-weight: bold;
                margin-bottom: 4px;
              }
              .instructions ul {
                margin: 0;
                padding-left: 18px;
              }
              .section-block {
                margin-bottom: 16px;
              }
              .section-header {
                display: flex;
                justify-content: space-between;
                align-items: baseline;
                border-bottom: 1.5px solid #334155;
                padding-bottom: 4px;
                margin-bottom: 6px;
                font-weight: bold;
                font-size: 13.5px;
              }
              .section-directive {
                font-style: italic;
                font-size: 12px;
                color: #334155;
                margin-bottom: 8px;
              }
              .q-row {
                display: flex;
                justify-content: space-between;
                align-items: flex-start;
                gap: 12px;
                margin-bottom: 10px;
                page-break-inside: avoid;
              }
              .q-body {
                flex: 1;
              }
              .q-marks {
                font-weight: bold;
                white-space: nowrap;
                min-width: 44px;
                text-align: right;
              }
              .footer-note {
                text-align: center;
                font-size: 11px;
                color: #475569;
                border-top: 1px dashed #94A3B8;
                padding-top: 8px;
                margin-top: 16px;
              }
            </style>
            </head>
            <body>
              <div class="paper-sheet">
                <div class="top-meta">
                  <span>${formatMarkdownBoldToHtml(paper.paperSetCode)}</span>
                  <span class="seat-box">${formatMarkdownBoldToHtml(strings.pyqSeatNoLabel)} : [ &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ]</span>
                </div>
                <div class="board-header">
                  <div class="board-name">${formatMarkdownBoldToHtml(paper.boardName)}</div>
                  <div class="exam-banner">${formatMarkdownBoldToHtml(paper.examBanner)}</div>
                  <div class="subject-title">${formatMarkdownBoldToHtml(paper.subjectDisplayTitle)}</div>
                </div>
                <div class="time-marks-row">
                  <span>${formatMarkdownBoldToHtml(strings.pyqTimeFormat(paper.durationHours))}</span>
                  <span>${formatMarkdownBoldToHtml(strings.pyqMarksFormat(paper.totalMarks))}</span>
                </div>
                <div class="instructions">
                  <div class="instructions-title">${formatMarkdownBoldToHtml(paper.instructionsHeading)}</div>
                  <ul>
            """.trimIndent()
        )
        paper.instructions.forEach { inst ->
            sb.append("<li>${formatMarkdownBoldToHtml(inst)}</li>")
        }
        sb.append("</ul></div>")

        paper.sections.forEach { section ->
            sb.append("<div class=\"section-block\">")
            sb.append("<div class=\"section-header\">")
            sb.append("<span>${formatMarkdownBoldToHtml(section.questionNumberLabel)} : ${formatMarkdownBoldToHtml(section.heading)}</span>")
            sb.append("<span>[${section.sectionMarks}]</span>")
            sb.append("</div>")
            sb.append("<div class=\"section-directive\">${formatMarkdownBoldToHtml(section.directive)}</div>")
            section.questions.forEach { item ->
                sb.append("<div class=\"q-row\">")
                sb.append("<div class=\"q-body\"><strong>${formatMarkdownBoldToHtml(item.label)}</strong> ${formatMarkdownBoldToHtml(item.promptText)}</div>")
                sb.append("<div class=\"q-marks\">[${item.marks}]</div>")
                sb.append("</div>")
            }
            sb.append("</div>")
        }

        sb.append("<div class=\"footer-note\">${formatMarkdownBoldToHtml(paper.rightMarksNote)} • ${formatMarkdownBoldToHtml(strings.pyqNoAnswerKeyNotice)}")
        if (safeWatermark.isNotBlank()) {
            sb.append("<br/>Licensed Copy: $safeWatermark")
        }
        sb.append("</div>")
        sb.append("</div></body></html>")
        return sb.toString()
    }
}
