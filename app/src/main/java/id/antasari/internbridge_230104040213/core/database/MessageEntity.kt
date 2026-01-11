package id.antasari.internbridge_230104040213.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L, // fix

    val senderId: String,
    val receiverId: String,
    val message: String,
    val timestamp: Long
)
