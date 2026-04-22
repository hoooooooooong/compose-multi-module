package com.example.demo.core.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 通用 API 响应包装
 */
@Serializable
data class ApiResponse<T>(
    @SerialName("results") val results: List<T>,
    @SerialName("info") val info: PageInfo
)

@Serializable
data class PageInfo(
    @SerialName("seed") val seed: String,
    @SerialName("results") val results: Int,
    @SerialName("page") val page: Int,
    @SerialName("version") val version: String
)
