package id.antasari.internbridge_230104040213

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.antasari.internbridge_230104040213.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
