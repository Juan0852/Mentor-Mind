package com.mentormindapp.mentormind.ui.components.bottomBar2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.NeutralWhite
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun BoxScope.BottomNavFourActionsPanel(
    isFabSelected: Boolean = true,
    onFabClick: () -> Unit,
    leftContent: @Composable RowScope.() -> Unit,
    rightContent: @Composable RowScope.() -> Unit
) {
    val bottomNavShape = BottomNavShape(
        cornerRadius = with(LocalDensity.current) { 20.dp.toPx() },
        dockRadius = with(LocalDensity.current) { 38.dp.toPx() },
    )

    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(64.dp)
                .background(
                    color = NeutralWhite,
                    shape = bottomNavShape
                )
                .clip(bottomNavShape)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = Spacing.L),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.L),
                        verticalAlignment = Alignment.CenterVertically,
                        content = leftContent
                    )
                }

                Spacer(modifier = Modifier.width(96.dp))

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.L),
                        verticalAlignment = Alignment.CenterVertically,
                        content = rightContent
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        ) {
            ToggleableFab(
                isSelected = isFabSelected,
                onClickAction = onFabClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomNavFourActionsPanelPreview() {
    MentorMindTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .size(200.dp)
                .background(Color.LightGray)
        ) {
            val isFabSelected = remember { mutableStateOf(true) }

            BottomNavFourActionsPanel(
                isFabSelected = isFabSelected.value,
                onFabClick = { isFabSelected.value = !isFabSelected.value },
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = true,
                        onClick = {}
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = false,
                        onClick = {}
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = false,
                        onClick = {}
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = false,
                        onClick = {}
                    )
                }
            )
        }
    }
}
