package log_screen


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui_design.Background
import com.example.ui_design.CogitatorButton
import com.example.ui_design.CogitatorColors.CogitatorBorder
import com.example.ui_design.CogitatorGroupContainer
import com.example.ui_design.GlowingTextStyle
import com.example.ui_design.ScanlineOverlay
import com.example.ui_design.SignMechanicus

@Composable
fun LogScreen(
    viewModel: LogViewModel = hiltViewModel(),
    toMainScreen: () -> Unit
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when(val state = uiState) {

        is LogUiState.Loading -> {}

        is LogUiState.CreateMode -> {
            LogForm(
                log = state.emptyLog,
                onMainScreen = toMainScreen,
                onTitleChange = {viewModel.updateTitle(it)},
                onPayloadChange = {viewModel.updatePayload(it)},
                onSave = {viewModel.saveLog()}
            )
        }

        is LogUiState.EditMode -> {
            LogForm(
                log = state.log,
                onMainScreen = toMainScreen,
                onTitleChange = {viewModel.updateTitle(it)},
                onPayloadChange = {viewModel.updatePayload(it)},
                onSave = {viewModel.saveLog()}
            )
        }

        is LogUiState.Error -> {}
    }
}



@Composable
fun LogForm(
    log: Log,
    onMainScreen: () -> Unit,
    onTitleChange: (String) -> Unit,
    onPayloadChange: (String) -> Unit,
    onSave: () -> Unit
) {

    //region "keyboard"

    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val density = LocalDensity.current

    val imeBottom = WindowInsets.ime.getBottom(density)

    var pendingNav by remember { mutableStateOf(false) }

    LaunchedEffect(pendingNav, imeBottom) {
        if (pendingNav && imeBottom == 0) {
            pendingNav = false
            onMainScreen()
        }
    }

    fun returnBack() {
        if (imeBottom > 0) {
            keyboardController?.hide()
            focusManager.clearFocus(true)
            pendingNav = true
        } else {
            onMainScreen()
        }
    }

    // endregion


    Background {
        Box(modifier = Modifier
            .fillMaxHeight(0.9f)
            .fillMaxWidth(0.95f)
            .imePadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {

                CogitatorGroupContainer(
                    title = "title",
                    modifier = Modifier.height(screenHeight * 0.08f)
                ) {
                    BasicTextField(
                        value = log.title,
                        onValueChange = onTitleChange,
                        modifier = Modifier.fillMaxSize().imePadding(),
                        textStyle = GlowingTextStyle,
                        cursorBrush = SolidColor(Color.White),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(screenHeight * 0.035f))

                Row(
                    modifier = Modifier.height(screenHeight * 0.07f),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CogitatorGroupContainer(
                        title = "time",
                        modifier = Modifier
                            .weight(0.3f)
                    ) { }

                    Spacer(modifier = Modifier.weight(0.05f))

                    CogitatorGroupContainer(
                        title = "date",
                        modifier = Modifier
                            .weight(0.3f)
                    ) { }
                }

                Spacer(modifier = Modifier.height(screenHeight * 0.035f))

                CogitatorGroupContainer(
                    title = "payload",
                    modifier = Modifier.weight(1f)
                ) {
                    BasicTextField(
                        value = log.payload,
                        onValueChange = onPayloadChange,
                        modifier = Modifier.fillMaxSize().imePadding(),
                        textStyle = GlowingTextStyle,
                        cursorBrush = SolidColor(Color.White)
                    )
                }

                Spacer(modifier = Modifier.height(screenHeight * 0.035f))

                Box( modifier = Modifier
                    .height(screenHeight * 0.11f)
                    .fillMaxWidth()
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
                            .fillMaxWidth(0.9f)
                            .fillMaxHeight(0.8f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        val height: Dp = 50.dp
                        val width: Dp = 90.dp

                        CogitatorButton(
                            onClick = onSave,
                            text = "confirm",
                            minWidth = width,
                            minHeight = height
                        )

                        SignMechanicus()

                        CogitatorButton(
                            onClick = { returnBack() },
                            text = "return",
                            minWidth = width,
                            minHeight = height
                        )
                    }
                }
            }
        }

        ScanlineOverlay(modifier = Modifier.fillMaxSize())
    }
}



