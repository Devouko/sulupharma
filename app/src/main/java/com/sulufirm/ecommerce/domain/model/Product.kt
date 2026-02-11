package com.sulufirm.ecommerce.domain.model

data class Product(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val price: Double,
    val title: String,
    val unit: String,
    val quantity: Int,
    val stock: Int,
    val category: String,
    val type: String,
    val description: String = ""
)
