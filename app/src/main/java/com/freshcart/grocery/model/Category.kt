package com.freshcart.grocery.model

/**
 * Represents a product category shown on the Category screen.
 *
 * @param id    Unique identifier
 * @param name  Category display name
 * @param emoji Emoji icon for the category
 */
data class Category(
    val id: Int,
    val name: String,
    val emoji: String
)
