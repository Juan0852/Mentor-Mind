package com.mentormindapp.mentormind.ui.screens.onboarding

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.indicators.DotsIndicator
import com.mentormindapp.mentormind.ui.screens.onboarding.pages.OnboardingGetStartedPage
import com.mentormindapp.mentormind.ui.screens.onboarding.pages.OnboardingRolePreparationPage
import com.mentormindapp.mentormind.ui.screens.onboarding.pages.OnboardingWelcomePage
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerM

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    onFinish: () -> Unit
) {
    // Lista de páginas del onboarding
    val pages: List<@Composable () -> Unit> = listOf(
        { OnboardingWelcomePage() },
        { OnboardingRolePreparationPage() },
        { OnboardingGetStartedPage() }
    )

    // Estado del pager (gestiona la página actual y swipe en ambos sentidos)
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { pages.size }
    )

    val currentPage = pagerState.currentPage

    val isLastPage = currentPage == pages.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        // Contenido paginado (swipe izquierda/derecha)
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
        ) { pageIndex ->
            pages[pageIndex]()
        }
        Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
            // Dots sincronizados con el pager
            DotsIndicator(
                total = pages.size,
                current = currentPage
            )
        }

        VerticalSpacerM()

        // Solo mostramos el botón en la última página
        if (isLastPage) {
            MentorMindButton(
                text = "Comenzar",
                onClick = onFinish,
                type = MMButtonType.Primary,
                enabled = true,
                modifier = Modifier
                    .fillMaxWidth()
            )

            VerticalSpacerM()
        } else {
            // Espacio para que no quede tan pegado el contenido al borde
            VerticalSpacerM()
        }
    }
}


@Preview(
    name = "Onboarding Screen",
    showBackground = false,
    showSystemUi = true
)
@Composable
fun OnboardingScreenPreview() {
    MentorMindTheme {
        OnboardingScreen(
            onFinish = {}
        )
    }
}
