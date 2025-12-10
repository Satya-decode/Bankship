package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bankship.R

class ReceiveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receive)

        val etUPI = findViewById<EditText>(R.id.etYourUpi)
        val btnQR = findViewById<Button>(R.id.btnShowQR)

        btnQR.setOnClickListener {

            val upi = etUPI.text.toString().trim()

            if (upi.isEmpty()) {
                Toast.makeText(this, "Enter your UPI ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Intent(this, TransactionActivity::class.java).apply {
                putExtra("type", "receive")
                putExtra("upi", upi)
                startActivity(this)
            }
        }
    }
}
