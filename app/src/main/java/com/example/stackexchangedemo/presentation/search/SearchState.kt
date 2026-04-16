package com.example.stackexchangedemo.presentation.search

import com.example.stackexchangedemo.domain.model.User

data class SearchState(
    val query: String = "",
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
