package id.antasari.internbridge_230104040213.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.core.base.BaseFragment
import id.antasari.internbridge_230104040213.databinding.FragmentUserManagementBinding

class UserManagementFragment :
    BaseFragment<FragmentUserManagementBinding>() {

    private val viewModel: AdminViewModel by viewModels()
    private lateinit var adapter: UserManagementAdapter

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserManagementBinding {
        return FragmentUserManagementBinding.inflate(inflater, container, false)
    }

    override fun setupView(view: View, savedInstanceState: Bundle?) {
        setupRecyclerView()
        viewModel.loadUsers()
    }

    override fun setupObservers() {
        viewModel.users.observe(viewLifecycleOwner) { users ->
            adapter.submitList(users)
        }
    }

    private fun setupRecyclerView() {
        adapter = UserManagementAdapter { user ->
            viewModel.selectUser(user)
        }
        binding.rvUsers.layoutManager = LinearLayoutManager(requireContext())
        binding.rvUsers.adapter = adapter
    }
}
