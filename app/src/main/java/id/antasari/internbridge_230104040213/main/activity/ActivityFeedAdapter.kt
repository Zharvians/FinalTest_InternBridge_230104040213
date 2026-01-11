package id.antasari.internbridge_230104040213.main.activity

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemFeedBinding

class ActivityFeedAdapter :
    ListAdapter<ActivityFeed, ActivityFeedAdapter.FeedViewHolder>(FeedDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeedViewHolder {
        val binding = ItemFeedBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FeedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FeedViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FeedViewHolder(private val binding: ItemFeedBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(feed: ActivityFeed) {
            binding.tvAuthor.text = feed.author
            binding.tvRole.text = feed.role
            binding.tvContent.text = feed.content
            binding.tvTime.text = feed.time
            binding.tvLikes.text = feed.likes.toString()
            binding.tvComments.text = feed.comments.toString()
            binding.tvAvatar.text = feed.avatarText
        }
    }

    class FeedDiffCallback : DiffUtil.ItemCallback<ActivityFeed>() {
        override fun areItemsTheSame(oldItem: ActivityFeed, newItem: ActivityFeed): Boolean {
            return oldItem.author == newItem.author && oldItem.time == newItem.time
        }

        override fun areContentsTheSame(oldItem: ActivityFeed, newItem: ActivityFeed): Boolean {
            return oldItem == newItem
        }
    }
}
