package id.antasari.internbridge_230104040213.model

import java.util.Date

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val university: String? = null,
    val major: String? = null,
    val company: String? = null,
    val avatarUrl: String? = null,
    val phoneNumber: String? = null,
    val isActive: Boolean = true,
    val createdAt: Date = Date()
)

enum class UserRole {
    STUDENT,
    LECTURER,
    INDUSTRY,
    ADMIN
}
