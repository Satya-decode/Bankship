package com.example.bankship.Adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.bankship.Domain.Stock
import com.example.bankship.databinding.ViewholderStockBinding
import java.text.NumberFormat

class MarketAdapter(private var stocks: List<Stock>) : RecyclerView.Adapter<MarketAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewholderStockBinding
            .inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(stocks[position])
    }

    override fun getItemCount() = stocks.size

    fun updateData(newStocks: List<Stock>) {
        stocks = newStocks
        notifyDataSetChanged()
    }

    class ViewHolder(private val binding: ViewholderStockBinding)
        : RecyclerView.ViewHolder(binding.root) {
        fun bind(stock: Stock) {
            binding.stockName.text = stock.name
            binding.stockSymbol.text = stock.symbol

            val priceFormat = NumberFormat.getCurrencyInstance()
            binding.stockPrice.text = priceFormat.format(stock.price)

            val changePercentage = (stock.change / stock.price) * 100
            binding.stockChange.text = String.format("%.2f%%", changePercentage)

            if (stock.change > 0) {
                binding.stockChange.setTextColor(Color.GREEN)
            } else {
                binding.stockChange.setTextColor(Color.RED)
            }
        }
    }
}
