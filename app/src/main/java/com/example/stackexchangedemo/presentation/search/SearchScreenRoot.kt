package com.example.stackexchangedemo.presentation.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.stackexchangedemo.domain.model.User
import org.koin.androidx.compose.koinViewModel

@Composable
fun SearchScreenRoot(onNavigateToDetail: (User) -> Unit) {
    val viewModel: SearchViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is SearchEvent.NavigateToDetail -> onNavigateToDetail(event.user)
            }
        }
    }

    SearchScreen(
        state = state,
        onAction = viewModel::onAction
    )
}
