package id.antasari.internbridge_230104040213.auth.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.regex.Pattern

/**
 * =====================================================
 * LoginViewModel
 * -----------------------------------------------------
 * Bertanggung jawab atas:
 * - Validasi input
 * - State login
 * - Simulasi auth logic (sementara)
 *
 * Tidak ada referensi UI di sini
 * =====================================================
 */
class LoginViewModel : ViewModel() {

    // --------------------------------------------------
    // UI STATE
    // --------------------------------------------------

    private val _emailError = MutableLiveData<String?>()
    val emailError: LiveData<String?> = _emailError

    private val _passwordError = MutableLiveData<String?>()
    val passwordError: LiveData<String?> = _passwordError

    private val _loginLoading = MutableLiveData<Boolean>()
    val loginLoading: LiveData<Boolean> = _loginLoading

    private val _loginSuccess = MutableLiveData<Boolean>()
    val loginSuccess: LiveData<Boolean> = _loginSuccess

    private val _loginError = MutableLiveData<String?>()
    val loginError: LiveData<String?> = _loginError

    // --------------------------------------------------
    // VALIDATION
    // --------------------------------------------------

    private val emailPattern =
        Pattern.compile(
            "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        )

    /**
     * Entry utama login
     */
    fun login(email: String, password: String) {

        resetErrors()

        if (!validateEmail(email)) {
            _emailError.value = "Email tidak valid"
            return
        }

        if (!validatePassword(password)) {
            _passwordError.value = "Password minimal 6 karakter"
            return
        }

        simulateLogin(email, password)
    }

    /**
     * --------------------------------------------------
     * Validation helpers
     * --------------------------------------------------
     */

    private fun validateEmail(email: String): Boolean {
        return email.isNotBlank() &&
                emailPattern.matcher(email).matches()
    }

    private fun validatePassword(password: String): Boolean {
        return password.length >= 6
    }

    private fun resetErrors() {
        _emailError.value = null
        _passwordError.value = null
        _loginError.value = null
    }

    /**
     * --------------------------------------------------
     * SIMULATED AUTH (PLACEHOLDER)
     * --------------------------------------------------
     */
    private fun simulateLogin(
        email: String,
        password: String
    ) {
        _loginLoading.value = true

        // simulasi delay network
        Thread {
            Thread.sleep(1500)

            _loginLoading.postValue(false)

            if (email == "internbridge@gmail.com"
                && password == "password123"
            ) {
                _loginSuccess.postValue(true)
            } else {
                _loginError.postValue(
                    "Email atau password salah"
                )
            }
        }.start()
    }
}
