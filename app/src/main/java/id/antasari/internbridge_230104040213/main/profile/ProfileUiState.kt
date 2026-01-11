package id.antasari.internbridge_230104040213.main.profile

data class ProfileUiState(
    val name: String = "",
    val email: String = "",
    val role: String = "",
    val isVerified: Boolean = false,

    // Academic & Industry
    val university: String = "",
    val major: String = "",
    val internshipCompany: String = "",
    val internshipStatus: String = "",

    // Achievement & Evaluation
    val achievements: List<String> = emptyList(),
    val skills: List<String> = emptyList(),
    val evaluationScore: Double? = null,

    val avatarUrl: String? = null
)
