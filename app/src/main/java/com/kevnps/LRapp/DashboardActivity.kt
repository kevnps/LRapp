package com.kevnps.LRapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kevnps.LRapp.databinding.ActivityDashboardBinding
class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvUsername.text = intent.getStringExtra("username")
        binding.tvPhone.text = intent.getStringExtra("phone")
    }
}
