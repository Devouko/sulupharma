package com.sulufirm.ecommerce.data.repository

import com.sulufirm.ecommerce.data.local.ProductDao
import com.sulufirm.ecommerce.data.remote.ApiService
import com.sulufirm.ecommerce.domain.model.Product
import com.sulufirm.ecommerce.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val productDao: ProductDao
) : ProductRepository {
    
    override suspend fun getProducts(): Flow<List<Product>> {
        return productDao.getAllProducts().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getProductById(id: Int): Product? {
        return productDao.getProductById(id)?.toDomain()
    }
    
    override suspend fun getProductsByCategory(category: String): Flow<List<Product>> {
        return productDao.getAllProducts().map { entities ->
            entities.filter { it.category == category }.map { it.toDomain() }
        }
    }
    
    override suspend fun searchProducts(query: String): Flow<List<Product>> {
        return productDao.getAllProducts().map { entities ->
            entities.filter { it.name.contains(query, ignoreCase = true) }.map { it.toDomain() }
        }
    }
}
