package com.mentormindapp.mentormind.data.repository

import com.mentormindapp.mentormind.data.mapper.cart.toDomain
import com.mentormindapp.mentormind.data.remote.api.CartApi
import com.mentormindapp.mentormind.data.remote.dto.cart.AddCartItemRequestDto
import com.mentormindapp.mentormind.data.remote.dto.cart.CheckoutRequestDto
import com.mentormindapp.mentormind.data.remote.dto.cart.UpdateCartItemSelectionRequestDto
import com.mentormindapp.mentormind.data.remote.safeNetworkCall
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Cart
import com.mentormindapp.mentormind.domain.model.map
import com.mentormindapp.mentormind.domain.repository.CartRepository

class RemoteCartRepository(
    private val cartApi: CartApi
) : CartRepository {

    override suspend fun getCart(): AppResult<Cart> {
        return safeNetworkCall { cartApi.getCart() }.map { it.toDomain() }
    }

    override suspend fun addCartItem(courseId: Long): AppResult<Cart> {
        return safeNetworkCall {
            cartApi.addCartItem(AddCartItemRequestDto(courseId = courseId))
        }.map { it.toDomain() }
    }

    override suspend fun removeCartItem(cartItemId: Long): AppResult<Cart> {
        return safeNetworkCall { cartApi.removeCartItem(cartItemId) }.map { it.toDomain() }
    }

    override suspend fun updateCartItemSelection(cartItemId: Long, isSelected: Boolean): AppResult<Cart> {
        return safeNetworkCall {
            cartApi.updateCartItemSelection(
                cartItemId = cartItemId,
                request = UpdateCartItemSelectionRequestDto(isSelected = isSelected)
            )
        }.map { it.toDomain() }
    }

    override suspend fun checkout(cartItemIds: List<Long>): AppResult<Cart> {
        return safeNetworkCall {
            cartApi.checkout(CheckoutRequestDto(cartItemIds = cartItemIds))
        }.map { it.toDomain() }
    }
}
