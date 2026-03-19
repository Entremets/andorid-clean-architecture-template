package com.example.mengmengda.core.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * 自定义设计系统的颜色方案，支持主题切换与后续拓展。
 */
data class AppColorScheme(
    /** 品牌主色 */
    val brandPrimary: Color,
    /** 品牌次要色 */
    val brandSecondary: Color,
    /** 强调色 */
    val accent: Color,
    /** 背景色 */
    val background: Color,
    /** 表面/卡片色 */
    val surface: Color,
    /** 主文字色 */
    val textPrimary: Color,
    /** 次要文字色 */
    val textSecondary: Color,
    /** 边框色 */
    val border: Color,
    /** 错误色 */
    val error: Color,
)

/** 浅色主题配色 */
val LightColorScheme = AppColorScheme(
    brandPrimary = Color(0xFF2563EB),
    brandSecondary = Color(0xFF3B82F6),
    accent = Color(0xFF7C3AED),
    background = Color(0xFFF8FAFC),
    surface = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF1E293B),
    textSecondary = Color(0xFF64748B),
    border = Color(0xFFE2E8F0),
    error = Color(0xFFDC2626),
)

/** 深色主题配色 */
val DarkColorScheme = AppColorScheme(
    brandPrimary = Color(0xFF60A5FA),
    brandSecondary = Color(0xFF93C5FD),
    accent = Color(0xFFA78BFA),
    background = Color(0xFF0F172A),
    surface = Color(0xFF1E293B),
    textPrimary = Color(0xFFF1F5F9),
    textSecondary = Color(0xFF94A3B8),
    border = Color(0xFF334155),
    error = Color(0xFFF87171),
)
