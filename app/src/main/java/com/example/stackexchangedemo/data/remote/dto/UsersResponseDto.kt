package com.example.stackexchangedemo.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UsersResponseDto(
    @SerializedName("items") val items: List<UserDto>
)
