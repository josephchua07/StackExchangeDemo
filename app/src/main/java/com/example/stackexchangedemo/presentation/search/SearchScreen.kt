package com.example.stackexchangedemo.presentation.search

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.stackexchangedemo.R
import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.ui.theme.StackExchangeDemoTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    state: SearchState,
    onAction: (SearchAction) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.search_top_bar_title)) })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = { onAction(SearchAction.QueryChanged(it)) },
                    label = { Text(stringResource(R.string.search_label)) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = { onAction(SearchAction.SearchClicked) }
                    )
                )
                Spacer(Modifier.width(8.dp))
                Button(onClick = { onAction(SearchAction.SearchClicked) }) {
                    Text(stringResource(R.string.search_button))
                }
            }

            Spacer(Modifier.height(12.dp))

            when {
                state.isLoading -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                state.errorMessage != null -> Text(
                    text = state.errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
                state.users.isEmpty() && state.query.isNotBlank() -> Text(
                    text = stringResource(R.string.search_no_results),
                    modifier = Modifier.padding(top = 8.dp)
                )
                else -> LazyColumn {
                    items(state.users, key = { it.userId }) { user ->
                        UserListItem(
                            user = user,
                            onClick = { onAction(SearchAction.UserClicked(user)) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UserListItem(user: User, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = user.profileImageUrl,
                contentDescription = stringResource(R.string.search_avatar_content_description, user.displayName),
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = user.displayName,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(R.string.search_reputation, user.reputation),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// region Previews

private val previewUsers = listOf(
    User(1, "User One", 12_345, null, "Quezon City", 1L),
    User(2, "User Two", 890, null, null, 2L),
    User(3, "User Three", 0, null, "Makati", 3L),
    User(4, "User Four", 55_200, null, "BGC", 4L),
)

@Preview(name = "Empty state — Light", showBackground = true)
@Preview(name = "Empty state — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SearchScreenEmptyPreview() {
    StackExchangeDemoTheme {
        SearchScreen(state = SearchState(), onAction = {})
    }
}

@Preview(name = "Loading — Light", showBackground = true)
@Preview(name = "Loading — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SearchScreenLoadingPreview() {
    StackExchangeDemoTheme {
        SearchScreen(
            state = SearchState(query = "User", isLoading = true),
            onAction = {}
        )
    }
}

@Preview(name = "Results — Light", showBackground = true)
@Preview(name = "Results — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SearchScreenResultsPreview() {
    StackExchangeDemoTheme {
        SearchScreen(
            state = SearchState(query = "User", users = previewUsers),
            onAction = {}
        )
    }
}

@Preview(name = "Error — Light", showBackground = true)
@Preview(name = "Error — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SearchScreenErrorPreview() {
    StackExchangeDemoTheme {
        SearchScreen(
            state = SearchState(query = "xyz", errorMessage = "Network error. Please try again."),
            onAction = {}
        )
    }
}

@Preview(name = "No results — Light", showBackground = true)
@Composable
private fun SearchScreenNoResultsPreview() {
    StackExchangeDemoTheme {
        SearchScreen(
            state = SearchState(query = "xyz", users = emptyList()),
            onAction = {}
        )
    }
}

// endregion