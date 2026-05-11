package com.mentormindapp.mentormind.navigation

object NavDestinations {

    // Pantallas que muestran la BottomBar.
    val bottomBarScreens = setOf(
        NavRoutes.FEED,
        NavRoutes.PUBLISH,
        NavRoutes.PROFILE
    )

    // Pantallas donde se renderiza TopBar.
    val topBarScreens = setOf(
        NavRoutes.FEED,
        NavRoutes.PUBLISH,
        NavRoutes.CART,
        NavRoutes.PROFILE
    )

    // Pantallas en las que TopBar debe mostrar botón de regreso.
    val topBarBackButtonScreens = setOf(
        NavRoutes.PUBLISH,
        NavRoutes.CART,
        NavRoutes.PUBLIC_PROFILE
    )

    // Pantallas en las que se muestra acción de carrito en TopBar.
    val topBarCartScreens = setOf(
        NavRoutes.FEED,
        NavRoutes.PROFILE
    )
}
