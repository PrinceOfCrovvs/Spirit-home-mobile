package com.example.core

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder

interface CogitatorFeature {

    val featureName: String

    val graphRoute: String get() = "${featureName}_graph"


    fun registerGraph(
        builder: NavGraphBuilder,
        navController: NavController,
        onBack: () -> Unit
    )
}