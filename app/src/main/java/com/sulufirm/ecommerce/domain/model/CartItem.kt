package com.sulufirm.ecommerce.domain.model

data class CartItem(
    val productId: Int,
    val product: Product,
    var quantity: Int
)
