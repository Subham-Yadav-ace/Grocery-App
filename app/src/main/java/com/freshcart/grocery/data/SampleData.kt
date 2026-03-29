package com.freshcart.grocery.data

import com.freshcart.grocery.model.Category

// ─────────────────────────────────────────────────────────
// Categories — still used by the HomeScreen category row
// ─────────────────────────────────────────────────────────
val sampleCategories = listOf(
    Category(1, "Fruits",      "🍎"),
    Category(2, "Vegetables",  "🥦"),
    Category(3, "Dairy",       "🥛"),
    Category(4, "Bakery",      "🍞"),
    Category(5, "Snacks",      "🍟"),
    Category(6, "Beverages",   "🧃")
)

// Products are now fetched live from the API via ProductViewModel.
// SampleData no longer holds any product lists.
