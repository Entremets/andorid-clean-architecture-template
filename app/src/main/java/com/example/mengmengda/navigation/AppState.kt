package com.example.mengmengda.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

/**
 * NIA 的 AppState：集中管理导航状态与顶层切换逻辑。
 */
class AppState(
    val navController: NavHostController,
) {
    /**
     * 当前顶层目的地（通过 back stack route 推导）。
     */
    @Composable
    fun currentTopLevelDestination(): TopLevelDestination {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        return TopLevelDestination.entries.firstOrNull { dest ->
            currentRoute == dest.route || currentRoute?.startsWith("${dest.route}/") == true
        } ?: TopLevelDestination.AUTH
    }

    fun navigateToTopLevelDestination(
        destination: TopLevelDestination,
        clearBackStack: Boolean = false,
    ) {
        val startDestinationId = navController.graph.startDestinationId

        if (clearBackStack) {
            // 登录/登出时，清掉返回堆栈，避免回到 auth/home
            navController.popBackStack(startDestinationId, inclusive = true)
        }

        navController.navigate(destination.route) {
            launchSingleTop = true
            if (!clearBackStack) restoreState = true
        }
    }
}

