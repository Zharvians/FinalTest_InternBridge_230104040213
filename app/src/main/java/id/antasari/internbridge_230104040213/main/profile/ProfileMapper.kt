package id.antasari.internbridge_230104040213.main.profile

import id.antasari.internbridge_230104040213.core.database.UserEntity

object ProfileMapper {

    fun fromEntity(user: UserEntity): ProfileUiState {
        return ProfileUiState(
            name = user.email.substringBefore("@"),
            email = user.email,
            role = user.role,
            isVerified = user.isVerified,

            university = "Universitas Islam Negeri Antasari",
            major = "Information Technology",
            internshipCompany = "PT Tech Industry",
            internshipStatus = "Active Internship",
            evaluationScore = 92.5,

            achievements = listOf(
                "Top Intern 2024",
                "Best Final Report",
                "Outstanding Performance"
            ),
            skills = listOf(
                "Android Development",
                "Kotlin",
                "MVVM",
                "API Integration"
            )
        )
    }
}
