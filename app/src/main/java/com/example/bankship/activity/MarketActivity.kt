package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityMarketBinding

class MarketActivity : AppCompatActivity() {

    lateinit var binding: ActivityMarketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initBottomNav()
    }

    private fun initBottomNav() {
        binding.bottomNav.selectedItemId = com.example.bankship.R.id.nav_market

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                com.example.bankship.R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                com.example.bankship.R.id.nav_market -> true
                com.example.bankship.R.id.nav_trade -> {
                    startActivity(Intent(this, TradeActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                com.example.bankship.R.id.nav_chart -> {
                    startActivity(Intent(this, ChartActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                com.example.bankship.R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
