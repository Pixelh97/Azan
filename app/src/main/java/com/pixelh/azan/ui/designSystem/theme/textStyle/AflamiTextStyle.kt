package com.pixelh.azan.ui.designSystem.theme.textStyle

import androidx.compose.ui.text.TextStyle

data class AzanTextStyle(
    val title: SizedTextStyle,
    val appName: SizedTextStyle,
)

data class SizedTextStyle(
    val large: TextStyle,
    val medium: TextStyle,
    val small: TextStyle,
)
