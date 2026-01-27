package com.mentormindapp.mentormind.ui.screens.onboarding.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.indicators.DotsIndicator
import com.mentormindapp.mentormind.ui.components.infoSelection.InfoSection
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerXL

@Composable
fun OnboardingWelcomePage() {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.mentor_mind_logo),
            contentDescription = "logo Mentor Mind",
            modifier = Modifier.padding(bottom = 24.dp)
        )

        InfoSection(
            title = "Mentoría Personalizada:",
            description = "Encuentra a tu mentor ideal, programa sesiones en vivo y recibe feedback adaptado a tus desafíos específicos."
        )

        VerticalSpacerXL()

        InfoSection(
            title = "Recursos a tu Alcance:",
            description = "Explora una biblioteca creciente de cursos, artículos y herramientas diseñadas para el desarrollo continuo."
        )

        VerticalSpacerXL()

        InfoSection(
            title = "Comunidad y Networking:",
            description = "Únete a una red de profesionales y aprendices ambiciosos, comparte experiencias y crea conexiones valiosas."
        )
    }
}

@Preview(
    name = "Onboarding – Welcome Page",
    showSystemUi = true
)
@Composable
private fun OnboardingWelcomePagePreview() {
    MentorMindTheme {
        OnboardingWelcomePage()
    }
}
