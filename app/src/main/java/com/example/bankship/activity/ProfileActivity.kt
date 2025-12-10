package com.example.bankship.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.R
import com.example.bankship.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initListeners()
    }

    private fun initListeners() {
        binding.btnLogout
            .setOnClickListener {
                finish()
            }
    }
}



