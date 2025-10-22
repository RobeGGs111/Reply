package com.example.reply.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.Icons // Corrected
import androidx.compose.material.icons.filled.Drafts // Corrected
import androidx.compose.material.icons.filled.Inbox // Corrected
import androidx.compose.material.icons.filled.Send
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.reply.R
import com.example.reply.ui.ReplyUiState
import com.example.reply.data.Email
import com.example.reply.data.MailboxType
import com.example.reply.ui.NavigationItemContent
import com.example.reply.ui.utils.ReplyContentType
import com.example.reply.ui.utils.ReplyNavigationType

@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    contentType: ReplyContentType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navigationItemContentList = listOf(
        NavigationItemContent(
            mailboxType = MailboxType.Inbox,
            icon = { androidx.compose.material3.Icon(Icons.Filled.Inbox, contentDescription = null) },
            label = "Inbox"
        ),
        NavigationItemContent(
            mailboxType = MailboxType.Sent,
            icon = { androidx.compose.material3.Icon(Icons.Filled.Send, contentDescription = null) },
            label = "Sent"
        ),
        NavigationItemContent(
            mailboxType = MailboxType.Drafts,
            icon = { androidx.compose.material3.Icon(Icons.Filled.Drafts, contentDescription = null) },
            label = "Drafts"
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.inverseOnSurface)
    ) {
        ReplyHomeContent(
            replyUiState = replyUiState,
            contentType = contentType,
            onEmailCardPressed = onEmailCardPressed,
            onDetailScreenBackPressed = onDetailScreenBackPressed,
            modifier = Modifier.weight(1f)
        )

    }
}
