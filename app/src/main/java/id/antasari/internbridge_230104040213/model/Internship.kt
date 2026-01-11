package id.antasari.internbridge_230104040213.model

import java.util.Date

data class Internship(
    val id: String,
    val title: String,
    val companyName: String,
    val description: String,
    val location: String,
    val startDate: Date,
    val endDate: Date,
    val quota: Int,
    val applicantsCount: Int = 0,
    val status: InternshipStatus,
    val createdAt: Date = Date()
)

enum class InternshipStatus {
    OPEN,
    CLOSED,
    ONGOING,
    FINISHED
}
