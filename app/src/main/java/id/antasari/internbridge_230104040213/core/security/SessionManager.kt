package id.antasari.internbridge_230104040213.core.security

import kotlinx.coroutines.delay
import android.content.Context


class SessionManager(
    private val context: Context
) {

    companion object {
        const val ROLE_STUDENT = "STUDENT"
        const val ROLE_LECTURER = "LECTURER"
        const val ROLE_INDUSTRY = "INDUSTRY"
        const val ROLE_ADMIN = "ADMIN"
    }

    private var isLoggedIn = false
    private var userRole: String? = null
    private var authToken: String? = null   // ✅ INI

    suspend fun initialize() {}

    suspend fun validateSession(): Boolean {
        return isLoggedIn
    }

    fun getUserRole(): String? {
        return userRole
    }

    fun getAuthToken(): String? {           // ✅ INI
        return authToken
    }

    fun mockLogin(role: String, token: String = "dummy_token") {
        isLoggedIn = true
        userRole = role
        authToken = token
    }

    suspend fun logout() {
        isLoggedIn = false
        userRole = null
        authToken = null
    }
}
