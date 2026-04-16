package com.example.stackexchangedemo.data.repository

import com.example.stackexchangedemo.data.remote.StackExchangeApi
import com.example.stackexchangedemo.data.remote.dto.toDomain
import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.domain.repository.UserRepository

class UserRepositoryImpl(
    private val api: StackExchangeApi
) : UserRepository {

    override suspend fun searchUsers(query: String): Result<List<User>> =
        runCatching {
            api.searchUsers(inname = query).items.map { it.toDomain() }
        }
}