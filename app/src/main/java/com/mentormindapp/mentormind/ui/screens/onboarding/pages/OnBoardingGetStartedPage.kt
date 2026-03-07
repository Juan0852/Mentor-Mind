package com.mentormindapp.mentormind.ui.screens.onboarding.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import com.mentormindapp.mentormind.ui.components.infoSelection.InfoSection
import com.mentormindapp.mentormind.ui.components.userRoleExplanation.UserRoleExplanation
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerM
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerXL

@Composable
fun OnboardingGetStartedPage() {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {

        Spacer(modifier = Modifier.weight(1f))

        Image(
            painter = painterResource(R.drawable.mentor_mind_logo_recortado),
            contentDescription = "logo Mentor Mind",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(24.dp)
        )

        VerticalSpacerXL()

        InfoSection(
            title = "Elige tu camino en MentorMind",
            description = "Puedes aprender de otros o compartir tu conocimiento. Ambos roles forman parte de la misma comunidad."
        )

        VerticalSpacerXL()

        UserRoleExplanation(
            descriptionRol = "Comparte tu experiencia, crea contenido y ayuda a otros a crecer mientras construyes tu reputación.",
            accentColor = MaterialTheme.colorScheme.primary,
            iconRole = painterResource(R.drawable.ic_teacher),
            titleRol = "Profesor",
        )

        VerticalSpacerM()

        UserRoleExplanation(
            titleRol = "Estudiante",
            descriptionRol = "Aprende de mentores, explora contenido y conecta con personas que comparten tus intereses.",
            accentColor = MaterialTheme.colorScheme.tertiary,
            iconRole = painterResource(R.drawable.ic_student)
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview
@Composable
fun OnboardingGetStartedPagePreview() {
    MentorMindTheme {
        OnboardingGetStartedPage()
    }
}