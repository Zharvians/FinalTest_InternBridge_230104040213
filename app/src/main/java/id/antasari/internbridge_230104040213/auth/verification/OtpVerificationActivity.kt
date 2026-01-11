package id.antasari.internbridge_230104040213.auth.verification

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import id.antasari.internbridge_230104040213.databinding.ActivityOtpVerificationBinding

class OtpVerificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOtpVerificationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityOtpVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupView()
        setupAction()
    }

    private fun setupView() {
        // contoh: fokus ke input OTP
        binding.etOtp.requestFocus()
        showKeyboard(binding.etOtp)
    }

    private fun setupAction() {
        binding.btnVerify.setOnClickListener {
            hideKeyboard()

            val otp = binding.etOtp.text.toString()
            if (otp.length < 4) {
                showToast("Kode OTP tidak valid")
                return@setOnClickListener
            }

            // TODO: panggil API / ViewModel verifikasi OTP
            showToast("Verifikasi OTP...")
        }
    }

    // =========================
    // HELPER
    // =========================

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
    }

    private fun showKeyboard(view: View) {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT)
    }
}
