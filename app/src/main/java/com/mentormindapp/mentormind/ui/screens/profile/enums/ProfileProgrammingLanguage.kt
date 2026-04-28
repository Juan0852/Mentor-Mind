package com.mentormindapp.mentormind.ui.screens.profile.enums

import androidx.annotation.DrawableRes
import com.mentormindapp.mentormind.R

enum class ProfileProgrammingLanguage(
    val apiValue: String,
    val label: String,
    @DrawableRes val badgeRes: Int
) {
    PYTHON("PYTHON", "Python", R.drawable.badge_language_python),
    JAVA("JAVA", "Java", R.drawable.badge_language_java),
    C("C", "C", R.drawable.badge_language_c),
    CPP("CPP", "C++", R.drawable.badge_language_cpp),
    CSHARP("CSHARP", "C#", R.drawable.badge_language_csharp),
    JAVASCRIPT("JAVASCRIPT", "JavaScript", R.drawable.badge_language_javascript),
    HTML("HTML", "HTML", R.drawable.badge_language_html),
    CSS("CSS", "CSS", R.drawable.badge_language_css)
}
