package id.antasari.internbridge_230104040213.main.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import id.antasari.internbridge_230104040213.core.database.UserEntity

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableLiveData(ProfileUiState())
    val uiState: LiveData<ProfileUiState> = _uiState

    private val _action = MutableLiveData<ProfileAction>()
    val action: LiveData<ProfileAction> = _action

    init {
        loadProfile()
    }

    private fun loadProfile() {
        val dummyUser = UserEntity(
            id = 1,
            email = "Zharvian@internbridge.id",
            role = "STUDENT",
            isVerified = true
        )

        _uiState.value = ProfileMapper.fromEntity(dummyUser)
    }

    fun onEditProfile() {
        _action.value = ProfileAction.EditProfile
    }

    fun onOpenSettings() {
        _action.value = ProfileAction.OpenSettings
    }

    fun onChangePassword() {
        _action.value = ProfileAction.ChangePassword
    }

    fun onLogout() {
        _action.value = ProfileAction.Logout
    }
}
