package com.example.demo.core.data.api

import com.example.demo.core.data.model.User
import com.example.demo.core.network.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface UserApiService {

    @GET(".")
    suspend fun getUsers(
        @Query("results") count: Int = 10,
        @Query("seed") seed: String = "demo"
    ): ApiResponse<User>
}
