package com.example.mengmengda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.example.mengmengda.core.ui.components.AppBottomBar
import com.example.mengmengda.core.ui.components.AppBottomBarItem
import com.example.mengmengda.core.ui.components.AppScaffold
import com.example.mengmengda.core.ui.components.AppText
import com.example.mengmengda.core.ui.components.AppTopBar
import com.example.mengmengda.core.ui.theme.AppTheme
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mengmengda.navigation.AppState
import com.example.mengmengda.navigation.DestinationIcon
import com.example.mengmengda.navigation.TopLevelDestination
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mengmengda.theme.LocalThemeModeSetter
import com.example.mengmengda.theme.ThemeViewModel
import com.example.mengmengda.core.common.theme.ThemeMode
import com.example.mengmengda.core.common.navigation.Routes
import com.example.mengmengda.feature.auth.navigation.authGraph
import com.example.mengmengda.feature.home.navigation.homeGraph
import com.example.mengmengda.feature.home.navigation.navigateToHomeDetail
import com.example.mengmengda.feature.profile.navigation.profileGraph
import com.example.mengmengda.feature.settings.navigation.settingsGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            MengmengdaApp()

        }
    }
}

@Composable
private fun MengmengdaApp() {
    val themeViewModel: ThemeViewModel = hiltViewModel()
    val themeMode by themeViewModel.themeMode.collectAsState(ThemeMode.SYSTEM)

    AppTheme(themeMode = themeMode) {
        CompositionLocalProvider(LocalThemeModeSetter provides themeViewModel::setThemeMode) {
            MainRoute()
        }
    }
}

@Composable
fun MainRoute() {
    val navController = rememberNavController()
    val appState = AppState(navController)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentTopLevelDestination = appState.currentTopLevelDestination()
    val setThemeMode = LocalThemeModeSetter.current

    val topBarTitle = when (currentRoute) {
        Routes.HOME_DETAIL -> "详情"
        else -> currentTopLevelDestination.label
    }
    val showBackArrow = currentRoute?.contains("/") == true

    AppScaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                title = { AppText(topBarTitle) },
                onBackClick = if (showBackArrow) {{ navController.popBackStack() }} else null,
            )
        },
        bottomBar = {
            if (currentTopLevelDestination != TopLevelDestination.AUTH) {
                AppBottomBar {
                    TopLevelDestination.entries
                        .filter { it != TopLevelDestination.AUTH }
                        .forEach { destination ->
                            AppBottomBarItem(
                                modifier = Modifier.weight(1f),
                                selected = currentTopLevelDestination == destination,
                                onClick = {
                                    appState.navigateToTopLevelDestination(destination)
                                },
                                icon = { color ->
                                    when (val icon = destination.icon) {
                                        is DestinationIcon.Vector -> Icon(
                                            imageVector = icon.imageVector,
                                            contentDescription = destination.label,
                                            tint = color,
                                        )
                                        is DestinationIcon.Drawable -> Icon(
                                            painter = painterResource(icon.resId),
                                            contentDescription = destination.label,
                                            tint = color,
                                        )
                                    }
                                },
                                label = { AppText(destination.label) },
                            )
                        }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TopLevelDestination.AUTH.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            authGraph(
                onLoggedIn = {
                    appState.navigateToTopLevelDestination(
                        destination = TopLevelDestination.HOME,
                        clearBackStack = true,
                    )
                },
            )

            homeGraph(
                onLogout = {
                    appState.navigateToTopLevelDestination(
                        destination = TopLevelDestination.AUTH,
                        clearBackStack = true,
                    )
                },
                onThemeModeChange = setThemeMode,
                onNavigateToDetail = { navController.navigateToHomeDetail() },
            )

            profileGraph()
            settingsGraph()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTheme {
        AppText("Preview")
    }
}