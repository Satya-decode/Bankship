package com.example.bankship.Domain

import java.io.Serializable

data class MonthData(
    var monthName: String = "",
    var transactions: ArrayList<Transaction> = ArrayList()
): Serializable

