package com.example.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.demo.core.design.theme.AppTheme
import com.example.demo.navigation.AppNavigation
import dagger.hilt.android.AndroidEntryPoint

/**
 * 主 Activity
 *
 * 关键点：
 * 1. @AndroidEntryPoint 让 Hilt 能注入这个 Activity
 * 2. setContent 中设置主题和导航
 * 3. 具体的 UI 实现在各 Feature 模块中，这里只做组装
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                AppNavigation()
            }
        }
    }
}
