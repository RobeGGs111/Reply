package com.example.reply.ui

import androidx.compose.runtime.Composable
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import com.example.reply.ui.ReplyUiState
import com.example.reply.data.local.LocalEmailsDataProvider
import com.example.reply.data.Email
import com.example.reply.data.MailboxType
import com.example.reply.ui.utils.ReplyContentType
import com.example.reply.ui.utils.ReplyNavigationType
import com.example.reply.ui.utils.getContentType
import com.example.reply.ui.utils.getNavigationType

@Composable
fun ReplyApp(windowSize: WindowWidthSizeClass) {
    val replyUiState = ReplyUiState(
        mailboxes = LocalEmailsDataProvider.allEmails.groupBy { it.mailbox }
    )

    val navigationType = getNavigationType(windowSize)
    val contentType = getContentType(windowSize)

    ReplyHomeScreen(
        navigationType = navigationType,
        contentType = contentType,
        replyUiState = replyUiState,
        onTabPressed = { _: MailboxType -> },
        onEmailCardPressed = { _: Email -> },
        onDetailScreenBackPressed = { }
    )
}
