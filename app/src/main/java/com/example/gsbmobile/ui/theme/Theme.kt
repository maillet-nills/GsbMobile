package com.example.gsbmobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GsbColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = Secondary,
    secondary = Secondary,
    onSecondary = Primary,
    tertiary = Accent,
    onTertiary = Color.White,
    background = Secondary,
    onBackground = ButtonPrimary,
    surface = Secondary,
    onSurface = ButtonPrimary,
    error = ErrorColor,
    onError = Color.White
)

@Composable
fun GsbMobileTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GsbColorScheme,
        typography = Typography,
        content = content
    )
}