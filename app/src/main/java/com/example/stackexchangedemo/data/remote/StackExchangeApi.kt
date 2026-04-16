package com.example.stackexchangedemo.data.remote

import com.example.stackexchangedemo.data.remote.dto.UsersResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface StackExchangeApi {

    @GET("users")
    suspend fun searchUsers(
        @Query("site") site: String = "stackoverflow",
        @Query("inname") inname: String,
        @Query("pagesize") pagesize: Int = 20,
        @Query("sort") sort: String = "name",
        @Query("order") order: String = "asc",
        @Query("key") key: String = ApiConstants.API_KEY
    ): UsersResponseDto
}
