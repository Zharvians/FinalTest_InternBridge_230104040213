package id.antasari.internbridge_230104040213.core.base

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * BaseViewModel
 * -------------------------------------------------
 * Semua ViewModel WAJIB extend class ini
 * - Handle loading state global
 * - Handle error state global
 * - Handle coroutine job lifecycle
 * - Siap dipakai MVVM + Clean Architecture
 */
abstract class BaseViewModel : ViewModel() {

    // ===== Loading State =====
    protected val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    // ===== Error State =====
    protected val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    // ===== Success State (Optional Global Event) =====
    protected val _successMessage = MutableLiveData<String?>()
    val successMessage: LiveData<String?> get() = _successMessage

    // ===== Active Job Reference =====
    private var currentJob: Job? = null

    // ===== Coroutine Exception Handler =====
    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        throwable.printStackTrace()
        _isLoading.postValue(false)
        _errorMessage.postValue(throwable.message ?: "Unknown error occurred")
    }

    /**
     * Launch coroutine safely with loading & error handler
     */
    protected fun launchWithLoading(block: suspend () -> Unit) {
        _isLoading.postValue(true)
        currentJob = viewModelScope.launch(exceptionHandler) {
            try {
                block()
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    /**
     * Launch coroutine without loading indicator
     */
    protected fun launch(block: suspend () -> Unit) {
        currentJob = viewModelScope.launch(exceptionHandler) {
            block()
        }
    }

    /**
     * Clear error after shown
     */
    fun clearError() {
        _errorMessage.value = null
    }

    /**
     * Clear success after shown
     */
    fun clearSuccess() {
        _successMessage.value = null
    }

    /**
     * Cancel running job manually if needed
     */
    protected fun cancelJob() {
        currentJob?.cancel()
        currentJob = null
    }

    /**
     * Called when ViewModel destroyed
     */
    override fun onCleared() {
        super.onCleared()
        cancelJob()
    }
}
