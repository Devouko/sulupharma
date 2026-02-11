package com.sulufirm.ecommerce.domain.usecase

import com.sulufirm.ecommerce.domain.model.User
import com.sulufirm.ecommerce.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(mobile: String, password: String): Result<User> =
        repository.login(mobile, password)
}
