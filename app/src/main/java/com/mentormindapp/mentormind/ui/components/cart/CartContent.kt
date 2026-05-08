package com.mentormindapp.mentormind.ui.components.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.components.courseCard.CourseCard
import com.mentormindapp.mentormind.ui.components.courseCard.CourseCardUiModel
import com.mentormindapp.mentormind.ui.theme.Spacing
import java.util.Locale

@Composable
fun CartContent(
    items: List<CartItemUi>,
    totalItems: Int,
    subtotalCents: Int,
    isCheckoutLoading: Boolean,
    onRemoveItem: (Int) -> Unit,
    onCheckoutClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = Spacing.M,
            end = Spacing.M,
            top = Spacing.M,
            bottom = 132.dp
        ),
        verticalArrangement = Arrangement.spacedBy(Spacing.M)
    ) {
        items(
            items = items,
            key = { item -> item.id }
        ) { item ->
            CourseCard(
                model = item.toCourseCardUiModel(),
                selected = true,
                onClick = {},
                onRemoveClick = { onRemoveItem(item.id) }
            )
        }

        item {
            CartSummaryCard(
                totalItems = totalItems,
                subtotalCents = subtotalCents,
                isCheckoutLoading = isCheckoutLoading,
                onCheckoutClick = onCheckoutClick
            )
        }
    }
}

private fun CartItemUi.toCourseCardUiModel(): CourseCardUiModel {
    return CourseCardUiModel(
        id = id.toString(),
        image = imageRes,
        title = title,
        authorName = mentorName,
        formattedPrice = formatPrice(priceCents),
        technologyText = technologyText,
        technologyIcon = technologyIconRes
    )
}

private fun formatPrice(priceCents: Int): String {
    return String.format(Locale.US, "%.2f EUR", priceCents / 100f)
}
