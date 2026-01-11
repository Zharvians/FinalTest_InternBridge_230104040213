package id.antasari.internbridge_230104040213.main.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.commit
import androidx.fragment.app.viewModels
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentProfileBinding
import id.antasari.internbridge_230104040213.main.settings.SettingsFragment
import id.antasari.internbridge_230104040213.main.profile.edit.EditProfileFragment
import id.antasari.internbridge_230104040213.main.auth.ChangePasswordFragment

class ProfileFragment : BaseFragment<FragmentProfileBinding>() {

    private val viewModel: ProfileViewModel by viewModels()

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentProfileBinding =
        FragmentProfileBinding.inflate(inflater, container, false)

    override fun setupView(view: View, savedInstanceState: Bundle?) {

        binding.btnEditProfile.setOnClickListener {
            parentFragmentManager.commit {
                replace(R.id.mainContainer, EditProfileFragment())
                addToBackStack(null)
            }
        }

        binding.btnSettings.setOnClickListener {
            parentFragmentManager.commit {
                replace(R.id.mainContainer, SettingsFragment())
                addToBackStack(null)
            }
        }

        binding.btnChangePassword.setOnClickListener {
            parentFragmentManager.commit {
                replace(R.id.mainContainer, ChangePasswordFragment())
                addToBackStack(null)
            }
        }

        binding.btnLogout.setOnClickListener {
            requireActivity().finish()
        }
    }

    override fun setupObservers() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->

            binding.tvName.text = state.name
            binding.tvEmail.text = state.email
            binding.tvRole.text = state.role

            binding.tvVerified.text =
                if (state.isVerified) "Verified" else "Not Verified"

            binding.tvUniversity.text = state.university
            binding.tvMajor.text = state.major
            binding.tvCompany.text = state.internshipCompany
            binding.tvInternshipStatus.text = state.internshipStatus

            binding.tvEvaluation.text =
                state.evaluationScore?.let {
                    "Evaluation Score: $it / 100"
                } ?: "Evaluation: Not Available"

            if (state.achievements.isNotEmpty()) {
                binding.tvAchievements.visibility = View.VISIBLE
                binding.tvAchievements.text =
                    state.achievements.joinToString(
                        separator = "\n• ",
                        prefix = "• "
                    )
            } else {
                binding.tvAchievements.visibility = View.GONE
            }

            binding.tvSkills.text =
                state.skills.joinToString(", ")
        }
    }
}
