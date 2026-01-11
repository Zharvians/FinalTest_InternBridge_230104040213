package id.antasari.internbridge_230104040213.analytics

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.core.utils.gone
import id.antasari.internbridge_230104040213.core.utils.visible
import id.antasari.internbridge_230104040213.databinding.FragmentAnalyticsBinding

class AnalyticsFragment :
    BaseFragment<FragmentAnalyticsBinding>() {

    private val viewModel: AnalyticsViewModel by viewModels()

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentAnalyticsBinding {
        return FragmentAnalyticsBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        viewModel.loadAnalytics()
    }

    override fun setupObservers() {
        viewModel.loading.observe(viewLifecycleOwner) {
            if (it) binding.progressAnalytics.visible()
            else binding.progressAnalytics.gone()
        }

        viewModel.performanceScore.observe(viewLifecycleOwner) {
            binding.tvPerformanceScore.text = "Performance Score: $it%"
        }

        viewModel.attendance.observe(viewLifecycleOwner) {
            binding.tvAttendance.text = "Attendance: $it%"
        }

        viewModel.trend.observe(viewLifecycleOwner) {
            binding.tvTrend.text = "Trend: $it"
        }
    }
}
