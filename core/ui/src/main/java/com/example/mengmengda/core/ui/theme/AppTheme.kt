package com.example.mengmengda.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.mengmengda.core.common.theme.ThemeMode

/** 颜色方案 CompositionLocal */
val LocalAppColors = staticCompositionLocalOf { LightColorScheme }

/** 排版 CompositionLocal */
val LocalAppTypography = staticCompositionLocalOf { DefaultAppTypography }

/**
 * 根据 ThemeMode 解析实际是否使用深色。
 */
@Composable
fun isDarkTheme(themeMode: ThemeMode): Boolean = when (themeMode) {
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
    ThemeMode.SYSTEM, ThemeMode.OTHER -> isSystemInDarkTheme()
}

/**
 * 根据 ThemeMode 获取对应的颜色方案。
 * 支持后续拓展（如 ThemeMode.OTHER 对应自定义主题）。
 */
@Composable
fun appColorSchemeFor(themeMode: ThemeMode): AppColorScheme {
    val darkTheme = isDarkTheme(themeMode)
    return if (darkTheme) DarkColorScheme else LightColorScheme
}

/**
 * 自定义应用主题，脱离 Material Design。
 *
 * @param themeMode 主题模式（浅色/深色/跟随系统/其他）
 * @param content 主题内容
 */
@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit,
) {
    val colorScheme = appColorSchemeFor(themeMode)

    CompositionLocalProvider(
        LocalAppColors provides colorScheme,
        LocalAppTypography provides DefaultAppTypography,
    ) {
        content()
    }
}
