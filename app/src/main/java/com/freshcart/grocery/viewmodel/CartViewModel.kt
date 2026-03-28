package com.freshcart.grocery.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.freshcart.grocery.model.CartItem
import com.freshcart.grocery.model.Product

class CartViewModel : ViewModel() {

    // Reactive list — any composable observing this will recompose when it changes
    val cartItems = mutableStateListOf<CartItem>()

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
        val index = cartItems.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity + 1)
        } else {
            cartItems.add(CartItem(product = product, quantity = 1))
        }
    }

    /** Increase quantity by 1 */
    fun increaseQuantity(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity + 1)
        }
    }

    /** Decrease quantity by 1. Removes item if quantity reaches 0. */
    fun decreaseQuantity(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id }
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
        cartItems.removeAll { it.product.id == product.id }
    }

    /** Clear the entire cart (called after order is placed) */
    fun clearCart() {
        cartItems.clear()
    }

    /** Check if a product is already in the cart */
    fun isInCart(productId: Int): Boolean =
        cartItems.any { it.product.id == productId }

    /** Get current quantity of a product in cart (0 if not present) */
    fun getQuantity(productId: Int): Int =
        cartItems.find { it.product.id == productId }?.quantity ?: 0
}
