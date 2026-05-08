package com.mentormindapp.mentormind.ui.screens.cart

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CartSeeders.loaded)
    val uiState = _uiState.asStateFlow()

    fun onRemoveItem(itemId: Int) {
        _uiState.update { state ->
            state.copy(items = state.items.filterNot { it.id == itemId })
        }
    }

    fun onClearCart() {
        _uiState.update { state ->
            state.copy(items = emptyList())
        }
    }

    fun onCheckoutClick() {
        _uiState.update { state ->
            state.copy(isCheckoutLoading = false)
        }
    }
}
