package com.example.mengmengda.feature.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import com.example.mengmengda.core.ui.components.AppButton
import com.example.mengmengda.core.ui.components.AppText
import com.example.mengmengda.core.ui.components.AppTextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mengmengda.core.common.theme.ThemeMode

@Composable
fun HomeScreen(
    onLogoutClick: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onNavigateToDetail: () -> Unit = {},
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(contentPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        AppText(text = "Home")

        AppButton(onClick = onNavigateToDetail) {
            AppText("查看详情", color = Color.White)
        }

        AppText(text = "切换主题")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.filter { it != ThemeMode.OTHER }.forEach { mode ->
                AppTextButton(onClick = { onThemeModeChange(mode) }) {
                    AppText(
                        text = when (mode) {
                            ThemeMode.LIGHT -> "浅色"
                            ThemeMode.DARK -> "深色"
                            ThemeMode.SYSTEM -> "跟随系统"
                            ThemeMode.OTHER -> "其他"
                        }
                    )
                }
            }
        }

        AppButton(onClick = onLogoutClick) {
            AppText("退出登录", color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    com.example.mengmengda.core.ui.theme.AppTheme {
        HomeScreen(onLogoutClick = {}, onThemeModeChange = {})
    }
}

