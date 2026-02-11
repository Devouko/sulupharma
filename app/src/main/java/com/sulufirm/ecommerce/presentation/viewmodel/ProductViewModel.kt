package com.sulufirm.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sulufirm.ecommerce.domain.model.Product
import com.sulufirm.ecommerce.domain.usecase.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModel() {
    
    private val _productsState = MutableStateFlow<UiState<List<Product>>>(UiState.Idle)
    val productsState: StateFlow<UiState<List<Product>>> = _productsState
    
    fun loadProducts() {
        viewModelScope.launch {
            _productsState.value = UiState.Loading
            try {
                getProductsUseCase().catch { e ->
                    _productsState.value = UiState.Error(e.message ?: "Unknown error")
                }.collect { products ->
                    _productsState.value = UiState.Success(products)
                }
            } catch (e: Exception) {
                _productsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
