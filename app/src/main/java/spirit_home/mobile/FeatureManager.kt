package spirit_home.mobile

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.CogitatorFeature
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.ElementsIntoSet
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton





private val Context.featureStore by preferencesDataStore("features")

@Singleton
class FeatureManager @Inject constructor(
    @ApplicationContext private val context: Context,
    features: Set<@JvmSuppressWildcards CogitatorFeature>
) {
    val available: List<CogitatorFeature> = features.toList()
    private val key = stringSetPreferencesKey("enabled")
    private val defaultEnabled = available.map { it.featureName }.toSet()

    val enabledFeatures: Flow<List<CogitatorFeature>> = context.featureStore.data
        .map { it[key] ?: defaultEnabled }
        .map { features -> available.filter{it.featureName in features} }


    suspend fun setEnabled(featureName: String, active: Boolean) {
        
        context.featureStore.edit { prefs ->
            val current = prefs[key] ?: defaultEnabled
            prefs[key] = if (active) current + featureName else current - featureName
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
object FeatureRegistryModule {
    @Provides
    @ElementsIntoSet
    fun emptyDefaults(): Set<CogitatorFeature> = emptySet()
}


