package com.example.stackexchangedemo.presentation.userdetail

import com.example.stackexchangedemo.domain.model.User

data class UserDetailState(
    val user: User? = null,
    val formattedDate: String = ""
)
