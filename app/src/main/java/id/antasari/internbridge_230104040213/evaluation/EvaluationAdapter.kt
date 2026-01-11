package id.antasari.internbridge_230104040213.evaluation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.internbridge_230104040213.databinding.ItemEvaluationBinding
import id.antasari.internbridge_230104040213.model.Evaluation

class EvaluationAdapter(
    private val onClick: (Evaluation) -> Unit
) : ListAdapter<Evaluation, EvaluationAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemEvaluationBinding.inflate(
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
        private val binding: ItemEvaluationBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Evaluation) {
            binding.tvTitle.text = "Final Score"
            binding.tvScore.text = item.finalScore.toString()
            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Evaluation>() {
            override fun areItemsTheSame(
                oldItem: Evaluation,
                newItem: Evaluation
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: Evaluation,
                newItem: Evaluation
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}
