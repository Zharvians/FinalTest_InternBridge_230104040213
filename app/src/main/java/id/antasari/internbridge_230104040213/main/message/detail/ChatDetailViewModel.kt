package id.antasari.internbridge_230104040213.main.message.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import id.antasari.internbridge_230104040213.model.Message
import java.util.UUID

class ChatDetailViewModel : ViewModel() {

    private val _messages = MutableLiveData<List<Message>>()
    val messages: LiveData<List<Message>> = _messages

    private val messageList = mutableListOf<Message>()

    fun loadMessages(roomId: String) {
        messageList.clear()

        // dummy initial messages
        repeat(5) { index ->
            messageList.add(
                Message(
                    messageId = UUID.randomUUID().toString(),
                    roomId = roomId,
                    senderId = if (index % 2 == 0) "me" else "other",
                    senderName = if (index % 2 == 0) "You" else "User",
                    content = "Dummy message ${index + 1}",
                    timestamp = System.currentTimeMillis() - (5000L * index),
                    isMine = index % 2 == 0
                )
            )
        }

        _messages.value = messageList
    }

    fun sendMessage(roomId: String, text: String) {
        if (text.isBlank()) return

        val message = Message(
            messageId = UUID.randomUUID().toString(),
            roomId = roomId,
            senderId = "me",
            senderName = "You",
            content = text,
            timestamp = System.currentTimeMillis(),
            isMine = true
        )

        messageList.add(message)
        _messages.value = messageList.toList()
    }
}
