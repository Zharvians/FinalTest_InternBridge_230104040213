package id.antasari.internbridge_230104040213.reporting

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentDailyLogBinding

class DailyLogFragment :
    BaseFragment<FragmentDailyLogBinding>() {

    private val viewModel: ReportViewModel by viewModels()

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentDailyLogBinding {
        return FragmentDailyLogBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        setupRecycler()
        setupAction()
    }

    override fun setupObservers() {
        viewModel.dailyLogs.observe(viewLifecycleOwner) {
            println("Daily logs size: ${it.size}")
        }
    }

    private fun setupRecycler() {
        binding.rvDailyLog.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
        }
    }

    private fun setupAction() {
        binding.btnSubmitLog.setOnClickListener {
            val activity = binding.etActivity.text.toString()
            val note = binding.etNote.text.toString()

            if (activity.isNotEmpty()) {
                viewModel.addDailyLog(activity, note)
                binding.etActivity.text?.clear()
                binding.etNote.text?.clear()
            }
        }
    }
}
