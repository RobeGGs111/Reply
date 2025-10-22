package com.example.reply.ui

import androidx.compose.runtime.Composable
import com.example.reply.data.MailboxType

data class NavigationItemContent(
    val mailboxType: MailboxType,
    val icon: @Composable () -> Unit,
    val label: String
)