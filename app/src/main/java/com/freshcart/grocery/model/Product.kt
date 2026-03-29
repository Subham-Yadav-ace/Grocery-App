package com.freshcart.grocery.model

/**
 * Represents a single grocery product.
 *
 * @param id         Unique identifier
 * @param name       Product display name
 * @param price      Price in INR (₹) — taken from first quantity_to_price entry
 * @param weight     Weight or quantity label e.g. "1 kg" — taken from first quantity_to_price entry
 * @param imageBase64 Full data URI (data:image/png;base64,...) or plain base64 string
 * @param category   Category name this product belongs to (assigned client-side)
 */
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val weight: String,
    val imageBase64: String,   // replaces emoji
    val category: String
)
