package id.antasari.internbridge_230104040213.main.home

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemHomeMenuBinding

class HomeMenuAdapter(
    private val onClick: (HomeMenu) -> Unit
) : ListAdapter<HomeMenu, HomeMenuAdapter.ViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHomeMenuBinding.inflate(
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
        private val binding: ItemHomeMenuBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: HomeMenu) {
            binding.tvTitle.text = item.title
            binding.tvDescription.text = item.description
            binding.ivIcon.setImageResource(item.iconRes)

            val gradient = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(item.gradientStart, item.gradientEnd)
            )
            gradient.cornerRadius = 32f
            binding.root.background = gradient

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<HomeMenu>() {
        override fun areItemsTheSame(old: HomeMenu, new: HomeMenu) = old.id == new.id
        override fun areContentsTheSame(old: HomeMenu, new: HomeMenu) = old == new
    }
}
