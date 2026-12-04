package com.example.myandroidapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myandroidapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvGreeting.text = getString(R.string.welcome_message)

        binding.btnClickMe.setOnClickListener {
            val currentText = binding.tvGreeting.text.toString()
            binding.tvGreeting.text = if (currentText == getString(R.string.welcome_message)) {
                getString(R.string.clicked_message)
            } else {
                getString(R.string.welcome_message)
            }
        }
    }
}
