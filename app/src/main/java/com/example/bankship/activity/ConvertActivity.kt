package com.example.bankship.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityConvertBinding
import java.text.NumberFormat
import java.util.Locale

class ConvertActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConvertBinding
    private val CONVERSION_RATE = 83.5 // Example: 1 USD to 83.5 INR

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConvertBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConvertNow.setOnClickListener {
            handleConversion()
        }
    }

    private fun handleConversion() {
        val amountStr = binding.etAmountConvert.text.toString().trim()

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter an amount to convert", Toast.LENGTH_SHORT).show()
            return
        }

        val amountToConvert = amountStr.toDoubleOrNull()
        if (amountToConvert == null) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show()
            return
        }


        val convertedAmount = amountToConvert * CONVERSION_RATE


        val usdFormat = NumberFormat.getCurrencyInstance(Locale.US)
        val inrFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))


        binding.fromAmount.text = usdFormat.format(amountToConvert)
        binding.toAmount.text = inrFormat.format(convertedAmount)
        binding.resultCard.visibility = View.VISIBLE
    }
}
