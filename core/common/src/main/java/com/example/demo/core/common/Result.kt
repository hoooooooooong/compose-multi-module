package com.example.demo.core.common

/**
 * 统一的网络请求结果封装
 * 类似于 nura-android 中的 UiState
 */
sealed interface Result<out T> {
    data object Idle : Result<Nothing>
    data object Loading : Result<Nothing>
    data class Success<T>(val data: T) : Result<T>
    data class Error(val message: String, val code: Int = -1) : Result<Nothing>
}
