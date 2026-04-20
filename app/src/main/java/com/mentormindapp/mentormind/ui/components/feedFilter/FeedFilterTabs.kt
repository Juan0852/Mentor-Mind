package com.mentormindapp.mentormind.ui.components.feedFilter

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun FeedFilterTabs(
    filters: List<FeedFilter>,
    selectedFilter: FeedFilter,
    onFilterSelected: (FeedFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    // Índice del tab actualmente seleccionado
    val selectedTabIndex = filters.indexOf(selectedFilter).coerceAtLeast(0)

    SecondaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier.fillMaxWidth(),
        indicator = {
            TabRowDefaults.PrimaryIndicator(
                modifier = Modifier.tabIndicatorOffset(selectedTabIndex = selectedTabIndex),
                color = MaterialTheme.colorScheme.tertiary,
                height = 3.dp,
                width = 100.dp
            )
        }
    ) {
        filters.forEach { filter ->
            FeedFilterTabItem(
                filter = filter,
                isSelected = filter == selectedFilter,
                onClick = { onFilterSelected(filter) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewTabsFeed() {
    MentorMindTheme {
        FeedFilterTabs(
            filters = listOf(
                FeedFilter.DESTACADOS,
                FeedFilter.NUEVOS,
                FeedFilter.AMIGOS
            ),
            selectedFilter = FeedFilter.NUEVOS,
            onFilterSelected = {}
        )
    }
}
