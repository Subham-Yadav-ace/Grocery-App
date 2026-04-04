package com.freshcart.grocery.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freshcart.grocery.data.remote.OrderApiService
import com.freshcart.grocery.data.remote.OrderedProduct
import com.freshcart.grocery.data.remote.QuantityOrdered
import com.freshcart.grocery.data.remote.OrderRequest
import com.freshcart.grocery.model.CartItem
import com.freshcart.grocery.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Represents the state of the order placement network call */
sealed class OrderState {
    object Idle    : OrderState()
    object Loading : OrderState()
    object Success : OrderState()
    data class Error(val message: String) : OrderState()
}

class CartViewModel(
    private val orderApiService: OrderApiService? = null
) : ViewModel() {

    // Reactive list — any composable observing this will recompose when it changes
    val cartItems = mutableStateListOf<CartItem>()

    private val _orderState = MutableStateFlow<OrderState>(OrderState.Idle)
    val orderState: StateFlow<OrderState> = _orderState

    // ── Read-only helpers ─────────────────────────────────

    /** Total number of individual units in the cart (for badge) */
    val itemCount: Int get() = cartItems.sumOf { it.quantity }

    /** Subtotal (before delivery fee) */
    val subtotal: Double get() = cartItems.sumOf { it.totalPrice }

    /** Fixed delivery fee */
    val deliveryFee: Double get() = if (cartItems.isEmpty()) 0.0 else 40.0

    /** Grand total */
    val total: Double get() = subtotal + deliveryFee

    // ── Actions ───────────────────────────────────────────

    /** Add a product to cart. If it already exists, increase quantity by 1. */
    fun addToCart(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id && it.product.weight == product.weight }
        if (index >= 0) {
            cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity + 1)
        } else {
            cartItems.add(CartItem(product = product, quantity = 1))
        }
    }

    /** Increase quantity by 1 */
    fun increaseQuantity(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id && it.product.weight == product.weight }
        if (index >= 0) {
            cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity + 1)
        }
    }

    /** Decrease quantity by 1. Removes item if quantity reaches 0. */
    fun decreaseQuantity(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id && it.product.weight == product.weight }
        if (index >= 0) {
            val current = cartItems[index]
            if (current.quantity <= 1) {
                cartItems.removeAt(index)
            } else {
                cartItems[index] = current.copy(quantity = current.quantity - 1)
            }
        }
    }

    /** Remove an item from the cart completely */
    fun removeFromCart(product: Product) {
        cartItems.removeAll { it.product.id == product.id && it.product.weight == product.weight }
    }

    /** Clear the entire cart (called after order is placed) */
    fun clearCart() {
        cartItems.clear()
    }

    /** Reset order state back to Idle (e.g. after consuming success/error) */
    fun resetOrderState() {
        _orderState.value = OrderState.Idle
    }

    /** Check if a product is already in the cart */
    fun isInCart(productId: Int): Boolean =
        cartItems.any { it.product.id == productId }

    /** Get current quantity of a product in cart (0 if not present) */
    fun getQuantity(productId: Int): Int =
        cartItems.find { it.product.id == productId }?.quantity ?: 0

    /**
     * Place an order via POST /orders.
     * On success the cart is cleared and [orderState] transitions to [OrderState.Success].
     */
    fun placeOrder(customerName: String, phone: String, address: String) {
        val api = orderApiService ?: run {
            // No API service injected (shouldn't happen in production); clear cart and treat as success
            clearCart()
            _orderState.value = OrderState.Success
            return
        }

        _orderState.value = OrderState.Loading

        val orderedProducts = cartItems.map { cartItem ->
            OrderedProduct(
                productName = cartItem.product.name,
                quantityOrdered = listOf(
                    QuantityOrdered(
                        packCount = cartItem.quantity,
                        quantityLabel = cartItem.product.weight
                    )
                )
            )
        }

        val request = OrderRequest(
            address = address,
            customerName = customerName,
            id = 0,
            orderedProducts = orderedProducts,
            phoneNumber = phone,
            totalPrice = total.toInt()
        )

        viewModelScope.launch {
            try {
                val response = api.placeOrder(request)
                if (response.isSuccessful) {
                    clearCart()
                    _orderState.value = OrderState.Success
                } else {
                    val errMsg = response.errorBody()?.string()
                        ?: "Order failed (${response.code()})"
                    _orderState.value = OrderState.Error(errMsg)
                }
            } catch (e: Exception) {
                _orderState.value = OrderState.Error(e.message ?: "Network error")
            }
        }
    }
}
