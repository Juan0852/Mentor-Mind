package com.mentormindapp.mentormind.domain.model

sealed interface AppError {
    data object Network : AppError
    data object Unauthorized : AppError
    data object EmptyBody : AppError
    data class Validation(val message: String? = null) : AppError
    data class Server(val code: Int, val message: String? = null) : AppError
    data class Unknown(val message: String? = null) : AppError
}
