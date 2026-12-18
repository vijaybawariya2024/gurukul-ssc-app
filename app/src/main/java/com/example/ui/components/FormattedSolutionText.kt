package com.example.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/**
 * Converts **bold** markdown markers inside Board Model Answer Sheets into Compose AnnotatedString
 * with crisp FontWeight.Bold spans and no raw asterisk clutter.
 */
fun formatMarkdownBoldAnnotated(raw: String): AnnotatedString {
    if (!raw.contains("**")) return AnnotatedString(raw)
    return buildAnnotatedString {
        var cursor = 0
        while (cursor < raw.length) {
            val open = raw.indexOf("**", startIndex = cursor)
            if (open == -1) {
                append(raw.substring(cursor))
                break
            }
            if (open > cursor) {
                append(raw.substring(cursor, open))
            }
            val close = raw.indexOf("**", startIndex = open + 2)
            if (close == -1) {
                append(raw.substring(open))
                break
            }
            val boldSegment = raw.substring(open + 2, close)
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                append(boldSegment)
            }
            cursor = close + 2
        }
    }
}

@Composable
fun rememberFormattedSolution(raw: String): AnnotatedString =
    remember(raw) { formatMarkdownBoldAnnotated(raw) }

/**
 * Converts plain text with **bold** markers into escaped HTML suitable for WebView PrintDocumentAdapter.
 */
fun formatMarkdownBoldToHtml(raw: String): String {
    val escaped = buildString(raw.length + 16) {
        for (ch in raw) {
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }
    val sb = StringBuilder(escaped.length + 32)
    var cursor = 0
    while (cursor < escaped.length) {
        val open = escaped.indexOf("**", startIndex = cursor)
        if (open == -1) {
            sb.append(escaped.substring(cursor))
            break
        }
        if (open > cursor) {
            sb.append(escaped.substring(cursor, open))
        }
        val close = escaped.indexOf("**", startIndex = open + 2)
        if (close == -1) {
            sb.append(escaped.substring(open))
            break
        }
        sb.append("<strong>")
        sb.append(escaped.substring(open + 2, close))
        sb.append("</strong>")
        cursor = close + 2
    }
    return sb.toString().replace("\n", "<br/>")
}
