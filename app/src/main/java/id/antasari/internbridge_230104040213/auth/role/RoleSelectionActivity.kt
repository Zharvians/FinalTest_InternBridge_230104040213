package id.antasari.internbridge_230104040213.auth.role

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import id.antasari.internbridge_230104040213.R
import android.widget.ImageView
import id.antasari.internbridge_230104040213.main.MainActivity
import id.antasari.internbridge_230104040213.admin.AdminDashboardActivity


/**
 * RoleSelectionActivity
 * ------------------------------------------------------------
 * Step AUTH setelah Register
 * User WAJIB memilih satu role sebelum lanjut
 *
 * Role tersedia:
 * - Student
 * - Industry Mentor
 * - Campus Admin
 *
 * NOTE:
 * - Belum disimpan ke Session / DataStore
 * - Hanya state lokal (akan dipindah ke CORE nanti)
 */
class RoleSelectionActivity : AppCompatActivity() {

    private lateinit var iconStudent: ImageView
    private lateinit var iconMentor: ImageView
    private lateinit var iconAdmin: ImageView


    private lateinit var roleStudent: LinearLayout
    private lateinit var roleMentor: LinearLayout
    private lateinit var roleAdmin: LinearLayout

    private lateinit var btnContinue: Button
    private lateinit var tvError: TextView

    private var selectedRole: UserRole? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_selection)

        bindViews()
        setupListeners()
        updateContinueState()
    }

    // =========================
    // VIEW BINDING
    // =========================

    private fun bindViews() {
        iconStudent = findViewById(R.id.iconStudent)
        iconMentor = findViewById(R.id.iconMentor)
        iconAdmin = findViewById(R.id.iconAdmin)

        roleStudent = findViewById(R.id.roleStudent)
        roleMentor = findViewById(R.id.roleMentor)
        roleAdmin = findViewById(R.id.roleAdmin)

        btnContinue = findViewById(R.id.btnContinueRole)
        tvError = findViewById(R.id.tvRoleError)

        tvError.visibility = View.GONE
    }

    // =========================
    // LISTENERS
    // =========================

    private fun setupListeners() {
        roleStudent.setOnClickListener {
            selectRole(UserRole.STUDENT)
        }

        roleMentor.setOnClickListener {
            selectRole(UserRole.MENTOR)
        }

        roleAdmin.setOnClickListener {
            selectRole(UserRole.ADMIN)
        }

        btnContinue.setOnClickListener {
            navigateToNext()
        }
    }

    // =========================
    // ROLE SELECTION LOGIC
    // =========================

    private fun selectRole(role: UserRole) {
        selectedRole = role
        tvError.visibility = View.GONE

        resetSelectionUI()

        when (role) {
            UserRole.STUDENT -> {
                highlight(roleStudent)
                iconStudent.visibility = View.VISIBLE
            }
            UserRole.MENTOR -> {
                highlight(roleMentor)
                iconMentor.visibility = View.VISIBLE
            }
            UserRole.ADMIN -> {
                highlight(roleAdmin)
                iconAdmin.visibility = View.VISIBLE
            }
        }

        updateContinueState()
    }


    private fun resetSelectionUI() {
        unHighlight(roleStudent)
        unHighlight(roleMentor)
        unHighlight(roleAdmin)

        iconStudent.visibility = View.GONE
        iconMentor.visibility = View.GONE
        iconAdmin.visibility = View.GONE
    }


    private fun highlight(view: LinearLayout) {
        view.setBackgroundResource(R.drawable.bg_role_selected)
    }

    private fun unHighlight(view: LinearLayout) {
        view.setBackgroundResource(R.drawable.bg_role_unselected)
    }

    private fun updateContinueState() {
        btnContinue.isEnabled = selectedRole != null
        btnContinue.alpha = if (btnContinue.isEnabled) 1f else 0.5f
    }

    // =========================
    // ERROR HANDLING
    // =========================

    private fun showError(message: String) {
        tvError.text = message
        tvError.visibility = View.VISIBLE
    }

    // =========================
    // NAVIGATION
    // =========================

    private fun navigateToNext() {
        when (selectedRole) {

            UserRole.STUDENT,
            UserRole.MENTOR -> {
                // Masuk ke MainActivity (HomeFragment + BottomNav)
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }

            UserRole.ADMIN -> {
                // Masuk ke halaman khusus admin
                val intent = Intent(this, AdminDashboardActivity::class.java)
                startActivity(intent)
            }

            null -> {
                showError("Silakan pilih role terlebih dahulu")
                return
            }
        }

        finish()
    }



    // =========================
    // ROLE ENUM
    // =========================

    enum class UserRole {
        STUDENT,
        MENTOR,
        ADMIN
    }

    companion object {
        const val EXTRA_SELECTED_ROLE = "extra_selected_role"
    }
}
