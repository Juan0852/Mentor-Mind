package com.mentormindapp.mentormind.ui.screens.feed.seeders

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedAuthorRole
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostCommentUi
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostUi

object FeedSeeders {
    val samplePosts = listOf(
        FeedPostUi(
            authorId = 2,
            author = "MentorMind Team",
            role = FeedAuthorRole.TEACHER,
            timeAgo = "Hace 5 min",
            content = "Abrimos cupos para Android Compose desde cero. En este curso vas a construir pantallas reales con estado, navegacion, componentes reutilizables, previews y una estructura clara para que tus features no se vuelvan una madeja imposible. La idea es que salgas con criterio para partir UI, conectar ViewModels y entender que esta pasando cuando Compose recompone.",
            imageRes = R.drawable.image_feed_kotlin_challenge_seeder,
            avatarRes = R.drawable.ic_profile,
            commentsCount = 18,
            starsCount = 42,
            isCourseAnnouncement = true,
            coursePlan = listOf(
                CourseClassUiModel("Fundamentos de Kotlin", isReached = true),
                CourseClassUiModel("Sintaxis, funciones y colecciones", isMainClass = false, isReached = true),
                CourseClassUiModel("Android Compose desde cero", isReached = true),
                CourseClassUiModel("Estado y recomposicion", isMainClass = false),
                CourseClassUiModel("ViewModel y UI state"),
                CourseClassUiModel("Navegacion entre pantallas", isMainClass = false),
                CourseClassUiModel("Componentes reutilizables")
            ),
            detailComments = listOf(
                FeedPostCommentUi(
                    authorName = "Laura",
                    timeAgo = "Hace 2 min",
                    body = "Me encanta este temario, justo necesitaba algo guiado para ordenar Compose.",
                    avatarRes = R.drawable.image_product
                ),
                FeedPostCommentUi(
                    authorName = "Carlos Dev",
                    timeAgo = "Hace 1 min",
                    body = "El bloque de ViewModel y navegacion se ve clave. Lo voy a pedir.",
                    avatarRes = R.drawable.ic_profile
                )
            )
        ),
        FeedPostUi(
            authorId = 1,
            author = "Ana García",
            role = FeedAuthorRole.STUDENT,
            timeAgo = "Hace 22 min",
            content = "Comparto mi avance en arquitectura limpia para Android.",
            imageRes = R.drawable.image_feed_architecture_progress_seeder,
            avatarRes = R.drawable.ic_profile,
            categoryLabel = "Proyecto",
            commentsCount = 7,
            starsCount = 15,
            isCourseAnnouncement = false,
            detailComments = listOf(
                FeedPostCommentUi(
                    authorName = "MentorMind Team",
                    timeAgo = "Hace 10 min",
                    body = "Muy buen avance, la separacion de capas ya se entiende mucho mejor.",
                    avatarRes = R.drawable.mentor_mind_logo_recortado
                )
            )
        ),
        FeedPostUi(
            authorId = 2,
            author = "Carlos Dev",
            role = FeedAuthorRole.TEACHER,
            timeAgo = "Hace 1 h",
            content = "Hoy hice refactor del módulo de autenticación y quedó más limpio.",
            imageRes = R.drawable.image_feed_auth_refactor_seeder,
            avatarRes = R.drawable.ic_profile,
            categoryLabel = "Logro",
            commentsCount = 11,
            starsCount = 29,
            isCourseAnnouncement = false,
            detailComments = listOf(
                FeedPostCommentUi(
                    authorName = "Ana García",
                    timeAgo = "Hace 35 min",
                    body = "Se nota bastante el cambio, sobre todo en los casos de uso.",
                    avatarRes = R.drawable.image_product
                )
            )
        )
    )
}
