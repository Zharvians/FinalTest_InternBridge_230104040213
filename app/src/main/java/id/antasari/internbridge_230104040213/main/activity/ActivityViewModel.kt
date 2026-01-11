package id.antasari.internbridge_230104040213.main.activity

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import id.antasari.internbridge_230104040213.core.base.BaseViewModel

class ActivityViewModel : BaseViewModel() {

    private val _feeds = MutableLiveData<List<ActivityFeed>>()
    val feeds: LiveData<List<ActivityFeed>> = _feeds

    fun loadFeeds() {
        _feeds.value = listOf(
            ActivityFeed(
                author = "Sarah Chen",
                role = "Software Engineering Intern at TechCorp",
                content = "Just completed my first full-stack feature! 🎉 Grateful for the amazing mentorship at TechCorp.",
                time = "2 hours ago",
                likes = 24,
                comments = 5,
                avatarText = "SC"
            ),
            ActivityFeed(
                author = "Michael Zhang",
                role = "Product Design Intern at DesignHub",
                content = "Week 3 update: Presented my UI redesign to the team today. Their feedback was incredibly valuable.",
                time = "5 hours ago",
                likes = 18,
                comments = 3,
                avatarText = "MZ"
            ),
            ActivityFeed(
                author = "Emily Rodriguez",
                role = "Data Science Intern at DataInsights",
                content = "Diving deep into machine learning models this week. Learning curve is steep but exciting!",
                time = "1 day ago",
                likes = 31,
                comments = 7,
                avatarText = "ER"
            )
        )
    }
}
