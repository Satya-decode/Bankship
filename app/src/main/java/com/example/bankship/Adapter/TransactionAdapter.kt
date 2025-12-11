package com.example.bankship.Adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bankship.Domain.Transaction
import com.example.bankship.databinding.ViewholderLastTransactionBinding
import java.util.ArrayList

class TransactionAdapter(private val list: ArrayList<Transaction>):
RecyclerView.Adapter<TransactionAdapter.ViewHolder>(){
    class ViewHolder(val binding: ViewholderLastTransactionBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TransactionAdapter.ViewHolder {
        val binding = ViewholderLastTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)

    }

    override fun onBindViewHolder(holder: TransactionAdapter.ViewHolder, position: Int) {
        val transaction = list[position]
        Glide.with(holder.itemView.context)
            .load(transaction.ImageUrl)
            .into(holder.binding.Img)

        holder.binding.locationTxt.text = transaction.name
        holder.binding.dateTxt.text = transaction.date

        val amount = transaction.amount.toDouble()
        holder.binding.pricetxt.text = String.format("$%.2f", amount)

        if (amount >= 0){
            holder.binding.pricetxt.setTextColor(Color.GREEN)
        }else{
            holder.binding.pricetxt.setTextColor(Color.RED)

        }
    }

    override fun getItemCount(): Int = list.size
}