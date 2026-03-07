package com.mentormindapp.mentormind.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun SplashScreen(
    onNavigate: (SplashDestination) -> Unit,
    viewModel: SplashViewModel = viewModel()
) {
    val state = viewModel.uiState.collectAsState().value

    // Navega UNA SOLA VEZ cuando el destino aparece
    LaunchedEffect(state.destination) {
        state.destination?.let(onNavigate)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.mentor_mind_logo),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    MentorMindTheme {
        SplashScreen(
            onNavigate = {}
        )
    }
}


