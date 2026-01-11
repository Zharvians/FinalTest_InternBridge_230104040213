package id.antasari.internbridge_230104040213.auth.register

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.auth.role.RoleSelectionActivity

/**
 * RegisterActivity
 * AUTH FLOW – REGISTER
 *
 * Tanggung jawab:
 * - Input data user
 * - Validasi form
 * - UI state (idle, error, loading)
 * - Navigasi ke RoleSelection
 *
 * NOTE:
 * - Belum terhubung API
 * - Belum simpan session
 * - Fokus AUTH UI & STATE
 */
class RegisterActivity : AppCompatActivity() {

    // region UI COMPONENTS
    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var cbAgreement: CheckBox

    private lateinit var btnRegister: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvError: TextView
    private lateinit var tvLoginRedirect: TextView
    // endregion

    // region STATE
    private var isFormValid: Boolean = false
    private var isLoading: Boolean = false
    // endregion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        bindViews()
        setupInputWatchers()
        setupClickActions()
        updateRegisterButton()
    }

    // region INITIALIZATION
    private fun bindViews() {
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        cbAgreement = findViewById(R.id.cbAgreement)

        btnRegister = findViewById(R.id.btnRegister)
        progressBar = findViewById(R.id.progressRegister)
        tvError = findViewById(R.id.tvError)
        tvLoginRedirect = findViewById(R.id.tvLoginRedirect)

        progressBar.visibility = View.GONE
        tvError.visibility = View.GONE
    }

    private fun setupInputWatchers() {
        etFullName.addTextChangedListener(formWatcher)
        etEmail.addTextChangedListener(formWatcher)
        etPassword.addTextChangedListener(formWatcher)
        etConfirmPassword.addTextChangedListener(formWatcher)
        cbAgreement.setOnCheckedChangeListener { _, _ -> updateRegisterButton() }
    }

    private fun setupClickActions() {
        btnRegister.setOnClickListener {
            hideKeyboard()
            submitRegistration()
        }

        tvLoginRedirect.setOnClickListener {
            finish()
        }
    }
    // endregion

    // region TEXT WATCHER
    private val formWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        override fun afterTextChanged(s: Editable?) {
            updateRegisterButton()
        }
    }
    // endregion

    // region VALIDATION
    private fun updateRegisterButton() {
        isFormValid = validateForm()
        btnRegister.isEnabled = isFormValid && !isLoading
        btnRegister.alpha = if (btnRegister.isEnabled) 1f else 0.5f
    }

    private fun validateForm(): Boolean {
        val nameValid = etFullName.text.toString().trim().length >= 3
        val emailValid = etEmail.text.toString().contains("@");
        val passwordValid = etPassword.text.toString().length >= 6
        val confirmValid = etPassword.text.toString() == etConfirmPassword.text.toString()
        val agreementChecked = cbAgreement.isChecked

        return nameValid && emailValid && passwordValid && confirmValid && agreementChecked
    }
    // endregion

    // region REGISTER FLOW
    private fun submitRegistration() {
        if (!isFormValid) return

        showLoading(true)
        tvError.visibility = View.GONE

        // SIMULASI REGISTER
        etEmail.postDelayed({
            showLoading(false)
            navigateToRoleSelection()
        }, 2200)
    }

    private fun showLoading(show: Boolean) {
        isLoading = show
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
        updateRegisterButton()
    }
    // endregion

    // region NAVIGATION
    private fun navigateToRoleSelection() {
        val intent = Intent(this, RoleSelectionActivity::class.java)
        startActivity(intent)
        finish()
    }
    // endregion

    // region UTILS
    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(window.decorView.windowToken, 0)
    }
    // endregion
}
