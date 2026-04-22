package com.example.demo.core.navigation

/**
 * 所有路由目的地定义
 * 集中管理，避免各模块硬编码路由字符串
 *
 * 这个文件定义了路由的"契约"（接口），
 * 具体的 Composable Screen 在各 Feature 模块中实现，
 * 在 app 模块中通过 NavHost 将它们组合起来。
 */

// ========== 底部导航栏路由 ==========
sealed class BottomNavDestination(
    val route: String,
    val label: String
) {
    data object Home : BottomNavDestination(
        route = "home",
        label = "首页"
    )
    data object Profile : BottomNavDestination(
        route = "profile",
        label = "我的"
    )
}

// ========== 全局路由 ==========
object Routes {
    // 功能模块路由
    const val HOME = "home"
    const val PROFILE = "profile"

    // 详情页路由示例（带参数）
    const val DETAIL = "detail/{itemId}"

    // 构建 detail 路由的辅助函数
    fun detail(itemId: String) = "detail/$itemId"
}
