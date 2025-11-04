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
    class ViewHolder(val binding: ViewholderLastTransactionBinding): RecyclerView.ViewHolder(binding.root)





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
        Glide.with(holder.itemView.context)
            .load(list[position].ImageUrl)
            .into(holder.binding.Img)

        holder.binding.pricetxt.text = "$" + list[position].amount
        holder.binding.locationTxt.text = list[position].name
        holder.binding.dateTxt.text = list[position].date


        val amount = list[position].amount.toDouble()
        if (amount>=0){
            holder.binding.pricetxt.setTextColor(Color.GREEN)
        }else{
            holder.binding.pricetxt.setTextColor(Color.RED)

        }
    }

    override fun getItemCount(): Int = list.size
}