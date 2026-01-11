package id.antasari.internbridge_230104040213.main.internship

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemInternshipBinding
import id.antasari.internbridge_230104040213.model.Internship
import java.text.SimpleDateFormat
import java.util.Locale

class InternshipAdapter(
    private val onClick: (Internship) -> Unit
) : ListAdapter<Internship, InternshipAdapter.ViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemInternshipBinding.inflate(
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
        private val binding: ItemInternshipBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Internship) {

            val progress = (item.applicantsCount.toFloat() / item.quota.toFloat() * 100).toInt()

            binding.tvCompany.text = item.companyName
            binding.tvPosition.text = item.title
            binding.tvStatus.text = item.status.name
            binding.tvQuota.text = "${item.applicantsCount} / ${item.quota}"

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<Internship>() {
        override fun areItemsTheSame(old: Internship, new: Internship) =
            old.id == new.id

        override fun areContentsTheSame(old: Internship, new: Internship) =
            old == new
    }
}
