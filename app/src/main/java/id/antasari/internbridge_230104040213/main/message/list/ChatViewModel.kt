package id.antasari.internbridge_230104040213.main.message.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.model.ChatRoom
import java.util.UUID

class ChatViewModel : ViewModel() {

    private val _chats = MutableLiveData<List<ChatRoom>>()
    val chats: LiveData<List<ChatRoom>> = _chats

    private val allChats = mutableListOf<ChatRoom>()

    init {
        generateDummy()
    }

    private fun generateDummy() {
        repeat(15) {
            allChats.add(
                ChatRoom(
                    roomId = UUID.randomUUID().toString(),
                    name = "User ${it + 1}",
                    lastMessage = "Last message from User ${it + 1}",
                    lastTime = System.currentTimeMillis() - it * 60000,
                    unreadCount = it % 3,
                    avatarRes = R.drawable.avatar_placeholder
                )
            )
        }
        _chats.value = allChats
    }

    fun search(query: String) {
        _chats.value =
            if (query.isBlank()) allChats
            else allChats.filter { it.name.contains(query, true) }
    }

    fun sortByName() {
        _chats.value = allChats.sortedBy { it.name }
    }

    fun sortByDate() {
        _chats.value = allChats.sortedByDescending { it.lastTime }
    }
}
