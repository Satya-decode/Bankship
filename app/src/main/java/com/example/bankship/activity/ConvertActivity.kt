package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityConvertBinding

class ConvertActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConvertBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConvertBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConvertNow.setOnClickListener {

            val amount = binding.etAmountConvert.text.toString().trim()

            if (amount.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Intent(this, TransactionActivity::class.java).apply {
                putExtra("type", "convert")
                putExtra("amount", amount)
                putExtra("rate", 84.5) // sample conversion rate
                startActivity(this)
            }
        }
    }
}
