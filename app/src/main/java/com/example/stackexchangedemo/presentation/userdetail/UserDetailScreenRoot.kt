package com.example.stackexchangedemo.presentation.userdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.stackexchangedemo.domain.model.User
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun UserDetailScreenRoot(
    user: User,
    onNavigateBack: () -> Unit
) {
    val viewModel: UserDetailViewModel = koinViewModel { parametersOf(user) }
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is UserDetailEvent.NavigateBack -> onNavigateBack()
            }
        }
    }

    UserDetailScreen(
        state = state,
        onAction = viewModel::onAction
    )
}