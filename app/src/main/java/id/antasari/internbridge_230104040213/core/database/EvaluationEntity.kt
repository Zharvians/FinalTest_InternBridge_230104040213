package id.antasari.internbridge_230104040213.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "evaluations")
data class EvaluationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L, // fix

    val userId: String,
    val score: Int,
    val comment: String,
    val createdAt: Long
)
