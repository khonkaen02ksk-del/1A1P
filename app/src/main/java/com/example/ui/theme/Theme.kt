package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = EmeraldDeep,
    onPrimary = OffWhiteSurface,
    primaryContainer = EmeraldLight,
    onPrimaryContainer = OffWhiteSurface,
    secondary = AmberDeep,
    onSecondary = OffWhiteSurface,
    background = WarmPaperBg,
    onBackground = DarkGrayText,
    surface = OffWhiteSurface,
    onSurface = DarkGrayText,
    surfaceVariant = ProgressTrack,
    onSurfaceVariant = DarkGrayText
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldLight,
    onPrimary = OffWhiteSurface,
    primaryContainer = EmeraldDeep,
    onPrimaryContainer = OffWhiteSurface,
    secondary = AmberAccent,
    onSecondary = DarkGrayText,
    background = DarkGrayText,
    onBackground = WarmPaperBg,
    surface = Color(0xFF334155),
    onSurface = WarmPaperBg,
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = WarmPaperBg
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
