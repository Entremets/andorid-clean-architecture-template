package com.example.mengmengda.feature.home.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.mengmengda.core.common.navigation.Routes
import com.example.mengmengda.core.common.theme.ThemeMode
import com.example.mengmengda.feature.home.ui.DetailScreen
import com.example.mengmengda.feature.home.ui.HomeRoute

object HomeDestination {
    const val route: String = Routes.HOME
}

object HomeDetailDestination {
    const val route: String = Routes.HOME_DETAIL
}

fun NavController.navigateToHome() = navigate(HomeDestination.route)

fun NavController.navigateToHomeDetail() = navigate(HomeDetailDestination.route)

fun NavGraphBuilder.homeGraph(
    onLogout: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onNavigateToDetail: () -> Unit,
) {
    composable(route = HomeDestination.route) {
        HomeRoute(
            onLogoutClick = onLogout,
            onThemeModeChange = onThemeModeChange,
            onNavigateToDetail = onNavigateToDetail,
        )
    }
    composable(route = HomeDetailDestination.route) {
        DetailScreen()
    }
}

