package com.freshcart.grocery.model

/**
 * Represents a single grocery product.
 *
 * @param id         Unique identifier
 * @param name       Product display name
 * @param price      Price in INR (₹)
 * @param weight     Weight or quantity label e.g. "1 kg", "500 g", "1 L"
 * @param emoji      Emoji used as the product image
 * @param category   Category name this product belongs to
 */
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val weight: String,
    val emoji: String,
    val category: String
)
