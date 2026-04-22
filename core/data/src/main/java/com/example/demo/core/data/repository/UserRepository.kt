package com.example.demo.core.data.repository

import com.example.demo.core.data.model.User

interface UserRepository {

    suspend fun getUsers(count: Int = 10): List<User>
}
