package com.mentormindapp.mentormind.ui.components.topBar

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    showBackButton: Boolean = false,
    onBackClicked: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}

) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(text = title)
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        ),
        navigationIcon = {
            if (showBackButton && onBackClicked != null) {
                IconButton(onClick = onBackClicked) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver"
                    )
                }
            }
        },
        actions = actions
    )
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_NoBack() {
    MentorMindTheme {
        AppTopBar(
            title = "Home"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview_WithBack() {
    MentorMindTheme {
        AppTopBar(
            title = "Detalle",
            showBackButton = true,
            onBackClicked = {}
        )
    }
}
