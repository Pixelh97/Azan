package com.pixelh.azan.ui.designSystem.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.pixelh.azan.R
import com.pixelh.azan.ui.designSystem.theme.AppTheme

@Composable
fun ScreenBackground(
    backgroundResId: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        Image(
            painter = painterResource(backgroundResId),
            contentDescription = "null",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(
                        brush =
                            Brush.verticalGradient(
                                colors =
                                    listOf(
                                        AppTheme.color.title.copy(alpha = 0.7f),
                                        AppTheme.color.title,
                                    ),
                            ),
                    ),
        )
    }
}

@Preview
@Composable
private fun BackgroundPrev() {
    ScreenBackground(backgroundResId = R.drawable.bg_home_screen)
}
