package com.mentormindapp.mentormind.ui.screens.feed.seeders

import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedAuthorRole
import com.mentormindapp.mentormind.ui.components.feedPostCard.FeedPostUi

object FeedSeeders {
    val samplePosts = listOf(
        FeedPostUi(
            author = "MentorMind Team",
            role = FeedAuthorRole.TEACHER,
            timeAgo = "Hace 5 min",
            content = "Nuevo reto de Kotlin publicado para esta semana. ¿Te animas?",
            imageRes = R.drawable.image_feed_kotlin_challenge_seeder,
            avatarRes = R.drawable.ic_profile,
            commentsCount = 18,
            starsCount = 42,
            isCourseAnnouncement = true
        ),
        FeedPostUi(
            author = "Ana García",
            role = FeedAuthorRole.STUDENT,
            timeAgo = "Hace 22 min",
            content = "Comparto mi avance en arquitectura limpia para Android.",
            imageRes = R.drawable.image_feed_architecture_progress_seeder,
            avatarRes = R.drawable.ic_profile,
            commentsCount = 7,
            starsCount = 15,
            isCourseAnnouncement = false
        ),
        FeedPostUi(
            author = "Carlos Dev",
            role = FeedAuthorRole.TEACHER,
            timeAgo = "Hace 1 h",
            content = "Hoy hice refactor del módulo de autenticación y quedó más limpio.",
            imageRes = R.drawable.image_feed_auth_refactor_seeder,
            avatarRes = R.drawable.ic_profile,
            commentsCount = 11,
            starsCount = 29,
            isCourseAnnouncement = false
        )
    )
}
