package com.example.stackexchangedemo.presentation.search

import com.example.stackexchangedemo.domain.model.User

sealed interface SearchAction {
    data class QueryChanged(val query: String) : SearchAction
    data object SearchClicked : SearchAction
    data class UserClicked(val user: User) : SearchAction
}
