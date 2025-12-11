package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bankship.Adapter.MarketAdapter
import com.example.bankship.Domain.Stock
import com.example.bankship.databinding.ActivityMarketBinding
import java.util.Locale

class MarketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMarketBinding
    private lateinit var adapter: MarketAdapter
    private val fullStockList = ArrayList<Stock>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initBottomNav()
        initRecyclerView()
        initSearch()
    }

    private fun initRecyclerView() {
        // Create sample stock data
        fullStockList.apply {
            add(Stock("NIFTY 50", "NSE", 1845.67, 42.30))
            add(Stock("SENSEX", "BSE", 62345.12, -123.45))
            add(Stock("Dow Jones", "DJIA", 33762.76, 10.12))
            add(Stock("NASDAQ", "NASDAQ", 13259.14, 55.67))
            add(Stock("Bitcoin", "BTC", 27000.00, -500.00))
        }

        adapter = MarketAdapter(fullStockList)
        binding.stockRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.stockRecyclerView.adapter = adapter
    }

    private fun initSearch() {
        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase(Locale.getDefault())
                val filteredList = fullStockList.filter {
                    it.name.lowercase(Locale.getDefault()).contains(query) ||
                    it.symbol.lowercase(Locale.getDefault()).contains(query)
                }
                adapter.updateData(filteredList)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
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
