package com.sulufirm.ecommerce.data.repository

import com.sulufirm.ecommerce.data.local.CartItemEntity
import com.sulufirm.ecommerce.data.local.ProductEntity
import com.sulufirm.ecommerce.data.remote.dto.ProductDto
import com.sulufirm.ecommerce.data.remote.dto.UserDto
import com.sulufirm.ecommerce.domain.model.CartItem
import com.sulufirm.ecommerce.domain.model.Product
import com.sulufirm.ecommerce.domain.model.User

fun ProductDto.toEntity() = ProductEntity(
    id = id,
    name = name,
    imageUrl = imageUrl,
    price = price,
    title = title,
    unit = unit,
    quantity = quantity,
    stock = stock,
    category = category,
    type = type,
    description = description ?: ""
)

fun ProductEntity.toDomain() = Product(
    id = id,
    name = name,
    imageUrl = imageUrl,
    price = price,
    title = title,
    unit = unit,
    quantity = quantity,
    stock = stock,
    category = category,
    type = type,
    description = description
)

fun UserDto.toDomain(token: String) = User(
    id = id,
    mobile = mobile,
    name = name,
    email = email ?: "",
    token = token
)
