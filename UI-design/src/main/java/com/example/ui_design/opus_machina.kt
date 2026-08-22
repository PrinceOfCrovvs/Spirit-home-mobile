package com.example.ui_design


import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui_design.CogitatorColors.CogitatorAccent

enum class Picture(val resId: Int) {
    OPUS_MACHINA_FROM_GAME(R.drawable.opus_machina_from_game),
    OPUS_MACHINA_WITH_SIGN(R.drawable.opus_machina),
    ORDO_REDUCTOR_SIGN(R.drawable.ordo_reductor_sign)
}



@Composable
fun CogitatorIcon(
    picture: Picture,
    size: Dp = 150.dp,
    directionX: Float = 1f,
    directionY: Float = 1f,
    tint: Color = CogitatorAccent
) {

    Icon(
        painter = painterResource(id = picture.resId),
        contentDescription = "OpusMachinaIcon",
        tint = tint,
        modifier = Modifier
            .size(size)
            .graphicsLayer(
                scaleX = directionX,
                scaleY = directionY
            )
    )
}

//@Composable
//fun OpusMachinaWithSign(
//    direction: Float = 1f,
//) {
//    Icon(
//        painter = painterResource(id = R.drawable.opus_machina),
//        contentDescription = "OpusMachinaIcon",
//        tint = CogitatorAccent,
//        modifier = Modifier
//            .size(100.dp)
//            .graphicsLayer(scaleX = direction)
//    )
//}

@Composable
fun SignMechanicus(
    borderPadding: Dp = 3.dp,
    borderWidth: Dp = 5.dp
) {
    Icon(
        painter = painterResource(id = R.drawable.sign_of_mechanicus),
        contentDescription = "OpusMachinaIcon",
        tint = CogitatorColors.CogitatorInactive,
        modifier = Modifier
            .size(160.dp)
            .drawWithContent {
                drawContent()

                val paddingInPx = borderPadding.toPx()
                val customRadius = (size.minDimension / 2) - paddingInPx

                drawCircle(
                    color = CogitatorColors.CogitatorInactive,
                    radius = customRadius,
                    style = Stroke(width = borderWidth.toPx())
                )
            }
    )
}