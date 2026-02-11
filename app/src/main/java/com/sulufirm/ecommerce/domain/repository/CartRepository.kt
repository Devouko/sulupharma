package com.sulufirm.ecommerce.domain.repository

import com.sulufirm.ecommerce.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    suspend fun addToCart(productId: Int, quantity: Int)
    suspend fun removeFromCart(productId: Int)
    suspend fun updateQuantity(productId: Int, quantity: Int)
    suspend fun getCartItems(): Flow<List<CartItem>>
    suspend fun clearCart()
}
