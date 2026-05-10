package com.mentormindapp.mentormind.ui.components.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
    var expandedItemIds by rememberSaveable { mutableStateOf(emptySet<Int>()) }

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
                isExpanded = expandedItemIds.contains(item.id),
                onExpandClick = {
                    expandedItemIds = if (expandedItemIds.contains(item.id)) {
                        expandedItemIds - item.id
                    } else {
                        expandedItemIds + item.id
                    }
                },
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
        description = description,
        classPlan = classPlan,
        formattedPrice = formatPrice(priceCents),
        technologyText = technologyText,
        technologyIcon = technologyIconRes
    )
}

private fun formatPrice(priceCents: Int): String {
    return String.format(Locale.US, "%.2f EUR", priceCents / 100f)
}
