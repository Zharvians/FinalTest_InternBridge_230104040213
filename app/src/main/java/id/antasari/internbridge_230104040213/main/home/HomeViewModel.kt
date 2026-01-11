package id.antasari.internbridge_230104040213.main.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.core.base.BaseViewModel

class HomeViewModel : BaseViewModel() {

    private val _menus = MutableLiveData<List<HomeMenu>>()
    val menus: LiveData<List<HomeMenu>> = _menus

    private val _tasks = MutableLiveData<List<HomeTask>>()
    val tasks: LiveData<List<HomeTask>> = _tasks

    fun loadHomeData() {
        _menus.value = listOf(
            HomeMenu(
                "daily_log",
                "Daily Log",
                "Fill your activity",
                R.drawable.ic_log,
                0xFF3B82F6.toInt(),
                0xFF6366F1.toInt()
            ),
            HomeMenu(
                "weekly_report",
                "Weekly Report",
                "Submit report",
                R.drawable.ic_report,
                0xFF8B5CF6.toInt(),
                0xFFEC4899.toInt()
            ),
            HomeMenu(
                "checkin",
                "Check-in",
                "Attendance",
                R.drawable.ic_check,
                0xFF22C55E.toInt(),
                0xFF16A34A.toInt()
            ),
            HomeMenu(
                "schedule",
                "Schedule",
                "Intern agenda",
                R.drawable.ic_calendar,
                0xFFF97316.toInt(),
                0xFFEA580C.toInt()
            )
        )

        _tasks.value = listOf(
            HomeTask("1", "Submit daily log", "Due in 2 hours", true),
            HomeTask("2", "Team meeting with mentor", "Today at 3:00 PM", false),
            HomeTask("3", "Complete project milestone", "Due tomorrow", false)
        )
    }

    fun onMenuClicked(menu: HomeMenu) {
        // nanti isi navigation
    }
}
