package id.antasari.internbridge_230104040213.auth.splash

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import id.antasari.internbridge_230104040213.core.base.BaseViewModel
import id.antasari.internbridge_230104040213.core.security.SessionManager
import kotlinx.coroutines.delay

/**
 * SplashViewModel
 *
 * Fungsi utama:
 * - Initialize session
 * - Validasi token
 * - Tentukan navigation flow
 * - Central gatekeeper InternBridge
 */
class SplashViewModel(
    private val sessionManager: SessionManager
) : BaseViewModel() {

    // =====================================================
    // NAVIGATION STATE
    // =====================================================

    private val _navigation = MutableLiveData<SplashNavigation>()
    val navigation: LiveData<SplashNavigation> = _navigation

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // =====================================================
    // ENTRY POINT
    // =====================================================

    fun start() {
        launch {
            _loading.value = true
            delay(800) // splash feel (UX)

            try {
                initializeSession()
                routeUser()
            } catch (e: Exception) {
                _error.value = e.message
                _navigation.value = SplashNavigation.ToLogin
            }

            _loading.value = false
        }
    }

    // =====================================================
    // SESSION INIT
    // =====================================================

    private suspend fun initializeSession() {
        sessionManager.initialize()
    }

    // =====================================================
    // ROUTING LOGIC
    // =====================================================

    private suspend fun routeUser() {
        val isValid = sessionManager.validateSession()

        if (!isValid) {
            _navigation.value = SplashNavigation.ToLogin
            return
        }

        when (sessionManager.getUserRole()) {
            SessionManager.ROLE_STUDENT -> {
                _navigation.value = SplashNavigation.ToStudentHome
            }

            SessionManager.ROLE_LECTURER -> {
                _navigation.value = SplashNavigation.ToLecturerHome
            }

            SessionManager.ROLE_INDUSTRY -> {
                _navigation.value = SplashNavigation.ToIndustryHome
            }

            SessionManager.ROLE_ADMIN -> {
                _navigation.value = SplashNavigation.ToAdminDashboard
            }

            else -> {
                _navigation.value = SplashNavigation.ToLogin
            }
        }
    }

    // =====================================================
    // FORCE LOGOUT
    // =====================================================

    fun forceLogout(reason: String? = null) {
        launch {
            sessionManager.logout()
            _error.value = reason
            _navigation.value = SplashNavigation.ToLogin
        }
    }

    // =====================================================
    // DEBUG UTIL
    // =====================================================

    fun debugState() {
        println("=========== SPLASH STATE ===========")
        println("Loading : ${_loading.value}")
        println("Error   : ${_error.value}")
        println("===================================")
    }

    // =====================================================
    // FUTURE EXTENSIONS
    // =====================================================
    /*
     * - Maintenance mode
     * - Mandatory update check
     * - Remote config
     * - A/B onboarding
     * - Multi-campus routing
     */
}

/**
 * SplashNavigation
 *
 * Semua kemungkinan arah navigasi dari Splash
 */
sealed class SplashNavigation {
    object ToLogin : SplashNavigation()
    object ToStudentHome : SplashNavigation()
    object ToLecturerHome : SplashNavigation()
    object ToIndustryHome : SplashNavigation()
    object ToAdminDashboard : SplashNavigation()
}
