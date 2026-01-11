package id.antasari.internbridge_230104040213.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import id.antasari.internbridge_230104040213.model.User
import kotlinx.coroutines.CoroutineName

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)

    val id: Int = 0, // sudah bener

    val email: String,
    val role: String,
    val isVerified: Boolean
)
