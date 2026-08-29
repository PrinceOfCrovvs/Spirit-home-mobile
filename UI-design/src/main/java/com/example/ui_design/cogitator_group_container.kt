package com.example.ui_design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui_design.CogitatorColors.CogitatorBackground
import com.example.ui_design.CogitatorColors.CogitatorBorder


@Preview
@Composable
fun CogitatorPreview() {
    Background {

        CogitatorGroupContainer(
            title = "test",
        ) { }
    }
}



@Composable
fun CogitatorGroupContainer(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .padding(top = 5.5f.dp)
                .fillMaxWidth()
                .fillMaxHeight()
                .border(
                    width = 4.dp,
                    color = CogitatorBorder,
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {content() }

        Text(
            text = title,
            color = CogitatorColors.CogitatorAccent.copy(alpha = 0.65f),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 18.dp)
                .background(CogitatorBackground)
                .maskedOffsetBorder(
                    borderColor = CogitatorBorder,
                    backgroundColor = CogitatorColors.CogitatorBackgroundEdge,
                    width = 2.5.dp,
                    offset = 5.dp,
                    cornerRadius = 4.dp
                )
        )

    }
}