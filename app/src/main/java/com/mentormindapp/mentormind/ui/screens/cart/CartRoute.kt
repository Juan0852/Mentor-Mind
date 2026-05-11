package com.mentormindapp.mentormind.ui.screens.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.CartRepository

@Composable
fun CartRoute(
    cartRepository: CartRepository,
    onBackClick: () -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val viewModel: CartViewModel = viewModel(
        factory = CartViewModel.factory(cartRepository)
    )
    val uiState by viewModel.uiState.collectAsState()

    CartScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onRemoveItem = viewModel::onRemoveItem,
        onItemSelectionChange = viewModel::onItemSelectionChanged,
        onClearCart = viewModel::onClearCart,
        onCheckoutClick = viewModel::onCheckoutClick,
        onCoursesClick = onCoursesClick,
        onHomeClick = onHomeClick,
        onCreatePostClick = onCreatePostClick,
        onNotificationsClick = onNotificationsClick,
        onProfileClick = onProfileClick
    )
}
