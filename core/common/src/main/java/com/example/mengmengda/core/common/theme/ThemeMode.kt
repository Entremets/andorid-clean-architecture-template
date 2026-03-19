package com.example.mengmengda.core.common.theme

/**
 * 主题模式，支持后续拓展（如自定义主题、AMOLED 等）。
 */
enum class ThemeMode {
    /** 浅色模式 */
    LIGHT,

    /** 深色模式 */
    DARK,

    /** 跟随系统 */
    SYSTEM,

    /** 预留：其他主题，便于后续拓展 */
    OTHER,
}
