package id.antasari.internbridge_230104040213.core.security

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * SecureDataStore
 *
 * Wrapper SharedPreferences
 * - Centralized
 * - Suspend-safe
 * - Siap migrasi ke DataStore Proto
 */
class SecureDataStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // =====================================================
    // PUT
    // =====================================================

    suspend fun putString(key: String, value: String) {
        withContext(Dispatchers.IO) {
            prefs.edit().putString(key, value).apply()
        }
    }

    suspend fun putBoolean(key: String, value: Boolean) {
        withContext(Dispatchers.IO) {
            prefs.edit().putBoolean(key, value).apply()
        }
    }

    suspend fun putInt(key: String, value: Int) {
        withContext(Dispatchers.IO) {
            prefs.edit().putInt(key, value).apply()
        }
    }

    // =====================================================
    // GET
    // =====================================================

    suspend fun getString(key: String): String? =
        withContext(Dispatchers.IO) { prefs.getString(key, null) }

    suspend fun getBoolean(key: String, def: Boolean = false): Boolean =
        withContext(Dispatchers.IO) { prefs.getBoolean(key, def) }

    suspend fun getInt(key: String, def: Int = 0): Int =
        withContext(Dispatchers.IO) { prefs.getInt(key, def) }

    // =====================================================
    // REMOVE
    // =====================================================

    suspend fun remove(key: String) {
        withContext(Dispatchers.IO) {
            prefs.edit().remove(key).apply()
        }
    }

    suspend fun clearAll() {
        withContext(Dispatchers.IO) {
            prefs.edit().clear().apply()
        }
    }

    // =====================================================
    // DEBUG
    // =====================================================

    suspend fun debugAll() {
        withContext(Dispatchers.IO) {
            println("========= DATASTORE DEBUG =========")
            prefs.all.forEach { (k, v) ->
                println("$k = $v")
            }
            println("==================================")
        }
    }

    // =====================================================
    // CONSTANT
    // =====================================================

    companion object {
        const val PREF_NAME = "internbridge_secure_store"
    }
}
