package id.antasari.internbridge_230104040213.main.message.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemChatBinding
import id.antasari.internbridge_230104040213.model.ChatRoom
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatAdapter(
    private val onClick: (ChatRoom) -> Unit
) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    private val data = mutableListOf<ChatRoom>()

    fun submitList(list: List<ChatRoom>) {
        data.clear()
        data.addAll(list)
        notifyDataSetChanged()
    }

    inner class ChatViewHolder(
        private val binding: ItemChatBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ChatRoom) {
            binding.tvName.text = item.name
            binding.tvLastMessage.text = item.lastMessage

            val sdf = SimpleDateFormat("dd MMM", Locale.getDefault())
            binding.tvTime.text = sdf.format(Date(item.lastTime))

            binding.imgAvatar.setImageResource(item.avatarRes)

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        return ChatViewHolder(
            ItemChatBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(data[position])
    }

    override fun getItemCount(): Int = data.size
}
