package com.mentormindapp.mentormind.data.mapper.cart

import com.mentormindapp.mentormind.data.mapper.course.toDomain
import com.mentormindapp.mentormind.data.remote.dto.cart.CartItemResponseDto
import com.mentormindapp.mentormind.data.remote.dto.cart.CartResponseDto
import com.mentormindapp.mentormind.domain.model.Cart
import com.mentormindapp.mentormind.domain.model.CartItem

fun CartResponseDto.toDomain(): Cart {
    return Cart(
        items = items.map { it.toDomain() }
    )
}

fun CartItemResponseDto.toDomain(): CartItem {
    return CartItem(
        id = id,
        course = course.toDomain(),
        isSelected = isSelected,
        addedAt = addedAt
    )
}
