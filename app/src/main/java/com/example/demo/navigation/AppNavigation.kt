package com.example.demo.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.demo.core.navigation.BottomNavDestination
import com.example.demo.core.navigation.Routes
import com.example.demo.feature.home.HomeScreen
import com.example.demo.feature.profile.ProfileScreen

/**
 * 应用导航图
 *
 * ★★★ 这是多模块导航的核心 ★★★
 *
 * app 模块负责"组装"：
 * 1. 创建 NavHost 和 NavController
 * 2. 用 composable() 注册各 Feature 模块的 Screen
 * 3. 各 Feature 模块只暴露 @Composable 函数，不包含导航逻辑
 *
 * 这样做的好处：
 * - Feature 模块之间零耦合
 * - 添加新模块只需在这里注册一行 composable()
 * - 导航逻辑集中管理，方便维护
 */

// 底部导航项数据
private data class NavItem(
    val destination: BottomNavDestination,
    val icon: ImageVector,
    val label: String
)

private val bottomNavItems = listOf(
    NavItem(BottomNavDestination.Home, Icons.Default.Home, "首页"),
    NavItem(BottomNavDestination.Profile, Icons.Default.Person, "我的")
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            // 底部导航栏
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            // 只在底部导航的目标页面显示底部栏
            val showBottomBar = bottomNavItems.any { item ->
                currentDestination?.hierarchy?.any { it.route == item.destination.route } == true
            }

            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentDestination?.hierarchy?.any {
                                it.route == item.destination.route
                            } == true,
                            onClick = {
                                navController.navigate(item.destination.route) {
                                    // 避免在导航栈中创建多个实例
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            // ★ 注册 Feature 模块的 Screen ★
            // 每个 Feature 模块只需要暴露一个 @Composable 函数

            composable(Routes.HOME) {
                // 来自 :feature:home 模块
                HomeScreen()
            }

            composable(Routes.PROFILE) {
                // 来自 :feature:profile 模块
                ProfileScreen()
            }

            // 添加新模块时，只需要在这里加一个 composable：
            // composable(Routes.SETTINGS) {
            //     SettingsScreen()  // 来自 :feature:settings 模块
            // }
        }
    }
}
