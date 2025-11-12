package com.borealnetwork.demointegration.ui.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.borealnetwork.demointegration.domain.navigation.LoginScreen

fun NavGraphBuilder.loginNavigation(
    loginClicked: (String, String) -> Unit = { _, _ -> },
) {
    composable(
        route = LoginScreen.route
    ) {
        LoginViewCompose(
            loginClicked = loginClicked
        )
    }
}