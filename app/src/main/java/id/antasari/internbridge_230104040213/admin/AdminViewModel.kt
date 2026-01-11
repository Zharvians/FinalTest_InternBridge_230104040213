package id.antasari.internbridge_230104040213.admin

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import id.antasari.internbridge_230104040213.model.UserRole

import id.antasari.internbridge_230104040213.model.User

class AdminViewModel : ViewModel() {

    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users

    private val _selectedUser = MutableLiveData<User>()
    val selectedUser: LiveData<User> = _selectedUser

    fun loadUsers() {
        _users.value = listOf(
            User(
                id = "1",
                name = "Admin User",
                email = "admin@internbridge.id",
                role = UserRole.ADMIN
            ),
            User(
                id = "2",
                name = "Student A",
                email = "student@campus.id",
                role = UserRole.STUDENT
            ),
            User(
                id = "3",
                name = "Mentor B",
                email = "mentor@company.id",
                role = UserRole.INDUSTRY
            )
        )
    }

    fun selectUser(user: User) {
        _selectedUser.value = user
    }
}
