// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false

    // 【必须添加】Kotlin Android 插件 (对应子模块中的 kotlin.android)
    alias(libs.plugins.kotlin.android) apply false

    // 【建议添加】Kotlin 序列化插件 (对应子模块中的 kotlin.serialization，用于 @Serializable)
    alias(libs.plugins.kotlin.serialization) apply false

    // 【必须添加】KSP 插件 (对应子模块中的 ksp，用于 Hilt 编译)
    alias(libs.plugins.ksp) apply false

    // 【必须添加】Hilt 插件 (对应子模块中的 hilt)
    alias(libs.plugins.hilt) apply false
}