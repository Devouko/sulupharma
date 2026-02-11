package com.sulufirm.ecommerce.core

import retrofit2.Response

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Resource<T> {
    return try {
        val response = apiCall()
        if (response.isSuccessful) {
            response.body()?.let {
                Resource.Success(it)
            } ?: Resource.Error("Empty response body")
        } else {
            Resource.Error("Error: ${response.code()} ${response.message()}")
        }
    } catch (e: Exception) {
        Resource.Error(e.message ?: "Unknown error occurred")
    }
}
