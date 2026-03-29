package com.freshcart.grocery.data.remote

import com.google.gson.annotations.SerializedName
import com.freshcart.grocery.model.Product

/** Raw JSON shape returned by the API */
data class QuantityToPrice(
    @SerializedName("quantity_label") val quantityLabel: String,
    @SerializedName("price")          val price: Int
)

data class ApiProduct(
    @SerializedName("id")               val id: Int,
    @SerializedName("name")             val name: String,
    @SerializedName("picture")          val picture: String,          // full data URI
    @SerializedName("quantity_to_price") val quantityToPrice: List<QuantityToPrice>
) {
    /** Map to the UI model. Takes first quantity/price entry if available. */
    fun toProduct(category: String = "All"): Product {
        val first = quantityToPrice.firstOrNull()
        return Product(
            id          = id,
            name        = name,
            price       = first?.price?.toDouble() ?: 0.0,
            weight      = first?.quantityLabel ?: "",
            imageBase64 = picture,
            category    = category
        )
    }
}
