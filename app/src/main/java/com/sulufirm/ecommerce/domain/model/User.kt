package com.sulufirm.ecommerce.domain.model

data class User(
    val id: String,
    val mobile: String,
    val name: String,
    val email: String = "",
    val token: String
)
