package com.freshcart.grocery.navigation

// ── Screen route constants ────────────────────────────────
// These are just strings used by NavController to identify screens

object Routes {
    const val SPLASH       = "splash"
    const val HOME         = "home"
    const val CATEGORY     = "category"
    const val PRODUCT_LIST = "product_list/{categoryName}"  // takes a category argument
    const val CART         = "cart"
    const val CHECKOUT     = "checkout"
    const val ORDER_CONFIRM = "order_confirm"

    // Helper to build the product list route with an actual category name
    fun productList(categoryName: String) = "product_list/$categoryName"
}
