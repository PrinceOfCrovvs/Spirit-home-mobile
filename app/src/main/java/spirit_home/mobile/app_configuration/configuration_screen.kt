package spirit_home.mobile.app_configuration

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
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
import com.example.ui_design.SignMechanicus
import kotlinx.coroutines.launch
import spirit_home.mobile.FeatureManager


@Composable
fun ConfigurationScreen(
    featureManager: FeatureManager,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    val availableFeatures: List<CogitatorFeature> = featureManager.available
    val coroutineScope = rememberCoroutineScope()
    val enabledFeatures by featureManager.enabledFeatures.collectAsStateWithLifecycle(initialValue = emptyList())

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

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .weight(0.9f)
                                .fillMaxWidth(),
                            contentPadding = PaddingValues(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(
                                items = availableFeatures,
                                key = {feature -> feature.featureName}
                            ) { feature ->
                                val isChecked = enabledFeatures.contains(feature)

                                FeatureConfigurationBox(
                                    title = feature.featureName,
                                    isSelected = isChecked,
                                    onCheckedChange = { active ->
                                        coroutineScope.launch {
                                            featureManager.setEnabled(feature.featureName, active)
                                        }
                                    },
                                    sign = Picture.SIGN_MECHANICUS
                                )

                            }

                        }

                        Box( modifier = Modifier
                            .weight(0.1f)
                            .fillMaxHeight(0.7f)
                            .fillMaxWidth()
                            .border(
                                width = 4.dp,
                                color = CogitatorBorder,
                                shape = RoundedCornerShape(4.dp)
                            ),
                            contentAlignment = Alignment.Center
                        ) {
                            CogitatorButton(
                                onClick = onBack,
                                text = "main menu"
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
private fun FeatureConfigurationBox(
    title: String,
    isSelected: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    sign: Picture,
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
                    .weight(0.35f)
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
                    .weight(0.3f)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                CogitatorIcon(
                    picture = sign,
                    size = 70.dp,
                    tint = CogitatorBorder
                )
            }

            Box(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight()
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {


                Switch(
                    checked = isSelected,
                    onCheckedChange = onCheckedChange,
                    colors = SwitchDefaults.colors(

                        checkedThumbColor = CogitatorAccent,
                        checkedTrackColor = CogitatorBorder,

                        uncheckedThumbColor = CogitatorBorder,
                        uncheckedTrackColor = CogitatorInactive,

                        checkedBorderColor = CogitatorTextPrimary,
                        uncheckedBorderColor = CogitatorSurface
                    )
                )
            }
        }
    }
}