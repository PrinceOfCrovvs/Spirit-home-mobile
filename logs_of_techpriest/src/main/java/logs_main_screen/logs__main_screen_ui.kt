package logs_main_screen


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui_design.Background
import com.example.ui_design.CogitatorButton
import com.example.ui_design.CogitatorColors
import com.example.ui_design.CogitatorColors.CogitatorAccent
import com.example.ui_design.CogitatorColors.CogitatorBackground
import com.example.ui_design.CogitatorColors.CogitatorBorder
import com.example.ui_design.CogitatorIcon
import com.example.ui_design.Picture
import com.example.ui_design.ScanlineOverlay
import com.example.ui_design.SignMechanicus
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class LogUIModel(
    val id: Long,
    val title: String,
    val time: LocalDateTime
)




@Composable
fun LogsMainScreen(
    onOpenLog: (id: Long?) -> Unit,
    viewModel: LogsViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    Background {

        Column{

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
                    Spacer(modifier = Modifier.weight(0.03f))

                    Box( modifier = Modifier
                        .weight(0.8f)
                        .fillMaxWidth(0.97f)
                        .fillMaxHeight()
                        .border(
                            width = 4.dp,
                            color = CogitatorBorder,
                            shape = RoundedCornerShape(4.dp)
                        )
                    ) {
                        val items by viewModel.uiLogs.collectAsStateWithLifecycle()

                        val selectedIds by viewModel.selectedLogs.collectAsStateWithLifecycle()

                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentPadding = PaddingValues(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(
                                items = items,
                                key = {log -> log.id}
                            ) { item ->
                                val isSelected = selectedIds.contains(item.id)

                                LogBox(
                                    title = item.title,
                                    isSelected = isSelected,
                                    time = item.time,
                                    onClick = {viewModel.updateSelectedLogs(item.id)},
                                    modifier = Modifier.animateItem()
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.weight(0.05f))

                    Box( modifier = Modifier
                        .weight(0.2f)
                        .fillMaxWidth(0.9f)
                        .fillMaxHeight()
                        .border(
                            width = 4.dp,
                            color = CogitatorBorder,
                            shape = RoundedCornerShape(4.dp)
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            CogitatorIcon(
                                picture = Picture.OPUS_MACHINA_WITH_SIGN,
                                size = 100.dp
                            )

                            Column(
                                modifier = Modifier
                                    .fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceEvenly,
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {
                                val buttonModifier = Modifier
                                    .width(100.dp)
                                    .height(30.dp)

                                CogitatorButton(
                                    onClick = { onOpenLog(null) },
                                    text = "create",
                                    minWidth = 20.dp,
                                    minHeight = 30.dp,
                                    modifier = buttonModifier
                                )

                                CogitatorButton(
                                    onClick = onBack,
                                    text = "main menu",
                                    minWidth = 20.dp,
                                    minHeight = 30.dp,
                                    modifier = buttonModifier
                                )

                                CogitatorButton(
                                    onClick = {viewModel.deleteLogs()},
                                    text = "delete",
                                    minWidth = 20.dp,
                                    minHeight = 30.dp,
                                    modifier = buttonModifier
                                )
                            }

                            CogitatorIcon(
                                picture = Picture.OPUS_MACHINA_WITH_SIGN,
                                size = 100.dp,
                                directionX = -1f
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(0.05f))
                }
                Text(
                    text = "logs",
                    color = CogitatorBorder,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .padding(start = 18.dp)
                        .background(CogitatorBackground)
                )
            }
        }

        ScanlineOverlay()
    }
}





@Composable
private fun LogBox(
    title: String,
    modifier: Modifier = Modifier,
    time: LocalDateTime = LocalDateTime.now(),
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(4.dp)
    val borderWidth = if (isSelected) 4.dp else 2.dp
    val borderColor = if (isSelected) CogitatorAccent else CogitatorBorder

    val bgColor = when {
        isSelected -> CogitatorColors.CogitatorInactive.copy(alpha = 0.3f)
        else -> CogitatorBackground
    }

    Box(
        modifier = modifier
            .height(80.dp)
            .background(bgColor, shape)
            .border(borderWidth, borderColor, shape)
            .clip(shape)
            .clickable {onClick()},
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(
                        horizontal = 4.dp,
                        vertical = 2.dp)
                    .weight(0.45f),

            ) {
                Box(
                    modifier = Modifier
                        .weight(0.5f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = title,
                        color = CogitatorColors.CogitatorTextPrimary,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .then(
                                if (!isSelected) Modifier.background(CogitatorBackground) else Modifier
                            )
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(0.5f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = time.format(DateTimeFormatter.ofPattern("HH:mm, d MMM uuuu")),
                        color = CogitatorColors.CogitatorTextPrimary,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .then(
                                if (!isSelected) Modifier.background(CogitatorBackground) else Modifier
                            )
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(0.3f)
            ) {
                SignMechanicus(
                    borderPadding = 5.dp,
                    borderWidth = 3.dp
                )
            }

            Box(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight()
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CogitatorButton(
                    onClick = {},
                    text = "INFO",
                    minWidth = 80.dp
                )
            }
        }
    }
}