package com.example.demo.feature.profile

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * 个人中心 ViewModel
 */
@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _userName = mutableStateOf("Compose 开发者")
    val userName: State<String> = _userName

    private val _email = mutableStateOf("dev@example.com")
    val email: State<String> = _email

    fun logout() {
        // 处理退出登录逻辑
    }
}
