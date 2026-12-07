package com.monolith.biometrics.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val MonolithColorScheme = darkColorScheme(
    primary = MonolithTokens.PeakCrimson,
    onPrimary = MonolithTokens.SilverBright,
    secondary = MonolithTokens.MachinedSilver,
    onSecondary = MonolithTokens.Obsidian,
    background = MonolithTokens.Obsidian,
    onBackground = MonolithTokens.MachinedSilver,
    surface = MonolithTokens.ElevatedSlate,
    onSurface = MonolithTokens.MachinedSilver,
    surfaceVariant = MonolithTokens.GunmetalSteel,
    onSurfaceVariant = MonolithTokens.SilverMuted,
    outline = MonolithTokens.GunmetalHighlight
)

private val MonolithTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        letterSpacing = 1.4.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        letterSpacing = 1.1.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        letterSpacing = 1.2.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp
    )
)

@Composable
fun MonolithTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MonolithColorScheme,
        typography = MonolithTypography,
        content = content
    )
}
