package com.example.mengmengda.feature.auth.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.mengmengda.core.common.navigation.Routes
import com.example.mengmengda.feature.auth.ui.AuthRoute

object AuthDestination {
    const val route: String = Routes.AUTH
}

fun NavController.navigateToAuth() = navigate(AuthDestination.route)

fun NavGraphBuilder.authGraph(
    onLoggedIn: () -> Unit,
) {
    composable(route = AuthDestination.route) {
        AuthRoute(onLoggedIn = onLoggedIn)
    }
}

