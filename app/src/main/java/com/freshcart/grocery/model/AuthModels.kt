package com.freshcart.grocery.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val phone_number: String,
    val password: String
)

data class UserDto(
    val id: Int,
    val name: String
)

data class LoginResponse(
    @SerializedName("Message") val message: String?,
    @SerializedName("user") val user: UserDto?,
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("refresh_token") val refreshToken: String?
)
// Based on the Swagger UI the keys for response are additionalProp1, additionalProp2, additionalProp3.
// We are mapping them logically, though actual keys might differ in the backend final version.

data class SignupRequest(
    val name: String,
    val phone_number: String,
    val password: String
)

data class SignupResponse(
    @SerializedName("Message") val message: String?,
    @SerializedName("user") val user: UserDto?,
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("refresh_token") val refreshToken: String?
)

data class RefreshResponse(
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("refresh_token") val refreshToken: String?
)
