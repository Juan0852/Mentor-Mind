package com.mentormindapp.mentormind.ui.components.topBar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.components.buttons.ShoppingCartButton
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    showBackButton: Boolean = false,
    showShoppingCartButton: Boolean = false,
    shoppingCartButtonSize: Dp = 36.dp,
    shoppingCartButtonEnabled: Boolean = false,
    shoppingCartBadgeCount: Int = 0,
    hasRoundedBottomCorners: Boolean = true,
    onBackClicked: (() -> Unit)? = null,
    onShoppingCartClicked: () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}

) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = if (hasRoundedBottomCorners) {
            RoundedCornerShape(
                bottomStart = 20.dp,
                bottomEnd = 20.dp
            )
        } else {
            RectangleShape
        },
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 3.dp
    ) {
        Box(
            modifier = Modifier
                .statusBarsPadding()
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Row(
                modifier = Modifier.align(Alignment.CenterStart),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppTopBarNavigationIcon(
                    showBackButton = showBackButton,
                    onBackClicked = onBackClicked
                )
            }

            Text(
                text = title,
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (showShoppingCartButton) {
                    ShoppingCartButton(
                        size = shoppingCartButtonSize,
                        enabled = shoppingCartButtonEnabled,
                        badgeCount = shoppingCartBadgeCount,
                        modifier = Modifier.padding(end = Spacing.M),
                        onClick = onShoppingCartClicked
                    )
                }

                actions()
            }
        }
    }
}

@Composable
private fun AppTopBarNavigationIcon(
    showBackButton: Boolean,
    onBackClicked: (() -> Unit)?
) {
    if (showBackButton && onBackClicked != null) {
        IconButton(onClick = onBackClicked) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Volver"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_NoBack() {
    MentorMindTheme {
        AppTopBar(
            title = "Home"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_WithBack() {
    MentorMindTheme {
        AppTopBar(
            title = "Detalle",
            showBackButton = true,
            onBackClicked = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_FlatBottom() {
    MentorMindTheme {
        AppTopBar(
            title = "Feed",
            hasRoundedBottomCorners = false
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_WithCart() {
    MentorMindTheme {
        AppTopBar(
            title = "Feed",
            showShoppingCartButton = true,
            shoppingCartButtonEnabled = true,
            shoppingCartBadgeCount = 2,
            onShoppingCartClicked = {}
        )
    }
}
