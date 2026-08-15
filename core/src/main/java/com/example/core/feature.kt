package com.example.core

import androidx.compose.runtime.Composable

interface CogitatorFeature {

    val featureName: String

    @Composable
    fun FeatureScreen(onBack: () -> Unit)
}