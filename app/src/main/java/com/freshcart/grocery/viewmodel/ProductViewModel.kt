package com.freshcart.grocery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freshcart.grocery.data.remote.RetrofitClient
import com.freshcart.grocery.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    // Bearer token — kept here centrally; swap when refreshed
    private val authHeader =
        "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9." +
        "eyJleHAiOjE3NzQ3OTEwMzIsInR5cGUiOiJhY2Nlc3MiLCJ1c2VyX2lkIjoxMH0." +
        "H5mIZoLZXb4AEKJAij9BNxgF6RgLI1vAxBrYpMBfC2A"

    private val _products   = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value     = null
            try {
                val apiProducts = RetrofitClient.productApiService.getProducts(authHeader)
                _products.value = apiProducts.map { it.toProduct() }
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
