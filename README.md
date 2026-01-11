### 🌉 InternBridge: Manajemen Magang dan Penilaian Industri Terintegrasi Kampus

Manajemen Magang dan Penilaian Industri Terintegrasi Kampus
Final Test – Android Application - Mobile Programming
Aplikasi Android berbasis Android Studio yang dirancang untuk membantu pengelolaan magang mahasiswa, pemilihan role pengguna, profil, serta monitoring dan penilaian industri secara terintegrasi.

---

##  👨‍🏫 Dosen Pembimbing
[![GitHub - Muhayat Lab](https://img.shields.io/badge/GitHub-Muhayat--Lab-181717?logo=github&style=for-the-badge)](https://github.com/muhayat-lab)

##  👨‍💻 Developer
[![GitHub - Zharvian](https://img.shields.io/badge/GitHub-Zharvians-007ACC?logo=github&style=for-the-badge)](https://github.com/Zharvians)

**Nama:** Muhammad Ade Ramadhani  
**NPM:** 230104040213  
**Kelas:** TI23A  

---

## 🧠 Deskripsi Proyek

InternBridge adalah aplikasi Android yang dibangun menggunakan Android Studio untuk mendukung proses magang mahasiswa dari sisi aplikasi mobile.

Aplikasi ini berfokus pada:

- Alur awal login dan pemilihan role
- Pembuatan dan pengelolaan profil pengguna
- Tampilan dashboard (homepage) sesuai role
- Integrasi data pendukung dari API eksternal

Arsitektur aplikasi yang rapi dan mudah dikembangkan

---

## ✨ Fitur Utama

- ✨ Fitur Utama
- 🔐 Login & First-Time Role Selection
- 👤 Manajemen Profil Pengguna
- 🏠 Homepage Dinamis Berdasarkan Role
- 🌐 Konsumsi REST API (Networking)
- ⚠️ Error Handling Terpusat
- 🧩 Struktur Project Android yang Modular
- 📱 UI Responsif (Material Design)

---

## 🛠 Teknologi yang Digunakan
```bash
• Android Studio
• Kotlin
• XML Layout
• REST API
• Retrofit / Volley
• ViewModel (MVVM)
• Material Design
```
---
## 🚀 Cara Menjalankan Proyek
```bash
1. Buka Android Studio
2. Pilih Open Project
3. Arahkan ke folder InternBridge
4. Tunggu proses Gradle Sync
5. Jalankan aplikasi menggunakan:
    - Emulator Android, atau
    - Perangkat fisik (USB Debugging aktif)
```
---
## 🔐 Alur Aplikasi
```bash
Splash Screen
   ↓
Login
   ↓
Pemilihan Role (pertama kali login)
   ↓
Pembuatan Profil
   ↓
Homepage (sesuai role)

```
---

## 📂 Struktur Folder

```bash

C:\USERS\ASUS\ANDROIDSTUDIOPROJECTS\INTERNBRIDGE_2301040402133\APP
│   .gitignore
│   build.gradle.kts
│   proguard-rules.pro
│   README
│
├───build
│   ├───generated
│   │   ├───ap_generated_sources
│   │   │   └───debug
│   │   │       └───out
│   │   ├───data_binding_base_class_source_out
│   │   │   └───debug
│   │   │       └───out
│   │   │           └───id
│   │   │               └───antasari
│   │   │                   └───internbridge_230104040213
│   │   │                       └───databinding
│   │   │                               ActivityAdminDashboardBinding.java
│   │   │                               ActivityAuthContainerBinding.java
│   │   │                               ActivityEvaluationDetailBinding.java
│   │   │                               ActivityInternshipDetailBinding.java
│   │   │                               ActivityLoginBinding.java
│   │   │                               ActivityMainBinding.java
│   │   │                               ActivityOnboardingBinding.java
│   │   │                               ActivityOtpBinding.java
│   │   │                               ActivityOtpVerificationBinding.java
│   │   │                               ActivityRegisterBinding.java
│   │   │                               ActivityRoleSelectionBinding.java
│   │   │                               ActivitySplashBinding.java
│   │   │                               FragmentActivityFeedBinding.java
│   │   │                               FragmentAnalyticsBinding.java
│   │   │                               FragmentChangePasswordBinding.java
│   │   │                               FragmentChatBinding.java
│   │   │                               FragmentChatDetailBinding.java
│   │   │                               FragmentDailyLogBinding.java
│   │   │                               FragmentEditProfileBinding.java
│   │   │                               FragmentEvaluationBinding.java
│   │   │                               FragmentHomeBinding.java
│   │   │                               FragmentInternshipBinding.java
│   │   │                               FragmentProfileBinding.java
│   │   │                               FragmentSettingBinding.java
│   │   │                               FragmentUserManagementBinding.java
│   │   │                               FragmentWeeklyReportBinding.java
│   │   │                               ItemChatBinding.java
│   │   │                               ItemEvaluationBinding.java
│   │   │                               ItemFeedBinding.java
│   │   │                               ItemHomeMenuBinding.java
│   │   │                               ItemHomeTaskBinding.java
│   │   │                               ItemInternshipBinding.java
│   │   │                               ItemMessageMeBinding.java
│   │   │                               ItemMessageOtherBinding.java
│   │   │                               ItemOnboardingBinding.java
│   │   │                               ItemUserBinding.java
│   │   │
│   │   ├───hilt
│   │   │   ├───component_sources
│   │   │   │   └───debug
│   │   │   │       └───id
│   │   │   │           └───antasari
│   │   │   │               └───internbridge_230104040213
│   │   │   │                       DaggerInternBridgeApp_HiltComponents_SingletonC.java
│   │   │   │                       Hilt_InternBridgeApp.java
│   │   │   │                       InternBridgeApp_HiltComponents.java
│   │   │   │
│   │   │   └───component_trees
│   │   │       └───debug
│   │   │           ├───dagger
│   │   │           │   └───hilt
│   │   │           │       └───internal
│   │   │           │           └───processedrootsentinel
│   │   │           │               └───codegen
│   │   │           │                       _id_antasari_internbridge_230104040213_InternBridgeApp.java
│   │   │           │
│   │   │           └───id
│   │   │               └───antasari
│   │   │                   └───internbridge_230104040213
│   │   │                           InternBridgeApp_ComponentTreeDeps.java
│   │   │
│   │   ├───res
│   │   │   ├───pngs
│   │   │   │   └───debug
│   │   │   └───resValues
│   │   │       └───debug
│   │   └───source
│   │       ├───kapt
│   │       │   └───debug
│   │       │       ├───dagger
│   │       │       │   └───hilt
│   │       │       │       └───internal
│   │       │       │           └───aggregatedroot
│   │       │       │               └───codegen
│   │       │       │                       _id_antasari_internbridge_230104040213_InternBridgeApp.java
│   │       │       │
│   │       │       ├───hilt_aggregated_deps
│   │       │       │       _id_antasari_internbridge_230104040213_core_di_DatabaseModule.java
│   │       │       │       _id_antasari_internbridge_230104040213_InternBridgeApp_GeneratedInjector.java
│   │       │       │
│   │       │       └───id
│   │       │           └───antasari
│   │       │               └───internbridge_230104040213
│   │       │                   │   InternBridgeApp_GeneratedInjector.java
│   │       │                   │
│   │       │                   └───core
│   │       │                       ├───database
│   │       │                       │       AppDatabase_Impl.java
│   │       │                       │       EvaluationDao_Impl.java
│   │       │                       │       InternshipDao_Impl.java
│   │       │                       │       MessageDao_Impl.java
│   │       │                       │       ReportDao_Impl.java
│   │       │                       │       UserDao_Impl.java
│   │       │                       │
│   │       │                       └───di
│   │       │                               DatabaseModule_ProvideDatabaseFactory.java
│   │       │
│   │       └───kaptKotlin
│   │           └───debug
│   ├───intermediates
│   │   ├───aar_metadata_check
│   │   │   └───debug
│   │   ├───annotation_processor_list
│   │   │   └───debug
│   │   │           annotationProcessors.json
│   │   │
│   │   ├───apk
│   │   │   └───debug
│   │   │           app-debug.apk
│   │   │           output-metadata.json
│   │   │
│   │   ├───apk_ide_redirect_file
│   │   │   └───debug
│   │   │           redirect.txt
│   │   │
│   │   ├───app_metadata
│   │   │   └───debug
│   │   │           app-metadata.properties
│   │   │
│   │   ├───assets
│   │   │   └───debug
│   │   ├───classes
│   │   │   └───debug
│   │   │       └───transformDebugClassesWithAsm
│   │   │           ├───dirs
│   │   │           │   ├───dagger
│   │   │           │   │   └───hilt
│   │   │           │   │       └───internal
│   │   │           │   │           ├───aggregatedroot
│   │   │           │   │           │   └───codegen
│   │   │           │   │           │           _id_antasari_internbridge_230104040213_InternBridgeApp.class
│   │   │           │   │           │
│   │   │           │   │           └───processedrootsentinel
│   │   │           │   │               └───codegen
│   │   │           │   │                       _id_antasari_internbridge_230104040213_InternBridgeApp.class
│   │   │           │   │
│   │   │           │   ├───hilt_aggregated_deps
│   │   │           │   │       _id_antasari_internbridge_230104040213_core_di_DatabaseModule.class
│   │   │           │   │       _id_antasari_internbridge_230104040213_InternBridgeApp_GeneratedInjector.class
│   │   │           │   │
│   │   │           │   ├───id
│   │   │           │   │   └───antasari
│   │   │           │   │       └───internbridge_230104040213
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$Builder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$SingletonCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCBuilder.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCImpl.class
│   │   │           │   │           │   DaggerInternBridgeApp_HiltComponents_SingletonC.class
│   │   │           │   │           │   Hilt_InternBridgeApp$1.class
│   │   │           │   │           │   Hilt_InternBridgeApp.class
│   │   │           │   │           │   InternBridgeApp.class
│   │   │           │   │           │   InternBridgeApp_ComponentTreeDeps.class
│   │   │           │   │           │   InternBridgeApp_GeneratedInjector.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityRetainedC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityRetainedC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ActivityRetainedCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$FragmentC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$FragmentC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$FragmentCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ServiceC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ServiceC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ServiceCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$SingletonC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewModelC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewModelC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewModelCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewWithFragmentC$Builder.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewWithFragmentC.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents$ViewWithFragmentCBuilderModule.class
│   │   │           │   │           │   InternBridgeApp_HiltComponents.class
│   │   │           │   │           │   MainActivity.class
│   │   │           │   │           │
│   │   │           │   │           ├───admin
│   │   │           │   │           │       AdminDashboardActivity$observeViewModel$1.class
│   │   │           │   │           │       AdminDashboardActivity$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │       AdminDashboardActivity$setupRecyclerView$1.class
│   │   │           │   │           │       AdminDashboardActivity$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │       AdminDashboardActivity$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │       AdminDashboardActivity$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │       AdminDashboardActivity.class
│   │   │           │   │           │       AdminViewModel.class
│   │   │           │   │           │       UserManagementAdapter$Companion$DIFF_CALLBACK$1.class
│   │   │           │   │           │       UserManagementAdapter$Companion.class
│   │   │           │   │           │       UserManagementAdapter$ViewHolder.class
│   │   │           │   │           │       UserManagementAdapter.class
│   │   │           │   │           │       UserManagementFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │       UserManagementFragment$setupObservers$1.class
│   │   │           │   │           │       UserManagementFragment$setupRecyclerView$1.class
│   │   │           │   │           │       UserManagementFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │       UserManagementFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │       UserManagementFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │       UserManagementFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │       UserManagementFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │       UserManagementFragment.class
│   │   │           │   │           │
│   │   │           │   │           ├───analytics
│   │   │           │   │           │       AnalyticsFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │       AnalyticsFragment$setupObservers$1.class
│   │   │           │   │           │       AnalyticsFragment$setupObservers$2.class
│   │   │           │   │           │       AnalyticsFragment$setupObservers$3.class
│   │   │           │   │           │       AnalyticsFragment$setupObservers$4.class
│   │   │           │   │           │       AnalyticsFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │       AnalyticsFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │       AnalyticsFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │       AnalyticsFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │       AnalyticsFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │       AnalyticsFragment.class
│   │   │           │   │           │       AnalyticsViewModel.class
│   │   │           │   │           │
│   │   │           │   │           ├───auth
│   │   │           │   │           │   ├───login
│   │   │           │   │           │   │       LoginActivity$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │       LoginActivity$setupObservers$1.class
│   │   │           │   │           │   │       LoginActivity$setupObservers$2.class
│   │   │           │   │           │   │       LoginActivity$setupObservers$3.class
│   │   │           │   │           │   │       LoginActivity$setupObservers$4.class
│   │   │           │   │           │   │       LoginActivity$setupObservers$5.class
│   │   │           │   │           │   │       LoginActivity$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │       LoginActivity$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │       LoginActivity$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │       LoginActivity.class
│   │   │           │   │           │   │       LoginViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───onboarding
│   │   │           │   │           │   │       OnboardingActivity$pageChangeCallback$1.class
│   │   │           │   │           │   │       OnboardingActivity.class
│   │   │           │   │           │   │       OnboardingAdapter$OnboardingViewHolder.class
│   │   │           │   │           │   │       OnboardingAdapter.class
│   │   │           │   │           │   │       OnboardingItem.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───register
│   │   │           │   │           │   │       RegisterActivity$formWatcher$1.class
│   │   │           │   │           │   │       RegisterActivity.class
│   │   │           │   │           │   │       RegisterViewModel$RegisterState$Error.class
│   │   │           │   │           │   │       RegisterViewModel$RegisterState$Idle.class
│   │   │           │   │           │   │       RegisterViewModel$RegisterState$Loading.class
│   │   │           │   │           │   │       RegisterViewModel$RegisterState$Success.class
│   │   │           │   │           │   │       RegisterViewModel$RegisterState.class
│   │   │           │   │           │   │       RegisterViewModel$submitRegister$1.class
│   │   │           │   │           │   │       RegisterViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───role
│   │   │           │   │           │   │       RoleSelectionActivity$Companion.class
│   │   │           │   │           │   │       RoleSelectionActivity$UserRole.class
│   │   │           │   │           │   │       RoleSelectionActivity$WhenMappings.class
│   │   │           │   │           │   │       RoleSelectionActivity.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───splash
│   │   │           │   │           │   │       SplashActivity.class
│   │   │           │   │           │   │       SplashNavigation$ToAdminDashboard.class
│   │   │           │   │           │   │       SplashNavigation$ToIndustryHome.class
│   │   │           │   │           │   │       SplashNavigation$ToLecturerHome.class
│   │   │           │   │           │   │       SplashNavigation$ToLogin.class
│   │   │           │   │           │   │       SplashNavigation$ToStudentHome.class
│   │   │           │   │           │   │       SplashNavigation.class
│   │   │           │   │           │   │       SplashViewModel$forceLogout$1.class
│   │   │           │   │           │   │       SplashViewModel$routeUser$1.class
│   │   │           │   │           │   │       SplashViewModel$start$1.class
│   │   │           │   │           │   │       SplashViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   └───verification
│   │   │           │   │           │           OtpVerificationActivity.class
│   │   │           │   │           │
│   │   │           │   │           ├───core
│   │   │           │   │           │   ├───base
│   │   │           │   │           │   │       BaseActivity.class
│   │   │           │   │           │   │       BaseFragment.class
│   │   │           │   │           │   │       BaseViewModel$launch$1.class
│   │   │           │   │           │   │       BaseViewModel$launchWithLoading$1.class
│   │   │           │   │           │   │       BaseViewModel$special$$inlined$CoroutineExceptionHandler$1.class
│   │   │           │   │           │   │       BaseViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───database
│   │   │           │   │           │   │       AppDatabase$Companion.class
│   │   │           │   │           │   │       AppDatabase.class
│   │   │           │   │           │   │       AppDatabase_Impl$1.class
│   │   │           │   │           │   │       AppDatabase_Impl.class
│   │   │           │   │           │   │       Converters.class
│   │   │           │   │           │   │       DatabaseConverters.class
│   │   │           │   │           │   │       EvaluationDao.class
│   │   │           │   │           │   │       EvaluationDao_Impl$1.class
│   │   │           │   │           │   │       EvaluationDao_Impl$2.class
│   │   │           │   │           │   │       EvaluationDao_Impl$3.class
│   │   │           │   │           │   │       EvaluationDao_Impl$4.class
│   │   │           │   │           │   │       EvaluationDao_Impl.class
│   │   │           │   │           │   │       EvaluationEntity.class
│   │   │           │   │           │   │       InternshipDao.class
│   │   │           │   │           │   │       InternshipDao_Impl$1.class
│   │   │           │   │           │   │       InternshipDao_Impl$2.class
│   │   │           │   │           │   │       InternshipDao_Impl$3.class
│   │   │           │   │           │   │       InternshipDao_Impl$4.class
│   │   │           │   │           │   │       InternshipDao_Impl.class
│   │   │           │   │           │   │       InternshipEntity.class
│   │   │           │   │           │   │       MessageDao.class
│   │   │           │   │           │   │       MessageDao_Impl$1.class
│   │   │           │   │           │   │       MessageDao_Impl$2.class
│   │   │           │   │           │   │       MessageDao_Impl$3.class
│   │   │           │   │           │   │       MessageDao_Impl$4.class
│   │   │           │   │           │   │       MessageDao_Impl.class
│   │   │           │   │           │   │       MessageEntity.class
│   │   │           │   │           │   │       ReportDao.class
│   │   │           │   │           │   │       ReportDao_Impl$1.class
│   │   │           │   │           │   │       ReportDao_Impl$2.class
│   │   │           │   │           │   │       ReportDao_Impl$3.class
│   │   │           │   │           │   │       ReportDao_Impl$4.class
│   │   │           │   │           │   │       ReportDao_Impl.class
│   │   │           │   │           │   │       ReportEntity.class
│   │   │           │   │           │   │       UserDao.class
│   │   │           │   │           │   │       UserDao_Impl$1.class
│   │   │           │   │           │   │       UserDao_Impl$2.class
│   │   │           │   │           │   │       UserDao_Impl$3.class
│   │   │           │   │           │   │       UserDao_Impl.class
│   │   │           │   │           │   │       UserEntity.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───di
│   │   │           │   │           │   │       AppModule.class
│   │   │           │   │           │   │       DatabaseModule.class
│   │   │           │   │           │   │       DatabaseModule_ProvideDatabaseFactory.class
│   │   │           │   │           │   │       NetworkModule.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───network
│   │   │           │   │           │   │       ApiClient$okHttpClient$2.class
│   │   │           │   │           │   │       ApiClient$retrofit$2.class
│   │   │           │   │           │   │       ApiClient.class
│   │   │           │   │           │   │       ApiResponse$Companion.class
│   │   │           │   │           │   │       ApiResponse$Empty.class
│   │   │           │   │           │   │       ApiResponse$Error.class
│   │   │           │   │           │   │       ApiResponse$Loading.class
│   │   │           │   │           │   │       ApiResponse$Success.class
│   │   │           │   │           │   │       ApiResponse.class
│   │   │           │   │           │   │       ApiService.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───security
│   │   │           │   │           │   │       AuthInterceptor.class
│   │   │           │   │           │   │       EncryptionHelper.class
│   │   │           │   │           │   │       SecureDataStore$clearAll$2.class
│   │   │           │   │           │   │       SecureDataStore$Companion.class
│   │   │           │   │           │   │       SecureDataStore$debugAll$2.class
│   │   │           │   │           │   │       SecureDataStore$getBoolean$2.class
│   │   │           │   │           │   │       SecureDataStore$getInt$2.class
│   │   │           │   │           │   │       SecureDataStore$getString$2.class
│   │   │           │   │           │   │       SecureDataStore$putBoolean$2.class
│   │   │           │   │           │   │       SecureDataStore$putInt$2.class
│   │   │           │   │           │   │       SecureDataStore$putString$2.class
│   │   │           │   │           │   │       SecureDataStore$remove$2.class
│   │   │           │   │           │   │       SecureDataStore.class
│   │   │           │   │           │   │       SessionManager$Companion.class
│   │   │           │   │           │   │       SessionManager.class
│   │   │           │   │           │   │
│   │   │           │   │           │   └───utils
│   │   │           │   │           │           Constants.class
│   │   │           │   │           │           DateUtils.class
│   │   │           │   │           │           ExtensionsKt.class
│   │   │           │   │           │           ToastExtKt.class
│   │   │           │   │           │           ValidationUtils.class
│   │   │           │   │           │
│   │   │           │   │           ├───databinding
│   │   │           │   │           │       ActivityAdminDashboardBinding.class
│   │   │           │   │           │       ActivityAuthContainerBinding.class
│   │   │           │   │           │       ActivityEvaluationDetailBinding.class
│   │   │           │   │           │       ActivityInternshipDetailBinding.class
│   │   │           │   │           │       ActivityLoginBinding.class
│   │   │           │   │           │       ActivityMainBinding.class
│   │   │           │   │           │       ActivityOnboardingBinding.class
│   │   │           │   │           │       ActivityOtpBinding.class
│   │   │           │   │           │       ActivityOtpVerificationBinding.class
│   │   │           │   │           │       ActivityRegisterBinding.class
│   │   │           │   │           │       ActivityRoleSelectionBinding.class
│   │   │           │   │           │       ActivitySplashBinding.class
│   │   │           │   │           │       FragmentActivityFeedBinding.class
│   │   │           │   │           │       FragmentAnalyticsBinding.class
│   │   │           │   │           │       FragmentChangePasswordBinding.class
│   │   │           │   │           │       FragmentChatBinding.class
│   │   │           │   │           │       FragmentChatDetailBinding.class
│   │   │           │   │           │       FragmentDailyLogBinding.class
│   │   │           │   │           │       FragmentEditProfileBinding.class
│   │   │           │   │           │       FragmentEvaluationBinding.class
│   │   │           │   │           │       FragmentHomeBinding.class
│   │   │           │   │           │       FragmentInternshipBinding.class
│   │   │           │   │           │       FragmentProfileBinding.class
│   │   │           │   │           │       FragmentSettingBinding.class
│   │   │           │   │           │       FragmentUserManagementBinding.class
│   │   │           │   │           │       FragmentWeeklyReportBinding.class
│   │   │           │   │           │       ItemChatBinding.class
│   │   │           │   │           │       ItemEvaluationBinding.class
│   │   │           │   │           │       ItemFeedBinding.class
│   │   │           │   │           │       ItemHomeMenuBinding.class
│   │   │           │   │           │       ItemHomeTaskBinding.class
│   │   │           │   │           │       ItemInternshipBinding.class
│   │   │           │   │           │       ItemMessageMeBinding.class
│   │   │           │   │           │       ItemMessageOtherBinding.class
│   │   │           │   │           │       ItemOnboardingBinding.class
│   │   │           │   │           │       ItemUserBinding.class
│   │   │           │   │           │
│   │   │           │   │           ├───evaluation
│   │   │           │   │           │       EvaluationAdapter$Companion$DiffCallback$1.class
│   │   │           │   │           │       EvaluationAdapter$Companion.class
│   │   │           │   │           │       EvaluationAdapter$ViewHolder.class
│   │   │           │   │           │       EvaluationAdapter.class
│   │   │           │   │           │       EvaluationDetailActivity$onCreate$1.class
│   │   │           │   │           │       EvaluationDetailActivity$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │       EvaluationDetailActivity.class
│   │   │           │   │           │       EvaluationFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │       EvaluationFragment$setupObservers$1.class
│   │   │           │   │           │       EvaluationFragment$setupObservers$2.class
│   │   │           │   │           │       EvaluationFragment$setupView$1.class
│   │   │           │   │           │       EvaluationFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │       EvaluationFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │       EvaluationFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │       EvaluationFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │       EvaluationFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │       EvaluationFragment.class
│   │   │           │   │           │       EvaluationViewModel.class
│   │   │           │   │           │
│   │   │           │   │           ├───main
│   │   │           │   │           │   │   MainActivity$setupBackHandler$1.class
│   │   │           │   │           │   │   MainActivity.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───activity
│   │   │           │   │           │   │       ActivityFeed.class
│   │   │           │   │           │   │       ActivityFeedAdapter$FeedDiffCallback.class
│   │   │           │   │           │   │       ActivityFeedAdapter$FeedViewHolder.class
│   │   │           │   │           │   │       ActivityFeedAdapter.class
│   │   │           │   │           │   │       ActivityFeedFragment$onViewCreated$1.class
│   │   │           │   │           │   │       ActivityFeedFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │       ActivityFeedFragment.class
│   │   │           │   │           │   │       ActivityViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───auth
│   │   │           │   │           │   │       ChangePasswordFragment.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───home
│   │   │           │   │           │   │       HomeFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │       HomeFragment$setupObservers$1.class
│   │   │           │   │           │   │       HomeFragment$setupObservers$2.class
│   │   │           │   │           │   │       HomeFragment$setupView$1.class
│   │   │           │   │           │   │       HomeFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │       HomeFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │       HomeFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │       HomeFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │       HomeFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │       HomeFragment.class
│   │   │           │   │           │   │       HomeMenu.class
│   │   │           │   │           │   │       HomeMenuAdapter$Diff.class
│   │   │           │   │           │   │       HomeMenuAdapter$ViewHolder.class
│   │   │           │   │           │   │       HomeMenuAdapter.class
│   │   │           │   │           │   │       HomeTask.class
│   │   │           │   │           │   │       HomeTaskAdapter$Diff.class
│   │   │           │   │           │   │       HomeTaskAdapter$ViewHolder.class
│   │   │           │   │           │   │       HomeTaskAdapter.class
│   │   │           │   │           │   │       HomeViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───internship
│   │   │           │   │           │   │       InternshipAdapter$Diff.class
│   │   │           │   │           │   │       InternshipAdapter$ViewHolder.class
│   │   │           │   │           │   │       InternshipAdapter.class
│   │   │           │   │           │   │       InternshipDetailActivity.class
│   │   │           │   │           │   │       InternshipFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │       InternshipFragment$setupObservers$1.class
│   │   │           │   │           │   │       InternshipFragment$setupView$1.class
│   │   │           │   │           │   │       InternshipFragment$setupView$2.class
│   │   │           │   │           │   │       InternshipFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │       InternshipFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │       InternshipFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │       InternshipFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │       InternshipFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │       InternshipFragment.class
│   │   │           │   │           │   │       InternshipViewModel.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───message
│   │   │           │   │           │   │   ├───detail
│   │   │           │   │           │   │   │       ChatDetailFragment$onViewCreated$2.class
│   │   │           │   │           │   │   │       ChatDetailFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │   │       ChatDetailFragment.class
│   │   │           │   │           │   │   │       ChatDetailViewModel.class
│   │   │           │   │           │   │   │       MessageAdapter$MessageViewHolder.class
│   │   │           │   │           │   │   │       MessageAdapter.class
│   │   │           │   │           │   │   │       MessageBubbleType.class
│   │   │           │   │           │   │   │
│   │   │           │   │           │   │   ├───list
│   │   │           │   │           │   │   │       ChatAdapter$ChatViewHolder.class
│   │   │           │   │           │   │   │       ChatAdapter.class
│   │   │           │   │           │   │   │       ChatFragment$onViewCreated$1.class
│   │   │           │   │           │   │   │       ChatFragment$onViewCreated$adapter$1.class
│   │   │           │   │           │   │   │       ChatFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │   │       ChatFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │   │       ChatFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │   │       ChatFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │   │       ChatFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │   │       ChatFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │   │       ChatFragment.class
│   │   │           │   │           │   │   │       ChatViewModel$sortByDate$$inlined$sortedByDescending$1.class
│   │   │           │   │           │   │   │       ChatViewModel$sortByName$$inlined$sortedBy$1.class
│   │   │           │   │           │   │   │       ChatViewModel.class
│   │   │           │   │           │   │   │
│   │   │           │   │           │   │   ├───repository
│   │   │           │   │           │   │   │       ChatRepository.class
│   │   │           │   │           │   │   │
│   │   │           │   │           │   │   └───ui
│   │   │           │   │           │   │           ChatUiState.class
│   │   │           │   │           │   │
│   │   │           │   │           │   ├───profile
│   │   │           │   │           │   │   │   ProfileAction$ChangePassword.class
│   │   │           │   │           │   │   │   ProfileAction$EditProfile.class
│   │   │           │   │           │   │   │   ProfileAction$Logout.class
│   │   │           │   │           │   │   │   ProfileAction$OpenSettings.class
│   │   │           │   │           │   │   │   ProfileAction.class
│   │   │           │   │           │   │   │   ProfileFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │           │   │   │   ProfileFragment$setupObservers$1.class
│   │   │           │   │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │   │   │   ProfileFragment.class
│   │   │           │   │           │   │   │   ProfileMapper.class
│   │   │           │   │           │   │   │   ProfileUiState.class
│   │   │           │   │           │   │   │   ProfileViewModel.class
│   │   │           │   │           │   │   │
│   │   │           │   │           │   │   └───edit
│   │   │           │   │           │   │           EditProfileFragment.class
│   │   │           │   │           │   │
│   │   │           │   │           │   └───settings
│   │   │           │   │           │           SettingPreferences$Companion.class
│   │   │           │   │           │           SettingPreferences$reset$2.class
│   │   │           │   │           │           SettingPreferences$setAutoSync$2.class
│   │   │           │   │           │           SettingPreferences$setDarkMode$2.class
│   │   │           │   │           │           SettingPreferences$setNotification$2.class
│   │   │           │   │           │           SettingPreferences$setShowAchievement$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$1$2$1.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$1$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$1.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$2$2$1.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$2$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$3$2$1.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$3$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$3.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$4$2$1.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$4$2.class
│   │   │           │   │           │           SettingPreferences$special$$inlined$map$4.class
│   │   │           │   │           │           SettingPreferences.class
│   │   │           │   │           │           SettingPreferencesKt.class
│   │   │           │   │           │           SettingsFragment$setupObservers$1$1.class
│   │   │           │   │           │           SettingsFragment$setupObservers$1.class
│   │   │           │   │           │           SettingsFragment$setupObservers$2$1.class
│   │   │           │   │           │           SettingsFragment$setupObservers$2.class
│   │   │           │   │           │           SettingsFragment$setupObservers$3$1.class
│   │   │           │   │           │           SettingsFragment$setupObservers$3.class
│   │   │           │   │           │           SettingsFragment$setupObservers$4$1.class
│   │   │           │   │           │           SettingsFragment$setupObservers$4.class
│   │   │           │   │           │           SettingsFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │           │           SettingsFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │           │           SettingsFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │           │           SettingsFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │           │           SettingsFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │           │           SettingsFragment$viewModel$2.class
│   │   │           │   │           │           SettingsFragment.class
│   │   │           │   │           │           SettingsViewModel$resetSettings$1.class
│   │   │           │   │           │           SettingsViewModel$setAutoSync$1.class
│   │   │           │   │           │           SettingsViewModel$setDarkMode$1.class
│   │   │           │   │           │           SettingsViewModel$setNotification$1.class
│   │   │           │   │           │           SettingsViewModel$setShowAchievement$1.class
│   │   │           │   │           │           SettingsViewModel.class
│   │   │           │   │           │           SettingViewModelFactory.class
│   │   │           │   │           │
│   │   │           │   │           ├───model
│   │   │           │   │           │       ChatRoom.class
│   │   │           │   │           │       ChatUser.class
│   │   │           │   │           │       Evaluation.class
│   │   │           │   │           │       Internship.class
│   │   │           │   │           │       InternshipStatus.class
│   │   │           │   │           │       Message.class
│   │   │           │   │           │       Report.class
│   │   │           │   │           │       ReportStatus.class
│   │   │           │   │           │       ReportType.class
│   │   │           │   │           │       User.class
│   │   │           │   │           │       UserRole.class
│   │   │           │   │           │
│   │   │           │   │           └───reporting
│   │   │           │   │                   DailyLog.class
│   │   │           │   │                   DailyLogFragment$sam$androidx_lifecycle_Observer$0.class
│   │   │           │   │                   DailyLogFragment$setupObservers$1.class
│   │   │           │   │                   DailyLogFragment$special$$inlined$viewModels$default$1.class
│   │   │           │   │                   DailyLogFragment$special$$inlined$viewModels$default$2.class
│   │   │           │   │                   DailyLogFragment$special$$inlined$viewModels$default$3.class
│   │   │           │   │                   DailyLogFragment$special$$inlined$viewModels$default$4.class
│   │   │           │   │                   DailyLogFragment$special$$inlined$viewModels$default$5.class
│   │   │           │   │                   DailyLogFragment.class
│   │   │           │   │                   ReportViewModel.class
│   │   │           │   │                   WeeklyReportFragment.class
│   │   │           │   │
│   │   │           │   └───META-INF
│   │   │           │           app_debug.kotlin_module
│   │   │           │
│   │   │           └───jars
│   │   │                   0.jar
│   │   │
│   │   ├───compatible_screen_manifest
│   │   │   └───debug
│   │   │           output-metadata.json
│   │   │
│   │   ├───compile_and_runtime_not_namespaced_r_class_jar
│   │   │   └───debug
│   │   │           R.jar
│   │   │
│   │   ├───compressed_assets
│   │   │   └───debug
│   │   │       └───out
│   │   ├───data_binding_base_class_log_artifact
│   │   │   └───debug
│   │   │       └───out
│   │   │               id.antasari.internbridge_230104040213-binding_classes.json
│   │   │
│   │   ├───data_binding_dependency_artifacts
│   │   │   └───debug
│   │   ├───data_binding_layout_info_type_merge
│   │   │   └───debug
│   │   │       └───out
│   │   │               activity_admin_dashboard-layout.xml
│   │   │               activity_auth_container-layout.xml
│   │   │               activity_evaluation_detail-layout.xml
│   │   │               activity_internship_detail-layout.xml
│   │   │               activity_login-layout.xml
│   │   │               activity_main-layout.xml
│   │   │               activity_onboarding-layout.xml
│   │   │               activity_otp-layout.xml
│   │   │               activity_otp_verification-layout.xml
│   │   │               activity_register-layout.xml
│   │   │               activity_role_selection-layout.xml
│   │   │               activity_splash-layout.xml
│   │   │               fragment_activity_feed-layout.xml
│   │   │               fragment_analytics-layout.xml
│   │   │               fragment_change_password-layout.xml
│   │   │               fragment_chat-layout.xml
│   │   │               fragment_chat_detail-layout.xml
│   │   │               fragment_daily_log-layout.xml
│   │   │               fragment_edit_profile-layout.xml
│   │   │               fragment_evaluation-layout.xml
│   │   │               fragment_home-layout.xml
│   │   │               fragment_internship-layout.xml
│   │   │               fragment_profile-layout.xml
│   │   │               fragment_setting-layout.xml
│   │   │               fragment_user_management-layout.xml
│   │   │               fragment_weekly_report-layout.xml
│   │   │               item_chat-layout.xml
│   │   │               item_evaluation-layout.xml
│   │   │               item_feed-layout.xml
│   │   │               item_home_menu-layout.xml
│   │   │               item_home_task-layout.xml
│   │   │               item_internship-layout.xml
│   │   │               item_message_me-layout.xml
│   │   │               item_message_other-layout.xml
│   │   │               item_onboarding-layout.xml
│   │   │               item_user-layout.xml
│   │   │
│   │   ├───data_binding_layout_info_type_package
│   │   │   └───debug
│   │   │       └───out
│   │   │               activity_admin_dashboard-layout.xml
│   │   │               activity_auth_container-layout.xml
│   │   │               activity_evaluation_detail-layout.xml
│   │   │               activity_internship_detail-layout.xml
│   │   │               activity_login-layout.xml
│   │   │               activity_main-layout.xml
│   │   │               activity_onboarding-layout.xml
│   │   │               activity_otp-layout.xml
│   │   │               activity_otp_verification-layout.xml
│   │   │               activity_register-layout.xml
│   │   │               activity_role_selection-layout.xml
│   │   │               activity_splash-layout.xml
│   │   │               fragment_activity_feed-layout.xml
│   │   │               fragment_analytics-layout.xml
│   │   │               fragment_change_password-layout.xml
│   │   │               fragment_chat-layout.xml
│   │   │               fragment_chat_detail-layout.xml
│   │   │               fragment_daily_log-layout.xml
│   │   │               fragment_edit_profile-layout.xml
│   │   │               fragment_evaluation-layout.xml
│   │   │               fragment_home-layout.xml
│   │   │               fragment_internship-layout.xml
│   │   │               fragment_profile-layout.xml
│   │   │               fragment_setting-layout.xml
│   │   │               fragment_user_management-layout.xml
│   │   │               fragment_weekly_report-layout.xml
│   │   │               item_chat-layout.xml
│   │   │               item_evaluation-layout.xml
│   │   │               item_feed-layout.xml
│   │   │               item_home_menu-layout.xml
│   │   │               item_home_task-layout.xml
│   │   │               item_internship-layout.xml
│   │   │               item_message_me-layout.xml
│   │   │               item_message_other-layout.xml
│   │   │               item_onboarding-layout.xml
│   │   │               item_user-layout.xml
│   │   │
│   │   ├───desugar_graph
│   │   │   └───debug
│   │   │       └───out
│   │   │           ├───currentProject
│   │   │           │   ├───dirs_bucket_0
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───dirs_bucket_1
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───dirs_bucket_2
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───dirs_bucket_3
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───jar_dd89a12d9be09e720d92465d69b8f2e539cef23116ef5e469a77eb4fad2fd890_bucket_0
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───jar_dd89a12d9be09e720d92465d69b8f2e539cef23116ef5e469a77eb4fad2fd890_bucket_1
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   ├───jar_dd89a12d9be09e720d92465d69b8f2e539cef23116ef5e469a77eb4fad2fd890_bucket_2
│   │   │           │   │       graph.bin
│   │   │           │   │
│   │   │           │   └───jar_dd89a12d9be09e720d92465d69b8f2e539cef23116ef5e469a77eb4fad2fd890_bucket_3
│   │   │           │           graph.bin
│   │   │           │
│   │   │           ├───externalLibs
│   │   │           ├───mixedScopes
│   │   │           └───otherProjects
│   │   ├───dex
│   │   │   └───debug
│   │   │       ├───mergeExtDexDebug
│   │   │       │       classes.dex
│   │   │       │       classes2.dex
│   │   │       │
│   │   │       ├───mergeLibDexDebug
│   │   │       │   ├───0
│   │   │       │   ├───1
│   │   │       │   ├───10
│   │   │       │   ├───11
│   │   │       │   ├───12
│   │   │       │   ├───13
│   │   │       │   ├───14
│   │   │       │   ├───15
│   │   │       │   ├───2
│   │   │       │   ├───3
│   │   │       │   ├───4
│   │   │       │   ├───5
│   │   │       │   ├───6
│   │   │       │   ├───7
│   │   │       │   ├───8
│   │   │       │   └───9
│   │   │       └───mergeProjectDexDebug
│   │   │           ├───0
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───1
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───10
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───11
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───12
│   │   │           ├───13
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───14
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───15
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───2
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───3
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───4
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───5
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───6
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───7
│   │   │           │       classes.dex
│   │   │           │
│   │   │           ├───8
│   │   │           │       classes.dex
│   │   │           │
│   │   │           └───9
│   │   │                   classes.dex
│   │   │                   
│   │   ├───dex_archive_input_jar_hashes
│   │   │   └───debug
│   │   │           out
│   │   │
│   │   ├───dex_number_of_buckets_file
│   │   │   └───debug
│   │   │           out
│   │   │
│   │   ├───duplicate_classes_check
│   │   │   └───debug
│   │   ├───external_file_lib_dex_archives
│   │   │   └───debug
│   │   ├───external_libs_dex_archive
│   │   │   └───debug
│   │   │       └───out
│   │   ├───external_libs_dex_archive_with_artifact_transforms
│   │   │   └───debug
│   │   │       └───out
│   │   ├───global_synthetics_dex
│   │   │   └───debug
│   │   ├───global_synthetics_external_lib
│   │   │   └───debug
│   │   │       └───out
│   │   ├───global_synthetics_external_libs_artifact_transform
│   │   │   └───debug
│   │   │       └───out
│   │   ├───global_synthetics_file_lib
│   │   │   └───debug
│   │   ├───global_synthetics_mixed_scope
│   │   │   └───debug
│   │   │       └───out
│   │   ├───global_synthetics_project
│   │   │   └───debug
│   │   │       └───out
│   │   ├───global_synthetics_subproject
│   │   │   └───debug
│   │   │       └───out
│   │   ├───hilt
│   │   │   └───component_classes
│   │   │       └───debug
│   │   │           ├───dagger
│   │   │           │   └───hilt
│   │   │           │       └───internal
│   │   │           │           └───processedrootsentinel
│   │   │           │               └───codegen
│   │   │           │                       _id_antasari_internbridge_230104040213_InternBridgeApp.class
│   │   │           │
│   │   │           └───id
│   │   │               └───antasari
│   │   │                   └───internbridge_230104040213
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCImpl$SwitchingProvider.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$Builder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$SingletonCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCBuilder.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCImpl.class
│   │   │                           DaggerInternBridgeApp_HiltComponents_SingletonC.class
│   │   │                           Hilt_InternBridgeApp$1.class
│   │   │                           Hilt_InternBridgeApp.class
│   │   │                           InternBridgeApp_ComponentTreeDeps.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityC.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityRetainedC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityRetainedC.class
│   │   │                           InternBridgeApp_HiltComponents$ActivityRetainedCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$FragmentC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$FragmentC.class
│   │   │                           InternBridgeApp_HiltComponents$FragmentCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$ServiceC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ServiceC.class
│   │   │                           InternBridgeApp_HiltComponents$ServiceCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$SingletonC.class
│   │   │                           InternBridgeApp_HiltComponents$ViewC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ViewC.class
│   │   │                           InternBridgeApp_HiltComponents$ViewCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$ViewModelC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ViewModelC.class
│   │   │                           InternBridgeApp_HiltComponents$ViewModelCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents$ViewWithFragmentC$Builder.class
│   │   │                           InternBridgeApp_HiltComponents$ViewWithFragmentC.class
│   │   │                           InternBridgeApp_HiltComponents$ViewWithFragmentCBuilderModule.class
│   │   │                           InternBridgeApp_HiltComponents.class
│   │   │
│   │   ├───incremental
│   │   │   ├───dataBindingGenBaseClassesDebug
│   │   │   │       base_builder_log.json
│   │   │   │
│   │   │   ├───debug
│   │   │   │   ├───mergeDebugResources
│   │   │   │   │   │   compile-file-map.properties
│   │   │   │   │   │   merger.xml
│   │   │   │   │   │
│   │   │   │   │   ├───merged.dir
│   │   │   │   │   │   ├───values
│   │   │   │   │   │   │       values.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-af
│   │   │   │   │   │   │       values-af.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-am
│   │   │   │   │   │   │       values-am.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ar
│   │   │   │   │   │   │       values-ar.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-as
│   │   │   │   │   │   │       values-as.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-az
│   │   │   │   │   │   │       values-az.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-b+es+419
│   │   │   │   │   │   │       values-b+es+419.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-b+sr+Latn
│   │   │   │   │   │   │       values-b+sr+Latn.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-be
│   │   │   │   │   │   │       values-be.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-bg
│   │   │   │   │   │   │       values-bg.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-bn
│   │   │   │   │   │   │       values-bn.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-bs
│   │   │   │   │   │   │       values-bs.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ca
│   │   │   │   │   │   │       values-ca.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-cs
│   │   │   │   │   │   │       values-cs.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-da
│   │   │   │   │   │   │       values-da.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-de
│   │   │   │   │   │   │       values-de.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-el
│   │   │   │   │   │   │       values-el.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-en-rAU
│   │   │   │   │   │   │       values-en-rAU.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-en-rCA
│   │   │   │   │   │   │       values-en-rCA.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-en-rGB
│   │   │   │   │   │   │       values-en-rGB.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-en-rIN
│   │   │   │   │   │   │       values-en-rIN.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-en-rXC
│   │   │   │   │   │   │       values-en-rXC.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-es
│   │   │   │   │   │   │       values-es.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-es-rUS
│   │   │   │   │   │   │       values-es-rUS.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-et
│   │   │   │   │   │   │       values-et.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-eu
│   │   │   │   │   │   │       values-eu.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-fa
│   │   │   │   │   │   │       values-fa.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-fi
│   │   │   │   │   │   │       values-fi.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-fr
│   │   │   │   │   │   │       values-fr.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-fr-rCA
│   │   │   │   │   │   │       values-fr-rCA.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-gl
│   │   │   │   │   │   │       values-gl.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-gu
│   │   │   │   │   │   │       values-gu.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-h320dp-port-v13
│   │   │   │   │   │   │       values-h320dp-port-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-h360dp-land-v13
│   │   │   │   │   │   │       values-h360dp-land-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-h480dp-land-v13
│   │   │   │   │   │   │       values-h480dp-land-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-h550dp-port-v13
│   │   │   │   │   │   │       values-h550dp-port-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-h720dp-v13
│   │   │   │   │   │   │       values-h720dp-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-hdpi-v4
│   │   │   │   │   │   │       values-hdpi-v4.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-hi
│   │   │   │   │   │   │       values-hi.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-hr
│   │   │   │   │   │   │       values-hr.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-hu
│   │   │   │   │   │   │       values-hu.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-hy
│   │   │   │   │   │   │       values-hy.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-in
│   │   │   │   │   │   │       values-in.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-is
│   │   │   │   │   │   │       values-is.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-it
│   │   │   │   │   │   │       values-it.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-iw
│   │   │   │   │   │   │       values-iw.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ja
│   │   │   │   │   │   │       values-ja.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ka
│   │   │   │   │   │   │       values-ka.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-kk
│   │   │   │   │   │   │       values-kk.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-km
│   │   │   │   │   │   │       values-km.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-kn
│   │   │   │   │   │   │       values-kn.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ko
│   │   │   │   │   │   │       values-ko.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ky
│   │   │   │   │   │   │       values-ky.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-land
│   │   │   │   │   │   │       values-land.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-large-v4
│   │   │   │   │   │   │       values-large-v4.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ldltr-v21
│   │   │   │   │   │   │       values-ldltr-v21.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ldrtl-v17
│   │   │   │   │   │   │       values-ldrtl-v17.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-lo
│   │   │   │   │   │   │       values-lo.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-lt
│   │   │   │   │   │   │       values-lt.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-lv
│   │   │   │   │   │   │       values-lv.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-mk
│   │   │   │   │   │   │       values-mk.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ml
│   │   │   │   │   │   │       values-ml.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-mn
│   │   │   │   │   │   │       values-mn.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-mr
│   │   │   │   │   │   │       values-mr.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ms
│   │   │   │   │   │   │       values-ms.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-my
│   │   │   │   │   │   │       values-my.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-nb
│   │   │   │   │   │   │       values-nb.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ne
│   │   │   │   │   │   │       values-ne.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-night-v8
│   │   │   │   │   │   │       values-night-v8.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-nl
│   │   │   │   │   │   │       values-nl.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-or
│   │   │   │   │   │   │       values-or.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-pa
│   │   │   │   │   │   │       values-pa.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-pl
│   │   │   │   │   │   │       values-pl.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-port
│   │   │   │   │   │   │       values-port.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-pt
│   │   │   │   │   │   │       values-pt.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-pt-rBR
│   │   │   │   │   │   │       values-pt-rBR.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-pt-rPT
│   │   │   │   │   │   │       values-pt-rPT.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ro
│   │   │   │   │   │   │       values-ro.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ru
│   │   │   │   │   │   │       values-ru.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-si
│   │   │   │   │   │   │       values-si.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sk
│   │   │   │   │   │   │       values-sk.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sl
│   │   │   │   │   │   │       values-sl.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-small-v4
│   │   │   │   │   │   │       values-small-v4.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sq
│   │   │   │   │   │   │       values-sq.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sr
│   │   │   │   │   │   │       values-sr.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sv
│   │   │   │   │   │   │       values-sv.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sw
│   │   │   │   │   │   │       values-sw.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-sw600dp-v13
│   │   │   │   │   │   │       values-sw600dp-v13.xml
│   │   │   │   │   │   │       
│   │   │   │   │   │   ├───values-ta
│   │   │   │   │   │   │       values-ta.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-te
│   │   │   │   │   │   │       values-te.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-th
│   │   │   │   │   │   │       values-th.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-tl
│   │   │   │   │   │   │       values-tl.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-tr
│   │   │   │   │   │   │       values-tr.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-uk
│   │   │   │   │   │   │       values-uk.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-ur
│   │   │   │   │   │   │       values-ur.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-uz
│   │   │   │   │   │   │       values-uz.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v16
│   │   │   │   │   │   │       values-v16.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v17
│   │   │   │   │   │   │       values-v17.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v18
│   │   │   │   │   │   │       values-v18.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v21
│   │   │   │   │   │   │       values-v21.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v22
│   │   │   │   │   │   │       values-v22.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v23
│   │   │   │   │   │   │       values-v23.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v24
│   │   │   │   │   │   │       values-v24.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v25
│   │   │   │   │   │   │       values-v25.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v26
│   │   │   │   │   │   │       values-v26.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v28
│   │   │   │   │   │   │       values-v28.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v31
│   │   │   │   │   │   │       values-v31.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-v34
│   │   │   │   │   │   │       values-v34.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-vi
│   │   │   │   │   │   │       values-vi.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-w320dp-land-v13
│   │   │   │   │   │   │       values-w320dp-land-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-w360dp-port-v13
│   │   │   │   │   │   │       values-w360dp-port-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-w400dp-port-v13
│   │   │   │   │   │   │       values-w400dp-port-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-w600dp-land-v13
│   │   │   │   │   │   │       values-w600dp-land-v13.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-watch-v20
│   │   │   │   │   │   │       values-watch-v20.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-watch-v21
│   │   │   │   │   │   │       values-watch-v21.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-xlarge-v4
│   │   │   │   │   │   │       values-xlarge-v4.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-zh-rCN
│   │   │   │   │   │   │       values-zh-rCN.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-zh-rHK
│   │   │   │   │   │   │       values-zh-rHK.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   ├───values-zh-rTW
│   │   │   │   │   │   │       values-zh-rTW.xml
│   │   │   │   │   │   │
│   │   │   │   │   │   └───values-zu
│   │   │   │   │   │           values-zu.xml
│   │   │   │   │   │
│   │   │   │   │   └───stripped.dir
│   │   │   │   │       └───layout
│   │   │   │   │               activity_admin_dashboard.xml
│   │   │   │   │               activity_auth_container.xml
│   │   │   │   │               activity_evaluation_detail.xml
│   │   │   │   │               activity_internship_detail.xml
│   │   │   │   │               activity_login.xml
│   │   │   │   │               activity_main.xml
│   │   │   │   │               activity_onboarding.xml
│   │   │   │   │               activity_otp.xml
│   │   │   │   │               activity_otp_verification.xml
│   │   │   │   │               activity_register.xml
│   │   │   │   │               activity_role_selection.xml
│   │   │   │   │               activity_splash.xml
│   │   │   │   │               fragment_activity_feed.xml
│   │   │   │   │               fragment_analytics.xml
│   │   │   │   │               fragment_change_password.xml
│   │   │   │   │               fragment_chat.xml
│   │   │   │   │               fragment_chat_detail.xml
│   │   │   │   │               fragment_daily_log.xml
│   │   │   │   │               fragment_edit_profile.xml
│   │   │   │   │               fragment_evaluation.xml
│   │   │   │   │               fragment_home.xml
│   │   │   │   │               fragment_internship.xml
│   │   │   │   │               fragment_profile.xml
│   │   │   │   │               fragment_setting.xml
│   │   │   │   │               fragment_user_management.xml
│   │   │   │   │               fragment_weekly_report.xml
│   │   │   │   │               item_chat.xml
│   │   │   │   │               item_evaluation.xml
│   │   │   │   │               item_feed.xml
│   │   │   │   │               item_home_menu.xml
│   │   │   │   │               item_home_task.xml
│   │   │   │   │               item_internship.xml
│   │   │   │   │               item_message_me.xml
│   │   │   │   │               item_message_other.xml
│   │   │   │   │               item_onboarding.xml
│   │   │   │   │               item_user.xml
│   │   │   │   │
│   │   │   │   └───packageDebugResources
│   │   │   │       │   compile-file-map.properties
│   │   │   │       │   merger.xml
│   │   │   │       │
│   │   │   │       ├───merged.dir
│   │   │   │       └───stripped.dir
│   │   │   │           └───layout
│   │   │   │                   fragment_internship.xml
│   │   │   │                   item_internship.xml
│   │   │   │
│   │   │   ├───debug-mergeJavaRes
│   │   │   │   │   merge-state
│   │   │   │   │
│   │   │   │   └───zip-cache
│   │   │   │           +8u6UTiQzPfmptdBgsrAvM9hAMc=
│   │   │   │           +l0SSqizu_kLZwFcOAZSV6smikY=
│   │   │   │           +V7TRJ5EbGyBJrNbqwhTJ2f33Wg=
│   │   │   │           +WqMkC6Sfb2EBK1O10GfnyCDF9E=
│   │   │   │           07ulZQWuWij43OliKmLYSJUUlK4=
│   │   │   │           0B17ksoB9V4TNzJUifnUfTegREI=
│   │   │   │           14F2KMt3Yq9GjAYQZbXXGYMhM8A=
│   │   │   │           1JcK2YAPy34Pi2zoLvmwWQRNXcY=
│   │   │   │           1krtCB77acrBg9Rn1CrWMUqwg3Q=
│   │   │   │           2INXdMW1z1oPqi2ZFJ0RFnooaGY=
│   │   │   │           2tdEutu1f5oLeoODo_sfWYVbPes=
│   │   │   │           4C7gyqVidiXqOvW2mLJu_A8bX8I=
│   │   │   │           4Nk7_8yI3dfdy8ina+BNktpyekA=
│   │   │   │           5A4spTtC6jsjXJktcvNgzmQayOY=
│   │   │   │           5qUCEYQlmozUXUZoG2l_XOGevSw=
│   │   │   │           63+ZSIsxrDCTvKqn_kKqjr_mvWY=
│   │   │   │           6gLQAdtFsa3T4PkRsbQoWOIx_R0=
│   │   │   │           7+knZkVEqnGl6xYXhdQWKYxV_xw=
│   │   │   │           7isojLzwXI5+OsYpqDZVwosf9_Y=
│   │   │   │           8+g4mZ18ZM7_ejacLENkVDIIiJw=
│   │   │   │           8Ej7wKe06+QnRtBjK15H4F51H2Y=
│   │   │   │           8fiuxUdpVKZg9p7VfsCpGRT5O68=
│   │   │   │           8S7vM_SrDA9Elju2+eE2hr8ouvs=
│   │   │   │           9Z+fyImGiRiOAhqX26jFsWIpr7o=
│   │   │   │           9_g1BK_8B2oTh02Bo4orAUauR0I=
│   │   │   │           AGcvdB3PQgDlUBMyV6OKokZR5n0=
│   │   │   │           aIwpjvAowBPXl_t6XVACaULuNHk=
│   │   │   │           ALgBvMiNI4nQjbMJoL3CbKavC8k=
│   │   │   │           ar+QG5sv5JxEAAZY8waj5I9aYxY=
│   │   │   │           ATupR5HaTv4wFp3N5VD7cqURv5s=
│   │   │   │           B34hHbt8GdkvwTjzJH7XyTUE8gA=
│   │   │   │           b453qnAAfO2pPIpUTQKbHQ2sg6E=
│   │   │   │           b9QpO3mIdeMP3NGzpoPHxqj7kNo=
│   │   │   │           BBjaLpaFQSbNLG6y_G9dyjLMQpE=
│   │   │   │           bK0F77qFUbGUqZGKfryCDC2HKZA=
│   │   │   │           bKhK2PuZepD1ZVFjvo2kZoq6TdA=
│   │   │   │           bo0gnSKQfI+GQOFjfOldaXVkOUA=
│   │   │   │           bqbb1BwRXOeXlOGcRESybkDazQw=
│   │   │   │           cic10HbQ7EXygI_zKIFRg0EtEew=
│   │   │   │           CvrgrxjyZr37J0DYNOWu_b7ufNg=
│   │   │   │           cYLrTgtIWcjUEKF5A2hfNWpsmnE=
│   │   │   │           dFw8+m2sc20nkWqqXeBLS5m_7Q8=
│   │   │   │           Dp59UwGf+GnNIKdAWC6Su416qy4=
│   │   │   │           dqk5Y5Sn15E+yGdb85JT4kmREyU=
│   │   │   │           DU1UsuZICPphRR7Axp+h1AHoBIw=
│   │   │   │           dyTYPWQE+7hljxcyiFTqkw+_1r0=
│   │   │   │           ec8TGwZHimd3Z3HrsuR0jiSJ84s=
│   │   │   │           edanvg29tm1QKvgkMiqgTQzkxAM=
│   │   │   │           eEPbkOlOk9aeTepwG0Gjdtc4eR8=
│   │   │   │           eHA+1A+gofmmkQoiALGbUDC8nJU=
│   │   │   │           eJaulXep065NNSyNclXUQsxGl+U=
│   │   │   │           elnRqG7tocarMF28srPSXn1ft1k=
│   │   │   │           EoRkcQu+9kYZkvQND5OB0iD_7c4=
│   │   │   │           fAZai9ClGdo3cJTFo2LdHCYPhvg=
│   │   │   │           FEsggGTPPNt1XniRp2xr2di0aq8=
│   │   │   │           fFrdAzm3yp2avYuMTOuDZYdKdXU=
│   │   │   │           fji6UgPYi_sILbBlzqj4TeJmXgU=
│   │   │   │           FwTfjUG0VWUIdFETuDAX87RukG4=
│   │   │   │           gmZqNF+kWNRAJS0lORK4rIegiOo=
│   │   │   │           gsslC0U6GFGvryz33IwPTxaJn_0=
│   │   │   │           h6c99jIzBIN_DWJGWZ5zQAnm+YY=
│   │   │   │           i6QHkvFQqNvHv192Ktx6og9Yrvw=
│   │   │   │           iaBFIZvh7dnjFcK7Sq1oFCJW8bc=
│   │   │   │           im03XWsrpcTnGk34KN5Mg7k8h8A=
│   │   │   │           iMwh2EMrsSUiHIjjhiLPbZxZUY4=
│   │   │   │           IUXljpEVKxrhbd9E8iZF9jxNrqs=
│   │   │   │           IXLwX_ZDBftGp0+vaNFVXwfGXYs=
│   │   │   │           J3bdzWZ427KITkKT6MCnW3eCuqo=
│   │   │   │           jGAVEhOBjiBg3BSlTbSaVYMyktQ=
│   │   │   │           Jx3zmO7_OacVNEqzyIfUgj+AkiY=
│   │   │   │           Kf4mWKTIA9wT9r0BhO3DmUgUC4o=
│   │   │   │           KSWqi_rbzDoSrm0g+CBTgi3Xo5Y=
│   │   │   │           kvB5W8NqK6I4YWNrySbCCZLL8fU=
│   │   │   │           l6kDT7+iTqeLG0vhY7U8WWd_neA=
│   │   │   │           lgjz_OZbHYIW31u0Lg_J3U1Pn+4=
│   │   │   │           lYlouZvVqFEqwW7Sm_Pf+qd9qZM=
│   │   │   │           M01Z7do2xk6AXA2+igWqy5g1XEE=
│   │   │   │           MC1wXci6bYUzyuh5ZB3UtPEsooQ=
│   │   │   │           n5eae80RVs6ePqhPgxbSy9PZuuE=
│   │   │   │           N61RuLv8g_OOqQ7JWEApPeSin9U=
│   │   │   │           NAgZBUcJ5eUkrH4Pk_TCwYaGxtA=
│   │   │   │           nWt09hA8fYRsxp9Xd_e4f95aBp8=
│   │   │   │           NztV7paJCBISDKX_UciNr_0gZu8=
│   │   │   │           OIgj3Oteizt4W69bhSR9F_wO3Ko=
│   │   │   │           Ondl6YHDjAJa4uYZdPPMDP75pSs=
│   │   │   │           PD0reXBvsRyM+oXhXhBIM0uJ0S0=
│   │   │   │           qQ2AGmfYAQhCEAFXX827Rk_yZPU=
│   │   │   │           qteiybdyjZVlXTmBaCUYuLfsbjA=
│   │   │   │           QUKlFx2Ldgwo48mRS1Twc9phk6M=
│   │   │   │           Qx7VL0uXO0T3c5H_8JO_use7n94=
│   │   │   │           qXEWsa2O0ooF0Ri6J4vIjpaU7OY=
│   │   │   │           RKajUsK8Qxvm+dAZADNd2TcP4IE=
│   │   │   │           RTiaO6LQvUwOcbtmVKePyxCEsdA=
│   │   │   │           rufLGUrxbR8YAR7raUlQmG9wvec=
│   │   │   │           s3mpA361YMIrP2Gdui837CmHIEk=
│   │   │   │           SDShk71V_LhTBV0PnRoT_ub9PnE=
│   │   │   │           SnTL6P8_TdOrf8Ke5OFelKCQTHY=
│   │   │   │           Sziu8BV8drHIDPISqqSot14AObg=
│   │   │   │           tbiw_3bb1p_ixanbCEf+9tl9NKo=
│   │   │   │           TiXv9GCIC3snt06pQemyXZyqBbc=
│   │   │   │           TPSSU4KPvrfORmHD8rbn1Z0viDg=
│   │   │   │           TUDZHJz9+1Kh8O0QYcfOEnGuwlo=
│   │   │   │           U7FwS9kK+pJ4sLGYuaA1x6lZHEE=
│   │   │   │           Ufq_rQ9ZVVyAvBFr45xqclCjFik=
│   │   │   │           uk_gsYfvF_c8nd6NY9Tp6pe6WMk=
│   │   │   │           uQugC6fAQpKnuFjN30TxJpDVuWA=
│   │   │   │           VmOuq4wZr01yXbdw9cr1dumt0DE=
│   │   │   │           wMJJeOVcdBqU08I8G_M8wuShnzE=
│   │   │   │           x+RgWYSg+bkjyw_bIsG_edoW2pw=
│   │   │   │           Y+UI8KYIg1J+hX1204daFqKjt+4=
│   │   │   │           Y0HwbAZNZ5vMR8qcmYW4ddqWZBY=
│   │   │   │           yA32lhUSfOjcC_JI26jrs9GuLps=
│   │   │   │           yIVAkxGQ058GeAkB9asV37gjHjI=
│   │   │   │           yr2VPTNtgQW8wjO+oltNl51uv+o=
│   │   │   │           yviqP0wlF0+1d+X9VPoNrqnwiHE=
│   │   │   │           ZCZGF5e1+iPktOINJ11IUUgDQ8w=
│   │   │   │           ZC_ohBECkHd9z9o4Bsjz8oLE96A=
│   │   │   │           ZEDW1tCwPZ_HaOW6AKbW1UZpJ5s=
│   │   │   │           zikA_EhaZ9tNxm4XIFchN+IasB8=
│   │   │   │           ZJBwXiaZqaGsKiBLy7HLW5LwALo=
│   │   │   │           _F5h5qSXK5UeJ+KiG1bErBydAqk=
│   │   │   │           _Mckz1xsikLmQuTXWQokbvF9tsk=
│   │   │   │
│   │   │   ├───mergeDebugAssets
│   │   │   │       merger.xml
│   │   │   │
│   │   │   ├───mergeDebugJniLibFolders
│   │   │   │       merger.xml
│   │   │   │
│   │   │   ├───mergeDebugShaders
│   │   │   │       merger.xml
│   │   │   │
│   │   │   ├───packageDebug
│   │   │   │   └───tmp
│   │   │   │       └───debug
│   │   │   │           │   dex-renamer-state.txt
│   │   │   │           │
│   │   │   │           └───zip-cache
│   │   │   │                   androidResources
│   │   │   │                   javaResources0
│   │   │   │
│   │   │   ├───processDebugResources
│   │   │   │       resources-list-for-resources-debug.ap_.txt
│   │   │   │
│   │   │   └───transformDebugClassesWithAsm
│   │   ├───javac
│   │   │   └───debug
│   │   │       └───classes
│   │   │           ├───dagger
│   │   │           │   └───hilt
│   │   │           │       └───internal
│   │   │           │           └───aggregatedroot
│   │   │           │               └───codegen
│   │   │           │                       _id_antasari_internbridge_230104040213_InternBridgeApp.class
│   │   │           │
│   │   │           ├───hilt_aggregated_deps
│   │   │           │       _id_antasari_internbridge_230104040213_core_di_DatabaseModule.class
│   │   │           │       _id_antasari_internbridge_230104040213_InternBridgeApp_GeneratedInjector.class
│   │   │           │
│   │   │           └───id
│   │   │               └───antasari
│   │   │                   └───internbridge_230104040213
│   │   │                       │   InternBridgeApp_GeneratedInjector.class
│   │   │                       │
│   │   │                       ├───core
│   │   │                       │   ├───database
│   │   │                       │   │       AppDatabase_Impl$1.class
│   │   │                       │   │       AppDatabase_Impl.class
│   │   │                       │   │       EvaluationDao_Impl$1.class
│   │   │                       │   │       EvaluationDao_Impl$2.class
│   │   │                       │   │       EvaluationDao_Impl$3.class
│   │   │                       │   │       EvaluationDao_Impl$4.class
│   │   │                       │   │       EvaluationDao_Impl.class
│   │   │                       │   │       InternshipDao_Impl$1.class
│   │   │                       │   │       InternshipDao_Impl$2.class
│   │   │                       │   │       InternshipDao_Impl$3.class
│   │   │                       │   │       InternshipDao_Impl$4.class
│   │   │                       │   │       InternshipDao_Impl.class
│   │   │                       │   │       MessageDao_Impl$1.class
│   │   │                       │   │       MessageDao_Impl$2.class
│   │   │                       │   │       MessageDao_Impl$3.class
│   │   │                       │   │       MessageDao_Impl$4.class
│   │   │                       │   │       MessageDao_Impl.class
│   │   │                       │   │       ReportDao_Impl$1.class
│   │   │                       │   │       ReportDao_Impl$2.class
│   │   │                       │   │       ReportDao_Impl$3.class
│   │   │                       │   │       ReportDao_Impl$4.class
│   │   │                       │   │       ReportDao_Impl.class
│   │   │                       │   │       UserDao_Impl$1.class
│   │   │                       │   │       UserDao_Impl$2.class
│   │   │                       │   │       UserDao_Impl$3.class
│   │   │                       │   │       UserDao_Impl.class
│   │   │                       │   │
│   │   │                       │   └───di
│   │   │                       │           DatabaseModule_ProvideDatabaseFactory.class
│   │   │                       │
│   │   │                       └───databinding
│   │   │                               ActivityAdminDashboardBinding.class
│   │   │                               ActivityAuthContainerBinding.class
│   │   │                               ActivityEvaluationDetailBinding.class
│   │   │                               ActivityInternshipDetailBinding.class
│   │   │                               ActivityLoginBinding.class
│   │   │                               ActivityMainBinding.class
│   │   │                               ActivityOnboardingBinding.class
│   │   │                               ActivityOtpBinding.class
│   │   │                               ActivityOtpVerificationBinding.class
│   │   │                               ActivityRegisterBinding.class
│   │   │                               ActivityRoleSelectionBinding.class
│   │   │                               ActivitySplashBinding.class
│   │   │                               FragmentActivityFeedBinding.class
│   │   │                               FragmentAnalyticsBinding.class
│   │   │                               FragmentChangePasswordBinding.class
│   │   │                               FragmentChatBinding.class
│   │   │                               FragmentChatDetailBinding.class
│   │   │                               FragmentDailyLogBinding.class
│   │   │                               FragmentEditProfileBinding.class
│   │   │                               FragmentEvaluationBinding.class
│   │   │                               FragmentHomeBinding.class
│   │   │                               FragmentInternshipBinding.class
│   │   │                               FragmentProfileBinding.class
│   │   │                               FragmentSettingBinding.class
│   │   │                               FragmentUserManagementBinding.class
│   │   │                               FragmentWeeklyReportBinding.class
│   │   │                               ItemChatBinding.class
│   │   │                               ItemEvaluationBinding.class
│   │   │                               ItemFeedBinding.class
│   │   │                               ItemHomeMenuBinding.class
│   │   │                               ItemHomeTaskBinding.class
│   │   │                               ItemInternshipBinding.class
│   │   │                               ItemMessageMeBinding.class
│   │   │                               ItemMessageOtherBinding.class
│   │   │                               ItemOnboardingBinding.class
│   │   │                               ItemUserBinding.class
│   │   │
│   │   ├───java_res
│   │   │   └───debug
│   │   │       └───out
│   │   │           ├───dagger
│   │   │           │   └───hilt
│   │   │           │       └───internal
│   │   │           │           └───processedrootsentinel
│   │   │           │               └───codegen
│   │   │           ├───id
│   │   │           │   └───antasari
│   │   │           │       └───internbridge_230104040213
│   │   │           │           ├───admin
│   │   │           │           ├───analytics
│   │   │           │           ├───auth
│   │   │           │           │   ├───login
│   │   │           │           │   ├───onboarding
│   │   │           │           │   ├───register
│   │   │           │           │   ├───role
│   │   │           │           │   ├───splash
│   │   │           │           │   └───verification
│   │   │           │           ├───core
│   │   │           │           │   ├───base
│   │   │           │           │   ├───database
│   │   │           │           │   ├───di
│   │   │           │           │   ├───network
│   │   │           │           │   ├───security
│   │   │           │           │   └───utils
│   │   │           │           ├───evaluation
│   │   │           │           ├───main
│   │   │           │           │   ├───activity
│   │   │           │           │   ├───auth
│   │   │           │           │   ├───home
│   │   │           │           │   ├───internship
│   │   │           │           │   ├───message
│   │   │           │           │   │   ├───detail
│   │   │           │           │   │   ├───list
│   │   │           │           │   │   ├───repository
│   │   │           │           │   │   └───ui
│   │   │           │           │   ├───profile
│   │   │           │           │   │   └───edit
│   │   │           │           │   └───settings
│   │   │           │           ├───model
│   │   │           │           └───reporting
│   │   │           └───META-INF
│   │   │                   app_debug.kotlin_module
│   │   │
│   │   ├───local_only_symbol_list
│   │   │   └───debug
│   │   │           R-def.txt
│   │   │
│   │   ├───manifest_merge_blame_file
│   │   │   └───debug
│   │   │           manifest-merger-blame-debug-report.txt
│   │   │
│   │   ├───merged_java_res
│   │   │   └───debug
│   │   │           base.jar
│   │   │
│   │   ├───merged_jni_libs
│   │   │   └───debug
│   │   │       └───out
│   │   ├───merged_manifest
│   │   │   └───debug
│   │   │           AndroidManifest.xml
│   │   │
│   │   ├───merged_manifests
│   │   │   └───debug
│   │   │           AndroidManifest.xml
│   │   │           output-metadata.json
│   │   │
│   │   ├───merged_native_libs
│   │   │   └───debug
│   │   │       └───out
│   │   │           └───lib
│   │   │               ├───arm64-v8a
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               ├───armeabi-v7a
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               ├───x86
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               └───x86_64
│   │   │                       libdatastore_shared_counter.so
│   │   │
│   │   ├───merged_res
│   │   │   └───debug
│   │   │           drawable_avatar_placeholder.xml.flat
│   │   │           drawable_bg_avatar.xml.flat
│   │   │           drawable_bg_badge.xml.flat
│   │   │           drawable_bg_btn_gradient.xml.flat
│   │   │           drawable_bg_card.xml.flat
│   │   │           drawable_bg_card_gradient.xml.flat
│   │   │           drawable_bg_chat_me.xml.flat
│   │   │           drawable_bg_chat_other.xml.flat
│   │   │           drawable_bg_circle.xml.flat
│   │   │           drawable_bg_dot.xml.flat
│   │   │           drawable_bg_role_selected.xml.flat
│   │   │           drawable_bg_role_unselected.xml.flat
│   │   │           drawable_bg_search.xml.flat
│   │   │           drawable_bg_splash_gradient.xml.flat
│   │   │           drawable_bg_status_badge.xml.flat
│   │   │           drawable_bg_tab.xml.flat
│   │   │           drawable_bg_unread.xml.flat
│   │   │           drawable_divider.xml.flat
│   │   │           drawable_ic_activity.xml.flat
│   │   │           drawable_ic_calendar.xml.flat
│   │   │           drawable_ic_chat.xml.flat
│   │   │           drawable_ic_check.xml.flat
│   │   │           drawable_ic_comment.xml.flat
│   │   │           drawable_ic_filter.xml.flat
│   │   │           drawable_ic_home.xml.flat
│   │   │           drawable_ic_internship.xml.flat
│   │   │           drawable_ic_launcher_background.xml.flat
│   │   │           drawable_ic_launcher_foreground.xml.flat
│   │   │           drawable_ic_like.xml.flat
│   │   │           drawable_ic_log.xml.flat
│   │   │           drawable_ic_message.xml.flat
│   │   │           drawable_ic_onboarding_01.jpg.flat
│   │   │           drawable_ic_onboarding_02.jpg.flat
│   │   │           drawable_ic_onboarding_03.jpg.flat
│   │   │           drawable_ic_onboarding_04.jpg.flat
│   │   │           drawable_ic_profile.jpg.flat
│   │   │           drawable_ic_report.xml.flat
│   │   │           drawable_ic_search.xml.flat
│   │   │           drawable_ic_send.xml.flat
│   │   │           drawable_ic_sort.xml.flat
│   │   │           drawable_progress_internship.xml.flat
│   │   │           drawable_status_badge.xml.flat
│   │   │           drawable_tab_active.xml.flat
│   │   │           layout_activity_admin_dashboard.xml.flat
│   │   │           layout_activity_auth_container.xml.flat
│   │   │           layout_activity_evaluation_detail.xml.flat
│   │   │           layout_activity_internship_detail.xml.flat
│   │   │           layout_activity_login.xml.flat
│   │   │           layout_activity_main.xml.flat
│   │   │           layout_activity_onboarding.xml.flat
│   │   │           layout_activity_otp.xml.flat
│   │   │           layout_activity_otp_verification.xml.flat
│   │   │           layout_activity_register.xml.flat
│   │   │           layout_activity_role_selection.xml.flat
│   │   │           layout_activity_splash.xml.flat
│   │   │           layout_fragment_activity_feed.xml.flat
│   │   │           layout_fragment_analytics.xml.flat
│   │   │           layout_fragment_change_password.xml.flat
│   │   │           layout_fragment_chat.xml.flat
│   │   │           layout_fragment_chat_detail.xml.flat
│   │   │           layout_fragment_daily_log.xml.flat
│   │   │           layout_fragment_edit_profile.xml.flat
│   │   │           layout_fragment_evaluation.xml.flat
│   │   │           layout_fragment_home.xml.flat
│   │   │           layout_fragment_internship.xml.flat
│   │   │           layout_fragment_profile.xml.flat
│   │   │           layout_fragment_setting.xml.flat
│   │   │           layout_fragment_user_management.xml.flat
│   │   │           layout_fragment_weekly_report.xml.flat
│   │   │           layout_item_chat.xml.flat
│   │   │           layout_item_evaluation.xml.flat
│   │   │           layout_item_feed.xml.flat
│   │   │           layout_item_home_menu.xml.flat
│   │   │           layout_item_home_task.xml.flat
│   │   │           layout_item_internship.xml.flat
│   │   │           layout_item_message_me.xml.flat
│   │   │           layout_item_message_other.xml.flat
│   │   │           layout_item_onboarding.xml.flat
│   │   │           layout_item_user.xml.flat
│   │   │           menu_bottom_nav_menu.xml.flat
│   │   │           menu_menu_chat_filter.xml.flat
│   │   │           menu_menu_main.xml.flat
│   │   │           mipmap-anydpi-v26_ic_launcher.xml.flat
│   │   │           mipmap-anydpi-v26_ic_launcher_round.xml.flat
│   │   │           mipmap-hdpi_ic_launcher.webp.flat
│   │   │           mipmap-hdpi_ic_launcher_round.webp.flat
│   │   │           mipmap-mdpi_ic_launcher.webp.flat
│   │   │           mipmap-mdpi_ic_launcher_round.webp.flat
│   │   │           mipmap-xhdpi_ic_launcher.webp.flat
│   │   │           mipmap-xhdpi_ic_launcher_round.webp.flat
│   │   │           mipmap-xxhdpi_ic_launcher.webp.flat
│   │   │           mipmap-xxhdpi_ic_launcher_round.webp.flat
│   │   │           mipmap-xxxhdpi_ic_launcher.webp.flat
│   │   │           mipmap-xxxhdpi_ic_launcher_round.webp.flat
│   │   │           navigation_nav_graph.xml.flat
│   │   │           values-af_values-af.arsc.flat
│   │   │           values-am_values-am.arsc.flat
│   │   │           values-ar_values-ar.arsc.flat
│   │   │           values-as_values-as.arsc.flat
│   │   │           values-az_values-az.arsc.flat
│   │   │           values-b+es+419_values-b+es+419.arsc.flat
│   │   │           values-b+sr+Latn_values-b+sr+Latn.arsc.flat
│   │   │           values-be_values-be.arsc.flat
│   │   │           values-bg_values-bg.arsc.flat
│   │   │           values-bn_values-bn.arsc.flat
│   │   │           values-bs_values-bs.arsc.flat
│   │   │           values-ca_values-ca.arsc.flat
│   │   │           values-cs_values-cs.arsc.flat
│   │   │           values-da_values-da.arsc.flat
│   │   │           values-de_values-de.arsc.flat
│   │   │           values-el_values-el.arsc.flat
│   │   │           values-en-rAU_values-en-rAU.arsc.flat
│   │   │           values-en-rCA_values-en-rCA.arsc.flat
│   │   │           values-en-rGB_values-en-rGB.arsc.flat
│   │   │           values-en-rIN_values-en-rIN.arsc.flat
│   │   │           values-en-rXC_values-en-rXC.arsc.flat
│   │   │           values-es-rUS_values-es-rUS.arsc.flat
│   │   │           values-es_values-es.arsc.flat
│   │   │           values-et_values-et.arsc.flat
│   │   │           values-eu_values-eu.arsc.flat
│   │   │           values-fa_values-fa.arsc.flat
│   │   │           values-fi_values-fi.arsc.flat
│   │   │           values-fr-rCA_values-fr-rCA.arsc.flat
│   │   │           values-fr_values-fr.arsc.flat
│   │   │           values-gl_values-gl.arsc.flat
│   │   │           values-gu_values-gu.arsc.flat
│   │   │           values-h320dp-port-v13_values-h320dp-port-v13.arsc.flat
│   │   │           values-h360dp-land-v13_values-h360dp-land-v13.arsc.flat
│   │   │           values-h480dp-land-v13_values-h480dp-land-v13.arsc.flat
│   │   │           values-h550dp-port-v13_values-h550dp-port-v13.arsc.flat
│   │   │           values-h720dp-v13_values-h720dp-v13.arsc.flat
│   │   │           values-hdpi-v4_values-hdpi-v4.arsc.flat
│   │   │           values-hi_values-hi.arsc.flat
│   │   │           values-hr_values-hr.arsc.flat
│   │   │           values-hu_values-hu.arsc.flat
│   │   │           values-hy_values-hy.arsc.flat
│   │   │           values-in_values-in.arsc.flat
│   │   │           values-is_values-is.arsc.flat
│   │   │           values-it_values-it.arsc.flat
│   │   │           values-iw_values-iw.arsc.flat
│   │   │           values-ja_values-ja.arsc.flat
│   │   │           values-ka_values-ka.arsc.flat
│   │   │           values-kk_values-kk.arsc.flat
│   │   │           values-km_values-km.arsc.flat
│   │   │           values-kn_values-kn.arsc.flat
│   │   │           values-ko_values-ko.arsc.flat
│   │   │           values-ky_values-ky.arsc.flat
│   │   │           values-land_values-land.arsc.flat
│   │   │           values-large-v4_values-large-v4.arsc.flat
│   │   │           values-ldltr-v21_values-ldltr-v21.arsc.flat
│   │   │           values-ldrtl-v17_values-ldrtl-v17.arsc.flat
│   │   │           values-lo_values-lo.arsc.flat
│   │   │           values-lt_values-lt.arsc.flat
│   │   │           values-lv_values-lv.arsc.flat
│   │   │           values-mk_values-mk.arsc.flat
│   │   │           values-ml_values-ml.arsc.flat
│   │   │           values-mn_values-mn.arsc.flat
│   │   │           values-mr_values-mr.arsc.flat
│   │   │           values-ms_values-ms.arsc.flat
│   │   │           values-my_values-my.arsc.flat
│   │   │           values-nb_values-nb.arsc.flat
│   │   │           values-ne_values-ne.arsc.flat
│   │   │           values-night-v8_values-night-v8.arsc.flat
│   │   │           values-nl_values-nl.arsc.flat
│   │   │           values-or_values-or.arsc.flat
│   │   │           values-pa_values-pa.arsc.flat
│   │   │           values-pl_values-pl.arsc.flat
│   │   │           values-port_values-port.arsc.flat
│   │   │           values-pt-rBR_values-pt-rBR.arsc.flat
│   │   │           values-pt-rPT_values-pt-rPT.arsc.flat
│   │   │           values-pt_values-pt.arsc.flat
│   │   │           values-ro_values-ro.arsc.flat
│   │   │           values-ru_values-ru.arsc.flat
│   │   │           values-si_values-si.arsc.flat
│   │   │           values-sk_values-sk.arsc.flat
│   │   │           values-sl_values-sl.arsc.flat
│   │   │           values-small-v4_values-small-v4.arsc.flat
│   │   │           values-sq_values-sq.arsc.flat
│   │   │           values-sr_values-sr.arsc.flat
│   │   │           values-sv_values-sv.arsc.flat
│   │   │           values-sw600dp-v13_values-sw600dp-v13.arsc.flat
│   │   │           values-sw_values-sw.arsc.flat
│   │   │           values-ta_values-ta.arsc.flat
│   │   │           values-te_values-te.arsc.flat
│   │   │           values-th_values-th.arsc.flat
│   │   │           values-tl_values-tl.arsc.flat
│   │   │           values-tr_values-tr.arsc.flat
│   │   │           values-uk_values-uk.arsc.flat
│   │   │           values-ur_values-ur.arsc.flat
│   │   │           values-uz_values-uz.arsc.flat
│   │   │           values-v16_values-v16.arsc.flat
│   │   │           values-v17_values-v17.arsc.flat
│   │   │           values-v18_values-v18.arsc.flat
│   │   │           values-v21_values-v21.arsc.flat
│   │   │           values-v22_values-v22.arsc.flat
│   │   │           values-v23_values-v23.arsc.flat
│   │   │           values-v24_values-v24.arsc.flat
│   │   │           values-v25_values-v25.arsc.flat
│   │   │           values-v26_values-v26.arsc.flat
│   │   │           values-v28_values-v28.arsc.flat
│   │   │           values-v31_values-v31.arsc.flat
│   │   │           values-v34_values-v34.arsc.flat
│   │   │           values-vi_values-vi.arsc.flat
│   │   │           values-w320dp-land-v13_values-w320dp-land-v13.arsc.flat
│   │   │           values-w360dp-port-v13_values-w360dp-port-v13.arsc.flat
│   │   │           values-w400dp-port-v13_values-w400dp-port-v13.arsc.flat
│   │   │           values-w600dp-land-v13_values-w600dp-land-v13.arsc.flat
│   │   │           values-watch-v20_values-watch-v20.arsc.flat
│   │   │           values-watch-v21_values-watch-v21.arsc.flat
│   │   │           values-xlarge-v4_values-xlarge-v4.arsc.flat
│   │   │           values-zh-rCN_values-zh-rCN.arsc.flat
│   │   │           values-zh-rHK_values-zh-rHK.arsc.flat
│   │   │           values-zh-rTW_values-zh-rTW.arsc.flat
│   │   │           values-zu_values-zu.arsc.flat
│   │   │           values_values.arsc.flat
│   │   │           xml_backup_rules.xml.flat
│   │   │           xml_data_extraction_rules.xml.flat
│   │   │
│   │   ├───merged_res_blame_folder
│   │   │   └───debug
│   │   │       └───out
│   │   │           ├───multi-v2
│   │   │           │       debug.json
│   │   │           │       values-af.json
│   │   │           │       values-am.json
│   │   │           │       values-ar.json
│   │   │           │       values-as.json
│   │   │           │       values-az.json
│   │   │           │       values-b+es+419.json
│   │   │           │       values-b+sr+Latn.json
│   │   │           │       values-be.json
│   │   │           │       values-bg.json
│   │   │           │       values-bn.json
│   │   │           │       values-bs.json
│   │   │           │       values-ca.json
│   │   │           │       values-cs.json
│   │   │           │       values-da.json
│   │   │           │       values-de.json
│   │   │           │       values-el.json
│   │   │           │       values-en-rAU.json
│   │   │           │       values-en-rCA.json
│   │   │           │       values-en-rGB.json
│   │   │           │       values-en-rIN.json
│   │   │           │       values-en-rXC.json
│   │   │           │       values-es-rUS.json
│   │   │           │       values-es.json
│   │   │           │       values-et.json
│   │   │           │       values-eu.json
│   │   │           │       values-fa.json
│   │   │           │       values-fi.json
│   │   │           │       values-fr-rCA.json
│   │   │           │       values-fr.json
│   │   │           │       values-gl.json
│   │   │           │       values-gu.json
│   │   │           │       values-h320dp-port-v13.json
│   │   │           │       values-h360dp-land-v13.json
│   │   │           │       values-h480dp-land-v13.json
│   │   │           │       values-h550dp-port-v13.json
│   │   │           │       values-h720dp-v13.json
│   │   │           │       values-hdpi-v4.json
│   │   │           │       values-hi.json
│   │   │           │       values-hr.json
│   │   │           │       values-hu.json
│   │   │           │       values-hy.json
│   │   │           │       values-in.json
│   │   │           │       values-is.json
│   │   │           │       values-it.json
│   │   │           │       values-iw.json
│   │   │           │       values-ja.json
│   │   │           │       values-ka.json
│   │   │           │       values-kk.json
│   │   │           │       values-km.json
│   │   │           │       values-kn.json
│   │   │           │       values-ko.json
│   │   │           │       values-ky.json
│   │   │           │       values-land.json
│   │   │           │       values-large-v4.json
│   │   │           │       values-ldltr-v21.json
│   │   │           │       values-ldrtl-v17.json
│   │   │           │       values-lo.json
│   │   │           │       values-lt.json
│   │   │           │       values-lv.json
│   │   │           │       values-mk.json
│   │   │           │       values-ml.json
│   │   │           │       values-mn.json
│   │   │           │       values-mr.json
│   │   │           │       values-ms.json
│   │   │           │       values-my.json
│   │   │           │       values-nb.json
│   │   │           │       values-ne.json
│   │   │           │       values-night-v8.json
│   │   │           │       values-nl.json
│   │   │           │       values-or.json
│   │   │           │       values-pa.json
│   │   │           │       values-pl.json
│   │   │           │       values-port.json
│   │   │           │       values-pt-rBR.json
│   │   │           │       values-pt-rPT.json
│   │   │           │       values-pt.json
│   │   │           │       values-ro.json
│   │   │           │       values-ru.json
│   │   │           │       values-si.json
│   │   │           │       values-sk.json
│   │   │           │       values-sl.json
│   │   │           │       values-small-v4.json
│   │   │           │       values-sq.json
│   │   │           │       values-sr.json
│   │   │           │       values-sv.json
│   │   │           │       values-sw.json
│   │   │           │       values-sw600dp-v13.json
│   │   │           │       values-ta.json
│   │   │           │       values-te.json
│   │   │           │       values-th.json
│   │   │           │       values-tl.json
│   │   │           │       values-tr.json
│   │   │           │       values-uk.json
│   │   │           │       values-ur.json
│   │   │           │       values-uz.json
│   │   │           │       values-v16.json
│   │   │           │       values-v17.json
│   │   │           │       values-v18.json
│   │   │           │       values-v21.json
│   │   │           │       values-v22.json
│   │   │           │       values-v23.json
│   │   │           │       values-v24.json
│   │   │           │       values-v25.json
│   │   │           │       values-v26.json
│   │   │           │       values-v28.json
│   │   │           │       values-v31.json
│   │   │           │       values-v34.json
│   │   │           │       values-vi.json
│   │   │           │       values-w320dp-land-v13.json
│   │   │           │       values-w360dp-port-v13.json
│   │   │           │       values-w400dp-port-v13.json
│   │   │           │       values-w600dp-land-v13.json
│   │   │           │       values-watch-v20.json
│   │   │           │       values-watch-v21.json
│   │   │           │       values-xlarge-v4.json
│   │   │           │       values-zh-rCN.json
│   │   │           │       values-zh-rHK.json
│   │   │           │       values-zh-rTW.json
│   │   │           │       values-zu.json
│   │   │           │       values.json
│   │   │           │
│   │   │           └───single
│   │   │                   debug.json
│   │   │                   layout.json
│   │   │
│   │   ├───merged_shaders
│   │   │   └───debug
│   │   │       └───out
│   │   ├───mixed_scope_dex_archive
│   │   │   └───debug
│   │   │       └───out
│   │   ├───navigation_json
│   │   │   └───debug
│   │   │           navigation.json
│   │   │
│   │   ├───packaged_manifests
│   │   │   └───debug
│   │   │           AndroidManifest.xml
│   │   │           output-metadata.json
│   │   │
│   │   ├───packaged_res
│   │   │   └───debug
│   │   │       ├───drawable
│   │   │       │       avatar_placeholder.xml
│   │   │       │       bg_avatar.xml
│   │   │       │       bg_badge.xml
│   │   │       │       bg_btn_gradient.xml
│   │   │       │       bg_card.xml
│   │   │       │       bg_card_gradient.xml
│   │   │       │       bg_chat_me.xml
│   │   │       │       bg_chat_other.xml
│   │   │       │       bg_circle.xml
│   │   │       │       bg_dot.xml
│   │   │       │       bg_role_selected.xml
│   │   │       │       bg_role_unselected.xml
│   │   │       │       bg_search.xml
│   │   │       │       bg_splash_gradient.xml
│   │   │       │       bg_status_badge.xml
│   │   │       │       bg_tab.xml
│   │   │       │       bg_unread.xml
│   │   │       │       divider.xml
│   │   │       │       ic_activity.xml
│   │   │       │       ic_calendar.xml
│   │   │       │       ic_chat.xml
│   │   │       │       ic_check.xml
│   │   │       │       ic_comment.xml
│   │   │       │       ic_filter.xml
│   │   │       │       ic_home.xml
│   │   │       │       ic_internship.xml
│   │   │       │       ic_launcher_background.xml
│   │   │       │       ic_launcher_foreground.xml
│   │   │       │       ic_like.xml
│   │   │       │       ic_log.xml
│   │   │       │       ic_message.xml
│   │   │       │       ic_onboarding_01.jpg
│   │   │       │       ic_onboarding_02.jpg
│   │   │       │       ic_onboarding_03.jpg
│   │   │       │       ic_onboarding_04.jpg
│   │   │       │       ic_profile.jpg
│   │   │       │       ic_report.xml
│   │   │       │       ic_search.xml
│   │   │       │       ic_send.xml
│   │   │       │       ic_sort.xml
│   │   │       │       progress_internship.xml
│   │   │       │       status_badge.xml
│   │   │       │       tab_active.xml
│   │   │       │
│   │   │       ├───layout
│   │   │       │       activity_admin_dashboard.xml
│   │   │       │       activity_auth_container.xml
│   │   │       │       activity_evaluation_detail.xml
│   │   │       │       activity_internship_detail.xml
│   │   │       │       activity_login.xml
│   │   │       │       activity_main.xml
│   │   │       │       activity_onboarding.xml
│   │   │       │       activity_otp.xml
│   │   │       │       activity_otp_verification.xml
│   │   │       │       activity_register.xml
│   │   │       │       activity_role_selection.xml
│   │   │       │       activity_splash.xml
│   │   │       │       fragment_activity_feed.xml
│   │   │       │       fragment_analytics.xml
│   │   │       │       fragment_change_password.xml
│   │   │       │       fragment_chat.xml
│   │   │       │       fragment_chat_detail.xml
│   │   │       │       fragment_daily_log.xml
│   │   │       │       fragment_edit_profile.xml
│   │   │       │       fragment_evaluation.xml
│   │   │       │       fragment_home.xml
│   │   │       │       fragment_internship.xml
│   │   │       │       fragment_profile.xml
│   │   │       │       fragment_setting.xml
│   │   │       │       fragment_user_management.xml
│   │   │       │       fragment_weekly_report.xml
│   │   │       │       item_chat.xml
│   │   │       │       item_evaluation.xml
│   │   │       │       item_feed.xml
│   │   │       │       item_home_menu.xml
│   │   │       │       item_home_task.xml
│   │   │       │       item_internship.xml
│   │   │       │       item_message_me.xml
│   │   │       │       item_message_other.xml
│   │   │       │       item_onboarding.xml
│   │   │       │       item_user.xml
│   │   │       │
│   │   │       ├───menu
│   │   │       │       bottom_nav_menu.xml
│   │   │       │       menu_chat_filter.xml
│   │   │       │       menu_main.xml
│   │   │       │
│   │   │       ├───mipmap-anydpi-v26
│   │   │       │       ic_launcher.xml
│   │   │       │       ic_launcher_round.xml
│   │   │       │
│   │   │       ├───mipmap-hdpi-v4
│   │   │       │       ic_launcher.webp
│   │   │       │       ic_launcher_round.webp
│   │   │       │
│   │   │       ├───mipmap-mdpi-v4
│   │   │       │       ic_launcher.webp
│   │   │       │       ic_launcher_round.webp
│   │   │       │
│   │   │       ├───mipmap-xhdpi-v4
│   │   │       │       ic_launcher.webp
│   │   │       │       ic_launcher_round.webp
│   │   │       │
│   │   │       ├───mipmap-xxhdpi-v4
│   │   │       │       ic_launcher.webp
│   │   │       │       ic_launcher_round.webp
│   │   │       │
│   │   │       ├───mipmap-xxxhdpi-v4
│   │   │       │       ic_launcher.webp
│   │   │       │       ic_launcher_round.webp
│   │   │       │
│   │   │       ├───navigation
│   │   │       │       nav_graph.xml
│   │   │       │
│   │   │       ├───values
│   │   │       │       values.xml
│   │   │       │
│   │   │       ├───values-night-v8
│   │   │       │       values-night-v8.xml
│   │   │       │
│   │   │       └───xml
│   │   │               backup_rules.xml
│   │   │               data_extraction_rules.xml
│   │   │
│   │   ├───processed_res
│   │   │   └───debug
│   │   │       └───out
│   │   │               output-metadata.json
│   │   │               resources-debug.ap_
│   │   │
│   │   ├───project_dex_archive
│   │   │   └───debug
│   │   │       └───out
│   │   │           │   209111bc399d8f3933d39d286b5edb30627241966b585da6cc4f0813f408852c_0.jar
│   │   │           │   209111bc399d8f3933d39d286b5edb30627241966b585da6cc4f0813f408852c_1.jar
│   │   │           │   209111bc399d8f3933d39d286b5edb30627241966b585da6cc4f0813f408852c_2.jar
│   │   │           │   209111bc399d8f3933d39d286b5edb30627241966b585da6cc4f0813f408852c_3.jar
│   │   │           │
│   │   │           ├───dagger
│   │   │           │   └───hilt
│   │   │           │       └───internal
│   │   │           │           ├───aggregatedroot
│   │   │           │           │   └───codegen
│   │   │           │           │           _id_antasari_internbridge_230104040213_InternBridgeApp.dex
│   │   │           │           │
│   │   │           │           └───processedrootsentinel
│   │   │           │               └───codegen
│   │   │           │                       _id_antasari_internbridge_230104040213_InternBridgeApp.dex
│   │   │           │
│   │   │           ├───hilt_aggregated_deps
│   │   │           │       _id_antasari_internbridge_230104040213_core_di_DatabaseModule.dex
│   │   │           │       _id_antasari_internbridge_230104040213_InternBridgeApp_GeneratedInjector.dex
│   │   │           │
│   │   │           └───id
│   │   │               └───antasari
│   │   │                   └───internbridge_230104040213
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCImpl$SwitchingProvider.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ActivityRetainedCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$Builder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$FragmentCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ServiceCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$SingletonCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewModelCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCBuilder.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC$ViewWithFragmentCImpl.dex
│   │   │                       │   DaggerInternBridgeApp_HiltComponents_SingletonC.dex
│   │   │                       │   Hilt_InternBridgeApp$1.dex
│   │   │                       │   Hilt_InternBridgeApp.dex
│   │   │                       │   InternBridgeApp.dex
│   │   │                       │   InternBridgeApp_ComponentTreeDeps.dex
│   │   │                       │   InternBridgeApp_GeneratedInjector.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityRetainedC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityRetainedC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ActivityRetainedCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$FragmentC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$FragmentC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$FragmentCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ServiceC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ServiceC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ServiceCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$SingletonC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewModelC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewModelC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewModelCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewWithFragmentC$Builder.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewWithFragmentC.dex
│   │   │                       │   InternBridgeApp_HiltComponents$ViewWithFragmentCBuilderModule.dex
│   │   │                       │   InternBridgeApp_HiltComponents.dex
│   │   │                       │   MainActivity.dex
│   │   │                       │
│   │   │                       ├───admin
│   │   │                       │       AdminDashboardActivity$observeViewModel$1.dex
│   │   │                       │       AdminDashboardActivity$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │       AdminDashboardActivity$setupRecyclerView$1.dex
│   │   │                       │       AdminDashboardActivity$special$$inlined$viewModels$default$1.dex
│   │   │                       │       AdminDashboardActivity$special$$inlined$viewModels$default$2.dex
│   │   │                       │       AdminDashboardActivity$special$$inlined$viewModels$default$3.dex
│   │   │                       │       AdminDashboardActivity.dex
│   │   │                       │       AdminViewModel.dex
│   │   │                       │       UserManagementAdapter$Companion$DIFF_CALLBACK$1.dex
│   │   │                       │       UserManagementAdapter$Companion.dex
│   │   │                       │       UserManagementAdapter$ViewHolder.dex
│   │   │                       │       UserManagementAdapter.dex
│   │   │                       │       UserManagementFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │       UserManagementFragment$setupObservers$1.dex
│   │   │                       │       UserManagementFragment$setupRecyclerView$1.dex
│   │   │                       │       UserManagementFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │       UserManagementFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │       UserManagementFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │       UserManagementFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │       UserManagementFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │       UserManagementFragment.dex
│   │   │                       │
│   │   │                       ├───analytics
│   │   │                       │       AnalyticsFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │       AnalyticsFragment$setupObservers$1.dex
│   │   │                       │       AnalyticsFragment$setupObservers$2.dex
│   │   │                       │       AnalyticsFragment$setupObservers$3.dex
│   │   │                       │       AnalyticsFragment$setupObservers$4.dex
│   │   │                       │       AnalyticsFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │       AnalyticsFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │       AnalyticsFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │       AnalyticsFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │       AnalyticsFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │       AnalyticsFragment.dex
│   │   │                       │       AnalyticsViewModel.dex
│   │   │                       │
│   │   │                       ├───auth
│   │   │                       │   ├───login
│   │   │                       │   │       LoginActivity$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │       LoginActivity$setupObservers$1.dex
│   │   │                       │   │       LoginActivity$setupObservers$2.dex
│   │   │                       │   │       LoginActivity$setupObservers$3.dex
│   │   │                       │   │       LoginActivity$setupObservers$4.dex
│   │   │                       │   │       LoginActivity$setupObservers$5.dex
│   │   │                       │   │       LoginActivity$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │       LoginActivity$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │       LoginActivity$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │       LoginActivity.dex
│   │   │                       │   │       LoginViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───onboarding
│   │   │                       │   │       OnboardingActivity$pageChangeCallback$1.dex
│   │   │                       │   │       OnboardingActivity.dex
│   │   │                       │   │       OnboardingAdapter$OnboardingViewHolder.dex
│   │   │                       │   │       OnboardingAdapter.dex
│   │   │                       │   │       OnboardingItem.dex
│   │   │                       │   │
│   │   │                       │   ├───register
│   │   │                       │   │       RegisterActivity$formWatcher$1.dex
│   │   │                       │   │       RegisterActivity.dex
│   │   │                       │   │       RegisterViewModel$RegisterState$Error.dex
│   │   │                       │   │       RegisterViewModel$RegisterState$Idle.dex
│   │   │                       │   │       RegisterViewModel$RegisterState$Loading.dex
│   │   │                       │   │       RegisterViewModel$RegisterState$Success.dex
│   │   │                       │   │       RegisterViewModel$RegisterState.dex
│   │   │                       │   │       RegisterViewModel$submitRegister$1.dex
│   │   │                       │   │       RegisterViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───role
│   │   │                       │   │       RoleSelectionActivity$Companion.dex
│   │   │                       │   │       RoleSelectionActivity$UserRole.dex
│   │   │                       │   │       RoleSelectionActivity$WhenMappings.dex
│   │   │                       │   │       RoleSelectionActivity.dex
│   │   │                       │   │
│   │   │                       │   ├───splash
│   │   │                       │   │       SplashActivity.dex
│   │   │                       │   │       SplashNavigation$ToAdminDashboard.dex
│   │   │                       │   │       SplashNavigation$ToIndustryHome.dex
│   │   │                       │   │       SplashNavigation$ToLecturerHome.dex
│   │   │                       │   │       SplashNavigation$ToLogin.dex
│   │   │                       │   │       SplashNavigation$ToStudentHome.dex
│   │   │                       │   │       SplashNavigation.dex
│   │   │                       │   │       SplashViewModel$forceLogout$1.dex
│   │   │                       │   │       SplashViewModel$routeUser$1.dex
│   │   │                       │   │       SplashViewModel$start$1.dex
│   │   │                       │   │       SplashViewModel.dex
│   │   │                       │   │
│   │   │                       │   └───verification
│   │   │                       │           OtpVerificationActivity.dex
│   │   │                       │
│   │   │                       ├───core
│   │   │                       │   ├───base
│   │   │                       │   │       BaseActivity.dex
│   │   │                       │   │       BaseFragment.dex
│   │   │                       │   │       BaseViewModel$launch$1.dex
│   │   │                       │   │       BaseViewModel$launchWithLoading$1.dex
│   │   │                       │   │       BaseViewModel$special$$inlined$CoroutineExceptionHandler$1.dex
│   │   │                       │   │       BaseViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───database
│   │   │                       │   │       AppDatabase$Companion.dex
│   │   │                       │   │       AppDatabase.dex
│   │   │                       │   │       AppDatabase_Impl$1.dex
│   │   │                       │   │       AppDatabase_Impl.dex
│   │   │                       │   │       Converters.dex
│   │   │                       │   │       DatabaseConverters.dex
│   │   │                       │   │       EvaluationDao.dex
│   │   │                       │   │       EvaluationDao_Impl$1.dex
│   │   │                       │   │       EvaluationDao_Impl$2.dex
│   │   │                       │   │       EvaluationDao_Impl$3.dex
│   │   │                       │   │       EvaluationDao_Impl$4.dex
│   │   │                       │   │       EvaluationDao_Impl.dex
│   │   │                       │   │       EvaluationEntity.dex
│   │   │                       │   │       InternshipDao.dex
│   │   │                       │   │       InternshipDao_Impl$1.dex
│   │   │                       │   │       InternshipDao_Impl$2.dex
│   │   │                       │   │       InternshipDao_Impl$3.dex
│   │   │                       │   │       InternshipDao_Impl$4.dex
│   │   │                       │   │       InternshipDao_Impl.dex
│   │   │                       │   │       InternshipEntity.dex
│   │   │                       │   │       MessageDao.dex
│   │   │                       │   │       MessageDao_Impl$1.dex
│   │   │                       │   │       MessageDao_Impl$2.dex
│   │   │                       │   │       MessageDao_Impl$3.dex
│   │   │                       │   │       MessageDao_Impl$4.dex
│   │   │                       │   │       MessageDao_Impl.dex
│   │   │                       │   │       MessageEntity.dex
│   │   │                       │   │       ReportDao.dex
│   │   │                       │   │       ReportDao_Impl$1.dex
│   │   │                       │   │       ReportDao_Impl$2.dex
│   │   │                       │   │       ReportDao_Impl$3.dex
│   │   │                       │   │       ReportDao_Impl$4.dex
│   │   │                       │   │       ReportDao_Impl.dex
│   │   │                       │   │       ReportEntity.dex
│   │   │                       │   │       UserDao.dex
│   │   │                       │   │       UserDao_Impl$1.dex
│   │   │                       │   │       UserDao_Impl$2.dex
│   │   │                       │   │       UserDao_Impl$3.dex
│   │   │                       │   │       UserDao_Impl.dex
│   │   │                       │   │       UserEntity.dex
│   │   │                       │   │
│   │   │                       │   ├───di
│   │   │                       │   │       AppModule.dex
│   │   │                       │   │       DatabaseModule.dex
│   │   │                       │   │       DatabaseModule_ProvideDatabaseFactory.dex
│   │   │                       │   │       NetworkModule.dex
│   │   │                       │   │
│   │   │                       │   ├───network
│   │   │                       │   │       ApiClient$okHttpClient$2.dex
│   │   │                       │   │       ApiClient$retrofit$2.dex
│   │   │                       │   │       ApiClient.dex
│   │   │                       │   │       ApiResponse$Companion.dex
│   │   │                       │   │       ApiResponse$Empty.dex
│   │   │                       │   │       ApiResponse$Error.dex
│   │   │                       │   │       ApiResponse$Loading.dex
│   │   │                       │   │       ApiResponse$Success.dex
│   │   │                       │   │       ApiResponse.dex
│   │   │                       │   │       ApiService.dex
│   │   │                       │   │
│   │   │                       │   ├───security
│   │   │                       │   │       AuthInterceptor.dex
│   │   │                       │   │       EncryptionHelper.dex
│   │   │                       │   │       SecureDataStore$clearAll$2.dex
│   │   │                       │   │       SecureDataStore$Companion.dex
│   │   │                       │   │       SecureDataStore$debugAll$2.dex
│   │   │                       │   │       SecureDataStore$getBoolean$2.dex
│   │   │                       │   │       SecureDataStore$getInt$2.dex
│   │   │                       │   │       SecureDataStore$getString$2.dex
│   │   │                       │   │       SecureDataStore$putBoolean$2.dex
│   │   │                       │   │       SecureDataStore$putInt$2.dex
│   │   │                       │   │       SecureDataStore$putString$2.dex
│   │   │                       │   │       SecureDataStore$remove$2.dex
│   │   │                       │   │       SecureDataStore.dex
│   │   │                       │   │       SessionManager$Companion.dex
│   │   │                       │   │       SessionManager.dex
│   │   │                       │   │
│   │   │                       │   └───utils
│   │   │                       │           Constants.dex
│   │   │                       │           DateUtils.dex
│   │   │                       │           ExtensionsKt.dex
│   │   │                       │           ToastExtKt.dex
│   │   │                       │           ValidationUtils.dex
│   │   │                       │
│   │   │                       ├───databinding
│   │   │                       │       ActivityAdminDashboardBinding.dex
│   │   │                       │       ActivityAuthContainerBinding.dex
│   │   │                       │       ActivityEvaluationDetailBinding.dex
│   │   │                       │       ActivityInternshipDetailBinding.dex
│   │   │                       │       ActivityLoginBinding.dex
│   │   │                       │       ActivityMainBinding.dex
│   │   │                       │       ActivityOnboardingBinding.dex
│   │   │                       │       ActivityOtpBinding.dex
│   │   │                       │       ActivityOtpVerificationBinding.dex
│   │   │                       │       ActivityRegisterBinding.dex
│   │   │                       │       ActivityRoleSelectionBinding.dex
│   │   │                       │       ActivitySplashBinding.dex
│   │   │                       │       FragmentActivityFeedBinding.dex
│   │   │                       │       FragmentAnalyticsBinding.dex
│   │   │                       │       FragmentChangePasswordBinding.dex
│   │   │                       │       FragmentChatBinding.dex
│   │   │                       │       FragmentChatDetailBinding.dex
│   │   │                       │       FragmentDailyLogBinding.dex
│   │   │                       │       FragmentEditProfileBinding.dex
│   │   │                       │       FragmentEvaluationBinding.dex
│   │   │                       │       FragmentHomeBinding.dex
│   │   │                       │       FragmentInternshipBinding.dex
│   │   │                       │       FragmentProfileBinding.dex
│   │   │                       │       FragmentSettingBinding.dex
│   │   │                       │       FragmentUserManagementBinding.dex
│   │   │                       │       FragmentWeeklyReportBinding.dex
│   │   │                       │       ItemChatBinding.dex
│   │   │                       │       ItemEvaluationBinding.dex
│   │   │                       │       ItemFeedBinding.dex
│   │   │                       │       ItemHomeMenuBinding.dex
│   │   │                       │       ItemHomeTaskBinding.dex
│   │   │                       │       ItemInternshipBinding.dex
│   │   │                       │       ItemMessageMeBinding.dex
│   │   │                       │       ItemMessageOtherBinding.dex
│   │   │                       │       ItemOnboardingBinding.dex
│   │   │                       │       ItemUserBinding.dex
│   │   │                       │
│   │   │                       ├───evaluation
│   │   │                       │       EvaluationAdapter$Companion$DiffCallback$1.dex
│   │   │                       │       EvaluationAdapter$Companion.dex
│   │   │                       │       EvaluationAdapter$ViewHolder.dex
│   │   │                       │       EvaluationAdapter.dex
│   │   │                       │       EvaluationDetailActivity$onCreate$1.dex
│   │   │                       │       EvaluationDetailActivity$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │       EvaluationDetailActivity$special$$inlined$viewModels$default$1.dex
│   │   │                       │       EvaluationDetailActivity$special$$inlined$viewModels$default$2.dex
│   │   │                       │       EvaluationDetailActivity$special$$inlined$viewModels$default$3.dex
│   │   │                       │       EvaluationDetailActivity.dex
│   │   │                       │       EvaluationFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │       EvaluationFragment$setupObservers$1.dex
│   │   │                       │       EvaluationFragment$setupObservers$2.dex
│   │   │                       │       EvaluationFragment$setupView$1.dex
│   │   │                       │       EvaluationFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │       EvaluationFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │       EvaluationFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │       EvaluationFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │       EvaluationFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │       EvaluationFragment.dex
│   │   │                       │       EvaluationViewModel.dex
│   │   │                       │
│   │   │                       ├───main
│   │   │                       │   │   MainActivity$setupBackHandler$1.dex
│   │   │                       │   │   MainActivity.dex
│   │   │                       │   │
│   │   │                       │   ├───activity
│   │   │                       │   │       ActivityFeed.dex
│   │   │                       │   │       ActivityFeedAdapter$FeedDiffCallback.dex
│   │   │                       │   │       ActivityFeedAdapter$FeedViewHolder.dex
│   │   │                       │   │       ActivityFeedAdapter.dex
│   │   │                       │   │       ActivityFeedFragment$onViewCreated$1.dex
│   │   │                       │   │       ActivityFeedFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │       ActivityFeedFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │       ActivityFeedFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │       ActivityFeedFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │       ActivityFeedFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │       ActivityFeedFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │       ActivityFeedFragment.dex
│   │   │                       │   │       ActivityViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───auth
│   │   │                       │   │       ChangePasswordFragment.dex
│   │   │                       │   │
│   │   │                       │   ├───home
│   │   │                       │   │       HomeFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │       HomeFragment$setupObservers$1.dex
│   │   │                       │   │       HomeFragment$setupObservers$2.dex
│   │   │                       │   │       HomeFragment$setupView$1.dex
│   │   │                       │   │       HomeFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │       HomeFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │       HomeFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │       HomeFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │       HomeFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │       HomeFragment.dex
│   │   │                       │   │       HomeMenu.dex
│   │   │                       │   │       HomeMenuAdapter$Diff.dex
│   │   │                       │   │       HomeMenuAdapter$ViewHolder.dex
│   │   │                       │   │       HomeMenuAdapter.dex
│   │   │                       │   │       HomeTask.dex
│   │   │                       │   │       HomeTaskAdapter$Diff.dex
│   │   │                       │   │       HomeTaskAdapter$ViewHolder.dex
│   │   │                       │   │       HomeTaskAdapter.dex
│   │   │                       │   │       HomeViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───internship
│   │   │                       │   │       InternshipAdapter$Diff.dex
│   │   │                       │   │       InternshipAdapter$ViewHolder.dex
│   │   │                       │   │       InternshipAdapter.dex
│   │   │                       │   │       InternshipDetailActivity.dex
│   │   │                       │   │       InternshipFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │       InternshipFragment$setupObservers$1.dex
│   │   │                       │   │       InternshipFragment$setupView$1.dex
│   │   │                       │   │       InternshipFragment$setupView$2.dex
│   │   │                       │   │       InternshipFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │       InternshipFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │       InternshipFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │       InternshipFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │       InternshipFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │       InternshipFragment.dex
│   │   │                       │   │       InternshipViewModel.dex
│   │   │                       │   │
│   │   │                       │   ├───message
│   │   │                       │   │   ├───detail
│   │   │                       │   │   │       ChatDetailFragment$onViewCreated$$inlined$addTextChangedListener$default$1.dex
│   │   │                       │   │   │       ChatDetailFragment$onViewCreated$2.dex
│   │   │                       │   │   │       ChatDetailFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │   │       ChatDetailFragment.dex
│   │   │                       │   │   │       ChatDetailViewModel.dex
│   │   │                       │   │   │       MessageAdapter$MessageViewHolder.dex
│   │   │                       │   │   │       MessageAdapter.dex
│   │   │                       │   │   │       MessageBubbleType.dex
│   │   │                       │   │   │
│   │   │                       │   │   ├───list
│   │   │                       │   │   │       ChatAdapter$ChatViewHolder.dex
│   │   │                       │   │   │       ChatAdapter.dex
│   │   │                       │   │   │       ChatFragment$onViewCreated$$inlined$addTextChangedListener$default$1.dex
│   │   │                       │   │   │       ChatFragment$onViewCreated$1.dex
│   │   │                       │   │   │       ChatFragment$onViewCreated$adapter$1.dex
│   │   │                       │   │   │       ChatFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │   │       ChatFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │   │       ChatFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │   │       ChatFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │   │       ChatFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │   │       ChatFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │   │       ChatFragment.dex
│   │   │                       │   │   │       ChatViewModel$sortByDate$$inlined$sortedByDescending$1.dex
│   │   │                       │   │   │       ChatViewModel$sortByName$$inlined$sortedBy$1.dex
│   │   │                       │   │   │       ChatViewModel.dex
│   │   │                       │   │   │
│   │   │                       │   │   ├───repository
│   │   │                       │   │   │       ChatRepository.dex
│   │   │                       │   │   │
│   │   │                       │   │   └───ui
│   │   │                       │   │           ChatUiState.dex
│   │   │                       │   │
│   │   │                       │   ├───profile
│   │   │                       │   │   │   ProfileAction$ChangePassword.dex
│   │   │                       │   │   │   ProfileAction$EditProfile.dex
│   │   │                       │   │   │   ProfileAction$Logout.dex
│   │   │                       │   │   │   ProfileAction$OpenSettings.dex
│   │   │                       │   │   │   ProfileAction.dex
│   │   │                       │   │   │   ProfileFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                       │   │   │   ProfileFragment$setupObservers$1.dex
│   │   │                       │   │   │   ProfileFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │   │   │   ProfileFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │   │   │   ProfileFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │   │   │   ProfileFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │   │   │   ProfileFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │   │   │   ProfileFragment.dex
│   │   │                       │   │   │   ProfileMapper.dex
│   │   │                       │   │   │   ProfileUiState.dex
│   │   │                       │   │   │   ProfileViewModel.dex
│   │   │                       │   │   │
│   │   │                       │   │   └───edit
│   │   │                       │   │           EditProfileFragment.dex
│   │   │                       │   │
│   │   │                       │   └───settings
│   │   │                       │           SettingPreferences$Companion.dex
│   │   │                       │           SettingPreferences$reset$2.dex
│   │   │                       │           SettingPreferences$setAutoSync$2.dex
│   │   │                       │           SettingPreferences$setDarkMode$2.dex
│   │   │                       │           SettingPreferences$setNotification$2.dex
│   │   │                       │           SettingPreferences$setShowAchievement$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$1$2$1.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$1$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$1.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$2$2$1.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$2$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$3$2$1.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$3$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$3.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$4$2$1.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$4$2.dex
│   │   │                       │           SettingPreferences$special$$inlined$map$4.dex
│   │   │                       │           SettingPreferences.dex
│   │   │                       │           SettingPreferencesKt.dex
│   │   │                       │           SettingsFragment$setupObservers$1$1.dex
│   │   │                       │           SettingsFragment$setupObservers$1.dex
│   │   │                       │           SettingsFragment$setupObservers$2$1.dex
│   │   │                       │           SettingsFragment$setupObservers$2.dex
│   │   │                       │           SettingsFragment$setupObservers$3$1.dex
│   │   │                       │           SettingsFragment$setupObservers$3.dex
│   │   │                       │           SettingsFragment$setupObservers$4$1.dex
│   │   │                       │           SettingsFragment$setupObservers$4.dex
│   │   │                       │           SettingsFragment$special$$inlined$viewModels$default$1.dex
│   │   │                       │           SettingsFragment$special$$inlined$viewModels$default$2.dex
│   │   │                       │           SettingsFragment$special$$inlined$viewModels$default$3.dex
│   │   │                       │           SettingsFragment$special$$inlined$viewModels$default$4.dex
│   │   │                       │           SettingsFragment$special$$inlined$viewModels$default$5.dex
│   │   │                       │           SettingsFragment$viewModel$2.dex
│   │   │                       │           SettingsFragment.dex
│   │   │                       │           SettingsViewModel$resetSettings$1.dex
│   │   │                       │           SettingsViewModel$setAutoSync$1.dex
│   │   │                       │           SettingsViewModel$setDarkMode$1.dex
│   │   │                       │           SettingsViewModel$setNotification$1.dex
│   │   │                       │           SettingsViewModel$setShowAchievement$1.dex
│   │   │                       │           SettingsViewModel.dex
│   │   │                       │           SettingViewModelFactory.dex
│   │   │                       │
│   │   │                       ├───model
│   │   │                       │       ChatRoom.dex
│   │   │                       │       ChatUser.dex
│   │   │                       │       Evaluation.dex
│   │   │                       │       Internship.dex
│   │   │                       │       InternshipStatus.dex
│   │   │                       │       Message.dex
│   │   │                       │       Report.dex
│   │   │                       │       ReportStatus.dex
│   │   │                       │       ReportType.dex
│   │   │                       │       User.dex
│   │   │                       │       UserRole.dex
│   │   │                       │
│   │   │                       └───reporting
│   │   │                               DailyLog.dex
│   │   │                               DailyLogFragment$sam$androidx_lifecycle_Observer$0.dex
│   │   │                               DailyLogFragment$setupObservers$1.dex
│   │   │                               DailyLogFragment$special$$inlined$viewModels$default$1.dex
│   │   │                               DailyLogFragment$special$$inlined$viewModels$default$2.dex
│   │   │                               DailyLogFragment$special$$inlined$viewModels$default$3.dex
│   │   │                               DailyLogFragment$special$$inlined$viewModels$default$4.dex
│   │   │                               DailyLogFragment$special$$inlined$viewModels$default$5.dex
│   │   │                               DailyLogFragment.dex
│   │   │                               ReportViewModel.dex
│   │   │                               WeeklyReportFragment.dex
│   │   │
│   │   ├───runtime_symbol_list
│   │   │   └───debug
│   │   │           R.txt
│   │   │
│   │   ├───signing_config_versions
│   │   │   └───debug
│   │   │           signing-config-versions.json
│   │   │
│   │   ├───source_set_path_map
│   │   │   └───debug
│   │   │           file-map.txt
│   │   │
│   │   ├───stable_resource_ids_file
│   │   │   └───debug
│   │   │           stableIds.txt
│   │   │
│   │   ├───stripped_native_libs
│   │   │   └───debug
│   │   │       └───out
│   │   │           └───lib
│   │   │               ├───arm64-v8a
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               ├───armeabi-v7a
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               ├───x86
│   │   │               │       libdatastore_shared_counter.so
│   │   │               │
│   │   │               └───x86_64
│   │   │                       libdatastore_shared_counter.so
│   │   │
│   │   ├───sub_project_dex_archive
│   │   │   └───debug
│   │   │       └───out
│   │   ├───symbol_list_with_package_name
│   │   │   └───debug
│   │   │           package-aware-r.txt
│   │   │
│   │   ├───validate_signing_config
│   │   │   └───debug
│   │   └───variant_model
│   │       └───debug
│   │               variant_model.json
│   │
│   ├───kotlin
│   │   ├───compileDebugKotlin
│   │   │   ├───cacheable
│   │   │   │   │   last-build.bin
│   │   │   │   │
│   │   │   │   └───caches-jvm
│   │   │   │       ├───inputs
│   │   │   │       │       source-to-output.tab
│   │   │   │       │       source-to-output.tab.keystream
│   │   │   │       │       source-to-output.tab.keystream.len
│   │   │   │       │       source-to-output.tab.len
│   │   │   │       │       source-to-output.tab.values
│   │   │   │       │       source-to-output.tab.values.at
│   │   │   │       │       source-to-output.tab.values.s
│   │   │   │       │       source-to-output.tab_i
│   │   │   │       │       source-to-output.tab_i.len
│   │   │   │       │
│   │   │   │       ├───jvm
│   │   │   │       │   └───kotlin
│   │   │   │       │           class-attributes.tab
│   │   │   │       │           class-attributes.tab.keystream
│   │   │   │       │           class-attributes.tab.keystream.len
│   │   │   │       │           class-attributes.tab.len
│   │   │   │       │           class-attributes.tab.values.at
│   │   │   │       │           class-attributes.tab_i
│   │   │   │       │           class-attributes.tab_i.len
│   │   │   │       │           class-fq-name-to-source.tab
│   │   │   │       │           class-fq-name-to-source.tab.keystream
│   │   │   │       │           class-fq-name-to-source.tab.keystream.len
│   │   │   │       │           class-fq-name-to-source.tab.len
│   │   │   │       │           class-fq-name-to-source.tab.values
│   │   │   │       │           class-fq-name-to-source.tab.values.at
│   │   │   │       │           class-fq-name-to-source.tab.values.s
│   │   │   │       │           class-fq-name-to-source.tab_i
│   │   │   │       │           class-fq-name-to-source.tab_i.len
│   │   │   │       │           constants.tab
│   │   │   │       │           constants.tab.keystream
│   │   │   │       │           constants.tab.keystream.len
│   │   │   │       │           constants.tab.len
│   │   │   │       │           constants.tab.values.at
│   │   │   │       │           constants.tab_i
│   │   │   │       │           constants.tab_i.len
│   │   │   │       │           internal-name-to-source.tab
│   │   │   │       │           internal-name-to-source.tab.keystream
│   │   │   │       │           internal-name-to-source.tab.keystream.len
│   │   │   │       │           internal-name-to-source.tab.len
│   │   │   │       │           internal-name-to-source.tab.values
│   │   │   │       │           internal-name-to-source.tab.values.at
│   │   │   │       │           internal-name-to-source.tab.values.s
│   │   │   │       │           internal-name-to-source.tab_i
│   │   │   │       │           internal-name-to-source.tab_i.len
│   │   │   │       │           java-sources-proto-map.tab
│   │   │   │       │           java-sources-proto-map.tab.keystream
│   │   │   │       │           java-sources-proto-map.tab.keystream.len
│   │   │   │       │           java-sources-proto-map.tab.len
│   │   │   │       │           java-sources-proto-map.tab.values
│   │   │   │       │           java-sources-proto-map.tab.values.at
│   │   │   │       │           java-sources-proto-map.tab.values.s
│   │   │   │       │           java-sources-proto-map.tab_i
│   │   │   │       │           java-sources-proto-map.tab_i.len
│   │   │   │       │           package-parts.tab
│   │   │   │       │           package-parts.tab.keystream
│   │   │   │       │           package-parts.tab.keystream.len
│   │   │   │       │           package-parts.tab.len
│   │   │   │       │           package-parts.tab.values.at
│   │   │   │       │           package-parts.tab_i
│   │   │   │       │           package-parts.tab_i.len
│   │   │   │       │           proto.tab
│   │   │   │       │           proto.tab.keystream
│   │   │   │       │           proto.tab.keystream.len
│   │   │   │       │           proto.tab.len
│   │   │   │       │           proto.tab.values
│   │   │   │       │           proto.tab.values.at
│   │   │   │       │           proto.tab.values.s
│   │   │   │       │           proto.tab_i
│   │   │   │       │           proto.tab_i.len
│   │   │   │       │           source-to-classes.tab
│   │   │   │       │           source-to-classes.tab.keystream
│   │   │   │       │           source-to-classes.tab.keystream.len
│   │   │   │       │           source-to-classes.tab.len
│   │   │   │       │           source-to-classes.tab.values
│   │   │   │       │           source-to-classes.tab.values.at
│   │   │   │       │           source-to-classes.tab.values.s
│   │   │   │       │           source-to-classes.tab_i
│   │   │   │       │           source-to-classes.tab_i.len
│   │   │   │       │           subtypes.tab
│   │   │   │       │           subtypes.tab.keystream
│   │   │   │       │           subtypes.tab.keystream.len
│   │   │   │       │           subtypes.tab.len
│   │   │   │       │           subtypes.tab.values
│   │   │   │       │           subtypes.tab.values.at
│   │   │   │       │           subtypes.tab.values.s
│   │   │   │       │           subtypes.tab_i
│   │   │   │       │           subtypes.tab_i.len
│   │   │   │       │           supertypes.tab
│   │   │   │       │           supertypes.tab.keystream
│   │   │   │       │           supertypes.tab.keystream.len
│   │   │   │       │           supertypes.tab.len
│   │   │   │       │           supertypes.tab.values.at
│   │   │   │       │           supertypes.tab_i
│   │   │   │       │           supertypes.tab_i.len
│   │   │   │       │
│   │   │   │       └───lookups
│   │   │   │               counters.tab
│   │   │   │               file-to-id.tab
│   │   │   │               file-to-id.tab.keystream
│   │   │   │               file-to-id.tab.keystream.len
│   │   │   │               file-to-id.tab.len
│   │   │   │               file-to-id.tab.values.at
│   │   │   │               file-to-id.tab_i
│   │   │   │               file-to-id.tab_i.len
│   │   │   │               id-to-file.tab
│   │   │   │               id-to-file.tab.keystream
│   │   │   │               id-to-file.tab.keystream.len
│   │   │   │               id-to-file.tab.len
│   │   │   │               id-to-file.tab.values.at
│   │   │   │               id-to-file.tab_i
│   │   │   │               id-to-file.tab_i.len
│   │   │   │               lookups.tab
│   │   │   │               lookups.tab.keystream
│   │   │   │               lookups.tab.keystream.len
│   │   │   │               lookups.tab.len
│   │   │   │               lookups.tab.values
│   │   │   │               lookups.tab.values.at
│   │   │   │               lookups.tab.values.s
│   │   │   │               lookups.tab_i
│   │   │   │               lookups.tab_i.len
│   │   │   │
│   │   │   ├───classpath-snapshot
│   │   │   │       shrunk-classpath-snapshot.bin
│   │   │   │
│   │   │   └───local-state
│   │   │           build-history.bin
│   │   │
│   │   └───kaptGenerateStubsDebugKotlin
│   │       ├───cacheable
│   │       │   │   last-build.bin
│   │       │   │
│   │       │   └───caches-jvm
│   │       │       ├───inputs
│   │       │       │       source-to-output.tab
│   │       │       │       source-to-output.tab.keystream
│   │       │       │       source-to-output.tab.keystream.len
│   │       │       │       source-to-output.tab.len
│   │       │       │       source-to-output.tab.values
│   │       │       │       source-to-output.tab.values.at
│   │       │       │       source-to-output.tab.values.s
│   │       │       │       source-to-output.tab_i
│   │       │       │       source-to-output.tab_i.len
│   │       │       │
│   │       │       ├───jvm
│   │       │       │   └───kotlin
│   │       │       │           class-attributes.tab
│   │       │       │           class-attributes.tab.keystream
│   │       │       │           class-attributes.tab.keystream.len
│   │       │       │           class-attributes.tab.len
│   │       │       │           class-attributes.tab.values.at
│   │       │       │           class-attributes.tab_i
│   │       │       │           class-attributes.tab_i.len
│   │       │       │           class-fq-name-to-source.tab
│   │       │       │           class-fq-name-to-source.tab.keystream
│   │       │       │           class-fq-name-to-source.tab.keystream.len
│   │       │       │           class-fq-name-to-source.tab.len
│   │       │       │           class-fq-name-to-source.tab.values
│   │       │       │           class-fq-name-to-source.tab.values.at
│   │       │       │           class-fq-name-to-source.tab.values.s
│   │       │       │           class-fq-name-to-source.tab_i
│   │       │       │           class-fq-name-to-source.tab_i.len
│   │       │       │           constants.tab
│   │       │       │           constants.tab.keystream
│   │       │       │           constants.tab.keystream.len
│   │       │       │           constants.tab.len
│   │       │       │           constants.tab.values.at
│   │       │       │           constants.tab_i
│   │       │       │           constants.tab_i.len
│   │       │       │           internal-name-to-source.tab
│   │       │       │           internal-name-to-source.tab.keystream
│   │       │       │           internal-name-to-source.tab.keystream.len
│   │       │       │           internal-name-to-source.tab.len
│   │       │       │           internal-name-to-source.tab.values
│   │       │       │           internal-name-to-source.tab.values.at
│   │       │       │           internal-name-to-source.tab.values.s
│   │       │       │           internal-name-to-source.tab_i
│   │       │       │           internal-name-to-source.tab_i.len
│   │       │       │           java-sources-proto-map.tab
│   │       │       │           java-sources-proto-map.tab.keystream
│   │       │       │           java-sources-proto-map.tab.keystream.len
│   │       │       │           java-sources-proto-map.tab.len
│   │       │       │           java-sources-proto-map.tab.values
│   │       │       │           java-sources-proto-map.tab.values.at
│   │       │       │           java-sources-proto-map.tab.values.s
│   │       │       │           java-sources-proto-map.tab_i
│   │       │       │           java-sources-proto-map.tab_i.len
│   │       │       │           package-parts.tab
│   │       │       │           package-parts.tab.keystream
│   │       │       │           package-parts.tab.keystream.len
│   │       │       │           package-parts.tab.len
│   │       │       │           package-parts.tab.values.at
│   │       │       │           package-parts.tab_i
│   │       │       │           package-parts.tab_i.len
│   │       │       │           proto.tab
│   │       │       │           proto.tab.keystream
│   │       │       │           proto.tab.keystream.len
│   │       │       │           proto.tab.len
│   │       │       │           proto.tab.values
│   │       │       │           proto.tab.values.at
│   │       │       │           proto.tab.values.s
│   │       │       │           proto.tab_i
│   │       │       │           proto.tab_i.len
│   │       │       │           source-to-classes.tab
│   │       │       │           source-to-classes.tab.keystream
│   │       │       │           source-to-classes.tab.keystream.len
│   │       │       │           source-to-classes.tab.len
│   │       │       │           source-to-classes.tab.values
│   │       │       │           source-to-classes.tab.values.at
│   │       │       │           source-to-classes.tab.values.s
│   │       │       │           source-to-classes.tab_i
│   │       │       │           source-to-classes.tab_i.len
│   │       │       │           subtypes.tab
│   │       │       │           subtypes.tab.keystream
│   │       │       │           subtypes.tab.keystream.len
│   │       │       │           subtypes.tab.len
│   │       │       │           subtypes.tab.values
│   │       │       │           subtypes.tab.values.at
│   │       │       │           subtypes.tab.values.s
│   │       │       │           subtypes.tab_i
│   │       │       │           subtypes.tab_i.len
│   │       │       │           supertypes.tab
│   │       │       │           supertypes.tab.keystream
│   │       │       │           supertypes.tab.keystream.len
│   │       │       │           supertypes.tab.len
│   │       │       │           supertypes.tab.values.at
│   │       │       │           supertypes.tab_i
│   │       │       │           supertypes.tab_i.len
│   │       │       │
│   │       │       └───lookups
│   │       │               counters.tab
│   │       │               file-to-id.tab
│   │       │               file-to-id.tab.keystream
│   │       │               file-to-id.tab.keystream.len
│   │       │               file-to-id.tab.len
│   │       │               file-to-id.tab.values.at
│   │       │               file-to-id.tab_i
│   │       │               file-to-id.tab_i.len
│   │       │               id-to-file.tab
│   │       │               id-to-file.tab.keystream
│   │       │               id-to-file.tab.keystream.len
│   │       │               id-to-file.tab.len
│   │       │               id-to-file.tab.values.at
│   │       │               id-to-file.tab_i
│   │       │               id-to-file.tab_i.len
│   │       │               lookups.tab
│   │       │               lookups.tab.keystream
│   │       │               lookups.tab.keystream.len
│   │       │               lookups.tab.len
│   │       │               lookups.tab.values
│   │       │               lookups.tab.values.at
│   │       │               lookups.tab.values.s
│   │       │               lookups.tab_i
│   │       │               lookups.tab_i.len
│   │       │
│   │       ├───classpath-snapshot
│   │       │       shrunk-classpath-snapshot.bin
│   │       │
│   │       └───local-state
│   │               build-history.bin
│   │
│   ├───outputs
│   │   └───logs
│   │           manifest-merger-debug-report.txt
│   │
│   ├───snapshot
│   │   └───kotlin
│   └───tmp
│       ├───compileDebugJavaWithJavac
│       │   │   previous-compilation-data.bin
│       │   │
│       │   └───compileTransaction
│       │       ├───backup-dir
│       │       └───stash-dir
│       │               ActivityAdminDashboardBinding.class.uniqueId19
│       │               ActivityEvaluationDetailBinding.class.uniqueId2
│       │               ActivityInternshipDetailBinding.class.uniqueId10
│       │               ActivityLoginBinding.class.uniqueId6
│       │               ActivityMainBinding.class.uniqueId0
│       │               ActivityOnboardingBinding.class.uniqueId12
│       │               ActivityOtpBinding.class.uniqueId26
│       │               ActivityOtpVerificationBinding.class.uniqueId1
│       │               ActivityRegisterBinding.class.uniqueId5
│       │               ActivityRoleSelectionBinding.class.uniqueId13
│       │               ActivitySplashBinding.class.uniqueId31
│       │               FragmentActivityFeedBinding.class.uniqueId18
│       │               FragmentAnalyticsBinding.class.uniqueId17
│       │               FragmentChangePasswordBinding.class.uniqueId23
│       │               FragmentChatBinding.class.uniqueId21
│       │               FragmentChatDetailBinding.class.uniqueId8
│       │               FragmentDailyLogBinding.class.uniqueId7
│       │               FragmentEditProfileBinding.class.uniqueId24
│       │               FragmentEvaluationBinding.class.uniqueId15
│       │               FragmentHomeBinding.class.uniqueId22
│       │               FragmentInternshipBinding.class.uniqueId16
│       │               FragmentProfileBinding.class.uniqueId9
│       │               FragmentSettingBinding.class.uniqueId27
│       │               FragmentUserManagementBinding.class.uniqueId29
│       │               FragmentWeeklyReportBinding.class.uniqueId11
│       │               ItemChatBinding.class.uniqueId20
│       │               ItemEvaluationBinding.class.uniqueId33
│       │               ItemFeedBinding.class.uniqueId3
│       │               ItemHomeMenuBinding.class.uniqueId32
│       │               ItemHomeTaskBinding.class.uniqueId14
│       │               ItemInternshipBinding.class.uniqueId30
│       │               ItemMessageMeBinding.class.uniqueId28
│       │               ItemMessageOtherBinding.class.uniqueId34
│       │               ItemOnboardingBinding.class.uniqueId4
│       │               ItemUserBinding.class.uniqueId25
│       │
│       ├───hiltJavaCompileDebug
│       │   │   previous-compilation-data.bin
│       │   │
│       │   └───compileTransaction
│       │       ├───backup-dir
│       │       └───stash-dir
│       ├───kapt3
│       │   ├───classes
│       │   │   └───debug
│       │   ├───incApCache
│       │   │   └───debug
│       │   │           ap-classpath-entries.bin
│       │   │           apt-cache.bin
│       │   │           classpath-entries.bin
│       │   │           classpath-structure.bin
│       │   │           java-cache.bin
│       │   │
│       │   ├───incrementalData
│       │   │   └───debug
│       │   │       ├───id
│       │   │       │   └───antasari
│       │   │       │       └───internbridge_230104040213
│       │   │       │           │   InternBridgeApp.class
│       │   │       │           │   MainActivity.class
│       │   │       │           │
│       │   │       │           ├───admin
│       │   │       │           │       AdminDashboardActivity.class
│       │   │       │           │       AdminViewModel.class
│       │   │       │           │       UserManagementAdapter$Companion.class
│       │   │       │           │       UserManagementAdapter$ViewHolder.class
│       │   │       │           │       UserManagementAdapter.class
│       │   │       │           │       UserManagementFragment.class
│       │   │       │           │
│       │   │       │           ├───analytics
│       │   │       │           │       AnalyticsFragment.class
│       │   │       │           │       AnalyticsViewModel.class
│       │   │       │           │
│       │   │       │           ├───auth
│       │   │       │           │   ├───login
│       │   │       │           │   │       LoginActivity.class
│       │   │       │           │   │       LoginViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───onboarding
│       │   │       │           │   │       OnboardingActivity.class
│       │   │       │           │   │       OnboardingAdapter$OnboardingViewHolder.class
│       │   │       │           │   │       OnboardingAdapter.class
│       │   │       │           │   │       OnboardingItem.class
│       │   │       │           │   │
│       │   │       │           │   ├───register
│       │   │       │           │   │       RegisterActivity.class
│       │   │       │           │   │       RegisterViewModel$RegisterState$Error.class
│       │   │       │           │   │       RegisterViewModel$RegisterState$Idle.class
│       │   │       │           │   │       RegisterViewModel$RegisterState$Loading.class
│       │   │       │           │   │       RegisterViewModel$RegisterState$Success.class
│       │   │       │           │   │       RegisterViewModel$RegisterState.class
│       │   │       │           │   │       RegisterViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───role
│       │   │       │           │   │       RoleSelectionActivity$Companion.class
│       │   │       │           │   │       RoleSelectionActivity$UserRole.class
│       │   │       │           │   │       RoleSelectionActivity.class
│       │   │       │           │   │
│       │   │       │           │   ├───splash
│       │   │       │           │   │       SplashActivity.class
│       │   │       │           │   │       SplashNavigation$ToAdminDashboard.class
│       │   │       │           │   │       SplashNavigation$ToIndustryHome.class
│       │   │       │           │   │       SplashNavigation$ToLecturerHome.class
│       │   │       │           │   │       SplashNavigation$ToLogin.class
│       │   │       │           │   │       SplashNavigation$ToStudentHome.class
│       │   │       │           │   │       SplashNavigation.class
│       │   │       │           │   │       SplashViewModel.class
│       │   │       │           │   │
│       │   │       │           │   └───verification
│       │   │       │           │           OtpVerificationActivity.class
│       │   │       │           │
│       │   │       │           ├───core
│       │   │       │           │   ├───base
│       │   │       │           │   │       BaseActivity.class
│       │   │       │           │   │       BaseFragment.class
│       │   │       │           │   │       BaseViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───database
│       │   │       │           │   │       AppDatabase$Companion.class
│       │   │       │           │   │       AppDatabase.class
│       │   │       │           │   │       Converters.class
│       │   │       │           │   │       DatabaseConverters.class
│       │   │       │           │   │       EvaluationDao.class
│       │   │       │           │   │       EvaluationEntity.class
│       │   │       │           │   │       InternshipDao.class
│       │   │       │           │   │       InternshipEntity.class
│       │   │       │           │   │       MessageDao.class
│       │   │       │           │   │       MessageEntity.class
│       │   │       │           │   │       ReportDao.class
│       │   │       │           │   │       ReportEntity.class
│       │   │       │           │   │       UserDao.class
│       │   │       │           │   │       UserEntity.class
│       │   │       │           │   │
│       │   │       │           │   ├───di
│       │   │       │           │   │       AppModule.class
│       │   │       │           │   │       DatabaseModule.class
│       │   │       │           │   │       NetworkModule.class
│       │   │       │           │   │
│       │   │       │           │   ├───network
│       │   │       │           │   │       ApiClient.class
│       │   │       │           │   │       ApiResponse$Companion.class
│       │   │       │           │   │       ApiResponse$Empty.class
│       │   │       │           │   │       ApiResponse$Error.class
│       │   │       │           │   │       ApiResponse$Loading.class
│       │   │       │           │   │       ApiResponse$Success.class
│       │   │       │           │   │       ApiResponse.class
│       │   │       │           │   │       ApiService.class
│       │   │       │           │   │
│       │   │       │           │   ├───security
│       │   │       │           │   │       AuthInterceptor.class
│       │   │       │           │   │       EncryptionHelper.class
│       │   │       │           │   │       SecureDataStore$Companion.class
│       │   │       │           │   │       SecureDataStore.class
│       │   │       │           │   │       SessionManager$Companion.class
│       │   │       │           │   │       SessionManager.class
│       │   │       │           │   │
│       │   │       │           │   └───utils
│       │   │       │           │           Constants.class
│       │   │       │           │           DateUtils.class
│       │   │       │           │           ExtensionsKt.class
│       │   │       │           │           ToastExtKt.class
│       │   │       │           │           ValidationUtils.class
│       │   │       │           │
│       │   │       │           ├───databinding
│       │   │       │           ├───evaluation
│       │   │       │           │       EvaluationAdapter$Companion.class
│       │   │       │           │       EvaluationAdapter$ViewHolder.class
│       │   │       │           │       EvaluationAdapter.class
│       │   │       │           │       EvaluationDetailActivity.class
│       │   │       │           │       EvaluationFragment.class
│       │   │       │           │       EvaluationViewModel.class
│       │   │       │           │
│       │   │       │           ├───main
│       │   │       │           │   │   MainActivity.class
│       │   │       │           │   │
│       │   │       │           │   ├───activity
│       │   │       │           │   │       ActivityFeed.class
│       │   │       │           │   │       ActivityFeedAdapter$FeedDiffCallback.class
│       │   │       │           │   │       ActivityFeedAdapter$FeedViewHolder.class
│       │   │       │           │   │       ActivityFeedAdapter.class
│       │   │       │           │   │       ActivityFeedFragment.class
│       │   │       │           │   │       ActivityViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───auth
│       │   │       │           │   │       ChangePasswordFragment.class
│       │   │       │           │   │
│       │   │       │           │   ├───home
│       │   │       │           │   │       HomeFragment.class
│       │   │       │           │   │       HomeMenu.class
│       │   │       │           │   │       HomeMenuAdapter$Diff.class
│       │   │       │           │   │       HomeMenuAdapter$ViewHolder.class
│       │   │       │           │   │       HomeMenuAdapter.class
│       │   │       │           │   │       HomeTask.class
│       │   │       │           │   │       HomeTaskAdapter$Diff.class
│       │   │       │           │   │       HomeTaskAdapter$ViewHolder.class
│       │   │       │           │   │       HomeTaskAdapter.class
│       │   │       │           │   │       HomeViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───internship
│       │   │       │           │   │       InternshipAdapter$Diff.class
│       │   │       │           │   │       InternshipAdapter$ViewHolder.class
│       │   │       │           │   │       InternshipAdapter.class
│       │   │       │           │   │       InternshipDetailActivity.class
│       │   │       │           │   │       InternshipFragment.class
│       │   │       │           │   │       InternshipViewModel.class
│       │   │       │           │   │
│       │   │       │           │   ├───message
│       │   │       │           │   │   ├───detail
│       │   │       │           │   │   │       ChatDetailFragment.class
│       │   │       │           │   │   │       ChatDetailViewModel.class
│       │   │       │           │   │   │       MessageAdapter$MessageViewHolder.class
│       │   │       │           │   │   │       MessageAdapter.class
│       │   │       │           │   │   │       MessageBubbleType.class
│       │   │       │           │   │   │
│       │   │       │           │   │   ├───list
│       │   │       │           │   │   │       ChatAdapter$ChatViewHolder.class
│       │   │       │           │   │   │       ChatAdapter.class
│       │   │       │           │   │   │       ChatFragment.class
│       │   │       │           │   │   │       ChatViewModel.class
│       │   │       │           │   │   │
│       │   │       │           │   │   ├───repository
│       │   │       │           │   │   │       ChatRepository.class
│       │   │       │           │   │   │
│       │   │       │           │   │   └───ui
│       │   │       │           │   │           ChatUiState.class
│       │   │       │           │   │
│       │   │       │           │   ├───profile
│       │   │       │           │   │   │   ProfileAction$ChangePassword.class
│       │   │       │           │   │   │   ProfileAction$EditProfile.class
│       │   │       │           │   │   │   ProfileAction$Logout.class
│       │   │       │           │   │   │   ProfileAction$OpenSettings.class
│       │   │       │           │   │   │   ProfileAction.class
│       │   │       │           │   │   │   ProfileFragment.class
│       │   │       │           │   │   │   ProfileMapper.class
│       │   │       │           │   │   │   ProfileUiState.class
│       │   │       │           │   │   │   ProfileViewModel.class
│       │   │       │           │   │   │
│       │   │       │           │   │   └───edit
│       │   │       │           │   │           EditProfileFragment.class
│       │   │       │           │   │
│       │   │       │           │   └───settings
│       │   │       │           │           SettingPreferences$Companion.class
│       │   │       │           │           SettingPreferences.class
│       │   │       │           │           SettingPreferencesKt.class
│       │   │       │           │           SettingsFragment.class
│       │   │       │           │           SettingsViewModel.class
│       │   │       │           │           SettingViewModelFactory.class
│       │   │       │           │
│       │   │       │           ├───model
│       │   │       │           │       ChatRoom.class
│       │   │       │           │       ChatUser.class
│       │   │       │           │       Evaluation.class
│       │   │       │           │       Internship.class
│       │   │       │           │       InternshipStatus.class
│       │   │       │           │       Message.class
│       │   │       │           │       Report.class
│       │   │       │           │       ReportStatus.class
│       │   │       │           │       ReportType.class
│       │   │       │           │       User.class
│       │   │       │           │       UserRole.class
│       │   │       │           │
│       │   │       │           └───reporting
│       │   │       │                   DailyLog.class
│       │   │       │                   DailyLogFragment.class
│       │   │       │                   ReportViewModel.class
│       │   │       │                   WeeklyReportFragment.class
│       │   │       │
│       │   │       └───META-INF
│       │   │               app_debug.kotlin_module
│       │   │
│       │   └───stubs
│       │       └───debug
│       │           ├───error
│       │           │       NonExistentClass.java
│       │           │
│       │           └───id
│       │               └───antasari
│       │                   └───internbridge_230104040213
│       │                       │   InternBridgeApp.java
│       │                       │   InternBridgeApp.kapt_metadata
│       │                       │   MainActivity.java
│       │                       │   MainActivity.kapt_metadata
│       │                       │
│       │                       ├───admin
│       │                       │       AdminDashboardActivity.java
│       │                       │       AdminDashboardActivity.kapt_metadata
│       │                       │       AdminViewModel.java
│       │                       │       AdminViewModel.kapt_metadata
│       │                       │       UserManagementAdapter.java
│       │                       │       UserManagementAdapter.kapt_metadata
│       │                       │       UserManagementFragment.java
│       │                       │       UserManagementFragment.kapt_metadata
│       │                       │
│       │                       ├───analytics
│       │                       │       AnalyticsFragment.java
│       │                       │       AnalyticsFragment.kapt_metadata
│       │                       │       AnalyticsViewModel.java
│       │                       │       AnalyticsViewModel.kapt_metadata
│       │                       │
│       │                       ├───auth
│       │                       │   ├───login
│       │                       │   │       LoginActivity.java
│       │                       │   │       LoginActivity.kapt_metadata
│       │                       │   │       LoginViewModel.java
│       │                       │   │       LoginViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───onboarding
│       │                       │   │       OnboardingActivity.java
│       │                       │   │       OnboardingActivity.kapt_metadata
│       │                       │   │       OnboardingAdapter.java
│       │                       │   │       OnboardingAdapter.kapt_metadata
│       │                       │   │       OnboardingItem.java
│       │                       │   │       OnboardingItem.kapt_metadata
│       │                       │   │
│       │                       │   ├───register
│       │                       │   │       RegisterActivity.java
│       │                       │   │       RegisterActivity.kapt_metadata
│       │                       │   │       RegisterViewModel.java
│       │                       │   │       RegisterViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───role
│       │                       │   │       RoleSelectionActivity.java
│       │                       │   │       RoleSelectionActivity.kapt_metadata
│       │                       │   │
│       │                       │   ├───splash
│       │                       │   │       SplashActivity.java
│       │                       │   │       SplashActivity.kapt_metadata
│       │                       │   │       SplashNavigation.java
│       │                       │   │       SplashNavigation.kapt_metadata
│       │                       │   │       SplashViewModel.java
│       │                       │   │       SplashViewModel.kapt_metadata
│       │                       │   │
│       │                       │   └───verification
│       │                       │           OtpVerificationActivity.java
│       │                       │           OtpVerificationActivity.kapt_metadata
│       │                       │
│       │                       ├───core
│       │                       │   ├───base
│       │                       │   │       BaseActivity.java
│       │                       │   │       BaseActivity.kapt_metadata
│       │                       │   │       BaseFragment.java
│       │                       │   │       BaseFragment.kapt_metadata
│       │                       │   │       BaseViewModel.java
│       │                       │   │       BaseViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───database
│       │                       │   │       AppDatabase.java
│       │                       │   │       AppDatabase.kapt_metadata
│       │                       │   │       Converters.java
│       │                       │   │       Converters.kapt_metadata
│       │                       │   │       DatabaseConverters.java
│       │                       │   │       DatabaseConverters.kapt_metadata
│       │                       │   │       EvaluationDao.java
│       │                       │   │       EvaluationDao.kapt_metadata
│       │                       │   │       EvaluationEntity.java
│       │                       │   │       EvaluationEntity.kapt_metadata
│       │                       │   │       InternshipDao.java
│       │                       │   │       InternshipDao.kapt_metadata
│       │                       │   │       InternshipEntity.java
│       │                       │   │       InternshipEntity.kapt_metadata
│       │                       │   │       MessageDao.java
│       │                       │   │       MessageDao.kapt_metadata
│       │                       │   │       MessageEntity.java
│       │                       │   │       MessageEntity.kapt_metadata
│       │                       │   │       ReportDao.java
│       │                       │   │       ReportDao.kapt_metadata
│       │                       │   │       ReportEntity.java
│       │                       │   │       ReportEntity.kapt_metadata
│       │                       │   │       UserDao.java
│       │                       │   │       UserDao.kapt_metadata
│       │                       │   │       UserEntity.java
│       │                       │   │       UserEntity.kapt_metadata
│       │                       │   │
│       │                       │   ├───di
│       │                       │   │       AppModule.java
│       │                       │   │       AppModule.kapt_metadata
│       │                       │   │       DatabaseModule.java
│       │                       │   │       DatabaseModule.kapt_metadata
│       │                       │   │       NetworkModule.java
│       │                       │   │       NetworkModule.kapt_metadata
│       │                       │   │
│       │                       │   ├───network
│       │                       │   │       ApiClient.java
│       │                       │   │       ApiClient.kapt_metadata
│       │                       │   │       ApiResponse.java
│       │                       │   │       ApiResponse.kapt_metadata
│       │                       │   │       ApiService.java
│       │                       │   │       ApiService.kapt_metadata
│       │                       │   │
│       │                       │   ├───security
│       │                       │   │       AuthInterceptor.java
│       │                       │   │       AuthInterceptor.kapt_metadata
│       │                       │   │       EncryptionHelper.java
│       │                       │   │       EncryptionHelper.kapt_metadata
│       │                       │   │       SecureDataStore.java
│       │                       │   │       SecureDataStore.kapt_metadata
│       │                       │   │       SessionManager.java
│       │                       │   │       SessionManager.kapt_metadata
│       │                       │   │
│       │                       │   └───utils
│       │                       │           Constants.java
│       │                       │           Constants.kapt_metadata
│       │                       │           DateUtils.java
│       │                       │           DateUtils.kapt_metadata
│       │                       │           ExtensionsKt.java
│       │                       │           ExtensionsKt.kapt_metadata
│       │                       │           ToastExtKt.java
│       │                       │           ToastExtKt.kapt_metadata
│       │                       │           ValidationUtils.java
│       │                       │           ValidationUtils.kapt_metadata
│       │                       │
│       │                       ├───databinding
│       │                       ├───evaluation
│       │                       │       EvaluationAdapter.java
│       │                       │       EvaluationAdapter.kapt_metadata
│       │                       │       EvaluationDetailActivity.java
│       │                       │       EvaluationDetailActivity.kapt_metadata
│       │                       │       EvaluationFragment.java
│       │                       │       EvaluationFragment.kapt_metadata
│       │                       │       EvaluationViewModel.java
│       │                       │       EvaluationViewModel.kapt_metadata
│       │                       │
│       │                       ├───main
│       │                       │   │   MainActivity.java
│       │                       │   │   MainActivity.kapt_metadata
│       │                       │   │
│       │                       │   ├───activity
│       │                       │   │       ActivityFeed.java
│       │                       │   │       ActivityFeed.kapt_metadata
│       │                       │   │       ActivityFeedAdapter.java
│       │                       │   │       ActivityFeedAdapter.kapt_metadata
│       │                       │   │       ActivityFeedFragment.java
│       │                       │   │       ActivityFeedFragment.kapt_metadata
│       │                       │   │       ActivityViewModel.java
│       │                       │   │       ActivityViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───auth
│       │                       │   │       ChangePasswordFragment.java
│       │                       │   │       ChangePasswordFragment.kapt_metadata
│       │                       │   │
│       │                       │   ├───home
│       │                       │   │       HomeFragment.java
│       │                       │   │       HomeFragment.kapt_metadata
│       │                       │   │       HomeMenu.java
│       │                       │   │       HomeMenu.kapt_metadata
│       │                       │   │       HomeMenuAdapter.java
│       │                       │   │       HomeMenuAdapter.kapt_metadata
│       │                       │   │       HomeTask.java
│       │                       │   │       HomeTask.kapt_metadata
│       │                       │   │       HomeTaskAdapter.java
│       │                       │   │       HomeTaskAdapter.kapt_metadata
│       │                       │   │       HomeViewModel.java
│       │                       │   │       HomeViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───internship
│       │                       │   │       InternshipAdapter.java
│       │                       │   │       InternshipAdapter.kapt_metadata
│       │                       │   │       InternshipDetailActivity.java
│       │                       │   │       InternshipDetailActivity.kapt_metadata
│       │                       │   │       InternshipFragment.java
│       │                       │   │       InternshipFragment.kapt_metadata
│       │                       │   │       InternshipViewModel.java
│       │                       │   │       InternshipViewModel.kapt_metadata
│       │                       │   │
│       │                       │   ├───message
│       │                       │   │   ├───detail
│       │                       │   │   │       ChatDetailFragment.java
│       │                       │   │   │       ChatDetailFragment.kapt_metadata
│       │                       │   │   │       ChatDetailViewModel.java
│       │                       │   │   │       ChatDetailViewModel.kapt_metadata
│       │                       │   │   │       MessageAdapter.java
│       │                       │   │   │       MessageAdapter.kapt_metadata
│       │                       │   │   │       MessageBubbleType.java
│       │                       │   │   │       MessageBubbleType.kapt_metadata
│       │                       │   │   │
│       │                       │   │   ├───list
│       │                       │   │   │       ChatAdapter.java
│       │                       │   │   │       ChatAdapter.kapt_metadata
│       │                       │   │   │       ChatFragment.java
│       │                       │   │   │       ChatFragment.kapt_metadata
│       │                       │   │   │       ChatViewModel.java
│       │                       │   │   │       ChatViewModel.kapt_metadata
│       │                       │   │   │
│       │                       │   │   ├───repository
│       │                       │   │   │       ChatRepository.java
│       │                       │   │   │       ChatRepository.kapt_metadata
│       │                       │   │   │
│       │                       │   │   └───ui
│       │                       │   │           ChatUiState.java
│       │                       │   │           ChatUiState.kapt_metadata
│       │                       │   │
│       │                       │   ├───profile
│       │                       │   │   │   ProfileAction.java
│       │                       │   │   │   ProfileAction.kapt_metadata
│       │                       │   │   │   ProfileFragment.java
│       │                       │   │   │   ProfileFragment.kapt_metadata
│       │                       │   │   │   ProfileMapper.java
│       │                       │   │   │   ProfileMapper.kapt_metadata
│       │                       │   │   │   ProfileUiState.java
│       │                       │   │   │   ProfileUiState.kapt_metadata
│       │                       │   │   │   ProfileViewModel.java
│       │                       │   │   │   ProfileViewModel.kapt_metadata
│       │                       │   │   │
│       │                       │   │   └───edit
│       │                       │   │           EditProfileFragment.java
│       │                       │   │           EditProfileFragment.kapt_metadata
│       │                       │   │
│       │                       │   └───settings
│       │                       │           SettingPreferences.java
│       │                       │           SettingPreferences.kapt_metadata
│       │                       │           SettingPreferencesKt.java
│       │                       │           SettingPreferencesKt.kapt_metadata
│       │                       │           SettingsFragment.java
│       │                       │           SettingsFragment.kapt_metadata
│       │                       │           SettingsViewModel.java
│       │                       │           SettingsViewModel.kapt_metadata
│       │                       │           SettingViewModelFactory.java
│       │                       │           SettingViewModelFactory.kapt_metadata
│       │                       │
│       │                       ├───model
│       │                       │       ChatRoom.java
│       │                       │       ChatRoom.kapt_metadata
│       │                       │       ChatUser.java
│       │                       │       ChatUser.kapt_metadata
│       │                       │       Evaluation.java
│       │                       │       Evaluation.kapt_metadata
│       │                       │       Internship.java
│       │                       │       Internship.kapt_metadata
│       │                       │       InternshipStatus.java
│       │                       │       InternshipStatus.kapt_metadata
│       │                       │       Message.java
│       │                       │       Message.kapt_metadata
│       │                       │       Report.java
│       │                       │       Report.kapt_metadata
│       │                       │       ReportStatus.java
│       │                       │       ReportStatus.kapt_metadata
│       │                       │       ReportType.java
│       │                       │       ReportType.kapt_metadata
│       │                       │       User.java
│       │                       │       User.kapt_metadata
│       │                       │       UserRole.java
│       │                       │       UserRole.kapt_metadata
│       │                       │
│       │                       └───reporting
│       │                               DailyLog.java
│       │                               DailyLog.kapt_metadata
│       │                               DailyLogFragment.java
│       │                               DailyLogFragment.kapt_metadata
│       │                               ReportViewModel.java
│       │                               ReportViewModel.kapt_metadata
│       │                               WeeklyReportFragment.java
│       │                               WeeklyReportFragment.kapt_metadata
│       │
│       └───kotlin-classes
│           └───debug
│               ├───id
│               │   └───antasari
│               │       └───internbridge_230104040213
│               │           │   InternBridgeApp.class
│               │           │   MainActivity.class
│               │           │
│               │           ├───admin
│               │           │       AdminDashboardActivity$observeViewModel$1.class
│               │           │       AdminDashboardActivity$sam$androidx_lifecycle_Observer$0.class
│               │           │       AdminDashboardActivity$setupRecyclerView$1.class
│               │           │       AdminDashboardActivity$special$$inlined$viewModels$default$1.class
│               │           │       AdminDashboardActivity$special$$inlined$viewModels$default$2.class
│               │           │       AdminDashboardActivity$special$$inlined$viewModels$default$3.class
│               │           │       AdminDashboardActivity.class
│               │           │       AdminViewModel.class
│               │           │       UserManagementAdapter$Companion$DIFF_CALLBACK$1.class
│               │           │       UserManagementAdapter$Companion.class
│               │           │       UserManagementAdapter$ViewHolder.class
│               │           │       UserManagementAdapter.class
│               │           │       UserManagementFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │       UserManagementFragment$setupObservers$1.class
│               │           │       UserManagementFragment$setupRecyclerView$1.class
│               │           │       UserManagementFragment$special$$inlined$viewModels$default$1.class
│               │           │       UserManagementFragment$special$$inlined$viewModels$default$2.class
│               │           │       UserManagementFragment$special$$inlined$viewModels$default$3.class
│               │           │       UserManagementFragment$special$$inlined$viewModels$default$4.class
│               │           │       UserManagementFragment$special$$inlined$viewModels$default$5.class
│               │           │       UserManagementFragment.class
│               │           │
│               │           ├───analytics
│               │           │       AnalyticsFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │       AnalyticsFragment$setupObservers$1.class
│               │           │       AnalyticsFragment$setupObservers$2.class
│               │           │       AnalyticsFragment$setupObservers$3.class
│               │           │       AnalyticsFragment$setupObservers$4.class
│               │           │       AnalyticsFragment$special$$inlined$viewModels$default$1.class
│               │           │       AnalyticsFragment$special$$inlined$viewModels$default$2.class
│               │           │       AnalyticsFragment$special$$inlined$viewModels$default$3.class
│               │           │       AnalyticsFragment$special$$inlined$viewModels$default$4.class
│               │           │       AnalyticsFragment$special$$inlined$viewModels$default$5.class
│               │           │       AnalyticsFragment.class
│               │           │       AnalyticsViewModel.class
│               │           │
│               │           ├───auth
│               │           │   ├───login
│               │           │   │       LoginActivity$sam$androidx_lifecycle_Observer$0.class
│               │           │   │       LoginActivity$setupObservers$1.class
│               │           │   │       LoginActivity$setupObservers$2.class
│               │           │   │       LoginActivity$setupObservers$3.class
│               │           │   │       LoginActivity$setupObservers$4.class
│               │           │   │       LoginActivity$setupObservers$5.class
│               │           │   │       LoginActivity$special$$inlined$viewModels$default$1.class
│               │           │   │       LoginActivity$special$$inlined$viewModels$default$2.class
│               │           │   │       LoginActivity$special$$inlined$viewModels$default$3.class
│               │           │   │       LoginActivity.class
│               │           │   │       LoginViewModel.class
│               │           │   │
│               │           │   ├───onboarding
│               │           │   │       OnboardingActivity$pageChangeCallback$1.class
│               │           │   │       OnboardingActivity.class
│               │           │   │       OnboardingAdapter$OnboardingViewHolder.class
│               │           │   │       OnboardingAdapter.class
│               │           │   │       OnboardingItem.class
│               │           │   │
│               │           │   ├───register
│               │           │   │       RegisterActivity$formWatcher$1.class
│               │           │   │       RegisterActivity.class
│               │           │   │       RegisterViewModel$RegisterState$Error.class
│               │           │   │       RegisterViewModel$RegisterState$Idle.class
│               │           │   │       RegisterViewModel$RegisterState$Loading.class
│               │           │   │       RegisterViewModel$RegisterState$Success.class
│               │           │   │       RegisterViewModel$RegisterState.class
│               │           │   │       RegisterViewModel$submitRegister$1.class
│               │           │   │       RegisterViewModel.class
│               │           │   │
│               │           │   ├───role
│               │           │   │       RoleSelectionActivity$Companion.class
│               │           │   │       RoleSelectionActivity$UserRole.class
│               │           │   │       RoleSelectionActivity$WhenMappings.class
│               │           │   │       RoleSelectionActivity.class
│               │           │   │
│               │           │   ├───splash
│               │           │   │       SplashActivity.class
│               │           │   │       SplashNavigation$ToAdminDashboard.class
│               │           │   │       SplashNavigation$ToIndustryHome.class
│               │           │   │       SplashNavigation$ToLecturerHome.class
│               │           │   │       SplashNavigation$ToLogin.class
│               │           │   │       SplashNavigation$ToStudentHome.class
│               │           │   │       SplashNavigation.class
│               │           │   │       SplashViewModel$forceLogout$1.class
│               │           │   │       SplashViewModel$routeUser$1.class
│               │           │   │       SplashViewModel$start$1.class
│               │           │   │       SplashViewModel.class
│               │           │   │
│               │           │   └───verification
│               │           │           OtpVerificationActivity.class
│               │           │
│               │           ├───core
│               │           │   ├───base
│               │           │   │       BaseActivity.class
│               │           │   │       BaseFragment.class
│               │           │   │       BaseViewModel$launch$1.class
│               │           │   │       BaseViewModel$launchWithLoading$1.class
│               │           │   │       BaseViewModel$special$$inlined$CoroutineExceptionHandler$1.class
│               │           │   │       BaseViewModel.class
│               │           │   │
│               │           │   ├───database
│               │           │   │       AppDatabase$Companion.class
│               │           │   │       AppDatabase.class
│               │           │   │       Converters.class
│               │           │   │       DatabaseConverters.class
│               │           │   │       EvaluationDao.class
│               │           │   │       EvaluationEntity.class
│               │           │   │       InternshipDao.class
│               │           │   │       InternshipEntity.class
│               │           │   │       MessageDao.class
│               │           │   │       MessageEntity.class
│               │           │   │       ReportDao.class
│               │           │   │       ReportEntity.class
│               │           │   │       UserDao.class
│               │           │   │       UserEntity.class
│               │           │   │
│               │           │   ├───di
│               │           │   │       AppModule.class
│               │           │   │       DatabaseModule.class
│               │           │   │       NetworkModule.class
│               │           │   │
│               │           │   ├───network
│               │           │   │       ApiClient$okHttpClient$2.class
│               │           │   │       ApiClient$retrofit$2.class
│               │           │   │       ApiClient.class
│               │           │   │       ApiResponse$Companion.class
│               │           │   │       ApiResponse$Empty.class
│               │           │   │       ApiResponse$Error.class
│               │           │   │       ApiResponse$Loading.class
│               │           │   │       ApiResponse$Success.class
│               │           │   │       ApiResponse.class
│               │           │   │       ApiService.class
│               │           │   │
│               │           │   ├───security
│               │           │   │       AuthInterceptor.class
│               │           │   │       EncryptionHelper.class
│               │           │   │       SecureDataStore$clearAll$2.class
│               │           │   │       SecureDataStore$Companion.class
│               │           │   │       SecureDataStore$debugAll$2.class
│               │           │   │       SecureDataStore$getBoolean$2.class
│               │           │   │       SecureDataStore$getInt$2.class
│               │           │   │       SecureDataStore$getString$2.class
│               │           │   │       SecureDataStore$putBoolean$2.class
│               │           │   │       SecureDataStore$putInt$2.class
│               │           │   │       SecureDataStore$putString$2.class
│               │           │   │       SecureDataStore$remove$2.class
│               │           │   │       SecureDataStore.class
│               │           │   │       SessionManager$Companion.class
│               │           │   │       SessionManager.class
│               │           │   │
│               │           │   └───utils
│               │           │           Constants.class
│               │           │           DateUtils.class
│               │           │           ExtensionsKt.class
│               │           │           ToastExtKt.class
│               │           │           ValidationUtils.class
│               │           │
│               │           ├───evaluation
│               │           │       EvaluationAdapter$Companion$DiffCallback$1.class
│               │           │       EvaluationAdapter$Companion.class
│               │           │       EvaluationAdapter$ViewHolder.class
│               │           │       EvaluationAdapter.class
│               │           │       EvaluationDetailActivity$onCreate$1.class
│               │           │       EvaluationDetailActivity$sam$androidx_lifecycle_Observer$0.class
│               │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$1.class
│               │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$2.class
│               │           │       EvaluationDetailActivity$special$$inlined$viewModels$default$3.class
│               │           │       EvaluationDetailActivity.class
│               │           │       EvaluationFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │       EvaluationFragment$setupObservers$1.class
│               │           │       EvaluationFragment$setupObservers$2.class
│               │           │       EvaluationFragment$setupView$1.class
│               │           │       EvaluationFragment$special$$inlined$viewModels$default$1.class
│               │           │       EvaluationFragment$special$$inlined$viewModels$default$2.class
│               │           │       EvaluationFragment$special$$inlined$viewModels$default$3.class
│               │           │       EvaluationFragment$special$$inlined$viewModels$default$4.class
│               │           │       EvaluationFragment$special$$inlined$viewModels$default$5.class
│               │           │       EvaluationFragment.class
│               │           │       EvaluationViewModel.class
│               │           │
│               │           ├───main
│               │           │   │   MainActivity$setupBackHandler$1.class
│               │           │   │   MainActivity.class
│               │           │   │
│               │           │   ├───activity
│               │           │   │       ActivityFeed.class
│               │           │   │       ActivityFeedAdapter$FeedDiffCallback.class
│               │           │   │       ActivityFeedAdapter$FeedViewHolder.class
│               │           │   │       ActivityFeedAdapter.class
│               │           │   │       ActivityFeedFragment$onViewCreated$1.class
│               │           │   │       ActivityFeedFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$1.class
│               │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$2.class
│               │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$3.class
│               │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$4.class
│               │           │   │       ActivityFeedFragment$special$$inlined$viewModels$default$5.class
│               │           │   │       ActivityFeedFragment.class
│               │           │   │       ActivityViewModel.class
│               │           │   │
│               │           │   ├───auth
│               │           │   │       ChangePasswordFragment.class
│               │           │   │
│               │           │   ├───home
│               │           │   │       HomeFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │       HomeFragment$setupObservers$1.class
│               │           │   │       HomeFragment$setupObservers$2.class
│               │           │   │       HomeFragment$setupView$1.class
│               │           │   │       HomeFragment$special$$inlined$viewModels$default$1.class
│               │           │   │       HomeFragment$special$$inlined$viewModels$default$2.class
│               │           │   │       HomeFragment$special$$inlined$viewModels$default$3.class
│               │           │   │       HomeFragment$special$$inlined$viewModels$default$4.class
│               │           │   │       HomeFragment$special$$inlined$viewModels$default$5.class
│               │           │   │       HomeFragment.class
│               │           │   │       HomeMenu.class
│               │           │   │       HomeMenuAdapter$Diff.class
│               │           │   │       HomeMenuAdapter$ViewHolder.class
│               │           │   │       HomeMenuAdapter.class
│               │           │   │       HomeTask.class
│               │           │   │       HomeTaskAdapter$Diff.class
│               │           │   │       HomeTaskAdapter$ViewHolder.class
│               │           │   │       HomeTaskAdapter.class
│               │           │   │       HomeViewModel.class
│               │           │   │
│               │           │   ├───internship
│               │           │   │       InternshipAdapter$Diff.class
│               │           │   │       InternshipAdapter$ViewHolder.class
│               │           │   │       InternshipAdapter.class
│               │           │   │       InternshipDetailActivity.class
│               │           │   │       InternshipFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │       InternshipFragment$setupObservers$1.class
│               │           │   │       InternshipFragment$setupView$1.class
│               │           │   │       InternshipFragment$setupView$2.class
│               │           │   │       InternshipFragment$special$$inlined$viewModels$default$1.class
│               │           │   │       InternshipFragment$special$$inlined$viewModels$default$2.class
│               │           │   │       InternshipFragment$special$$inlined$viewModels$default$3.class
│               │           │   │       InternshipFragment$special$$inlined$viewModels$default$4.class
│               │           │   │       InternshipFragment$special$$inlined$viewModels$default$5.class
│               │           │   │       InternshipFragment.class
│               │           │   │       InternshipViewModel.class
│               │           │   │
│               │           │   ├───message
│               │           │   │   ├───detail
│               │           │   │   │       ChatDetailFragment$onViewCreated$$inlined$addTextChangedListener$default$1.class
│               │           │   │   │       ChatDetailFragment$onViewCreated$2.class
│               │           │   │   │       ChatDetailFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$1.class
│               │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$2.class
│               │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$3.class
│               │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$4.class
│               │           │   │   │       ChatDetailFragment$special$$inlined$viewModels$default$5.class
│               │           │   │   │       ChatDetailFragment.class
│               │           │   │   │       ChatDetailViewModel.class
│               │           │   │   │       MessageAdapter$MessageViewHolder.class
│               │           │   │   │       MessageAdapter.class
│               │           │   │   │       MessageBubbleType.class
│               │           │   │   │
│               │           │   │   ├───list
│               │           │   │   │       ChatAdapter$ChatViewHolder.class
│               │           │   │   │       ChatAdapter.class
│               │           │   │   │       ChatFragment$onViewCreated$$inlined$addTextChangedListener$default$1.class
│               │           │   │   │       ChatFragment$onViewCreated$1.class
│               │           │   │   │       ChatFragment$onViewCreated$adapter$1.class
│               │           │   │   │       ChatFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │   │       ChatFragment$special$$inlined$viewModels$default$1.class
│               │           │   │   │       ChatFragment$special$$inlined$viewModels$default$2.class
│               │           │   │   │       ChatFragment$special$$inlined$viewModels$default$3.class
│               │           │   │   │       ChatFragment$special$$inlined$viewModels$default$4.class
│               │           │   │   │       ChatFragment$special$$inlined$viewModels$default$5.class
│               │           │   │   │       ChatFragment.class
│               │           │   │   │       ChatViewModel$sortByDate$$inlined$sortedByDescending$1.class
│               │           │   │   │       ChatViewModel$sortByName$$inlined$sortedBy$1.class
│               │           │   │   │       ChatViewModel.class
│               │           │   │   │
│               │           │   │   ├───repository
│               │           │   │   │       ChatRepository.class
│               │           │   │   │
│               │           │   │   └───ui
│               │           │   │           ChatUiState.class
│               │           │   │
│               │           │   ├───profile
│               │           │   │   │   ProfileAction$ChangePassword.class
│               │           │   │   │   ProfileAction$EditProfile.class
│               │           │   │   │   ProfileAction$Logout.class
│               │           │   │   │   ProfileAction$OpenSettings.class
│               │           │   │   │   ProfileAction.class
│               │           │   │   │   ProfileFragment$sam$androidx_lifecycle_Observer$0.class
│               │           │   │   │   ProfileFragment$setupObservers$1.class
│               │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$1.class
│               │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$2.class
│               │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$3.class
│               │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$4.class
│               │           │   │   │   ProfileFragment$special$$inlined$viewModels$default$5.class
│               │           │   │   │   ProfileFragment.class
│               │           │   │   │   ProfileMapper.class
│               │           │   │   │   ProfileUiState.class
│               │           │   │   │   ProfileViewModel.class
│               │           │   │   │
│               │           │   │   └───edit
│               │           │   │           EditProfileFragment.class
│               │           │   │
│               │           │   └───settings
│               │           │           SettingPreferences$Companion.class
│               │           │           SettingPreferences$reset$2.class
│               │           │           SettingPreferences$setAutoSync$2.class
│               │           │           SettingPreferences$setDarkMode$2.class
│               │           │           SettingPreferences$setNotification$2.class
│               │           │           SettingPreferences$setShowAchievement$2.class
│               │           │           SettingPreferences$special$$inlined$map$1$2$1.class
│               │           │           SettingPreferences$special$$inlined$map$1$2.class
│               │           │           SettingPreferences$special$$inlined$map$1.class
│               │           │           SettingPreferences$special$$inlined$map$2$2$1.class
│               │           │           SettingPreferences$special$$inlined$map$2$2.class
│               │           │           SettingPreferences$special$$inlined$map$2.class
│               │           │           SettingPreferences$special$$inlined$map$3$2$1.class
│               │           │           SettingPreferences$special$$inlined$map$3$2.class
│               │           │           SettingPreferences$special$$inlined$map$3.class
│               │           │           SettingPreferences$special$$inlined$map$4$2$1.class
│               │           │           SettingPreferences$special$$inlined$map$4$2.class
│               │           │           SettingPreferences$special$$inlined$map$4.class
│               │           │           SettingPreferences.class
│               │           │           SettingPreferencesKt.class
│               │           │           SettingsFragment$setupObservers$1$1.class
│               │           │           SettingsFragment$setupObservers$1.class
│               │           │           SettingsFragment$setupObservers$2$1.class
│               │           │           SettingsFragment$setupObservers$2.class
│               │           │           SettingsFragment$setupObservers$3$1.class
│               │           │           SettingsFragment$setupObservers$3.class
│               │           │           SettingsFragment$setupObservers$4$1.class
│               │           │           SettingsFragment$setupObservers$4.class
│               │           │           SettingsFragment$special$$inlined$viewModels$default$1.class
│               │           │           SettingsFragment$special$$inlined$viewModels$default$2.class
│               │           │           SettingsFragment$special$$inlined$viewModels$default$3.class
│               │           │           SettingsFragment$special$$inlined$viewModels$default$4.class
│               │           │           SettingsFragment$special$$inlined$viewModels$default$5.class
│               │           │           SettingsFragment$viewModel$2.class
│               │           │           SettingsFragment.class
│               │           │           SettingsViewModel$resetSettings$1.class
│               │           │           SettingsViewModel$setAutoSync$1.class
│               │           │           SettingsViewModel$setDarkMode$1.class
│               │           │           SettingsViewModel$setNotification$1.class
│               │           │           SettingsViewModel$setShowAchievement$1.class
│               │           │           SettingsViewModel.class
│               │           │           SettingViewModelFactory.class
│               │           │
│               │           ├───model
│               │           │       ChatRoom.class
│               │           │       ChatUser.class
│               │           │       Evaluation.class
│               │           │       Internship.class
│               │           │       InternshipStatus.class
│               │           │       Message.class
│               │           │       Report.class
│               │           │       ReportStatus.class
│               │           │       ReportType.class
│               │           │       User.class
│               │           │       UserRole.class
│               │           │
│               │           └───reporting
│               │                   DailyLog.class
│               │                   DailyLogFragment$sam$androidx_lifecycle_Observer$0.class
│               │                   DailyLogFragment$setupObservers$1.class
│               │                   DailyLogFragment$special$$inlined$viewModels$default$1.class
│               │                   DailyLogFragment$special$$inlined$viewModels$default$2.class
│               │                   DailyLogFragment$special$$inlined$viewModels$default$3.class
│               │                   DailyLogFragment$special$$inlined$viewModels$default$4.class
│               │                   DailyLogFragment$special$$inlined$viewModels$default$5.class
│               │                   DailyLogFragment.class
│               │                   ReportViewModel.class
│               │                   WeeklyReportFragment.class
│               │
│               └───META-INF
│                       app_debug.kotlin_module
│
├───sampledata
└───src
    ├───androidTest
    │   └───java
    │       └───id
    │           └───antasari
    │               └───internbridge_230104040213
    │                       ExampleInstrumentedTest.kt
    │
    ├───main
    │   │   AndroidManifest.xml
    │   │
    │   ├───java
    │   │   └───id
    │   │       └───antasari
    │   │           └───internbridge_230104040213
    │   │               │   InternBridgeApp.kt
    │   │               │   login
    │   │               │   MainActivity.kt
    │   │               │
    │   │               ├───admin
    │   │               │       AdminDashboardActivity.kt
    │   │               │       AdminViewModel.kt
    │   │               │       UserManagementAdapter.kt
    │   │               │       UserManagementFragment.kt
    │   │               │
    │   │               ├───analytics
    │   │               │       AnalyticsFragment.kt
    │   │               │       AnalyticsViewModel.kt
    │   │               │
    │   │               ├───auth
    │   │               │   ├───login
    │   │               │   │       LoginActivity.kt
    │   │               │   │       LoginViewModel.kt
    │   │               │   │
    │   │               │   ├───onboarding
    │   │               │   │       OnboardingActivity.kt
    │   │               │   │       OnboardingAdapter.kt
    │   │               │   │       OnboardingItem.kt
    │   │               │   │
    │   │               │   ├───register
    │   │               │   │       RegisterActivity.kt
    │   │               │   │       RegisterViewModel.kt
    │   │               │   │
    │   │               │   ├───role
    │   │               │   │       RoleSelectionActivity.kt
    │   │               │   │
    │   │               │   ├───splash
    │   │               │   │       SplashActivity.kt
    │   │               │   │       SplashViewModel.kt
    │   │               │   │
    │   │               │   └───verification
    │   │               │           OtpVerificationActivity.kt
    │   │               │
    │   │               ├───core
    │   │               │   ├───base
    │   │               │   │       BaseActivity.kt
    │   │               │   │       BaseFragment.kt
    │   │               │   │       BaseViewModel.kt
    │   │               │   │
    │   │               │   ├───database
    │   │               │   │       AppDatabase.kt
    │   │               │   │       Converters.kt
    │   │               │   │       EvaluationDao.kt
    │   │               │   │       EvaluationEntity.kt
    │   │               │   │       InternshipDao.kt
    │   │               │   │       InternshipEntity.kt
    │   │               │   │       MessageDao.kt
    │   │               │   │       MessageEntity.kt
    │   │               │   │       ReportDao.kt
    │   │               │   │       ReportEntity.kt
    │   │               │   │       UserDao.kt
    │   │               │   │       UserEntity.kt
    │   │               │   │
    │   │               │   ├───di
    │   │               │   │       AppModule.kt
    │   │               │   │       DatabaseModule.kt
    │   │               │   │       NetworkModule.kt
    │   │               │   │
    │   │               │   ├───network
    │   │               │   │       ApiClient.kt
    │   │               │   │       ApiResponse.kt
    │   │               │   │       ApiService.kt
    │   │               │   │
    │   │               │   ├───security
    │   │               │   │       AuthInterceptor.kt
    │   │               │   │       EncryptionHelper.kt
    │   │               │   │       SecureDataStore.kt
    │   │               │   │       SessionManager.kt
    │   │               │   │
    │   │               │   └───utils
    │   │               │           Constants.kt
    │   │               │           DateUtils.kt
    │   │               │           Extensions.kt
    │   │               │           ToastExt.kt
    │   │               │           ValidationUtils.kt
    │   │               │
    │   │               ├───evaluation
    │   │               │       EvaluationAdapter.kt
    │   │               │       EvaluationDetailActivity.kt
    │   │               │       EvaluationFragment.kt
    │   │               │       EvaluationViewModel.kt
    │   │               │
    │   │               ├───main
    │   │               │   │   MainActivity.kt
    │   │               │   │
    │   │               │   ├───activity
    │   │               │   │       ActivityFeed.kt
    │   │               │   │       ActivityFeedAdapter.kt
    │   │               │   │       ActivityFeedFragment.kt
    │   │               │   │       ActivityViewModel.kt
    │   │               │   │
    │   │               │   ├───auth
    │   │               │   │       ChangePasswordFragment.kt
    │   │               │   │
    │   │               │   ├───home
    │   │               │   │       HomeFragment.kt
    │   │               │   │       HomeMenu.kt
    │   │               │   │       HomeMenuAdapter.kt
    │   │               │   │       HomeTask.kt
    │   │               │   │       HomeTaskAdapter.kt
    │   │               │   │       HomeViewModel.kt
    │   │               │   │
    │   │               │   ├───internship
    │   │               │   │       InternshipDetailActivity.kt
    │   │               │   │       InternshipFragment.kt
    │   │               │   │       InternshipViewModel.kt
    │   │               │   │       IntershipAdapter.kt
    │   │               │   │
    │   │               │   ├───message
    │   │               │   │   ├───detail
    │   │               │   │   │       ChatDetailFragment.kt
    │   │               │   │   │       ChatDetailViewModel.kt
    │   │               │   │   │       MessageAdapter.kt
    │   │               │   │   │       MessageBubbleType.kt
    │   │               │   │   │
    │   │               │   │   ├───list
    │   │               │   │   │       ChatAdapter.kt
    │   │               │   │   │       ChatFragment.kt
    │   │               │   │   │       ChatViewModel.kt
    │   │               │   │   │
    │   │               │   │   ├───repository
    │   │               │   │   │       ChatRepository.kt
    │   │               │   │   │
    │   │               │   │   └───ui
    │   │               │   │           ChatUiState.kt
    │   │               │   │
    │   │               │   ├───profile
    │   │               │   │   │   ProfileAction.kt
    │   │               │   │   │   ProfileFragment.kt
    │   │               │   │   │   ProfileMapper.kt
    │   │               │   │   │   ProfileUiState.kt
    │   │               │   │   │   ProfileViewModel.kt
    │   │               │   │   │
    │   │               │   │   └───edit
    │   │               │   │           EditProfileFragment.kt
    │   │               │   │
    │   │               │   └───settings
    │   │               │           SettingPreferences.kt
    │   │               │           SettingsFragment.kt
    │   │               │           SettingsViewModel.kt
    │   │               │           SettingViewModelFactory.kt
    │   │               │
    │   │               ├───model
    │   │               │       ChatRoom.kt
    │   │               │       ChatUser.kt
    │   │               │       Evaluation.kt
    │   │               │       Internship.kt
    │   │               │       Message.kt
    │   │               │       Report.kt
    │   │               │       User.kt
    │   │               │
    │   │               └───reporting
    │   │                       DailyLogFragment.kt
    │   │                       ReportViewModel.kt
    │   │                       WeeklyReportFragment.kt
    │   │
    │   └───res
    │       ├───drawable
    │       │       avatar_placeholder.xml
    │       │       bg_avatar.xml
    │       │       bg_badge.xml
    │       │       bg_btn_gradient.xml
    │       │       bg_card.xml
    │       │       bg_card_gradient.xml
    │       │       bg_chat_me.xml
    │       │       bg_chat_other.xml
    │       │       bg_circle.xml
    │       │       bg_dot.xml
    │       │       bg_role_selected.xml
    │       │       bg_role_unselected.xml
    │       │       bg_search.xml
    │       │       bg_splash_gradient.xml
    │       │       bg_status_badge.xml
    │       │       bg_tab.xml
    │       │       bg_unread.xml
    │       │       divider.xml
    │       │       ic_activity.xml
    │       │       ic_calendar.xml
    │       │       ic_chat.xml
    │       │       ic_check.xml
    │       │       ic_comment.xml
    │       │       ic_filter.xml
    │       │       ic_home.xml
    │       │       ic_internship.xml
    │       │       ic_launcher_background.xml
    │       │       ic_launcher_foreground.xml
    │       │       ic_like.xml
    │       │       ic_log.xml
    │       │       ic_message.xml
    │       │       ic_onboarding_01.jpg
    │       │       ic_onboarding_02.jpg
    │       │       ic_onboarding_03.jpg
    │       │       ic_onboarding_04.jpg
    │       │       ic_profile.jpg
    │       │       ic_report.xml
    │       │       ic_search.xml
    │       │       ic_send.xml
    │       │       ic_sort.xml
    │       │       progress_internship.xml
    │       │       status_badge.xml
    │       │       tab_active.xml
    │       │
    │       ├───layout
    │       │       activity_admin_dashboard.xml
    │       │       activity_auth_container.xml
    │       │       activity_evaluation_detail.xml
    │       │       activity_internship_detail.xml
    │       │       activity_login.xml
    │       │       activity_main.xml
    │       │       activity_onboarding.xml
    │       │       activity_otp.xml
    │       │       activity_otp_verification.xml
    │       │       activity_register.xml
    │       │       activity_role_selection.xml
    │       │       activity_splash.xml
    │       │       fragment_activity_feed.xml
    │       │       fragment_analytics.xml
    │       │       fragment_change_password.xml
    │       │       fragment_chat.xml
    │       │       fragment_chat_detail.xml
    │       │       fragment_daily_log.xml
    │       │       fragment_edit_profile.xml
    │       │       fragment_evaluation.xml
    │       │       fragment_home.xml
    │       │       fragment_internship.xml
    │       │       fragment_profile.xml
    │       │       fragment_setting.xml
    │       │       fragment_user_management.xml
    │       │       fragment_weekly_report.xml
    │       │       item_chat.xml
    │       │       item_evaluation.xml
    │       │       item_feed.xml
    │       │       item_home_menu.xml
    │       │       item_home_task.xml
    │       │       item_internship.xml
    │       │       item_message_me.xml
    │       │       item_message_other.xml
    │       │       item_onboarding.xml
    │       │       item_user.xml
    │       │
    │       ├───menu
    │       │       bottom_nav_menu.xml
    │       │       menu_chat_filter.xml
    │       │       menu_main.xml
    │       │
    │       ├───mipmap-anydpi-v26
    │       │       ic_launcher.xml
    │       │       ic_launcher_round.xml
    │       │
    │       ├───mipmap-hdpi
    │       │       ic_launcher.webp
    │       │       ic_launcher_round.webp
    │       │
    │       ├───mipmap-mdpi
    │       │       ic_launcher.webp
    │       │       ic_launcher_round.webp
    │       │
    │       ├───mipmap-xhdpi
    │       │       ic_launcher.webp
    │       │       ic_launcher_round.webp
    │       │
    │       ├───mipmap-xxhdpi
    │       │       ic_launcher.webp
    │       │       ic_launcher_round.webp
    │       │
    │       ├───mipmap-xxxhdpi
    │       │       ic_launcher.webp
    │       │       ic_launcher_round.webp
    │       │
    │       ├───navigation
    │       │       nav_graph.xml
    │       │
    │       ├───values
    │       │       colors.xml
    │       │       colors_home.xml
    │       │       strings.xml
    │       │       styles.xml
    │       │       themes.xml
    │       │       typography.xml
    │       │
    │       ├───values-night
    │       │       colors.xml
    │       │       colors_home.xml
    │       │       ids.xml
    │       │       themes.xml
    │       │
    │       └───xml
    │               backup_rules.xml
    │               data_extraction_rules.xml
    │
    └───test
        └───java
            └───id
                └───antasari
                    └───internbridge_230104040213
                            ExampleUnitTest.kt

```
---

## 🌐 Integrasi API
```bash
Aplikasi mengonsumsi API eksternal untuk kebutuhan data pendukung seperti:
  - Data lokasi / negara
  - Informasi cuaca (jika diperlukan)
  - Data industri dan magang
```
---

## ⚠️ Error Handling

```bash
- Validasi input form
- Handling error response API
- Feedback UI menggunakan Toast / Snackbar
```
---

## 📘 Dokumentasi OpenAPI

Endpoint:
GET /api/docs

---

## 📱 UI & UX
```bash
✔ Menggunakan Material Design
✔ Layout responsif untuk berbagai ukuran layar
✔ Navigasi sederhana dan mudah dipahami

```
---

## 📜 Lisensi
```bash
Proyek ini dibuat untuk keperluan akademik
Final Test – Mobile Programming

Dilarang menggunakan untuk kepentingan komersial.
© 2025 — 230104040213. Seluruh hak dilindungi.

```
---





