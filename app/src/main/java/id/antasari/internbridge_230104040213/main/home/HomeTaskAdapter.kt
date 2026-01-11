package id.antasari.internbridge_230104040213.main.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemHomeTaskBinding

class HomeTaskAdapter :
    ListAdapter<HomeTask, HomeTaskAdapter.ViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHomeTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemHomeTaskBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: HomeTask) {
            binding.tvTitle.text = item.title
            binding.tvSubtitle.text = item.subtitle

            binding.ivStatus.setImageResource(
                if (item.isUrgent)
                    android.R.drawable.ic_dialog_alert
                else
                    android.R.drawable.checkbox_on_background
            )
        }
    }

    object Diff : DiffUtil.ItemCallback<HomeTask>() {
        override fun areItemsTheSame(old: HomeTask, new: HomeTask) = old.id == new.id
        override fun areContentsTheSame(old: HomeTask, new: HomeTask) = old == new
    }
}
