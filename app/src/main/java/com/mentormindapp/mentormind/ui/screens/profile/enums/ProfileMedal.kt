package com.mentormindapp.mentormind.ui.screens.profile.enums

enum class ProfileMedal(
    val backendValue: String,
    val label: String,
    val requiredPoints: Int
) {
    BRONCE("BRONCE", "Bronce", 0),
    PLATA("PLATA", "Plata", 100),
    ORO("ORO", "Oro", 200),
    PLATINO("PLATINO", "Platino", 400),
    ESMERALDA("ESMERALDA", "Esmeralda", 700),
    RUBI("RUBI", "Rubí", 1100),
    DIAMANTE("DIAMANTE", "Diamante", 1600);

    fun nextMedal(): ProfileMedal? {
        val nextIndex = ordinal + 1
        return entries.getOrNull(nextIndex)
    }
}
