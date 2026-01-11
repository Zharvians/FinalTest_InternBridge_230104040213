package id.antasari.internbridge_230104040213.model

data class Message(
    val messageId: String,
    val roomId: String,
    val senderId: String,
    val senderName: String,
    val content: String,
    val timestamp: Long,
    val isMine: Boolean
)
