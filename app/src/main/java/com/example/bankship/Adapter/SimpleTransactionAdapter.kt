package com.example.bankship.Adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bankship.R
import com.example.bankship.Domain.Transaction
import java.util.ArrayList

class SimpleTransactionAdapter(private val list: ArrayList<Transaction>) :
    RecyclerView.Adapter<SimpleTransactionAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvNote: TextView = itemView.findViewById(R.id.tvNote)
        val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_transaction, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val t = list[position]
        holder.tvDate.text = t.date
        holder.tvTitle.text = t.name
        holder.tvNote.text = ""
        holder.tvAmount.text = t.amount
        try {
            val amt = t.amount.replace("$", "").toFloat()
            if (amt >= 0) {
                holder.tvAmount.setTextColor(Color.parseColor("#FF8C00"))
            } else {
                holder.tvAmount.setTextColor(Color.RED)
            }
        } catch (_: Exception) {
            holder.tvAmount.setTextColor(Color.WHITE)
        }

    }

    override fun getItemCount(): Int = list.size
}
