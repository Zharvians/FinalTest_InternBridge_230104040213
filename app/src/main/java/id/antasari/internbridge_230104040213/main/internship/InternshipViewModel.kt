package id.antasari.internbridge_230104040213.main.internship

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import id.antasari.internbridge_230104040213.core.base.BaseViewModel
import id.antasari.internbridge_230104040213.model.Internship
import id.antasari.internbridge_230104040213.model.InternshipStatus
import java.util.Date

class InternshipViewModel : BaseViewModel() {

    private val _internships = MutableLiveData<List<Internship>>()
    val internships: LiveData<List<Internship>> = _internships

    fun loadInternships() {
        _internships.value = dummyAllInternships()
    }

    fun loadMyInternships() {
        _internships.value = dummyAllInternships()
            .filter { it.status == InternshipStatus.ONGOING }
    }

    fun onInternshipSelected(item: Internship) {
        // nanti navigate ke detail
    }

    private fun dummyAllInternships(): List<Internship> {
        return listOf(
            Internship("1","Software Engineering Intern","TechCorp","", "San Francisco", Date(), Date(), 35, 24, InternshipStatus.ONGOING),
            Internship("2","UI/UX Design Intern","DesignHub","", "Remote", Date(), Date(), 20, 10, InternshipStatus.OPEN),
            Internship("3","Data Science Intern","DataInsights","", "New York", Date(), Date(), 10, 3, InternshipStatus.OPEN),
        )
    }
}

