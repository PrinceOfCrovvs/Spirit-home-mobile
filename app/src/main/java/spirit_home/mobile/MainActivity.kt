package spirit_home.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import spirit_home.mobile.main_screen.MainScreen

class MainActivity : ComponentActivity() {

    private val featureManager by lazy {
        FeatureManager(
            context = this,
            available = listOf(),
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
            MainScreen(featureManager)
        }


        composable("feature/{featureName}") { entry ->
            val featureName = entry.arguments?.getString("featureName") ?: return@composable
            val feature = featureManager.available.firstOrNull {it.featureName == featureName}

            if (feature != null) {
                feature.FeatureScreen(onBack = {navController.navigate("main_screen")})
            } else {
                LaunchedEffect(Unit) { navController.popBackStack() }
            }
        }

    }
}

