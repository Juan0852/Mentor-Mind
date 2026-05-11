package com.mentormindapp.mentormind.ui.screens.cart

import com.mentormindapp.mentormind.ui.components.cart.CartItemUi

data class CartUiState(
    val items: List<CartItemUi> = emptyList(),
    val selectedItemIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val isCheckoutLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val totalItems: Int
        get() = selectedItemIds.size

    val subtotalCents: Int
        get() = items
            .filter { item -> selectedItemIds.contains(item.id) }
            .sumOf { item -> item.priceCents }
}
