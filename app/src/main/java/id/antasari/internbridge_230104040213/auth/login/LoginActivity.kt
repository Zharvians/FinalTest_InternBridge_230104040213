package id.antasari.internbridge_230104040213.auth.login

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.view.View
import androidx.activity.viewModels
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivityLoginBinding
import id.antasari.internbridge_230104040213.main.MainActivity
import android.widget.Toast
import id.antasari.internbridge_230104040213.auth.register.RegisterActivity
import id.antasari.internbridge_230104040213.auth.role.RoleSelectionActivity

class LoginActivity : BaseActivity<ActivityLoginBinding>() {

    private val viewModel: LoginViewModel by viewModels()

    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupUI()
        setupObservers()
        setupActions()
    }

    private fun setupUI() {
        binding.progressBar.visibility = View.GONE
    }

    private fun setupActions() {
        binding.btnLogin.setOnClickListener {
            attemptLogin()
        }

        binding.btnTogglePassword.setOnClickListener {
            togglePassword()
        }

        // 👉 Register
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Fitur lupa password belum tersedia", Toast.LENGTH_SHORT).show()
        }
    }


    private fun attemptLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        viewModel.login(email, password)
    }

    private fun togglePassword() {
        val isHidden = binding.etPassword.transformationMethod is PasswordTransformationMethod

        binding.etPassword.transformationMethod =
            if (isHidden) null else PasswordTransformationMethod.getInstance()

        binding.btnTogglePassword.text =
            if (isHidden) "Hide" else "Show"

        binding.etPassword.text?.let {
            binding.etPassword.setSelection(it.length)
        }
    }

    private fun setupObservers() {

        viewModel.emailError.observe(this) {
            binding.tilEmail.error = it
        }

        viewModel.passwordError.observe(this) {
            binding.tilPassword.error = it
        }

        viewModel.loginLoading.observe(this) { loading ->
            binding.progressBar.visibility =
                if (loading) View.VISIBLE else View.GONE
        }

        viewModel.loginError.observe(this) {
            binding.tvError.text = it
            binding.tvError.visibility =
                if (it != null) View.VISIBLE else View.GONE
        }

        viewModel.loginSuccess.observe(this) { success ->
            if (success) {
                navigateToMain()
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, RoleSelectionActivity::class.java))
        finish()
    }
}
