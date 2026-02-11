package com.sulufirm.ecommerce.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey
    val productId: Int,
    val productName: String,
    val productImage: String,
    val productPrice: Double,
    val quantity: Int
)

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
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
    val description: String
)
