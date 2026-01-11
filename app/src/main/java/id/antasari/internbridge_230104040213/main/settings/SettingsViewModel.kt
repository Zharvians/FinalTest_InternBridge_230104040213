package id.antasari.internbridge_230104040213.main.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val pref: SettingPreferences
) : ViewModel() {

    val darkMode = pref.isDarkMode
    val notification = pref.isNotificationEnabled
    val autoSync = pref.isAutoSyncEnabled

    val showAchievement = pref.showAchievement

    fun setShowAchievement(value: Boolean) {
        viewModelScope.launch {
            pref.setShowAchievement(value)
        }
    }

    fun setDarkMode(value: Boolean) =
        viewModelScope.launch { pref.setDarkMode(value) }

    fun setNotification(value: Boolean) =
        viewModelScope.launch { pref.setNotification(value) }

    fun setAutoSync(value: Boolean) =
        viewModelScope.launch { pref.setAutoSync(value) }

    fun resetSettings() =
        viewModelScope.launch { pref.reset() }

    fun logout() {
        // nanti: clear token, navigate to login
    }
}
