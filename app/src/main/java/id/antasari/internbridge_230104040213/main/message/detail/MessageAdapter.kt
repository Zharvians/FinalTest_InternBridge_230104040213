package id.antasari.internbridge_230104040213.main.message.detail

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.model.Message

class MessageAdapter(
    private val items: MutableList<Message>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int {
        return if (items[position].isMine)
            MessageBubbleType.ME
        else
            MessageBubbleType.OTHER
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val layout = if (viewType == MessageBubbleType.ME)
            R.layout.item_message_me
        else
            R.layout.item_message_other

        val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as MessageViewHolder).bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newList: List<Message>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }

    class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        fun bind(message: Message) {
            tvMessage.text = message.content
        }
    }
}
