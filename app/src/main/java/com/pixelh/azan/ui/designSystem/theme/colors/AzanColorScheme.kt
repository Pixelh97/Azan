package com.pixelh.azan.ui.designSystem.theme.colors

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AzanColorScheme(
    val primary: Color,
    val secondary: Color,
    val primaryVariant: Color,
    val title: Color,
    val body: Color,
    val cardGradient: List<Color>,
)

internal val LocalAzanAppColors = staticCompositionLocalOf { lightThemeColors }
