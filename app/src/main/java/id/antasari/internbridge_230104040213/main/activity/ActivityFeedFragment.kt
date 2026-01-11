package id.antasari.internbridge_230104040213.main.activity

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.databinding.FragmentActivityFeedBinding

class ActivityFeedFragment : Fragment() {

    private var _binding: FragmentActivityFeedBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ActivityViewModel by viewModels()
    private lateinit var adapter: ActivityFeedAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentActivityFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ActivityFeedAdapter()
        binding.rvFeed.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFeed.adapter = adapter

        viewModel.feeds.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        viewModel.loadFeeds()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
