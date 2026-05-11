package com.mentormindapp.mentormind.data.mapper.ui

import androidx.annotation.DrawableRes
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.domain.model.Course

object UiFallbackResources {

    @DrawableRes
    fun courseImage(course: Course): Int {
        val text = "${course.title} ${course.description}".lowercase()
        return when {
            "architecture" in text || "arquitectura" in text -> R.drawable.image_course_architecture_seeder
            "frontend" in text || "javascript" in text -> R.drawable.image_course_frontend_seeder
            else -> R.drawable.image_course_compose_seeder
        }
    }

    @DrawableRes
    fun feedImage(course: Course?): Int {
        return if (course == null) {
            R.drawable.image_feed_kotlin_challenge_seeder
        } else {
            courseImage(course)
        }
    }

    @DrawableRes
    fun cartImage(course: Course): Int {
        val text = "${course.title} ${course.description}".lowercase()
        return if ("review" in text || "revision" in text || "revisión" in text) {
            R.drawable.image_cart_android_review_seeder
        } else {
            R.drawable.image_cart_compose_mentorship_seeder
        }
    }

    @DrawableRes
    fun avatar(): Int = R.drawable.ic_profile

    @DrawableRes
    fun messageAvatar(isTeacher: Boolean): Int {
        return if (isTeacher) R.drawable.mentor_mind_logo_recortado else R.drawable.image_product
    }

    @DrawableRes
    fun technologyIcon(technologyText: String): Int {
        return when (technologyText.uppercase()) {
            "PYTHON" -> R.drawable.badge_language_python
            "JAVASCRIPT" -> R.drawable.badge_language_javascript
            "HTML" -> R.drawable.badge_language_html
            "CSS" -> R.drawable.badge_language_css
            "C" -> R.drawable.badge_language_c
            "CPP", "C++" -> R.drawable.badge_language_cpp
            "CSHARP", "C#" -> R.drawable.badge_language_csharp
            else -> R.drawable.badge_language_java
        }
    }
}
