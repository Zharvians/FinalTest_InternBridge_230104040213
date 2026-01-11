package id.antasari.internbridge_230104040213.evaluation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import id.antasari.internbridge_230104040213.model.Evaluation

class EvaluationViewModel : ViewModel() {

    private val _evaluations = MutableLiveData<List<Evaluation>>()
    val evaluations: LiveData<List<Evaluation>> = _evaluations

    private val _selectedEvaluation = MutableLiveData<Evaluation>()
    val selectedEvaluation: LiveData<Evaluation> = _selectedEvaluation

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    fun loadEvaluations() {
        _evaluations.value = listOf(
            Evaluation(
                id = "1",
                userId = "U001",
                evaluatorId = "E001",
                internshipId = "I001",
                scoreDiscipline = 85,
                scoreSkill = 88,
                scoreCommunication = 80,
                scoreAttitude = 90,
                note = "Good teamwork",
                finalScore = 85.75
            ),
            Evaluation(
                id = "2",
                userId = "U001",
                evaluatorId = "E001",
                internshipId = "I001",
                scoreDiscipline = 90,
                scoreSkill = 92,
                scoreCommunication = 85,
                scoreAttitude = 95,
                note = "Excellent performance",
                finalScore = 90.5
            )
        )
    }


    fun onEvaluationSelected(evaluation: Evaluation) {
        _selectedEvaluation.value = evaluation
    }
}
