package com.sulufirm.ecommerce.domain.usecase

import com.sulufirm.ecommerce.domain.model.Product
import com.sulufirm.ecommerce.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Flow<List<Product>> = repository.getProducts()
}
