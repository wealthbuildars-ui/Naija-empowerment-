package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = SleekDarkPrimary,
    primaryContainer = SleekDarkSecondaryContainer,
    secondary = SleekDarkSecondaryContainer,
    tertiary = GoldAccent,
    background = SleekDarkBg,
    surface = SleekDarkSurface,
    onPrimary = SleekDarkOnPrimary,
    onSecondary = Color.White,
    onBackground = SleekDarkOnSurface,
    onSurface = SleekDarkOnSurface,
    secondaryContainer = SleekDarkSecondaryContainer,
    onSecondaryContainer = SleekDarkOnSecondaryContainer,
    surfaceVariant = SleekDarkSurface.copy(alpha = 0.8f)
)

private val LightColorScheme = lightColorScheme(
    primary = SleekPrimary,
    primaryContainer = SleekSecondaryContainer,
    secondary = SleekSecondaryContainer,
    tertiary = GoldAccent,
    background = SleekLightBg,
    surface = SleekSurface,
    onPrimary = SleekOnPrimary,
    onSecondary = SleekOnSecondaryContainer,
    onBackground = SleekOnSurface,
    onSurface = SleekOnSurface,
    secondaryContainer = SleekSecondaryContainer,
    onSecondaryContainer = SleekOnSecondaryContainer,
    surfaceVariant = Color(0xFFE2E8F0) // slate-200
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Enforce our elegant "Sleek Interface" theme
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
