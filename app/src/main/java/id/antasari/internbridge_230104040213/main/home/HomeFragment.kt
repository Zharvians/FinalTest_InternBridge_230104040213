package id.antasari.internbridge_230104040213.main.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentHomeBinding

class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    private val viewModel: HomeViewModel by viewModels()
    private lateinit var menuAdapter: HomeMenuAdapter
    private lateinit var taskAdapter: HomeTaskAdapter

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding {
        return FragmentHomeBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {

        menuAdapter = HomeMenuAdapter {
            viewModel.onMenuClicked(it)
        }

        taskAdapter = HomeTaskAdapter()

        binding.rvQuickAction.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = menuAdapter
        }

        binding.rvTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }

        binding.tvUsername.text = "Muhammad Ade Ramadhani"
        binding.progressInternship.progress = 92
        binding.tvProgressPercent.text = "92%"
        binding.tvRemaining.text = "127 days remaining"

        viewModel.loadHomeData()
    }

    override fun setupObservers() {
        viewModel.menus.observe(viewLifecycleOwner) {
            menuAdapter.submitList(it)
        }

        viewModel.tasks.observe(viewLifecycleOwner) {
            taskAdapter.submitList(it)
        }
    }
}
