package com.mentormindapp.mentormind.ui.screens.cart

import com.mentormindapp.mentormind.ui.components.cart.CartItemUi

data class CartUiState(
    val items: List<CartItemUi> = emptyList(),
    val isCheckoutLoading: Boolean = false
) {
    val totalItems: Int
        get() = items.size

    val subtotalCents: Int
        get() = items.sumOf { it.priceCents }
}
