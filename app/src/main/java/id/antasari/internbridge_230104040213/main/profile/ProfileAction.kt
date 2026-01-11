package id.antasari.internbridge_230104040213.main.profile

sealed class ProfileAction {
    object EditProfile : ProfileAction()
    object ChangePassword : ProfileAction()
    object OpenSettings : ProfileAction()
    object Logout : ProfileAction()
}
