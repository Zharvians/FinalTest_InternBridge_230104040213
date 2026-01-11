package id.antasari.internbridge_230104040213.main

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import id.antasari.internbridge_230104040213.R
import id.antasari.internbridge_230104040213.databinding.ActivityMainBinding
import id.antasari.internbridge_230104040213.main.activity.ActivityFeedFragment
import id.antasari.internbridge_230104040213.main.home.HomeFragment
import id.antasari.internbridge_230104040213.main.internship.InternshipFragment
import id.antasari.internbridge_230104040213.main.message.list.ChatFragment
import id.antasari.internbridge_230104040213.main.profile.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        setupBackHandler()

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> loadFragment(HomeFragment())
                R.id.menu_activity -> loadFragment(ActivityFeedFragment())
                R.id.menu_internship -> loadFragment(InternshipFragment())
                R.id.menu_chat -> loadFragment(ChatFragment())
                R.id.menu_profile -> loadFragment(ProfileFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.mainContainer, fragment)
            .commit()
    }

    private fun setupBackHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    // future: double tap exit / fragment stack
                    finish()
                }
            }
        )
    }
}
