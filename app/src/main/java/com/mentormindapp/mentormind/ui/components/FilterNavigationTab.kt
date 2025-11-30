package com.mentormindapp.mentormind.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.domain.model.FilterTab
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme


@Composable
fun FilterNavigationTabs(
    tabs: List<FilterTab>,
    selectedTabType: TabType,
    onTabSelected: (TabType) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedTabIndex = tabs.indexOfFirst { it.type == selectedTabType }
        .coerceAtLeast(0)

    TabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        // Usa el indicador por defecto de Material3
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
        tabs.forEach { tab ->
            FilterTabItem(
                tab = tab,
                isSelected = tab.type == selectedTabType,
                onClick = {
                    onTabSelected(tab.type)
                }
            )
        }
    }
}


@Preview(
    name = "Preview Tabs",
    showBackground = true
)
@Composable
private fun PreviewTabs() {
    MentorMindTheme {
        //iba surface
            FilterNavigationTabs(
                tabs = listOf(
                    FilterTab(
                        id = "1",
                        type = TabType.DESTACADOS,
                        label = "Destacados",

                        ),
                    FilterTab(
                        id = "2",
                        type = TabType.NUEVOS,
                        label = "Nuevos"

                    ),
                    FilterTab(
                        id = "3",
                        type = TabType.AMIGOS,
                        label = "Amigos",

                        )
                ),
                selectedTabType = TabType.DESTACADOS,
                onTabSelected = {}
            )


    }
}