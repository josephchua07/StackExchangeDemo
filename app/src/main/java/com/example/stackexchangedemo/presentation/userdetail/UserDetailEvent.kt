package com.example.stackexchangedemo.presentation.userdetail

sealed interface UserDetailEvent {
    data object NavigateBack : UserDetailEvent
}
