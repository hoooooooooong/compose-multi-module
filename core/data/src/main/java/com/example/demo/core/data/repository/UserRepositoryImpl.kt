package com.example.demo.core.data.repository

import com.example.demo.core.data.api.UserApiService
import com.example.demo.core.data.model.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userApiService: UserApiService
) : UserRepository {

    override suspend fun getUsers(count: Int): List<User> {
        return userApiService.getUsers(count = count).results
    }
}
