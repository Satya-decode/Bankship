package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.R

class SendActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_send)


        val etReceiver = findViewById<EditText>(R.id.etReceiver)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val btnSend = findViewById<Button>(R.id.btnSendNow)

        btnSend.setOnClickListener {

            val receiver = etReceiver.text.toString().trim()
            val amount = etAmount.text.toString().trim()

            if (receiver.isEmpty() || amount.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Intent(this, TransactionActivity::class.java).apply {
                putExtra("type", "send")
                putExtra("receiver", receiver)
                putExtra("amount", amount)
                startActivity(this)
            }
        }
    }
}
