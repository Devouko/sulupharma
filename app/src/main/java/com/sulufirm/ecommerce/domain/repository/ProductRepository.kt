package com.sulufirm.ecommerce.domain.repository

import com.sulufirm.ecommerce.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProducts(): Flow<List<Product>>
    suspend fun getProductById(id: Int): Product?
    suspend fun getProductsByCategory(category: String): Flow<List<Product>>
    suspend fun searchProducts(query: String): Flow<List<Product>>
}
