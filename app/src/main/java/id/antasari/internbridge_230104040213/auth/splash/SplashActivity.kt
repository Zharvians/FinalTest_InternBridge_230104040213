package id.antasari.internbridge_230104040213.auth.splash

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.core.animation.doOnEnd
import id.antasari.internbridge_230104040213.auth.onboarding.OnboardingActivity
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivitySplashBinding

class SplashActivity : BaseActivity<ActivitySplashBinding>() {

    override fun getViewBinding(): ActivitySplashBinding =
        ActivitySplashBinding.inflate(layoutInflater)

    private val splashDuration: Long = 2000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            // hide status bar
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.hide(android.view.WindowInsets.Type.statusBars())
            } else {
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
            }

            playIntroAnimation()
            navigateNext()

        } catch (e: Exception) {
            Log.e("SplashActivity", "Error in onCreate", e)
        }
    }

    private fun playIntroAnimation() {
        binding?.let { b ->

            // Logo fade in
            b.tvLogo?.let {
                ObjectAnimator.ofFloat(it, View.ALPHA, 0f, 1f).apply { duration = 1200; start() }
            }

            // Tagline slide up
            b.tvTagline?.let {
                ObjectAnimator.ofFloat(it, View.TRANSLATION_Y, 40f, 0f).apply {
                    duration = 1200
                    startDelay = 300
                    start()
                }
            }
        }
    }

    private fun navigateNext() {
        Handler(Looper.getMainLooper()).postDelayed({

            try {
                val intent = Intent(this, OnboardingActivity::class.java)
                startActivity(intent)
                finish()
            } catch (e: Exception) {
                Log.e("SplashActivity", "Navigation failed", e)
            }

        }, splashDuration)
    }
}
