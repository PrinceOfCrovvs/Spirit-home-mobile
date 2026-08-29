package feature_implement



import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.core.CogitatorFeature
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import log_screen.LogScreen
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
                    onOpenLog = { id ->
                        if (id != null) {
                            navController.navigate("log_screen/$id")
                        } else {
                            navController.navigate("create_log")
                        }
                    },
                    onBack = onBack
                )
            }


            composable("create_log") {
                LogScreen(toMainScreen = { navController.navigate("logs_main") })
            }


            composable(
                route = "log_screen/{logId}",
                arguments = listOf(
                    navArgument("logId") {
                        type = NavType.LongType
                    }
                )
            ) {
                LogScreen(toMainScreen = { navController.navigate("logs_main") })
            }
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
object LogsFeatureModule {

    @Provides
    @IntoSet
    fun provideLogsFeature(): CogitatorFeature = LogsFeature
}