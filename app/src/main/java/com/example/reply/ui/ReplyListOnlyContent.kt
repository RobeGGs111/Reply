package com.example.reply.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.reply.data.Email

/**
 * Composable that displays only the list of emails.
 */
@Composable
fun ReplyListOnlyContent(
    replyUiState: ReplyUiState,
    onEmailCardPressed: (Email) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(replyUiState.emails) { email ->
            ReplyEmailListItem(
                email = email,
                onCardClick = { onEmailCardPressed(email) }
            )
        }
    }
}
    