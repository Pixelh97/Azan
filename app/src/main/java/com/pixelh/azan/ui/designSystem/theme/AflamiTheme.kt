package com.pixelh.azan.ui.designSystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import com.pixelh.azan.ui.designSystem.theme.colors.LocalAzanAppColors
import com.pixelh.azan.ui.designSystem.theme.colors.lightThemeColors

@Composable
fun AzanTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val theme = lightThemeColors

    CompositionLocalProvider(
        LocalAzanAppColors provides theme,
        LocalIsDarkTheme provides isDarkTheme,
    ) {
        content()
    }
}

val LocalIsDarkTheme =
    compositionLocalOf<Boolean> {
        error("LocalIsDarkTheme not provided")
    }
