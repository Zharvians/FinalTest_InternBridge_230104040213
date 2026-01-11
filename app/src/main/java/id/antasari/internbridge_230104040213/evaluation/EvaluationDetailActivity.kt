package id.antasari.internbridge_230104040213.evaluation

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivityEvaluationDetailBinding


class EvaluationDetailActivity :
    BaseActivity<ActivityEvaluationDetailBinding>() {

    private val viewModel: EvaluationViewModel by viewModels()

    override fun getViewBinding(): ActivityEvaluationDetailBinding {
        return ActivityEvaluationDetailBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.selectedEvaluation.observe(this) {
            binding.tvScore.text = it.finalScore.toString()
            binding.tvFeedback.text = it.note ?: "-"
        }
    }
}
