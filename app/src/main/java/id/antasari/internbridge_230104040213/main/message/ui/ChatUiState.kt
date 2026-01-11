package id.antasari.internbridge_230104040213.main.message.ui

import id.antasari.internbridge_230104040213.model.ChatRoom

data class ChatUiState(
    val isLoading: Boolean = false,
    val chats: List<ChatRoom> = emptyList(),
    val error: String? = null
)
