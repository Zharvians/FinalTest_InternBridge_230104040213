package id.antasari.internbridge_230104040213.auth.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.viewpager2.widget.ViewPager2
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.auth.login.LoginActivity
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivityOnboardingBinding

/**
 * =====================================================
 * OnboardingActivity
 * -----------------------------------------------------
 * Tujuan utama:
 * - Educate user
 * - Set expectation
 * - Build trust
 *
 * Filosofi desain:
 * - 1 slide = 1 value
 * - Tidak banyak teks
 * - Fokus ke alur
 *
 * Activity ini dibuat PANJANG & JELAS
 * agar mudah dikembangkan & di-maintain
 * =====================================================
 */
class OnboardingActivity :
    BaseActivity<ActivityOnboardingBinding>() {

    override fun getViewBinding(): ActivityOnboardingBinding {
        return ActivityOnboardingBinding.inflate(layoutInflater)
    }

    /**
     * -------------------------------------------------
     * Properties
     * -------------------------------------------------
     */

    private lateinit var onboardingAdapter: OnboardingAdapter
    private lateinit var onboardingItems: List<OnboardingItem>

    private var currentIndex: Int = 0

    /**
     * -------------------------------------------------
     * Lifecycle
     * -------------------------------------------------
     */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupData()
        setupViewPager()
        setupIndicators()
        setupActions()
    }

    /**
     * -------------------------------------------------
     * Setup Section
     * -------------------------------------------------
     */

    /**
     * Data onboarding
     * Konten sengaja informatif & profesional
     */
    private fun setupData() {
        onboardingItems = listOf(
            OnboardingItem(
                title = "Internship Management Made Simple",
                description = "Manage daily logs, weekly reports, and evaluations in one integrated platform.",
                illustrationRes = R.drawable.ic_onboarding_01
            ),
            OnboardingItem(
                title = "Campus & Industry Connected",
                description = "Bridge communication between students, mentors, and campus administrators.",
                illustrationRes = R.drawable.ic_onboarding_02
            ),
            OnboardingItem(
                title = "Transparent Evaluation System",
                description = "Skill-based assessment with clear rubrics and structured feedback.",
                illustrationRes = R.drawable.ic_onboarding_03
            ),
            OnboardingItem(
                title = "Build Your Professional Portfolio",
                description = "Automatically generate reports, certificates, and professional CVs.",
                illustrationRes = R.drawable.ic_onboarding_04
            )
        )
    }

    /**
     * Setup ViewPager
     */
    private fun setupViewPager() {
        onboardingAdapter = OnboardingAdapter(onboardingItems)

        binding.viewPager.apply {
            adapter = onboardingAdapter
            orientation = ViewPager2.ORIENTATION_HORIZONTAL
            registerOnPageChangeCallback(pageChangeCallback)
        }
    }

    /**
     * Setup indikator awal
     */
    private fun setupIndicators() {
        updateIndicators(0)
    }

    /**
     * Setup button actions
     */
    private fun setupActions() {
        binding.btnNext.setOnClickListener {
            if (currentIndex < onboardingItems.lastIndex) {
                binding.viewPager.currentItem = currentIndex + 1
            } else {
                navigateToLogin()
            }
        }

        binding.btnSkip.setOnClickListener {
            navigateToLogin()
        }
    }

    /**
     * -------------------------------------------------
     * ViewPager Callback
     * -------------------------------------------------
     */

    private val pageChangeCallback =
        object : ViewPager2.OnPageChangeCallback() {

            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                currentIndex = position
                updateIndicators(position)
                updateButtonState(position)
            }
        }

    /**
     * -------------------------------------------------
     * UI Helpers
     * -------------------------------------------------
     */

    /**
     * Update indikator dots
     */
    private fun updateIndicators(position: Int) {
        val indicators = arrayOf(
            binding.dot1,
            binding.dot2,
            binding.dot3,
            binding.dot4
        )

        indicators.forEachIndexed { index, view ->
            view.alpha = if (index == position) 1f else 0.3f
        }
    }

    /**
     * Update state tombol
     */
    private fun updateButtonState(position: Int) {
        if (position == onboardingItems.lastIndex) {
            binding.btnNext.text = "Get Started"
            binding.btnSkip.visibility = View.INVISIBLE
        } else {
            binding.btnNext.text = "Next"
            binding.btnSkip.visibility = View.VISIBLE
        }
    }

    /**
     * -------------------------------------------------
     * Navigation
     * -------------------------------------------------
     */

    private fun navigateToLogin() {
        startActivity(
            Intent(this, LoginActivity::class.java)
        )
        finish()
    }

    /**
     * -------------------------------------------------
     * Cleanup
     * -------------------------------------------------
     */

    override fun onDestroy() {
        binding.viewPager.unregisterOnPageChangeCallback(
            pageChangeCallback
        )
        super.onDestroy()
    }
}
