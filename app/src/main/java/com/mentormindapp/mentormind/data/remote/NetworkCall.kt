package com.mentormindapp.mentormind.data.remote

import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import java.io.IOException
import kotlinx.serialization.SerializationException
import retrofit2.Response

suspend fun <T> safeNetworkCall(call: suspend () -> Response<T>): AppResult<T> {
    return try {
        val response = call()
        val body = response.body()

        when {
            response.isSuccessful && body != null -> AppResult.Success(body)
            response.isSuccessful -> AppResult.Error(AppError.EmptyBody)
            response.code() == HTTP_UNAUTHORIZED -> AppResult.Error(AppError.Unauthorized)
            response.code() in HTTP_VALIDATION_RANGE -> {
                AppResult.Error(AppError.Validation(response.errorMessage()))
            }
            else -> AppResult.Error(
                AppError.Server(
                    code = response.code(),
                    message = response.errorMessage()
                )
            )
        }
    } catch (_: IOException) {
        AppResult.Error(AppError.Network)
    } catch (error: SerializationException) {
        AppResult.Error(AppError.Unknown(error.message))
    } catch (error: Throwable) {
        AppResult.Error(AppError.Unknown(error.message))
    }
}

suspend fun safeEmptyNetworkCall(call: suspend () -> Response<Unit>): AppResult<Unit> {
    return try {
        val response = call()

        when {
            response.isSuccessful -> AppResult.Success(Unit)
            response.code() == HTTP_UNAUTHORIZED -> AppResult.Error(AppError.Unauthorized)
            response.code() in HTTP_VALIDATION_RANGE -> {
                AppResult.Error(AppError.Validation(response.errorMessage()))
            }
            else -> AppResult.Error(
                AppError.Server(
                    code = response.code(),
                    message = response.errorMessage()
                )
            )
        }
    } catch (_: IOException) {
        AppResult.Error(AppError.Network)
    } catch (error: SerializationException) {
        AppResult.Error(AppError.Unknown(error.message))
    } catch (error: Throwable) {
        AppResult.Error(AppError.Unknown(error.message))
    }
}

private fun <T> Response<T>.errorMessage(): String? {
    return errorBody()?.string()?.takeIf { it.isNotBlank() } ?: message().takeIf { it.isNotBlank() }
}

private const val HTTP_UNAUTHORIZED = 401
private val HTTP_VALIDATION_RANGE = 400..422
