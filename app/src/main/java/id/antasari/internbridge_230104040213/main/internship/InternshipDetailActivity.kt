package id.antasari.internbridge_230104040213.main.internship

import android.os.Bundle
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivityInternshipDetailBinding
import id.antasari.internbridge_230104040213.model.Internship
import id.antasari.internbridge_230104040213.model.InternshipStatus
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class InternshipDetailActivity :
    BaseActivity<ActivityInternshipDetailBinding>() {

    override fun getViewBinding(): ActivityInternshipDetailBinding {
        return ActivityInternshipDetailBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupView()
    }

    private fun setupView() {
        // sementara dummy data (nanti ganti dari intent / api)
        val internship = Internship(
            id = "1",
            title = "Android Developer Intern",
            companyName = "PT Teknologi Nusantara",
            description = "Mengembangkan aplikasi Android menggunakan Kotlin dan MVVM.",
            location = "Jakarta",
            startDate = Date(),
            endDate = Date(),
            quota = 3,
            applicantsCount = 12,
            status = InternshipStatus.ONGOING
        )

        bindData(internship)
    }

    private fun bindData(data: Internship) {
        val formatter = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        binding.tvTitle.text = data.title
        binding.tvCompany.text = data.companyName
        binding.tvLocation.text = data.location
        binding.tvStatus.text = data.status.name
        binding.tvQuota.text = "${data.applicantsCount} / ${data.quota} Applicants"
        binding.tvDuration.text =
            "${formatter.format(data.startDate)} - ${formatter.format(data.endDate)}"
        binding.tvDescription.text = data.description
    }
}
