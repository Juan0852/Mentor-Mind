package com.mentormindapp.mentormind.ui.screens.publish.enums

enum class PublishPostType(
    val backendValue: String,
    val label: String
) {
    COMMUNITY_POST("COMMUNITY_POST", "Comunidad"),
    COURSE_ANNOUNCEMENT("COURSE_ANNOUNCEMENT", "Curso")
}
