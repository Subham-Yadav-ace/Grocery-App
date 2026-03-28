package com.freshcart.grocery.data

import com.freshcart.grocery.model.Category
import com.freshcart.grocery.model.Product

// ─────────────────────────────────────────────────────────
// Categories
// ─────────────────────────────────────────────────────────
val sampleCategories = listOf(
    Category(1, "Fruits",      "🍎"),
    Category(2, "Vegetables",  "🥦"),
    Category(3, "Dairy",       "🥛"),
    Category(4, "Bakery",      "🍞"),
    Category(5, "Snacks",      "🍟"),
    Category(6, "Beverages",   "🧃")
)

// ─────────────────────────────────────────────────────────
// Products  (id, name, price ₹, weight, emoji, category)
// ─────────────────────────────────────────────────────────
val sampleProducts = listOf(

    // ── Fruits ───────────────────────────────────────────
    Product(1,  "Banana",        40.0,  "1 kg",  "🍌", "Fruits"),
    Product(2,  "Apple",        150.0,  "1 kg",  "🍎", "Fruits"),
    Product(3,  "Mango",        120.0,  "1 kg",  "🥭", "Fruits"),
    Product(4,  "Watermelon",    80.0,  "1 pc",  "🍉", "Fruits"),
    Product(5,  "Grapes",       100.0,  "500 g", "🍇", "Fruits"),

    // ── Vegetables ───────────────────────────────────────
    Product(6,  "Tomato",        30.0,  "500 g", "🍅", "Vegetables"),
    Product(7,  "Onion",         25.0,  "1 kg",  "🧅", "Vegetables"),
    Product(8,  "Potato",        20.0,  "1 kg",  "🥔", "Vegetables"),
    Product(9,  "Carrot",        35.0,  "500 g", "🥕", "Vegetables"),
    Product(10, "Broccoli",      60.0,  "500 g", "🥦", "Vegetables"),

    // ── Dairy ────────────────────────────────────────────
    Product(11, "Full Cream Milk", 60.0, "1 L",   "🥛", "Dairy"),
    Product(12, "Curd",           40.0, "400 g",  "🫙", "Dairy"),
    Product(13, "Butter",         55.0, "100 g",  "🧈", "Dairy"),
    Product(14, "Paneer",        120.0, "200 g",  "🧀", "Dairy"),
    Product(15, "Cheese Slice",   90.0, "200 g",  "🧀", "Dairy"),

    // ── Bakery ───────────────────────────────────────────
    Product(16, "White Bread",   35.0, "400 g",  "🍞", "Bakery"),
    Product(17, "Brown Bread",   45.0, "400 g",  "🍞", "Bakery"),
    Product(18, "Croissant",     30.0, "2 pcs",  "🥐", "Bakery"),
    Product(19, "Cake Slice",    60.0, "1 pc",   "🎂", "Bakery"),

    // ── Snacks ───────────────────────────────────────────
    Product(20, "Potato Chips",  30.0, "75 g",   "🍟", "Snacks"),
    Product(21, "Popcorn",       20.0, "50 g",   "🍿", "Snacks"),
    Product(22, "Biscuits",      25.0, "100 g",  "🍪", "Snacks"),
    Product(23, "Namkeen Mix",   40.0, "200 g",  "🥨", "Snacks"),

    // ── Beverages ────────────────────────────────────────
    Product(24, "Orange Juice",  55.0, "1 L",    "🧃", "Beverages"),
    Product(25, "Cold Coffee",   70.0, "200 ml", "☕", "Beverages"),
    Product(26, "Coconut Water", 45.0, "1 pc",   "🥥", "Beverages"),
    Product(27, "Green Tea",     90.0, "25 bags","🍵", "Beverages")
)

/** Returns products filtered by category name */
fun getProductsByCategory(category: String): List<Product> =
    sampleProducts.filter { it.category == category }

/** Returns a short list of popular/featured products for the Home screen */
val popularProducts: List<Product> = listOf(
    sampleProducts[0],  // Banana
    sampleProducts[1],  // Apple
    sampleProducts[10], // Milk
    sampleProducts[15], // White Bread
    sampleProducts[19], // Chips
    sampleProducts[23]  // Orange Juice
)
