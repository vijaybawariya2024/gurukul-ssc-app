package com.example.ui.components

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.view.Window
import android.view.WindowManager
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isAltPressed
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isMetaPressed
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.isSecondaryPressed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogWindowProvider
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.ui.theme.RoyalBlue
import kotlin.math.ceil

/**
 * Formats a privacy-safe student identity watermark for protected content & PDF sheets.
 */
fun formatStudentWatermark(
    fullName: String,
    mobileNumber: String,
    email: String
): String {
    val safeName = fullName.trim().take(48).ifBlank { "Gurukul Student" }
    val digits = mobileNumber.filter { it.isDigit() }
    val maskedMobile = if (digits.length >= 10) {
        "${digits.take(2)}XXXXXX${digits.takeLast(2)}"
    } else {
        digits.ifBlank { "Verified" }
    }
    val trimmedEmail = email.trim()
    val maskedEmail = trimmedEmail.split("@").let { parts ->
        if (parts.size == 2 && parts[0].isNotBlank()) {
            val local = parts[0]
            val prefix = local.take(3)
            "$prefix***@${parts[1]}"
        } else {
            trimmedEmail
        }
    }
    return listOf(safeName, maskedMobile, maskedEmail)
        .filter { it.isNotBlank() }
        .joinToString(" • ")
}

/**
 * Blocks hardware keyboard copy/cut/save/print/devtools shortcuts and right-click context actions
 * on protected exam, model-answer, and PYQ screens while keeping normal scrolling & taps intact.
 */
fun Modifier.blockContentCopyShortcuts(): Modifier = this
    .onPreviewKeyEvent { keyEvent ->
        if (keyEvent.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
        val ctrlOrMeta = keyEvent.isCtrlPressed || keyEvent.isMetaPressed
        val blockKey = when {
            ctrlOrMeta && keyEvent.key in setOf(Key.C, Key.X, Key.U, Key.S, Key.P, Key.A) -> true
            ctrlOrMeta && keyEvent.isShiftPressed && keyEvent.key in setOf(Key.I, Key.J, Key.C) -> true
            keyEvent.isMetaPressed && keyEvent.isAltPressed && keyEvent.key == Key.I -> true
            keyEvent.key == Key.F12 || keyEvent.key == Key.Copy || keyEvent.key == Key.Cut -> true
            else -> false
        }
        blockKey
    }
    .pointerInput(Unit) {
        awaitPointerEventScope {
            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Initial)
                if (event.buttons.isSecondaryPressed) {
                    event.changes.forEach { it.consume() }
                }
            }
        }
    }

/**
 * Applies OS-level FLAG_SECURE to the current Window (including Dialog windows)
 * so screenshots, screen recordings, and task-switcher previews are blocked natively.
 */
@Composable
fun WindowSecureFlagEffect(enabled: Boolean = true) {
    val view = LocalView.current
    val context = LocalContext.current
    val dialogWindow = (view.parent as? DialogWindowProvider)?.window
    val activityWindow = remember(context) { context.findActivity()?.window }
    val targetWindow: Window? = dialogWindow ?: activityWindow

    SideEffect {
        if (enabled) {
            targetWindow?.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }

    DisposableEffect(targetWindow, enabled) {
        if (enabled) {
            targetWindow?.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
        onDispose {
            // Keep activity window secured; only dialog windows are scoped to dialog lifetime
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

/**
 * Non-interactive diagonal tiled student watermark rendered smoothly over paid content.
 */
@Composable
fun StudentWatermarkOverlay(
    watermarkText: String,
    modifier: Modifier = Modifier
) {
    if (watermarkText.isBlank()) return
    val textMeasurer = rememberTextMeasurer()
    val watermarkColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.065f)
    val textStyle = remember(watermarkColor) {
        TextStyle(
            color = watermarkColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .testTag("student_watermark_overlay")
    ) {
        val measured = textMeasurer.measure(text = watermarkText, style = textStyle)
        val stepX = (measured.size.width + 88f).coerceAtLeast(240f)
        val stepY = (measured.size.height + 115f).coerceAtLeast(140f)
        val cols = ceil(size.width / stepX).toInt() + 2
        val rows = ceil(size.height / stepY).toInt() + 2

        rotate(degrees = -26f, pivot = Offset(size.width / 2f, size.height / 2f)) {
            for (r in -1..rows) {
                val xShift = if (r % 2 == 0) 0f else stepX * 0.5f
                for (c in -1..cols) {
                    val x = c * stepX + xShift - 120f
                    val y = r * stepY - 60f
                    drawText(
                        textLayoutResult = measured,
                        topLeft = Offset(x, y)
                    )
                }
            }
        }
    }
}

/**
 * Wraps Exam, Model Answer, and PYQ screens with:
 * 1. Copy/right-click/devtools shortcut blocking
 * 2. Diagonal repeating student identity watermark on paid content
 * 3. Instant blur + privacy shield whenever the window loses focus or enters background
 */
@Composable
fun ProtectedPaidContentContainer(
    isProtected: Boolean,
    watermarkText: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val windowInfo = LocalWindowInfo.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var isForeground by remember { mutableStateOf(true) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> isForeground = true
                Lifecycle.Event.ON_PAUSE,
                Lifecycle.Event.ON_STOP -> isForeground = false
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val shouldBlur = isProtected && (!windowInfo.isWindowFocused || !isForeground)

    Box(
        modifier = modifier
            .fillMaxSize()
            .blockContentCopyShortcuts()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(if (shouldBlur) Modifier.blur(18.dp) else Modifier)
        ) {
            content()
        }

        if (isProtected) {
            StudentWatermarkOverlay(watermarkText = watermarkText)
        }

        if (shouldBlur) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xD90F172A))
                    .padding(24.dp)
                    .testTag("privacy_focus_shield"),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 6.dp
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = "Protected Content",
                            tint = RoyalBlue,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "Protected Exam Content Hidden",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Return focus to Gurukul SSC Exam Maharashtra to continue viewing.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
