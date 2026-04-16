package com.example.stackexchangedemo.data.remote.dto

import com.example.stackexchangedemo.domain.model.User
import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("display_name") val displayName: String,
    @SerializedName("reputation") val reputation: Int,
    @SerializedName("profile_image") val profileImage: String?,
    @SerializedName("location") val location: String?,
    @SerializedName("creation_date") val creationDate: Long
)

fun UserDto.toDomain() = User(
    userId = userId,
    displayName = displayName,
    reputation = reputation,
    profileImageUrl = profileImage,
    location = location,
    creationDate = creationDate
)
