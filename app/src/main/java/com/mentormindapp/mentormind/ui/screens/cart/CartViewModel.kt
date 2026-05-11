package com.mentormindapp.mentormind.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.data.mapper.ui.toCartItemUi
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Cart
import com.mentormindapp.mentormind.domain.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CartViewModel(
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CartSeeders.loaded.copy(isLoading = true))
    val uiState = _uiState.asStateFlow()

    init {
        loadCart()
    }

    fun loadCart() {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, errorMessage = null)
            }

            when (val result = cartRepository.getCart()) {
                is AppResult.Success -> {
                    _uiState.update { result.data.toUiState() }
                }

                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorMessage = result.error.toCartMessage()
                        )
                    }
                }
            }
        }
    }

    fun onRemoveItem(itemId: Int) {
        if (isUsingSeederFallback()) {
            removeItemLocally(itemId)
            return
        }

        val previousState = _uiState.value
        removeItemLocally(itemId)

        viewModelScope.launch {
            when (val result = cartRepository.removeCartItem(itemId.toLong())) {
                is AppResult.Success -> {
                    _uiState.update { result.data.toUiState() }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        previousState.copy(errorMessage = result.error.toCartMessage())
                    }
                }
            }
        }
    }

    fun onItemSelectionChanged(itemId: Int, isSelected: Boolean) {
        if (isUsingSeederFallback()) {
            updateSelectionLocally(itemId, isSelected)
            return
        }

        val previousState = _uiState.value
        updateSelectionLocally(itemId, isSelected)

        viewModelScope.launch {
            when (val result = cartRepository.updateCartItemSelection(itemId.toLong(), isSelected)) {
                is AppResult.Success -> {
                    _uiState.update { result.data.toUiState() }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        previousState.copy(errorMessage = result.error.toCartMessage())
                    }
                }
            }
        }
    }

    private fun removeItemLocally(itemId: Int) {
        _uiState.update { state ->
            state.copy(
                items = state.items.filterNot { it.id == itemId },
                selectedItemIds = state.selectedItemIds - itemId
            )
        }
    }

    fun onClearCart() {
        if (isUsingSeederFallback()) {
            _uiState.update { state ->
                state.copy(items = emptyList(), selectedItemIds = emptySet())
            }
            return
        }

        val previousItems = _uiState.value.items
        _uiState.update { state ->
            state.copy(items = emptyList(), selectedItemIds = emptySet())
        }

        viewModelScope.launch {
            previousItems.forEach { item ->
                cartRepository.removeCartItem(item.id.toLong())
            }
            loadCart()
        }
    }

    fun onCheckoutClick(selectedItemIds: Set<Int>) {
        if (selectedItemIds.isEmpty()) return

        if (isUsingSeederFallback()) {
            _uiState.update { state -> state.copy(isCheckoutLoading = false) }
            return
        }

        _uiState.update { state ->
            state.copy(isCheckoutLoading = true, errorMessage = null)
        }

        viewModelScope.launch {
            when (val result = cartRepository.checkout(selectedItemIds.map { it.toLong() })) {
                is AppResult.Success -> {
                    _uiState.update { result.data.toUiState() }
                }

                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isCheckoutLoading = false,
                            errorMessage = result.error.toCartMessage()
                        )
                    }
                }
            }
        }
    }

    private fun updateSelectionLocally(itemId: Int, isSelected: Boolean) {
        _uiState.update { state ->
            val selectedItemIds = if (isSelected) {
                state.selectedItemIds + itemId
            } else {
                state.selectedItemIds - itemId
            }
            state.copy(selectedItemIds = selectedItemIds)
        }
    }

    private fun isUsingSeederFallback(): Boolean {
        return _uiState.value.errorMessage != null
    }

    private fun Cart.toUiState(): CartUiState {
        val items = this.items.map { item -> item.toCartItemUi() }
        return CartUiState(
            items = items,
            selectedItemIds = items
                .filter { item -> item.isAvailable && item.isSelected }
                .map { item -> item.id }
                .toSet(),
            isLoading = false,
            isCheckoutLoading = false,
            errorMessage = null
        )
    }

    private fun AppError.toCartMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió el carrito."
            is AppError.Validation -> message ?: "No se pudo procesar el carrito."
            is AppError.Server -> message ?: "Error del servidor al actualizar el carrito."
            is AppError.Unknown -> message ?: "No se pudo cargar el carrito."
        }
    }

    companion object {
        fun factory(cartRepository: CartRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CartViewModel(cartRepository) as T
                }
            }
        }
    }
}
