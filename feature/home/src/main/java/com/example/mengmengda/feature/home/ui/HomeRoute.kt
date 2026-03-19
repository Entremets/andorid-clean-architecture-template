package com.example.mengmengda.feature.home.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mengmengda.core.common.theme.ThemeMode

@Composable
fun HomeRoute(
    onLogoutClick: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onNavigateToDetail: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
) {
    HomeScreen(
        onLogoutClick = onLogoutClick,
        onThemeModeChange = onThemeModeChange,
        onNavigateToDetail = onNavigateToDetail,
        modifier = modifier,
        contentPadding = contentPadding,
    )
}

