package com.example.stackexchangedemo.presentation.userdetail

sealed interface UserDetailAction {
    data object BackClicked : UserDetailAction
}
