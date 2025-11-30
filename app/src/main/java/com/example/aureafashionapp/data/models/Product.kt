package com.example.aureafashionapp.data.models

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    val imageUrl: Int, // Drawable resource ID
    val description: String
)