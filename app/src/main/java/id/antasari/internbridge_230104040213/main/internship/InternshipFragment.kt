package id.antasari.internbridge_230104040213.main.internship

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentInternshipBinding

class InternshipFragment :
    BaseFragment<FragmentInternshipBinding>() {

    private val viewModel: InternshipViewModel by viewModels()
    private lateinit var adapter: InternshipAdapter

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentInternshipBinding {
        return FragmentInternshipBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {

        adapter = InternshipAdapter {
            viewModel.onInternshipSelected(it)
        }

        binding.rvInternships.layoutManager = LinearLayoutManager(requireContext())
        binding.rvInternships.adapter = adapter

        // Tab logic
        binding.tabLayout.addOnTabSelectedListener(object: TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                if (tab.position == 0) {
                    viewModel.loadInternships()     // Browse
                } else {
                    viewModel.loadMyInternships()   // My Internship
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        viewModel.loadInternships()
    }


    override fun setupObservers() {
        viewModel.internships.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }
    }
}
