package com.mentormindapp.mentormind.ui.screens.cart

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar.CutoutButton
import com.mentormindapp.mentormind.ui.components.cart.CartContent
import com.mentormindapp.mentormind.ui.components.cart.CartEmptyState
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun CartScreen(
    uiState: CartUiState,
    onBackClick: () -> Unit = {},
    onRemoveItem: (Int) -> Unit = {},
    onItemSelectionChange: (Int, Boolean) -> Unit = { _, _ -> },
    onClearCart: () -> Unit = {},
    onCheckoutClick: (Set<Int>) -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Carrito",
                showBackButton = true,
                onBackClicked = onBackClick,
                actions = {
                    if (uiState.items.isNotEmpty()) {
                        TextButton(
                            modifier = Modifier.padding(end = Spacing.S),
                            onClick = onClearCart
                        ) {
                            Text(text = "Vaciar")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (uiState.isLoading && uiState.items.isEmpty()) {
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = "Cargando carrito...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            } else if (uiState.items.isEmpty()) {
                CartEmptyState(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = Spacing.M)
                        .padding(bottom = 116.dp)
                )
            } else {
                CartContent(
                    items = uiState.items,
                    selectedItemIds = uiState.selectedItemIds,
                    errorMessage = uiState.errorMessage,
                    isCheckoutLoading = uiState.isCheckoutLoading,
                    onRemoveItem = onRemoveItem,
                    onItemSelectionChange = onItemSelectionChange,
                    onCheckoutClick = onCheckoutClick
                )
            }

            BottomNavFourActionsPanel(
                isFabSelected = false,
                onFabClick = onCreatePostClick,
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = false,
                        onClick = onHomeClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = false,
                        onClick = onCoursesClick
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = false,
                        onClick = onNotificationsClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = false,
                        onClick = onProfileClick
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CartScreenPreview() {
    MentorMindTheme {
        CartScreen(uiState = CartSeeders.loaded)
    }
}

@Preview(showBackground = true)
@Composable
private fun EmptyCartScreenPreview() {
    MentorMindTheme {
        CartScreen(uiState = CartSeeders.empty)
    }
}
