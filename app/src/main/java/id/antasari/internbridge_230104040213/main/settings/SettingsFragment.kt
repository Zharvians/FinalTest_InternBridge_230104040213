package id.antasari.internbridge_230104040213.main.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentSettingBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SettingsFragment :
    BaseFragment<FragmentSettingBinding>() {

    private val viewModel: SettingsViewModel by viewModels {
        SettingViewModelFactory(requireContext())
    }

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSettingBinding =
        FragmentSettingBinding.inflate(inflater, container, false)

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        binding.switchDarkMode.setOnCheckedChangeListener { _, value ->
            viewModel.setDarkMode(value)
        }

        binding.switchNotification.setOnCheckedChangeListener { _, value ->
            viewModel.setNotification(value)
        }

        binding.switchAutoSync.setOnCheckedChangeListener { _, value ->
            viewModel.setAutoSync(value)
        }

        binding.btnReset.setOnClickListener {
            viewModel.resetSettings()
        }

        binding.btnLogout.setOnClickListener {
            viewModel.logout()
        }

        binding.switchAchievement.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setShowAchievement(isChecked)
        }
    }

    override fun setupObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.darkMode.collectLatest {
                binding.switchDarkMode.isChecked = it
                AppCompatDelegate.setDefaultNightMode(
                    if (it)
                        AppCompatDelegate.MODE_NIGHT_YES
                    else
                        AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.showAchievement.collectLatest {
                binding.switchAchievement.isChecked = it
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.notification.collectLatest {
                binding.switchNotification.isChecked = it
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.autoSync.collectLatest {
                binding.switchAutoSync.isChecked = it
            }
        }
    }
}
