package spirit_home.mobile.main_screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui_design.Background
import com.example.ui_design.CogitatorColors.CogitatorBorder
import com.example.ui_design.OpusMachinaIcon
import com.example.ui_design.ScanlineOverlay
import spirit_home.mobile.FeatureManager


@Composable
fun MainScreen(
    manager: FeatureManager,
    modifier: Modifier = Modifier
) {
    val features by manager.enabledFeatures.collectAsState(emptyList())

    Background {

        Box( modifier = Modifier
            .fillMaxHeight(0.7f)
            .fillMaxWidth(0.9f)
            .border(
                width = 4.dp,
                color = CogitatorBorder
            )
            .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                verticalArrangement = Arrangement.spacedBy(15.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                OpusMachinaIcon()

                Box( modifier = Modifier
                    .fillMaxHeight(0.7f)
                    .fillMaxWidth(0.9f)
                    .border(
                        width = 4.dp,
                        color = CogitatorBorder
                    ),
                    contentAlignment = Alignment.Center
                ) {


                }



            }
        }

        ScanlineOverlay(modifier = modifier)
    }
}
