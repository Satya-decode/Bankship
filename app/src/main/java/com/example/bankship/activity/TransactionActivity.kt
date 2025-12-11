package com.example.bankship.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bankship.Adapter.MonthsAdapter
import com.example.bankship.Domain.MonthData
import com.example.bankship.Domain.Transaction
import com.example.bankship.databinding.ActivityTransactionBinding

class TransactionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTransactionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // setup RecyclerView
        val rv = binding.rvMonths
        rv.layoutManager = LinearLayoutManager(this)

        // generate sample grouped data from existing transaction domain or create sample
        val jan = ArrayList<Transaction>()
        jan.add(Transaction("", "Grocery", "02 Jan", "$54.20"))
        jan.add(Transaction("", "Salary", "01 Jan", "$1500.00"))
        jan.add(Transaction("", "Utilities", "10 Jan", "-$75.00"))

        val feb = ArrayList<Transaction>()
        feb.add(Transaction("", "Restaurant", "05 Feb", "-$45.00"))
        feb.add(Transaction("", "Freelance", "18 Feb", "$600.00"))

        val months = ArrayList<MonthData>()
        months.add(MonthData("January 2025", jan))
        months.add(MonthData("February 2025", feb))

        rv.adapter = MonthsAdapter(this, months)
    }
}