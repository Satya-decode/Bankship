package com.example.bankship.Domain

data class Stock(
    val name: String,
    val symbol: String,
    val price: Double,
    val change: Double
)
