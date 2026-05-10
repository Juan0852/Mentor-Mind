package com.mentormindapp.mentormind.ui.components.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.LaunchedEffect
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
    isCheckoutLoading: Boolean,
    onRemoveItem: (Int) -> Unit,
    onCheckoutClick: () -> Unit
) {
    var expandedItemIds by rememberSaveable { mutableStateOf(emptySet<Int>()) }
    var selectedItemIds by rememberSaveable {
        mutableStateOf(items.filter { item -> item.isAvailable }.map { item -> item.id }.toSet())
    }
    val itemIds = items.map { item -> item.id }.toSet()
    var knownItemIds by rememberSaveable { mutableStateOf(itemIds) }
    val availableItemIds = items.filter { item -> item.isAvailable }.map { item -> item.id }.toSet()
    val selectedItems = items.filter { item -> selectedItemIds.contains(item.id) }

    LaunchedEffect(itemIds, availableItemIds) {
        val newAvailableItemIds = availableItemIds - knownItemIds
        selectedItemIds = selectedItemIds
            .intersect(itemIds)
            .intersect(availableItemIds) + newAvailableItemIds
        expandedItemIds = expandedItemIds.intersect(itemIds)
        knownItemIds = itemIds
    }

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
                selected = item.isAvailable && selectedItemIds.contains(item.id),
                onClick = {
                    if (item.isAvailable) {
                        selectedItemIds = if (selectedItemIds.contains(item.id)) {
                            selectedItemIds - item.id
                        } else {
                            selectedItemIds + item.id
                        }
                    }
                },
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
                totalItems = selectedItems.size,
                subtotalCents = selectedItems.sumOf { item -> item.priceCents },
                isCheckoutLoading = isCheckoutLoading,
                enabled = selectedItems.isNotEmpty(),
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
        technologyIcon = technologyIconRes,
        isAvailable = isAvailable,
        availabilityLabel = availabilityLabel
    )
}

private fun formatPrice(priceCents: Int): String {
    return String.format(Locale.US, "%.2f EUR", priceCents / 100f)
}
