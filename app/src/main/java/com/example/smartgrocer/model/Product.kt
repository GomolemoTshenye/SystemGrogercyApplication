package com.example.smartgrocer.model

data class Product(
    var id: String = "",
    var name: String = "",
    var price: Double = 0.0,
    var category: String = "",
    var isAvailable: Boolean = true
)