package com.pixelh.azan.ui.designSystem.theme.textStyle

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.pixelh.azan.R

private val Kamali =
    FontFamily(
        Font(R.font.kamali_regular, FontWeight.Normal),
    )
private val JannaLt =
    FontFamily(
        Font(R.font.janna_lt_bold, FontWeight.Bold),
    )
internal val defaultTextStyle =
    AzanTextStyle(
        title =
            SizedTextStyle(
                large =
                    TextStyle(
                        fontFamily = JannaLt,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                    ),
                medium =
                    TextStyle(
                        fontFamily = JannaLt,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                    ),
                small =
                    TextStyle(
                        fontFamily = JannaLt,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
            ),
        appName =
            SizedTextStyle(
                large =
                    TextStyle(
                        fontFamily = Kamali,
                        fontWeight = FontWeight.Normal,
                        fontSize = 80.sp,
                    ),
                medium =
                    TextStyle(
                        fontFamily = Kamali,
                        fontWeight = FontWeight.Normal,
                        fontSize = 80.sp,
                    ),
                small =
                    TextStyle(
                        fontFamily = Kamali,
                        fontWeight = FontWeight.Normal,
                        fontSize = 80.sp,
                    ),
            ),
    )
internal val LocalAzanTextStyle = staticCompositionLocalOf { defaultTextStyle }
