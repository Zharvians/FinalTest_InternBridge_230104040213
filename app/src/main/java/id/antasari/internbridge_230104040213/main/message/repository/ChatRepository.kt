package id.antasari.internbridge_230104040213.main.message.repository

import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.model.ChatRoom
import id.antasari.internbridge_230104040213.model.Message

class ChatRepository {

    private val myId = "ME"
    private val myName = "You"

    fun getChatRooms(): List<ChatRoom> {
        return listOf(
            ChatRoom(
                roomId = "room_1",
                name = "HR Google",
                lastMessage = "Interview schedule update",
                lastTime = System.currentTimeMillis(),
                unreadCount = 2,
                avatarRes = R.drawable.avatar_placeholder
            ),
            ChatRoom(
                roomId = "room_2",
                name = "HR Tokopedia",
                lastMessage = "Please submit your CV",
                lastTime = System.currentTimeMillis() - 60_000,
                unreadCount = 0,
                avatarRes = R.drawable.avatar_placeholder
            ),
            ChatRoom(
                roomId = "room_3",
                name = "Startup Founder",
                lastMessage = "We like your profile",
                lastTime = System.currentTimeMillis() - 120_000,
                unreadCount = 1,
                avatarRes = R.drawable.avatar_placeholder
            )
        )
    }

    fun getMessages(roomId: String): List<Message> {
        return listOf(
            Message(
                messageId = "m1",
                roomId = roomId,
                senderId = "u1",
                senderName = "HR Google",
                content = "Hello, welcome to InternBridge",
                timestamp = System.currentTimeMillis() - 60_000,
                isMine = false
            ),
            Message(
                messageId = "m2",
                roomId = roomId,
                senderId = myId,
                senderName = myName,
                content = "Thank you, looking forward!",
                timestamp = System.currentTimeMillis(),
                isMine = true
            )
        )
    }
}
