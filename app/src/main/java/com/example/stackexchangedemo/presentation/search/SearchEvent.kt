package com.example.stackexchangedemo.presentation.search

import com.example.stackexchangedemo.domain.model.User

sealed interface SearchEvent {
    data class NavigateToDetail(val user: User) : SearchEvent
}
