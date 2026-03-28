package com.freshcart.grocery.model

/**
 * Represents a product that has been added to the cart.
 *
 * @param product  The product being purchased
 * @param quantity How many units the user wants
 */
data class CartItem(
    val product: Product,
    val quantity: Int = 1
) {
    /** Computed total price for this line item */
    val totalPrice: Double get() = product.price * quantity
}
