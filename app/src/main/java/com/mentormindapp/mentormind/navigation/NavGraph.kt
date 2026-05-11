package com.mentormindapp.mentormind.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mentormindapp.mentormind.ui.screens.auth.login.LoginRoute
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.RegisterRoute
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole.RegisterRoleRoute
import com.mentormindapp.mentormind.ui.screens.cart.CartRoute
import com.mentormindapp.mentormind.ui.screens.courses.CoursesRoute
import com.mentormindapp.mentormind.ui.screens.feed.FeedRoute
import com.mentormindapp.mentormind.ui.screens.messages.MessagesRoute
import com.mentormindapp.mentormind.ui.screens.notifications.NotificationsRoute
import com.mentormindapp.mentormind.ui.screens.onboarding.OnboardingScreen
import com.mentormindapp.mentormind.ui.screens.profile.ProfileRoute
import com.mentormindapp.mentormind.ui.screens.publish.PublishRoute
import com.mentormindapp.mentormind.ui.screens.splash.SplashDestination
import com.mentormindapp.mentormind.ui.screens.splash.SplashRoute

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
            SplashRoute(
                onNavigate = { destination ->
                    when (destination) {
                        SplashDestination.Onboarding -> {
                            navController.navigate(NavRoutes.ONBOARDING) {
                                popUpTo(NavRoutes.SPLASH) { inclusive = true }
                            }
                        }
                        SplashDestination.Login -> {
                            navController.navigate(NavRoutes.LOGIN) {
                                popUpTo(NavRoutes.SPLASH) { inclusive = true }
                            }
                        }
                        SplashDestination.Home -> {
                            navController.navigate(NavRoutes.FEED) {
                                popUpTo(NavRoutes.SPLASH) { inclusive = true }
                            }
                        }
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
            LoginRoute(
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
            RegisterRoute(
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
            RegisterRoleRoute(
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
            // TODO(unfinished): Conectar feed con datos reales paginados desde backend.
            FeedRoute(
                onCartClick = {
                    navController.navigate(NavRoutes.CART)
                },
                onCreatePostClick = {
                    navController.navigate(NavRoutes.PUBLISH)
                },
                onCoursesClick = {
                    navController.navigate(NavRoutes.COURSES)
                },
                onProfileClick = {
                    navController.navigate(NavRoutes.PROFILE)
                },
                onNotificationsClick = {
                    navController.navigate(NavRoutes.NOTIFICATIONS)
                }
            )
        }

        composable(NavRoutes.PUBLISH) {
            // TODO(unfinished): Conectar comunidad con POST /posts y cursos con POST /courses.
            PublishRoute(
                onBackClick = {
                    navController.popBackStack()
                },
                onCartClick = {
                    navController.navigate(NavRoutes.CART)
                },
                onPublishClick = {
                    navController.popBackStack()
                },
                onHomeClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.FEED) { inclusive = false }
                    }
                },
                onCoursesClick = {
                    navController.navigate(NavRoutes.COURSES)
                },
                onProfileClick = {
                    navController.navigate(NavRoutes.PROFILE)
                },
                onNotificationsClick = {
                    navController.navigate(NavRoutes.NOTIFICATIONS)
                }
            )
        }

        composable(NavRoutes.COURSES) {
            // TODO(unfinished): Conectar catálogo real con cursos publicados desde backend.
            CoursesRoute(
                onCartClick = {
                    navController.navigate(NavRoutes.CART)
                },
                onCoursesClick = {
                    // Ya estamos en Courses.
                },
                onHomeClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.FEED) { inclusive = false }
                    }
                },
                onCreatePostClick = {
                    navController.navigate(NavRoutes.PUBLISH)
                },
                onMessagesClick = { courseId ->
                    navController.navigate(NavRoutes.messages(courseId))
                },
                onProfileClick = {
                    navController.navigate(NavRoutes.PROFILE)
                },
                onNotificationsClick = {
                    navController.navigate(NavRoutes.NOTIFICATIONS)
                }
            )
        }

        composable(
            route = NavRoutes.MESSAGES,
            arguments = listOf(
                navArgument(NavRoutes.COURSE_ID_ARG) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString(NavRoutes.COURSE_ID_ARG).orEmpty()

            // TODO(unfinished): Conectar sala real del curso con endpoints de mensajes.
            MessagesRoute(
                courseId = courseId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(NavRoutes.CART) {
            // TODO(unfinished): Conectar carrito real con los endpoints de compra cuando existan.
            CartRoute(
                onBackClick = {
                    navController.popBackStack()
                },
                onHomeClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.FEED) { inclusive = false }
                    }
                },
                onCreatePostClick = {
                    navController.navigate(NavRoutes.PUBLISH)
                },
                onCoursesClick = {
                    navController.navigate(NavRoutes.COURSES)
                },
                onProfileClick = {
                    navController.navigate(NavRoutes.PROFILE)
                },
                onNotificationsClick = {
                    navController.navigate(NavRoutes.NOTIFICATIONS)
                }
            )
        }

        composable(NavRoutes.PROFILE) {
            // TODO(unfinished): Conectar perfil real con GET /users/me y perfiles públicos.
            ProfileRoute(
                onCartClick = {
                    navController.navigate(NavRoutes.CART)
                },
                onHomeClick = {
                    navController.navigate(NavRoutes.FEED) {
                        popUpTo(NavRoutes.FEED) { inclusive = false }
                    }
                },
                onCreatePostClick = {
                    navController.navigate(NavRoutes.PUBLISH)
                },
                onCoursesClick = {
                    navController.navigate(NavRoutes.COURSES)
                },
                onProfileClick = {
                    // Ya estamos en Profile.
                },
                onUnauthorized = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.FEED) { inclusive = true }
                    }
                },
                onLogoutClick = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.FEED) { inclusive = true }
                    }
                },
                onNotificationsClick = {
                    navController.navigate(NavRoutes.NOTIFICATIONS)
                }
            )
        }

        composable(NavRoutes.NOTIFICATIONS) {
            // TODO(unfinished): Conectar notificaciones con endpoint real.
            NotificationsRoute(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
