package com.example.mengmengda.feature.profile.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.mengmengda.core.common.navigation.Routes
import com.example.mengmengda.feature.profile.ui.ProfileRoute

object ProfileDestination {
    const val route: String = Routes.PROFILE
}

fun NavController.navigateToProfile() = navigate(ProfileDestination.route)

fun NavGraphBuilder.profileGraph() {
    composable(route = ProfileDestination.route) {
        ProfileRoute()
    }
}
