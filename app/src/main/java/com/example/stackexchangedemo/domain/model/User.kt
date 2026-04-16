package com.example.stackexchangedemo.domain.model

data class User(
    val userId: Int,
    val displayName: String,
    val reputation: Int,
    val profileImageUrl: String?,
    val location: String?,
    val creationDate: Long
)
