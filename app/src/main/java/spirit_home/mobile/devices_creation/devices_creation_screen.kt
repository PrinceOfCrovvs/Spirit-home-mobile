package spirit_home.mobile.devices_creation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui_design.Background
import com.example.ui_design.CogitatorButton
import com.example.ui_design.CogitatorColors
import com.example.ui_design.CogitatorColors.CogitatorAccent
import com.example.ui_design.CogitatorColors.CogitatorBackground
import com.example.ui_design.CogitatorColors.CogitatorBorder
import com.example.ui_design.GlowingTextStyle
import com.example.ui_design.ScanlineOverlay
import com.example.ui_design.SignMechanicus
import spirit_home.mobile.Machine

@Preview
@Composable
fun TestScreen() {
    DevicesCreationScreen(onMainMenu = {})
}



@Composable
fun DevicesCreationScreen(
    onMainMenu: () -> Unit
) {

    val indent = 0.05f
    Background {
        Column{
            Spacer(Modifier.weight(indent))
            

            Box(modifier = Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth(0.95f)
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
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.weight(indent))

                    Box( modifier = Modifier
                        .weight(0.8f)
                        .fillMaxWidth(0.9f)
                        .fillMaxHeight()
                        .border(
                            width = 4.dp,
                            color = CogitatorBorder,
                            shape = RoundedCornerShape(4.dp)
                        )
                    ) {
                        var selectedDevice by remember { mutableStateOf<DeviceItem?>(null) }

                        val devices = listOf(
                            DeviceItem("Cogitator X-1", "ACTIVE", Machine("test1")),
                            DeviceItem("Servitor 04", "STANDBY", Machine("test2")),
                            DeviceItem("Augur Array", "OFFLINE", Machine("test3")),
                            DeviceItem("Cogitator X-1", "ACTIVE", Machine("test1")),
                            DeviceItem("Servitor 04", "STANDBY", Machine("test2")),
                            DeviceItem("Augur Array", "OFFLINE", Machine("test3")),
                            DeviceItem("Cogitator X-1", "ACTIVE", Machine("test1")),
                            DeviceItem("Servitor 04", "STANDBY", Machine("test2")),
                            DeviceItem("Augur Array", "OFFLINE", Machine("test3")),
                            DeviceItem("Cogitator X-1", "ACTIVE", Machine("test1")),
                            DeviceItem("Servitor 04", "STANDBY", Machine("test2")),
                            DeviceItem("Augur Array", "OFFLINE", Machine("test3")),

                        )

                        val columns = listOf(
                            CogitatorColumn(
                                header = "NAME",
                                weight = 1.2f,
                                cellContent = { item ->
                                    Text(
                                        text = item.name,
                                        style = GlowingTextStyle,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            ),
                            CogitatorColumn(
                                header = "STATUS",
                                weight = 1f,
                                cellContent = { item ->
                                    Text(
                                        text = item.status,
                                        style = GlowingTextStyle,
                                        textAlign = TextAlign.Center)
                                }
                            ),
                            CogitatorColumn<DeviceItem>(
                                header = "ACTION",
                                weight = 1f,
                                cellContent = { _ ->
                                    CogitatorButton(
                                        onClick = {  },
                                        text = "INFO",
                                        modifier = Modifier
                                            .fillMaxWidth(0.9f)
                                            .fillMaxHeight(0.8f)
                                    )
                                }
                            )
                        )

                        Box(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                        ) {
                            CogitatorTable(
                                items = devices,
                                columns = columns,
                                modifier = Modifier.fillMaxWidth(),
                                selectedItem = selectedDevice,
                                onRowClick = { clickedItem ->
                                    selectedDevice = if (selectedDevice == clickedItem) null else clickedItem
                                }
                            )
                        }

                    }

                    Spacer(modifier = Modifier.weight(0.1f))

                    SignMechanicus(
                        borderPadding = 8.dp,
                        borderWidth = 5.dp
                    )

                    Spacer(modifier = Modifier.weight(0.05f))

                    Row(
                        modifier = Modifier
                            .weight(0.3f)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        CogitatorButton(
                            onClick = {},
                            text = "accept",

                        )

                        CogitatorButton(
                            onClick = {},
                            text = "refresh",

                        )

                        CogitatorButton(
                            onClick = onMainMenu,
                            text = "reject",

                        )
                    }

                    CogitatorButton(
                        onClick = onMainMenu,
                        text = "main menu",
                        )

                    Spacer(modifier = Modifier.weight(0.1f))

                    Box( modifier = Modifier
                        .weight(0.1f)
                        .fillMaxWidth(0.9f)
                        .fillMaxHeight()
                        .border(
                            width = 4.dp,
                            color = CogitatorBorder,
                            shape = RoundedCornerShape(4.dp)
                        )
                    )

                    Spacer(Modifier.weight(indent))
                }


                Text(
                    text = "Verification",
                    color = CogitatorBorder,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .background(CogitatorBackground)
                )
            }

            Spacer(Modifier.weight(indent))
        }

        ScanlineOverlay()
    }
}

data class CogitatorColumn<T>(
    val header: String,
    val weight: Float = 1f,
    val cellContent: @Composable (item: T) -> Unit
)

@Composable
fun <T> CogitatorTable(
    items: List<T>,
    columns: List<CogitatorColumn<T>>,
    modifier: Modifier = Modifier,
    selectedItem: T? = null,
    onRowClick: ((T) -> Unit)? = null
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .border(
                width = 2.dp,
                color = CogitatorBorder,
                shape = RoundedCornerShape(4.dp))
            .background(CogitatorBackground)

    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier
                .fillMaxWidth()) {
                columns.forEach { col ->
                    DataBox(
                        isHeader = true,
                        modifier = Modifier.weight(col.weight)
                    ) {
                        Text(
                            text = col.header,
                            textAlign = TextAlign.Center,
                            style = GlowingTextStyle,
                            color = CogitatorAccent
                        )
                    }
                }
            }

            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(items) { item ->

                    val isSelected = item == selectedItem

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (onRowClick != null) {
                                Modifier.clickable {onRowClick(item)}
                            } else Modifier
                        )
                    ) {
                        columns.forEach { col ->
                            DataBox(
                                isHeader = false,
                                isSelected = isSelected,
                                modifier = Modifier.weight(col.weight)
                            ) {
                                col.cellContent(item)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DataBox(
    modifier: Modifier = Modifier,
    isHeader: Boolean = false,
    isSelected: Boolean = false,
    content: @Composable () -> Unit
) {

    val borderWidth = if (isSelected) 2.dp else 1.dp
    val borderColor = if (isSelected) CogitatorAccent else CogitatorBorder

    val bgColor = when {
        isHeader -> CogitatorColors.CogitatorInactive
        isSelected -> CogitatorColors.CogitatorInactive.copy(alpha = 0.3f)
        else -> CogitatorBackground
    }

    Box(
        modifier = modifier
            .height(44.dp)
            .border(width = borderWidth, color = borderColor)
            .background(bgColor)
            .padding(horizontal = 4.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

data class DeviceItem(
    val name: String,
    val status: String,
    val machine: Machine
)


