package id.antasari.internbridge_230104040213.admin

import android.os.Bundle
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.internbridge_230104040213.core.base.BaseActivity
import id.antasari.internbridge_230104040213.databinding.ActivityAdminDashboardBinding

class AdminDashboardActivity :
    BaseActivity<ActivityAdminDashboardBinding>() {

    private val viewModel: AdminViewModel by viewModels()
    private lateinit var adapter: UserManagementAdapter

    override fun getViewBinding(): ActivityAdminDashboardBinding {
        return ActivityAdminDashboardBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupRecyclerView()
        observeViewModel()
        viewModel.loadUsers()
    }

    private fun setupRecyclerView() {
        adapter = UserManagementAdapter { user ->
            viewModel.selectUser(user)
        }

        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.users.observe(this) { users ->
            adapter.submitList(users)
        }
    }
}
