package com.example.mengmengda.theme

import androidx.compose.runtime.compositionLocalOf
import com.example.mengmengda.core.common.theme.ThemeMode

/**
 * CompositionLocal：提供主题切换能力，任意子 Composable 可调用以切换主题。
 */
val LocalThemeModeSetter = compositionLocalOf<(ThemeMode) -> Unit> {
    error("No ThemeModeSetter provided")
}
