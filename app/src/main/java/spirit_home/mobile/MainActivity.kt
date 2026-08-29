package spirit_home.mobile

import android.app.Application
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp
import spirit_home.mobile.app_configuration.ConfigurationScreen
import spirit_home.mobile.main_screen.MainScreen
import javax.inject.Inject


@HiltAndroidApp
class HomeSpiritApplication: Application()

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var featureManager: FeatureManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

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
                onBack = {navController.navigate("main_screen")}
            )
        }



    }
}

