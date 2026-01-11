package id.antasari.internbridge_230104040213.model

import java.util.Date

data class Report(
    val id: String,
    val userId: String,
    val internshipId: String,
    val type: ReportType,
    val content: String,
    val attachmentUrl: String? = null,
    val submittedAt: Date = Date(),
    val status: ReportStatus = ReportStatus.PENDING
)

enum class ReportType {
    DAILY,
    WEEKLY,
    FINAL
}

enum class ReportStatus {
    PENDING,
    APPROVED,
    REVISION,
    REJECTED
}
