package com.example.stackexchangedemo.presentation.userdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stackexchangedemo.domain.model.User
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UserDetailViewModel(user: User) : ViewModel() {

    private val _state = MutableStateFlow(
        UserDetailState(
            user = user,
            formattedDate = formatEpochToDate(user.creationDate)
        )
    )
    val state: StateFlow<UserDetailState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<UserDetailEvent>(extraBufferCapacity = 1)
    val events = _events.asSharedFlow()

    fun onAction(action: UserDetailAction) {
        when (action) {
            is UserDetailAction.BackClicked -> viewModelScope.launch {
                _events.emit(UserDetailEvent.NavigateBack)
            }
        }
    }

    private fun formatEpochToDate(epochSeconds: Long): String {
        val date = Date(epochSeconds * 1000L)
        val format = SimpleDateFormat("MMM d, yyyy", Locale.getDefault())
        return format.format(date)
    }
}