package com.adsterra.automation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush

private val FuturisticDarkColors = darkColorScheme(
    primary = AccentPurple,
    onPrimary = TextPrimary,
    secondary = AccentBlue,
    onSecondary = TextPrimary,
    tertiary = AccentCyan,
    background = NavyDeep,
    onBackground = TextPrimary,
    surface = NavySurface,
    onSurface = TextPrimary,
    surfaceVariant = NavyElevated,
    onSurfaceVariant = TextSecondary,
    error = StatusRed,
    onError = TextPrimary,
    outline = GlassBorder
)

object AppGradients {
    val ScreenBackground = Brush.verticalGradient(
        colors = listOf(NavyDeep, NavyBase, NavyDeep)
    )
    val Accent = Brush.linearGradient(
        colors = listOf(AccentPurple, AccentBlue)
    )
    val BorderGlow = Brush.linearGradient(
        colors = listOf(AccentPurple.copy(alpha = 0.65f), AccentCyan.copy(alpha = 0.45f))
    )
    val Danger = Brush.linearGradient(
        colors = listOf(StatusRed, AccentPurple)
    )
}

@Composable
fun AdsterraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FuturisticDarkColors,
        typography = AppTypography,
        content = content
    )
}
