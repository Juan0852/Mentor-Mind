package com.mentormindapp.mentormind.ui.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun ShoppingCartButton(
    size: Dp,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                if (enabled)
                    MaterialTheme.colorScheme.tertiary
                else
                    MaterialTheme.colorScheme.surfaceVariant
            )
            .clickable(
                enabled = enabled,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_shopping_cart),
            contentDescription = "Carrito de compras",
            tint = if (enabled)
                MaterialTheme.colorScheme.onTertiary
            else
                MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(size * 0.5f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ShoppingCartButtonPreview() {
    MentorMindTheme {
        Box(modifier = Modifier.padding(16.dp)) {

            // Botón activo
            ShoppingCartButton(
                size = 64.dp,
                onClick = {}
            )

            // Botón deshabilitado
            ShoppingCartButton(
                size = 64.dp,
                enabled = false,
                modifier = Modifier.padding(start = 80.dp),
                onClick = {}
            )
        }
    }
}
