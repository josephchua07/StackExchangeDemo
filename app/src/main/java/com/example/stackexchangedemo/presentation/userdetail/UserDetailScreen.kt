package com.example.stackexchangedemo.presentation.userdetail

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.stackexchangedemo.R
import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.ui.theme.StackExchangeDemoTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(
    state: UserDetailState,
    onAction: (UserDetailAction) -> Unit
) {
    val user = state.user ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(user.displayName) },
                navigationIcon = {
                    IconButton(onClick = { onAction(UserDetailAction.BackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.detail_back_content_description)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))

            AsyncImage(
                model = user.profileImageUrl,
                contentDescription = stringResource(
                    R.string.detail_profile_picture_content_description,
                    user.displayName
                ),
                modifier = Modifier
                    .size(128.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = user.displayName,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.detail_reputation, user.reputation),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(16.dp))

            if (!user.location.isNullOrBlank()) {
                Text(
                    text = user.location,
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(Modifier.height(8.dp))
            }

            if (state.formattedDate.isNotBlank()) {
                Text(
                    text = stringResource(R.string.detail_member_since, state.formattedDate),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// region Previews

private val previewUser = User(
    userId = 1,
    displayName = "Joseph Chua",
    reputation = 99,
    profileImageUrl = null,
    location = "Philippines",
    creationDate = 999_999_999L
)

@Preview(name = "Full profile — Light", showBackground = true)
@Preview(name = "Full profile — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun UserDetailFullPreview() {
    StackExchangeDemoTheme {
        UserDetailScreen(
            state = UserDetailState(user = previewUser, formattedDate = "Apr 17, 2026"),
            onAction = {}
        )
    }
}

@Preview(name = "No location — Light", showBackground = true)
@Preview(name = "No location — Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun UserDetailNoLocationPreview() {
    StackExchangeDemoTheme {
        UserDetailScreen(
            state = UserDetailState(
                user = previewUser.copy(location = null),
                formattedDate = "Apr 17, 2026"
            ),
            onAction = {}
        )
    }
}

// endregion