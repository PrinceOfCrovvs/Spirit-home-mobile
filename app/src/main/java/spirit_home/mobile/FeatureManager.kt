package spirit_home.mobile

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.CogitatorFeature
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private val Context.featureStore by preferencesDataStore("features")

class FeatureManager(
    val context: Context,
    val available: List<CogitatorFeature>
) {
    private val key = stringSetPreferencesKey("enabled")
    private val defaultEnable = listOf("", "", "").toSet()

    val enabledFeatures: Flow<List<CogitatorFeature>> = context.featureStore.data
        .map { it[key] ?: defaultEnable }
        .map { features -> available.filter{it.featureName in features} }


    suspend fun setEnabled(featureName: String, active: Boolean) {
        
        context.featureStore.edit { prefs ->
            val current = prefs[key] ?: defaultEnable
            prefs[key] = if (active) current + featureName else current - featureName
        }
    }
}


