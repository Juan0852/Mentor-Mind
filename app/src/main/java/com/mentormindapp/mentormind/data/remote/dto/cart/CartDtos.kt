package com.mentormindapp.mentormind.data.remote.dto.cart

import com.mentormindapp.mentormind.data.remote.dto.course.CourseResponseDto
import kotlinx.serialization.Serializable

@Serializable
data class CartResponseDto(
    val items: List<CartItemResponseDto> = emptyList(),
    val selectedTotal: Double? = null
)

@Serializable
data class CartItemResponseDto(
    val id: Long,
    val course: CourseResponseDto,
    val isSelected: Boolean = true,
    val addedAt: String? = null
)

@Serializable
data class AddCartItemRequestDto(
    val courseId: Long
)

@Serializable
data class RemoveCartItemRequestDto(
    val courseId: Long
)

@Serializable
data class UpdateCartItemSelectionRequestDto(
    val isSelected: Boolean
)

@Serializable
data class CheckoutRequestDto(
    val cartItemIds: List<Long>
)
