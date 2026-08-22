
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.core.CogitatorFeature
import logs_main_screen.LogsMainScreen


object LogsFeature: CogitatorFeature {

    override val featureName = "tech-priest's_logs"

    override fun registerGraph(
        builder: NavGraphBuilder,
        navController: NavController,
        onBack: () -> Unit
    ) {
        builder.navigation(
            startDestination = "logs_main",
            route = graphRoute
        ) {
            composable("logs_main") {
                LogsMainScreen(
                    onBack = onBack
                )
            }
        }

    }

}