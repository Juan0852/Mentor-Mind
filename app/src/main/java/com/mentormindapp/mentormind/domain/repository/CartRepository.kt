package com.mentormindapp.mentormind.domain.repository

import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Cart

interface CartRepository {
    suspend fun getCart(): AppResult<Cart>
    suspend fun addCartItem(courseId: Long): AppResult<Cart>
    suspend fun removeCartItem(cartItemId: Long): AppResult<Cart>
    suspend fun updateCartItemSelection(cartItemId: Long, isSelected: Boolean): AppResult<Cart>
    suspend fun checkout(cartItemIds: List<Long>): AppResult<Cart>
}
