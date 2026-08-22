package spirit_home.mobile

import LogsFeature
import LogsFeature.registerGraph
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import spirit_home.mobile.app_configuration.ConfigurationScreen
import spirit_home.mobile.main_screen.MainScreen

class MainActivity : ComponentActivity() {

    private val featureManager by lazy {
        FeatureManager(
            context = this,
            available = listOf(
                LogsFeature
            ),
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppNav(featureManager) }
    }
}

@Composable
fun AppNav(
    featureManager: FeatureManager
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main_screen"
    ) {
        composable("main_screen") {
            MainScreen(
                manager = featureManager,
                onOpenFeature = {feature ->
                    navController.navigate(feature.graphRoute)
                },
                onOpenConfiguration = {navController.navigate("configuration_screen")}
            )
        }

        composable("configuration_screen") {
            ConfigurationScreen(
                featureManager = featureManager,
                onBack = {navController.navigate("main_screen")}
            )
        }


        val builder = this
        featureManager.available.forEach { feature ->
            feature.registerGraph(
                builder,
                navController = navController,
                onBack = {navController.popBackStack()}
            )
        }



    }
}

