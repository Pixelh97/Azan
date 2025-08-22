package com.pixelh.azan.ui.designSystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import com.pixelh.azan.ui.designSystem.theme.colors.AzanColorScheme
import com.pixelh.azan.ui.designSystem.theme.colors.LocalAzanAppColors
import com.pixelh.azan.ui.designSystem.theme.textStyle.AzanTextStyle
import com.pixelh.azan.ui.designSystem.theme.textStyle.LocalAzanTextStyle

typealias GradientType = @Composable () -> List<Color>

typealias ColorType = @Composable () -> Color

object AppTheme {
    val color: AzanColorScheme
        @Composable @ReadOnlyComposable
        get() = LocalAzanAppColors.current

    val textStyle: AzanTextStyle
        @Composable @ReadOnlyComposable
        get() = LocalAzanTextStyle.current
}
