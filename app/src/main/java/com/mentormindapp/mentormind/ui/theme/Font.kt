package com.mentormindapp.mentormind.ui.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.mentormindapp.mentormind.R

// Proveedor de fuentes oficial de Google Fonts
private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

// Montserrat Regular
private val MontserratRegular = GoogleFont("Montserrat")

// Familia tipográfica Montserrat con pesos principales
val MontserratFontFamily = FontFamily(
    // Montserrat Regular
    Font(
        googleFont = MontserratRegular,
        fontProvider = provider,
        weight = FontWeight.Normal
    ),
    //Montserrat Bold
    Font(
        googleFont = MontserratRegular,
        fontProvider = provider,
        weight = FontWeight.Bold
    ),
    Font(
        googleFont = MontserratRegular,
        fontProvider = provider,
        weight = FontWeight.SemiBold

    )
)