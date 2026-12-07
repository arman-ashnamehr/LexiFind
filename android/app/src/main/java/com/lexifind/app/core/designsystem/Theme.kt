package com.lexifind.app.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = LexiFindPalette.Indigo,
    onPrimary = LexiFindPalette.Neutral0,
    secondary = LexiFindPalette.Violet,
    onSecondary = LexiFindPalette.Neutral0,
    background = LexiFindPalette.Neutral50,
    onBackground = LexiFindPalette.Neutral900,
    surface = LexiFindPalette.Neutral0,
    onSurface = LexiFindPalette.Neutral900,
    surfaceVariant = LexiFindPalette.Neutral100,
    onSurfaceVariant = LexiFindPalette.Neutral700,
    error = LexiFindPalette.ErrorLight,
    onError = LexiFindPalette.OnErrorLight,
    outline = LexiFindPalette.Neutral500
)

private val DarkColorScheme = darkColorScheme(
    primary = LexiFindPalette.IndigoLight,
    onPrimary = LexiFindPalette.DarkOnPrimary,
    secondary = LexiFindPalette.VioletLight,
    onSecondary = LexiFindPalette.DarkOnSecondary,
    background = LexiFindPalette.Neutral950,
    onBackground = LexiFindPalette.Neutral200,
    surface = LexiFindPalette.DarkSurface,
    onSurface = LexiFindPalette.Neutral200,
    surfaceVariant = LexiFindPalette.Neutral700,
    onSurfaceVariant = LexiFindPalette.Neutral200,
    error = LexiFindPalette.ErrorDark,
    onError = LexiFindPalette.OnErrorDark,
    outline = LexiFindPalette.Neutral500
)

@Composable
fun LexiFindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        shapes = LexiFindShapes,
        content = content
    )
}
