package com.example.mengmengda.feature.settings.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.mengmengda.core.common.navigation.Routes
import com.example.mengmengda.feature.settings.ui.SettingsRoute

object SettingsDestination {
    const val route: String = Routes.SETTINGS
}

fun NavController.navigateToSettings() = navigate(SettingsDestination.route)

fun NavGraphBuilder.settingsGraph() {
    composable(route = SettingsDestination.route) {
        SettingsRoute()
    }
}
