package id.antasari.internbridge_230104040213.main.message.list

import android.os.Bundle
import android.view.*
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.databinding.FragmentChatBinding

class ChatFragment : Fragment() {

    private lateinit var binding: FragmentChatBinding
    private val viewModel: ChatViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val adapter = ChatAdapter {
            val bundle = Bundle().apply {
                putString("roomId", it.roomId)
            }
            findNavController().navigate(
                R.id.action_chat_to_chatDetail,
                bundle
            )
        }


        binding.rvChat.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChat.adapter = adapter

        viewModel.chats.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.emptyState.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.etSearch.addTextChangedListener {
            viewModel.search(it.toString())
        }

        binding.btnFilterName.setOnClickListener { viewModel.sortByName() }
        binding.btnFilterDate.setOnClickListener { viewModel.sortByDate() }
    }
}
