package com.example.reply.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.reply.ui.ReplyUiState
import com.example.reply.data.Email
import com.example.reply.ui.utils.ReplyContentType

@Composable
fun ReplyHomeContent(
    replyUiState: ReplyUiState,
    contentType: ReplyContentType,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (contentType == ReplyContentType.LIST_AND_DETAIL) {
        // Pantalla grande: lista + detalle
        Row(modifier = modifier.fillMaxSize()) {

            // Lista
            Box(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight()
            ) {
                ReplyListOnlyContent(
                    replyUiState = replyUiState,
                    onEmailCardPressed = onEmailCardPressed,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Detalle
            Box(
                modifier = Modifier
                    .weight(0.6f)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                val selectedEmail = replyUiState.selectedEmail
                if (selectedEmail != null) {
                    ReplyDetailsScreen(
                        replyUiState = replyUiState,
                        onBackPressed = onDetailScreenBackPressed, // Also, the parameter is likely named 'onBackPressed'
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    )
                } else {
                    Text(
                        text = "Selecciona un correo para ver los detalles",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    } else {
        // Pantalla compacta: solo lista
        ReplyListOnlyContent(
            replyUiState = replyUiState,
            onEmailCardPressed = onEmailCardPressed,
            modifier = modifier.fillMaxSize()
        )
    }
}
