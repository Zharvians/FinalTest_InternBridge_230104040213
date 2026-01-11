package id.antasari.internbridge_230104040213.main.message.detail

import android.os.Bundle
import android.view.*
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.databinding.FragmentChatDetailBinding

class ChatDetailFragment : Fragment() {

    private var _binding: FragmentChatDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChatDetailViewModel by viewModels()
    private lateinit var adapter: MessageAdapter
    private lateinit var roomId: String

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChatDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        roomId = arguments?.getString("roomId") ?: "default_room"

        adapter = MessageAdapter(mutableListOf())

        binding.rvMessages.apply {
            layoutManager = LinearLayoutManager(requireContext()).apply {
                stackFromEnd = true
            }
            adapter = this@ChatDetailFragment.adapter
            itemAnimator?.changeDuration = 150
        }

        viewModel.loadMessages(roomId)

        viewModel.messages.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.rvMessages.post {
                binding.rvMessages.scrollToPosition(it.size - 1)
            }
        }

        binding.btnSend.isEnabled = false

        binding.etMessage.addTextChangedListener {
            binding.btnSend.isEnabled = !it.isNullOrBlank()
        }

        binding.btnSend.setOnClickListener {
            viewModel.sendMessage(roomId, binding.etMessage.text.toString())
            binding.etMessage.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
