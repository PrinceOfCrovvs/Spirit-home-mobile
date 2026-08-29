package com.example.ui_design


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ScanlineOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier
        .fillMaxSize()) {
        val lineHeight = 3.dp.toPx()
        val space = 3.dp.toPx()
        var y = 0f
        while (y < size.height) {
            drawLine(
                color = Color.Black.copy(alpha = 0.25f),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = lineHeight
            )
            y += lineHeight + space
        }
    }
}

@Composable
fun Background(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
)  {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        CogitatorColors.CogitatorBackgroundCenter,
                        CogitatorColors.CogitatorBackgroundEdge
                    ),
                    center = Offset.Unspecified,
                    radius = Float.POSITIVE_INFINITY
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}


fun Modifier.maskedOffsetBorder(
    borderColor: Color,
    backgroundColor: Color,
    width: Dp,
    offset: Dp,
    cornerRadius: Dp
) = this.drawWithContent {
    val strokeWidthPx = width.toPx()
    val offsetPx = offset.toPx()

    val radiusPx = cornerRadius.toPx()
    val cornerRadiusObject = CornerRadius(radiusPx, radiusPx)

    inset(
        horizontal = -offsetPx,
        vertical = -offsetPx
    ) {
        drawRoundRect(
            color = backgroundColor,
            cornerRadius = cornerRadiusObject
        )

        drawRoundRect(
            color = borderColor,
            cornerRadius = cornerRadiusObject,
            style = Stroke(width = strokeWidthPx)
        )
    }


    drawContent()
}