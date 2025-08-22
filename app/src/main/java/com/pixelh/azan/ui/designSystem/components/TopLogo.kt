package com.pixelh.azan.ui.designSystem.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pixelh.azan.R
import com.pixelh.azan.ui.designSystem.theme.AppTheme

@Composable
fun TopLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.bg_app_name),
            contentDescription = null,
        )
        val textColor =
            Brush.linearGradient(
                colorStops =
                    arrayOf(
                        0.0f to Color(0xFFC0A37C),
                        1.0f to Color(0xFFFFD482),
                    ),
                start = Offset(1200.0f, 0.0f),
                end = Offset(0.0f, 2500.0f),
            )

        Text(
            text = stringResource(R.string.app_name),
            style =
                AppTheme.textStyle.appName.medium
                    .copy(brush = textColor),
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Preview
@Composable
fun TopLogoPreview() {
    TopLogo()
}
