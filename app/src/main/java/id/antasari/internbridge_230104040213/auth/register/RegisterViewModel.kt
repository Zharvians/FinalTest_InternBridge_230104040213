package id.antasari.internbridge_230104040213.auth.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * RegisterViewModel
 * ------------------------------------------------------------
 * Bertanggung jawab penuh atas:
 * - Validasi data register
 * - State UI (idle, loading, success, error)
 * - Simulasi proses register (nanti mudah disambungkan ke API)
 *
 * NOTE:
 * - Belum terhubung ke repository / network (akan masuk di CORE)
 * - Fokus AUTH FLOW sesuai struktur project
 */
class RegisterViewModel : ViewModel() {

    // =========================
    // UI STATE
    // =========================

    sealed class RegisterState {
        object Idle : RegisterState()
        object Loading : RegisterState()
        object Success : RegisterState()
        data class Error(val message: String) : RegisterState()
    }

    private val _registerState = MutableLiveData<RegisterState>(RegisterState.Idle)
    val registerState: LiveData<RegisterState> = _registerState

    // =========================
    // FORM DATA
    // =========================

    private val _fullName = MutableLiveData<String>("")
    private val _email = MutableLiveData<String>("")
    private val _password = MutableLiveData<String>("")
    private val _confirmPassword = MutableLiveData<String>("")
    private val _agreementChecked = MutableLiveData<Boolean>(false)

    val fullName: LiveData<String> = _fullName
    val email: LiveData<String> = _email
    val password: LiveData<String> = _password
    val confirmPassword: LiveData<String> = _confirmPassword
    val agreementChecked: LiveData<Boolean> = _agreementChecked

    // =========================
    // SETTERS
    // =========================

    fun setFullName(value: String) {
        _fullName.value = value
    }

    fun setEmail(value: String) {
        _email.value = value
    }

    fun setPassword(value: String) {
        _password.value = value
    }

    fun setConfirmPassword(value: String) {
        _confirmPassword.value = value
    }

    fun setAgreementChecked(checked: Boolean) {
        _agreementChecked.value = checked
    }

    // =========================
    // VALIDATION
    // =========================

    private fun isEmailValid(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }

    private fun isPasswordStrong(password: String): Boolean {
        return password.length >= 8
    }

    private fun validateForm(): String? {
        val name = _fullName.value.orEmpty()
        val email = _email.value.orEmpty()
        val pass = _password.value.orEmpty()
        val confirm = _confirmPassword.value.orEmpty()
        val agreed = _agreementChecked.value ?: false

        return when {
            name.isBlank() -> "Nama lengkap wajib diisi"
            !isEmailValid(email) -> "Email tidak valid"
            !isPasswordStrong(pass) -> "Password minimal 8 karakter"
            pass != confirm -> "Password tidak sama"
            !agreed -> "Kamu harus menyetujui syarat & ketentuan"
            else -> null
        }
    }

    // =========================
    // REGISTER PROCESS
    // =========================

    fun submitRegister() {
        val error = validateForm()
        if (error != null) {
            _registerState.value = RegisterState.Error(error)
            return
        }

        _registerState.value = RegisterState.Loading

        viewModelScope.launch {
            // Simulasi network delay
            delay(2000)

            // Simulasi sukses register
            _registerState.value = RegisterState.Success
        }
    }

    // =========================
    // RESET STATE
    // =========================

    fun resetState() {
        _registerState.value = RegisterState.Idle
    }
}
