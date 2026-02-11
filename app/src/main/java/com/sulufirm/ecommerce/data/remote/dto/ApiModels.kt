package com.sulufirm.ecommerce.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val mobile: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val token: String,
    val user: UserDto
)

data class UserDto(
    val id: String,
    val mobile: String,
    val name: String,
    val email: String?
)

data class ProductDto(
    val id: Int,
    val name: String,
    @SerializedName("image_url")
    val imageUrl: String,
    val price: Double,
    val title: String,
    val unit: String,
    val quantity: Int,
    val stock: Int,
    val category: String,
    val type: String,
    val description: String?
)
