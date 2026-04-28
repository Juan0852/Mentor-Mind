package com.mentormindapp.mentormind.ui.screens.publish.seeders

import com.mentormindapp.mentormind.ui.screens.publish.PublishFormState
import com.mentormindapp.mentormind.ui.screens.publish.PublishUiState
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType

object PublishSeeders {
    val communityPost = PublishUiState(
        form = PublishFormState(
            title = "Curso rápido para entender arquitectura limpia",
            category = PublishCategory.RESOURCE,
            imageUrl = "local-preview://selected-image",
            description = "Mira el nuevo curso que pensé para aprender un poco de Data Science. Está dividido en 4 etapas y empieza desde lo más básico...",
            postType = PublishPostType.COMMUNITY_POST
        ),
        showPostTypeSelector = false
    )

    val courseAnnouncement = PublishUiState(
        form = PublishFormState(
            title = "Mentoría de APIs con Spring Boot",
            category = PublishCategory.COURSE,
            imageUrl = "local-preview://selected-image",
            price = "49.99",
            description = "Mira el nuevo curso que pensé para aprender un poco de Data Science. Está dividido en 4 etapas y empieza desde lo más básico...",
            postType = PublishPostType.COURSE_ANNOUNCEMENT
        ),
        showPostTypeSelector = false
    )
}
