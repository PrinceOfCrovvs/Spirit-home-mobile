import androidx.compose.runtime.Composable
import com.example.core.CogitatorFeature
import logs_UIimport.LogsScreen


object LogFeature: CogitatorFeature {

    override val featureName = "tech-priest's logs"

    @Composable
    override fun FeatureScreen(onBack: () -> Unit) {
        LogsScreen(onBack = onBack)
    }

}