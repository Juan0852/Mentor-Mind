package com.mentormindapp.mentormind.data.remote.api

import com.mentormindapp.mentormind.data.remote.dto.cart.AddCartItemRequestDto
import com.mentormindapp.mentormind.data.remote.dto.cart.CartResponseDto
import com.mentormindapp.mentormind.data.remote.dto.cart.CheckoutRequestDto
import com.mentormindapp.mentormind.data.remote.dto.cart.UpdateCartItemSelectionRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface CartApi {

    @GET("cart")
    suspend fun getCart(): Response<CartResponseDto>

    @POST("cart/items")
    suspend fun addCartItem(
        @Body request: AddCartItemRequestDto
    ): Response<CartResponseDto>

    @DELETE("cart/items/{cartItemId}")
    suspend fun removeCartItem(
        @Path("cartItemId") cartItemId: Long
    ): Response<CartResponseDto>

    @PATCH("cart/items/{cartItemId}/selection")
    suspend fun updateCartItemSelection(
        @Path("cartItemId") cartItemId: Long,
        @Body request: UpdateCartItemSelectionRequestDto
    ): Response<CartResponseDto>

    @POST("cart/checkout")
    suspend fun checkout(
        @Body request: CheckoutRequestDto
    ): Response<CartResponseDto>
}
