package id.antasari.internbridge_230104040213.main.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentChangePasswordBinding

class ChangePasswordFragment : BaseFragment<FragmentChangePasswordBinding>() {

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentChangePasswordBinding {
        return FragmentChangePasswordBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {

        binding.btnChangePassword.setOnClickListener {
            showToast("Password changed")
            parentFragmentManager.popBackStack()
        }
    }

    override fun setupObservers() {}
}
