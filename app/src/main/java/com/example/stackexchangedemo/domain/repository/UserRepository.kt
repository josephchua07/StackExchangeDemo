package com.example.stackexchangedemo.domain.repository

import com.example.stackexchangedemo.domain.model.User

interface UserRepository {
    suspend fun searchUsers(query: String): Result<List<User>>
}