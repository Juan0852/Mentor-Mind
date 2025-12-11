package com.mentormindapp.mentormind.ui.components.bottomBar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun BoxScope.BottomNavPanel(
    isFabSelected: Boolean = true,
    onFabClick: () -> Unit,
    navContent: @Composable RowScope.() -> Unit

) {
    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
    ) {
        BottomNavPanelWithCutOut(
            content = navContent
        ) // Panel con el recorte

        // Botón flotante centrado sobre el cutout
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
fun PreviewBottomNavPanel() {
    MentorMindTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .size(200.dp)
                .background(Color.LightGray)
        ) {
            val isFabSelected = remember { mutableStateOf(true) }

            BottomNavPanel(
                isFabSelected = isFabSelected.value,
                onFabClick = { isFabSelected.value = !isFabSelected.value },
                navContent = {
                    CutoutButton(
                        iconRes = com.mentormindapp.mentormind.R.drawable.ic_home,
                        isSelected = false,
                        onClick = {}
                    )
                    CutoutButton(
                        iconRes = com.mentormindapp.mentormind.R.drawable.ic_profile,
                        isSelected = false,
                        onClick = {}
                    )
                }
            )
        }
    }
}
