package id.antasari.internbridge_230104040213.evaluation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.core.utils.showToast
import id.antasari.internbridge_230104040213.databinding.FragmentEvaluationBinding


class EvaluationFragment :
    BaseFragment<FragmentEvaluationBinding>() {

    private val viewModel: EvaluationViewModel by viewModels()
    private lateinit var adapter: EvaluationAdapter

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentEvaluationBinding {
        return FragmentEvaluationBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        adapter = EvaluationAdapter {
            viewModel.onEvaluationSelected(it)
        }

        binding.rvEvaluation.layoutManager =
            LinearLayoutManager(requireContext())
        binding.rvEvaluation.adapter = adapter

        viewModel.loadEvaluations()
    }

    override fun setupObservers() {
        viewModel.evaluations.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) {
            it?.let { msg -> requireContext().showToast(msg) }
        }
    }
}
