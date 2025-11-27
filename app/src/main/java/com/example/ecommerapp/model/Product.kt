package com.example.ecommerapp.model

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val images: List<Int>
)
