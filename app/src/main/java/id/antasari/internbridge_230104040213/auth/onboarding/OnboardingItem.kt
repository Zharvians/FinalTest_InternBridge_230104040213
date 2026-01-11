package id.antasari.internbridge_230104040213.auth.onboarding

/**
 * =====================================================
 * OnboardingItem
 * -----------------------------------------------------
 * Data model untuk setiap slide onboarding
 *
 * Digunakan oleh:
 * - OnboardingAdapter
 * - ViewPager2
 *
 * Simpel, immutable, scalable
 * =====================================================
 */
data class OnboardingItem(
    val title: String,
    val description: String,
    val illustrationRes: Int
)
