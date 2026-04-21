package com.mentormindapp.mentormind.ui.screens.publish.enums

enum class PublishCategory(
    val backendValue: String,
    val label: String
) {
    GENERAL("GENERAL", "General"),
    ACHIEVEMENT("ACHIEVEMENT", "Logro"),
    QUESTION("QUESTION", "Pregunta"),
    PROJECT("PROJECT", "Proyecto"),
    RESOURCE("RESOURCE", "Recurso"),
    COURSE("COURSE", "Curso"),
    ANNOUNCEMENT("ANNOUNCEMENT", "Anuncio")
}
