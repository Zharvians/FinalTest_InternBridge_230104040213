package id.antasari.internbridge_230104040213.reporting

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentWeeklyReportBinding

class WeeklyReportFragment :
    BaseFragment<FragmentWeeklyReportBinding>() {

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentWeeklyReportBinding {
        return FragmentWeeklyReportBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        setupAction()
    }

    override fun setupObservers() {
        // no-op
    }

    private fun setupAction() {
        binding.btnSubmitWeekly.setOnClickListener {
            val summary = binding.etSummary.text.toString()
            val obstacle = binding.etObstacle.text.toString()
            val solution = binding.etSolution.text.toString()

            if (summary.isNotBlank()) {
                println("Weekly Report Submitted")
            }
        }
    }
}
