package id.antasari.internbridge_230104040213.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L, // fix

    val userId: String,
    val content: String,
    val createdAt: Long
)
