package com.mentormindapp.mentormind.ui.components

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
fun ButtonShoppingCart(
    modifier: Modifier = Modifier,
    size: Dp ,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.tertiary)
            .then(
                if (onClick != null) {
                    Modifier.clickable { onClick() }
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        // Ícono del carrito
        Icon(
            painter = painterResource(R.drawable.shopping_cart),
            contentDescription = "Carrito de compras",
            tint = MaterialTheme.colorScheme.onTertiary,
            modifier = Modifier.size(size * 0.5f) // Ícono al 50% del tamaño total
        )

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewButtonShoppingCart() {
    MentorMindTheme {
        ButtonShoppingCart(
            modifier = Modifier.padding(16.dp),
            size = 64.dp
        )
    }
}