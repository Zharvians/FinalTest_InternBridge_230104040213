package id.antasari.internbridge_230104040213.model

data class ChatRoom(
    val roomId: String,
    val name: String,
    val lastMessage: String,
    val lastTime: Long,
    val unreadCount: Int,
    val avatarRes: Int
)
