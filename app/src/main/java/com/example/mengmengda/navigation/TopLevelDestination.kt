package com.example.mengmengda.navigation

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mengmengda.core.common.navigation.Routes

/**
 * 图标来源：支持 Material 图标或本地 drawable 资源。
 */

sealed class DestinationIcon {
    data class Vector(val imageVector: ImageVector) : DestinationIcon()
    data class Drawable(@DrawableRes val resId: Int) : DestinationIcon()
}

/**
 * NIA 风格的顶层目的地（可扩展为 bottom bar / drawer）。
 * [icon] 支持 Material 图标或本地 drawable（需为 vector drawable）。
 */
enum class TopLevelDestination(
    val route: String,
    val label: String,
    val icon: DestinationIcon,
) {
    AUTH(route = Routes.AUTH, label = "登录", icon = DestinationIcon.Vector(Icons.Filled.Home)),
    HOME(route = Routes.HOME, label = "首页", icon = DestinationIcon.Vector(Icons.Filled.Home)),
    PROFILE(route = Routes.PROFILE, label = "个人", icon = DestinationIcon.Vector(Icons.Filled.Person)),
    SETTINGS(route = Routes.SETTINGS, label = "设置", icon = DestinationIcon.Vector(Icons.Filled.Settings)),
}

