package id.antasari.internbridge_230104040213.core.utils

import android.util.Patterns

object ValidationUtils {

    fun isEmailValid(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isPasswordStrong(password: String): Boolean {
        if (password.length < 8) return false
        val hasUpper = password.any { it.isUpperCase() }
        val hasLower = password.any { it.isLowerCase() }
        val hasDigit = password.any { it.isDigit() }
        return hasUpper && hasLower && hasDigit
    }

    fun isNameValid(name: String): Boolean {
        return name.trim().length >= 3
    }
}
