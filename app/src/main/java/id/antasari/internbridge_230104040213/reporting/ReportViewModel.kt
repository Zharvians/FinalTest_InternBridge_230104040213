package id.antasari.internbridge_230104040213.reporting

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.Date
import java.util.UUID

class ReportViewModel : ViewModel() {

    // =====================================================
    // DAILY LOG STATE
    // =====================================================

    private val _dailyLogs = MutableLiveData<List<DailyLog>>(emptyList())
    val dailyLogs: LiveData<List<DailyLog>> = _dailyLogs

    fun addDailyLog(activity: String, note: String) {
        val current = _dailyLogs.value.orEmpty().toMutableList()
        current.add(
            DailyLog(
                id = UUID.randomUUID().toString(),
                activity = activity,
                note = note,
                date = Date()
            )
        )
        _dailyLogs.value = current
    }

    fun clearDailyLogs() {
        _dailyLogs.value = emptyList()
    }

    // =====================================================
    // WEEKLY REPORT STATE
    // =====================================================

    private val _weeklySubmitted = MutableLiveData(false)
    val weeklySubmitted: LiveData<Boolean> = _weeklySubmitted

    fun submitWeeklyReport(
        summary: String,
        obstacle: String,
        solution: String
    ) {
        if (summary.isBlank()) return
        _weeklySubmitted.value = true
    }
}

// =====================================================
// DATA MODELS (LOCAL)
// =====================================================

data class DailyLog(
    val id: String,
    val activity: String,
    val note: String,
    val date: Date
)
