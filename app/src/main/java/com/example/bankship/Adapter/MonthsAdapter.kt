package com.example.bankship.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bankship.R
import com.example.bankship.Domain.MonthData
import java.util.ArrayList

class MonthsAdapter(private val context: Context, private val months: ArrayList<MonthData>) :
    RecyclerView.Adapter<MonthsAdapter.MonthVH>() {

    class MonthVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMonth: TextView = itemView.findViewById(R.id.tvMonth)
        val rvTransactions: RecyclerView = itemView.findViewById(R.id.rvTransactions)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonthVH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_month, parent, false)
        return MonthVH(v)
    }

    override fun onBindViewHolder(holder: MonthVH, position: Int) {
        val month = months[position]
        holder.tvMonth.text = month.monthName

        holder.rvTransactions.layoutManager = LinearLayoutManager(context,
            LinearLayoutManager.VERTICAL, false)
        holder.rvTransactions.adapter = com.example.bankship.Adapter
            .SimpleTransactionAdapter(month.transactions)
        holder.rvTransactions.isNestedScrollingEnabled = false
    }

    override fun getItemCount(): Int = months.size
}
