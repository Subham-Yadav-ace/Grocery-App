package com.freshcart.grocery.data.remote

import com.google.gson.annotations.SerializedName

/** Represents quantity info for an ordered product */
data class QuantityOrdered(
    @SerializedName("pack_count")    val packCount: Int,
    @SerializedName("quantity_label") val quantityLabel: String
)

/** A single product in the order */
data class OrderedProduct(
    @SerializedName("product_name")     val productName: String,
    @SerializedName("quantity_ordered") val quantityOrdered: List<QuantityOrdered>
)

/** Request body sent to POST /orders */
data class OrderRequest(
    @SerializedName("address")          val address: String,
    @SerializedName("customer_name")    val customerName: String,
    @SerializedName("id")               val id: Int = 0,
    @SerializedName("ordered_products") val orderedProducts: List<OrderedProduct>,
    @SerializedName("phone_number")     val phoneNumber: String,
    @SerializedName("total_price")      val totalPrice: Int
)
