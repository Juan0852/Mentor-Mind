package com.mentormindapp.mentormind.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mentormindapp.mentormind.ui.screens.auth.login.LoginScreen
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.RegisterScreen
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole.RegisterRoleScreen
import com.mentormindapp.mentormind.ui.screens.onboarding.OnboardingScreen
import com.mentormindapp.mentormind.ui.screens.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.SPLASH
    ) {

        composable(NavRoutes.SPLASH) {
            // TODO(unfinished): Resolver destino real desde sesión/onboarding persistido.
            SplashScreen(
                onNavigate = {
                    navController.navigate(NavRoutes.ONBOARDING) {
                        popUpTo(NavRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.ONBOARDING) {
            // TODO(unfinished): Persistir onboarding completado antes de navegar.
            OnboardingScreen(
                onFinish = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.LOGIN) {
            // TODO(unfinished): Reemplazar navegación mock por flujo real de autenticación.
            LoginScreen(
                onLoginClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(NavRoutes.REGISTER)
                }
            )
        }

        composable(NavRoutes.REGISTER) {
            // TODO(unfinished): Conectar registro real contra backend.
            RegisterScreen(
                onNextStepClick = {
                    navController.navigate(NavRoutes.REGISTER_ROLE)
                },
                onBackToLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(NavRoutes.REGISTER_ROLE) {
            // TODO(unfinished): Persistir selección de rol y adjuntos en backend.
            RegisterRoleScreen(
                onStudentClick = {
                    // La navegación final se hace con el botón "Continuar".
                },
                onTeacherClick = {
                    // El flujo de adjuntos de profesor se muestra dentro de RegisterRoleScreen.
                },
                onContinueClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.FEED) {
            // TODO(unfinished): Reemplazar placeholder por FeedScreen real.
            PlaceholderScreen(text = "Feed Screen (unfinished)")
        }
    }
}

@Composable
private fun PlaceholderScreen(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
