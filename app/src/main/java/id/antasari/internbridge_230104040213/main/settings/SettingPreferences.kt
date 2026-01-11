package id.antasari.internbridge_230104040213.main.settings

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingPreferences(context: Context) {

    private val appContext = context.applicationContext

    companion object {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val NOTIFICATION = booleanPreferencesKey("notification")
        val AUTO_SYNC = booleanPreferencesKey("auto_sync")
        val SHOW_ACHIEVEMENT = booleanPreferencesKey("show_achievement")
    }

    val isDarkMode: Flow<Boolean> =
        appContext.dataStore.data.map { it[DARK_MODE] ?: false }

    val isNotificationEnabled: Flow<Boolean> =
        appContext.dataStore.data.map { it[NOTIFICATION] ?: true }

    val isAutoSyncEnabled: Flow<Boolean> =
        appContext.dataStore.data.map { it[AUTO_SYNC] ?: true }

    val showAchievement: Flow<Boolean> =
        context.dataStore.data.map { it[SHOW_ACHIEVEMENT] ?: true }

    suspend fun setDarkMode(value: Boolean) {
        appContext.dataStore.edit { it[DARK_MODE] = value }
    }

    suspend fun setNotification(value: Boolean) {
        appContext.dataStore.edit { it[NOTIFICATION] = value }
    }

    suspend fun setAutoSync(value: Boolean) {
        appContext.dataStore.edit { it[AUTO_SYNC] = value }
    }

    suspend fun setShowAchievement(value: Boolean) {
        appContext.dataStore.edit {
            it[SHOW_ACHIEVEMENT] = value
        }
    }

    suspend fun reset() {
        appContext.dataStore.edit { it.clear() }
    }
}
