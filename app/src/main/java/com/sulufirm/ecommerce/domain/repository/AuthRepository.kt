package com.sulufirm.ecommerce.domain.repository

import com.sulufirm.ecommerce.domain.model.User

interface AuthRepository {
    suspend fun login(mobile: String, password: String): Result<User>
    suspend fun logout()
    suspend fun getCurrentUser(): User?
}
