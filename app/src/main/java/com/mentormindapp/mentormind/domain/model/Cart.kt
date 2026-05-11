package com.mentormindapp.mentormind.domain.model

data class Cart(
    val items: List<CartItem>
) {
    val selectedItems: List<CartItem>
        get() = items.filter { it.isSelected }

    val selectedTotal: Double
        get() = selectedItems.sumOf { it.course.price }
}

data class CartItem(
    val id: Long,
    val course: Course,
    val isSelected: Boolean = true,
    val addedAt: String? = null
)
