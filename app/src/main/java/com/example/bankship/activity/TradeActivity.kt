package com.example.bankship.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityTradeBinding

class TradeActivity : AppCompatActivity() {

    lateinit var binding: ActivityTradeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTradeBinding.inflate(layoutInflater)
        setContentView(binding.root)


    }
}
