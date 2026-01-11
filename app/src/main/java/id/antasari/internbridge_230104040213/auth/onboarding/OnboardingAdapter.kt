package id.antasari.internbridge_230104040213.auth.onboarding

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemOnboardingBinding

/**
 * =====================================================
 * OnboardingAdapter
 * -----------------------------------------------------
 * Adapter ViewPager2 untuk onboarding
 *
 * Prinsip:
 * - Satu slide = satu pesan
 * - Tidak overload visual
 * - Fokus ke value
 *
 * Adapter ini sengaja verbose
 * agar:
 * - mudah dibaca
 * - mudah dikembangkan
 * =====================================================
 */
class OnboardingAdapter(
    private val items: List<OnboardingItem>
) : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    /**
     * =================================================
     * ViewHolder
     * =================================================
     */
    inner class OnboardingViewHolder(
        private val binding: ItemOnboardingBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /**
         * Bind data ke UI
         */
        fun bind(item: OnboardingItem) {
            binding.apply {
                tvTitle.text = item.title
                tvDescription.text = item.description
                ivIllustration.setImageResource(item.illustrationRes)
            }
        }
    }

    /**
     * =================================================
     * Adapter lifecycle
     * =================================================
     */

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnboardingViewHolder {

        val binding = ItemOnboardingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return OnboardingViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: OnboardingViewHolder,
        position: Int
    ) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
