package com.mentormindapp.mentormind.ui.screens.courses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.bottomBar.BottomNavFourActionsPanel
import com.mentormindapp.mentormind.ui.components.bottomBar.CutoutButton
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogCard
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogCardUiModel
import com.mentormindapp.mentormind.ui.components.courseCatalogCard.CourseCatalogStatus
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun CoursesScreen(
    uiState: CoursesUiState,
    onCourseExpandClick: (String) -> Unit = {},
    onCartClick: () -> Unit = {},
    onMessagesClick: (String) -> Unit = {},
    onCoursesClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCreatePostClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Cursos",
                showShoppingCartButton = false,
                onShoppingCartClicked = onCartClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading && uiState.courses.isEmpty() -> {
                    CoursesStateMessage(text = "Cargando cursos...")
                }
                uiState.errorMessage != null && uiState.courses.isEmpty() -> {
                    CoursesStateMessage(text = uiState.errorMessage)
                }
                uiState.courses.isEmpty() -> {
                    CoursesStateMessage(text = "No hay cursos disponibles por ahora.")
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = Spacing.M,
                            end = Spacing.M,
                            top = Spacing.M,
                            bottom = 116.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(Spacing.S)
                    ) {
                        uiState.errorMessage?.let { message ->
                            item {
                                CoursesInlineError(message = message)
                            }
                        }

                        items(
                            items = uiState.courses,
                            key = { course -> course.id }
                        ) { course ->
                            CourseCatalogCard(
                                model = course,
                                isExpanded = uiState.expandedCourseIds.contains(course.id),
                                onExpandClick = { onCourseExpandClick(course.id) },
                                onMessagesClick = { onMessagesClick(course.id) }
                            )
                        }
                    }
                }
            }

            BottomNavFourActionsPanel(
                isFabSelected = uiState.isCreateNewPostClicked,
                onFabClick = onCreatePostClick,
                leftContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_home,
                        isSelected = uiState.isHomeClicked,
                        onClick = onHomeClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_book,
                        isSelected = uiState.isCoursesClicked,
                        onClick = onCoursesClick
                    )
                },
                rightContent = {
                    CutoutButton(
                        iconRes = R.drawable.ic_notification,
                        isSelected = uiState.isNotificationsClicked,
                        onClick = onNotificationsClick
                    )
                    CutoutButton(
                        iconRes = R.drawable.ic_profile,
                        isSelected = uiState.isProfileClicked,
                        onClick = onProfileClick
                    )
                }
            )
        }
    }
}

@Composable
private fun CoursesInlineError(message: String) {
    Text(
        text = message,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = Spacing.XS),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.error
    )
}

@Composable
private fun CoursesStateMessage(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Spacing.L),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text)
    }
}

@Preview(showBackground = true)
@Composable
private fun CoursesScreenPreview() {
    MentorMindTheme {
        CoursesScreen(
            uiState = CoursesUiState(
                courses = previewCourses,
                expandedCourseIds = setOf("android-compose")
            )
        )
    }
}

private val previewCourses = listOf(
    CourseCatalogCardUiModel(
        id = "android-compose",
        image = R.drawable.image_course_compose_seeder,
        title = "Android Compose desde cero",
        authorName = "MentorMind Team",
        description = "Aprende a construir interfaces modernas con estado, navegacion y componentes reutilizables.",
        formattedPrice = "24.99 EUR",
        currentParticipants = 8,
        maxParticipants = 10,
        status = CourseCatalogStatus.Enrolled,
        nextClassStartsIn = "02:15:00",
        nextClassTitle = "Estado y recomposicion",
        classPlan = listOf(
            CourseClassUiModel("Fundamentos de Kotlin", isReached = true),
            CourseClassUiModel("Sintaxis y funciones", isMainClass = false, isReached = true),
            CourseClassUiModel("Android Compose desde cero", isReached = true),
            CourseClassUiModel("Estado y recomposicion"),
            CourseClassUiModel("Navegacion entre pantallas", isMainClass = false)
        ),
        technologyText = "Java",
        technologyIcon = R.drawable.badge_language_java
    ),
    CourseCatalogCardUiModel(
        id = "clean-architecture",
        image = R.drawable.image_course_architecture_seeder,
        title = "Arquitectura limpia en Android",
        authorName = "Carlos Dev",
        description = "Organiza casos de uso, repositorios y modelos UI para que tus features escalen sin volverse inmanejables.",
        formattedPrice = "39.99 EUR",
        currentParticipants = 10,
        maxParticipants = 10,
        status = CourseCatalogStatus.Full,
        nextClassStartsIn = "04:40:00",
        nextClassTitle = "Casos de uso y contratos",
        classPlan = listOf(
            CourseClassUiModel("Capas y responsabilidades", isReached = true),
            CourseClassUiModel("Modelos de dominio", isMainClass = false, isReached = true),
            CourseClassUiModel("Casos de uso y contratos"),
            CourseClassUiModel("Repositorios y datasources", isMainClass = false)
        ),
        technologyText = "Kotlin",
        technologyIcon = R.drawable.badge_language_java
    )
)
