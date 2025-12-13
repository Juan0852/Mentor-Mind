package com.mentormindapp.mentormind.ui.components.feedFilter

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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

    TabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        indicator = { tabPositions ->
            if (selectedTabIndex < tabPositions.size) {
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = MaterialTheme.colorScheme.tertiary,
                    height = 3.dp
                )
            }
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
