package com.example.gods_cleaning_crew.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = BiohazardOrange,
    onPrimary = Color.White,
    secondary = MidnightBlue,
    onSecondary = Color.White,
    background = DeepSlate,
    surface = DeepSlate
)

private val LightColors = lightColorScheme(
    primary = MidnightBlue,
    onPrimary = CleanWhite,
    secondary = BiohazardOrange,
    onSecondary = Color.White,
    background = CleanWhite,
    surface = Color.White
)

@Composable
fun GodsCleaningCrewTheme(content: @Composable () -> Unit) {
    val colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
