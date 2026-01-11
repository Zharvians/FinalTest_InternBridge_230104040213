package id.antasari.internbridge_230104040213.model

import java.util.Date

data class Evaluation(
    val id: String,
    val userId: String,
    val evaluatorId: String,
    val internshipId: String,
    val scoreDiscipline: Int,
    val scoreSkill: Int,
    val scoreCommunication: Int,
    val scoreAttitude: Int,
    val note: String? = null,
    val finalScore: Double,
    val evaluatedAt: Date = Date()
)
