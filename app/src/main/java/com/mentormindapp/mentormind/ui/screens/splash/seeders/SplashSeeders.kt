package com.mentormindapp.mentormind.ui.screens.splash.seeders

import com.mentormindapp.mentormind.ui.screens.splash.SplashDestination
import com.mentormindapp.mentormind.ui.screens.splash.SplashUiState

object SplashSeeders {
    val idle = SplashUiState()
    val goToOnboarding = SplashUiState(destination = SplashDestination.Onboarding)
}
