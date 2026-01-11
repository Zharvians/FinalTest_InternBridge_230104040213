package id.antasari.internbridge_230104040213.analytics

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AnalyticsViewModel : ViewModel() {

    private val _performanceScore = MutableLiveData<Int>()
    val performanceScore: LiveData<Int> = _performanceScore

    private val _attendance = MutableLiveData<Int>()
    val attendance: LiveData<Int> = _attendance

    private val _trend = MutableLiveData<String>()
    val trend: LiveData<String> = _trend

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun loadAnalytics() {
        _loading.value = true

        // Simulasi data analytics
        _performanceScore.value = 87
        _attendance.value = 92
        _trend.value = "Improving"

        _loading.value = false
    }
}
