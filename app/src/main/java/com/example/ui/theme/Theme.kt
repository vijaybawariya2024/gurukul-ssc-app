package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val GurukulLightColors = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = Color.White,
    primaryContainer = RoyalBlueContainer,
    onPrimaryContainer = OnRoyalBlueContainer,
    secondary = SaffronOrange,
    onSecondary = Color.White,
    secondaryContainer = SaffronContainer,
    onSecondaryContainer = OnSaffronContainer,
    tertiary = AcademicGold,
    onTertiary = InkPrimary,
    tertiaryContainer = AcademicGoldContainer,
    onTertiaryContainer = OnAcademicGoldContainer,
    background = ParchmentLight,
    onBackground = InkPrimary,
    surface = CardSurfaceLight,
    onSurface = InkPrimary,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = InkSecondary,
    outline = OutlineSubtle,
    error = CrimsonWrong,
    onError = Color.White,
    errorContainer = CrimsonContainer,
    onErrorContainer = CrimsonWrong
)

private val GurukulDarkColors = darkColorScheme(
    primary = RoyalBlueNightPrimary,
    onPrimary = RoyalBlueDark,
    primaryContainer = RoyalBlue,
    onPrimaryContainer = Color.White,
    secondary = SaffronNightSecondary,
    onSecondary = OnSaffronContainer,
    secondaryContainer = SaffronDark,
    onSecondaryContainer = SaffronContainer,
    tertiary = GoldNightTertiary,
    onTertiary = OnAcademicGoldContainer,
    tertiaryContainer = OnAcademicGoldContainer,
    onTertiaryContainer = AcademicGoldContainer,
    background = NightCanvas,
    onBackground = NightTextPrimary,
    surface = NightSurface,
    onSurface = NightTextPrimary,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightTextSecondary,
    outline = Color(0xFF334155),
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF7F1D1D),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2)
)

val GurukulShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GurukulTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) GurukulDarkColors else GurukulLightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = GurukulTypography,
        shapes = GurukulShapes,
        content = content
    )
}
