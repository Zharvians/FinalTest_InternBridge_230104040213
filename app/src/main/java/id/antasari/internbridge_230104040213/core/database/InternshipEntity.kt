package id.antasari.internbridge_230104040213.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "internships")
data class InternshipEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L, // AutoGenerate harus Long/Int

    val title: String,
    val company: String,
    val description: String
)
