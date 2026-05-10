package com.example.techcart.model

import java.io.Serializable

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val rating: Float,
    val imageResId: Int,
    val description: String,
    var soldCount: Int
) : Serializable