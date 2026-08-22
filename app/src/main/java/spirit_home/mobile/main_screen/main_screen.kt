package spirit_home.mobile.main_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CogitatorFeature
import com.example.ui_design.Background
import com.example.ui_design.CogitatorButton
import com.example.ui_design.CogitatorColors
import com.example.ui_design.CogitatorColors.CogitatorAccent
import com.example.ui_design.CogitatorColors.CogitatorBackground
import com.example.ui_design.CogitatorColors.CogitatorBorder
import com.example.ui_design.CogitatorColors.CogitatorInactive
import com.example.ui_design.CogitatorColors.CogitatorSurface
import com.example.ui_design.CogitatorColors.CogitatorTextPrimary
import com.example.ui_design.CogitatorIcon
import com.example.ui_design.Picture
import com.example.ui_design.ScanlineOverlay
import spirit_home.mobile.FeatureManager


@Composable
fun MainScreen(
    manager: FeatureManager,
    onOpenFeature: (CogitatorFeature) -> Unit,
    onOpenConfiguration: () -> Unit,
    modifier: Modifier = Modifier
) {
    val enabledFeatures by manager.enabledFeatures.collectAsStateWithLifecycle(initialValue = emptyList())

    Background {

        Box( modifier = Modifier
            .fillMaxHeight(0.9f)
            .fillMaxWidth(0.9f)
            .border(
                width = 4.dp,
                color = CogitatorBorder
            ),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(15.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.weight(0.03f))

                CogitatorIcon(picture = Picture.OPUS_MACHINA_FROM_GAME)

                Spacer(modifier = Modifier.weight(0.01f))

                Box( modifier = Modifier
                    .weight(0.65f)
                    .fillMaxHeight(0.7f)
                    .fillMaxWidth(0.9f)
                    .border(
                        width = 4.dp,
                        color = CogitatorBorder,
                        shape = RoundedCornerShape(4.dp)
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth(),
                        contentPadding = PaddingValues(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(
                            items = enabledFeatures,
                            key = {feature -> feature.featureName}
                        ) { feature ->
                            FeatureBox(
                                title = feature.featureName,
                                onClick = {onOpenFeature(feature)},
                                modifier = Modifier.animateItem()
                            )


                        }

                    }
                }

                Spacer(modifier = Modifier.weight(0.01f))

                Box(
                    modifier = Modifier
                        .weight(0.3f)
                        .fillMaxHeight(0.7f)
                        .fillMaxWidth(0.9f)
                        .border(
                            width = 4.dp,
                            color = CogitatorBorder,
                            shape = RoundedCornerShape(4.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.5f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = """Praise the Omnissiah!
                                |Configure the Machine Spirit
                            """.trimMargin(),
                                color = CogitatorBorder,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .padding(start = 8.dp)
                                    .background(CogitatorColors.CogitatorBackgroundEdge)

                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.5f),
                            contentAlignment = Alignment.Center
                        ) {
                            CogitatorButton(
                                onClick = onOpenConfiguration,
                                text = "Configuration"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(0.02f))
            }
        }

        ScanlineOverlay(modifier = modifier)
    }
}

@Composable
private fun FeatureBox(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(4.dp)
    val borderWidth =  2.dp
    val borderColor =  CogitatorAccent.copy(alpha = 0.5f)
    val bgColor = CogitatorColors.CogitatorBackgroundCenter

    Box(
        modifier = modifier
            .height(80.dp)
            .background(bgColor, shape)
            .border(borderWidth, borderColor, shape)
            .clip(shape),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
        ) {

            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    color = CogitatorTextPrimary,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .background(CogitatorBackground)
                )
            }

            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .fillMaxHeight()
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CogitatorButton(
                    onClick = onClick,
                    text = "activate"
                )

            }
        }
    }
}
