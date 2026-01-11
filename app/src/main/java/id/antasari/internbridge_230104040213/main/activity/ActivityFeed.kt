package id.antasari.internbridge_230104040213.main.activity

data class ActivityFeed(
    val author: String,
    val role: String,
    val content: String,
    val time: String,
    val likes: Int,
    val comments: Int,
    val avatarText: String
)
