package com.mentormindapp.mentormind.navigation

object NavRoutes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val REGISTER_ROLE = "register_role"
    const val FEED = "feed"
    const val PUBLISH = "publish"
    const val COURSES = "courses"
    const val COURSE_ID_ARG = "courseId"
    const val MESSAGES = "messages/{$COURSE_ID_ARG}"
    const val CART = "cart"
    const val PROFILE = "profile"
    const val USER_ID_ARG = "userId"
    const val PUBLIC_PROFILE = "profile/{$USER_ID_ARG}"

    fun messages(courseId: String) = "messages/$courseId"
    fun publicProfile(userId: String) = "profile/$userId"
}
