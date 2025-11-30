package com.mentormindapp.mentormind.ui.components

enum class TabType(
    val routeName: String,
    val displayName: String
) {
    DESTACADOS(
        "destacados",
         "Destacados",
    ),
    NUEVOS(
         "nuevos",
         "Nuevos",
    ),
    AMIGOS(
        "amigos",
         "Amigos",
    );

    companion object {
        /**
         * Convierte un String a TabType
         * Útil para navegación, deep links, y deserialización
         */
        fun fromRouteName(route: String): TabType? =
            entries.find { it.routeName.equals(route, ignoreCase = true) }

        /**
         * Convierte desde el nombre del enum (para serialización)
         */
        fun fromName(name: String): TabType? = try {
            valueOf(name.uppercase())
        } catch (e: IllegalArgumentException) {
            null
        }
    }
}
