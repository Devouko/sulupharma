package com.sulufirm.ecommerce.domain.usecase

import com.sulufirm.ecommerce.domain.model.CartItem
import com.sulufirm.ecommerce.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCartItemsUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(): Flow<List<CartItem>> = repository.getCartItems()
}

class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(productId: Int, quantity: Int) =
        repository.addToCart(productId, quantity)
}
