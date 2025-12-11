package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityMarketBinding

class MarketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMarketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initBottomNav()
    }

    private fun initBottomNav() {
        binding.homeBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.marketBtn.setOnClickListener {
            // Already on the market screen
        }

        binding.tradeBtn.setOnClickListener {
            startActivity(Intent(this, TradeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.chartBtn.setOnClickListener {
            startActivity(Intent(this, ChartActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.profileBtn.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }
}
