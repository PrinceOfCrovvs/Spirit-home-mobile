package com.example.ui_design

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val CogitatorTextStyle = TextStyle(
    fontFamily = FontFamily.Monospace,
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    color = CogitatorColors.CogitatorTextPrimary
)

val GlowingTextStyle = CogitatorTextStyle.copy(
    shadow = Shadow(
        color = CogitatorColors.CogitatorAccent.copy(alpha = 0.6f),
        offset = Offset(0f, 0f),
        blurRadius = 8f
    )
)