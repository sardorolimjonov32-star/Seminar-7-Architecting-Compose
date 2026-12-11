package com.example.seminar5.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Navy,
    secondary = Blue,
    background = PaleYellow,
    surface = White,
    onPrimary = White,
    onSecondary = White
)

private val DarkColors = darkColorScheme(
    primary = Blue,
    secondary = PaleYellow,
    background = DarkNavy,
    surface = Navy
)

@Composable
fun Seminar5Theme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
