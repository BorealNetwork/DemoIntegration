package com.borealnetwork.demointegration

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.borealnetwork.demointegration.domain.navigation.LoginScreen
import com.borealnetwork.demointegration.ui.presentation.loginNavigation
import com.borealnetwork.demointegration.viewmodel.LoginViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

@Composable
@Preview
fun App(
    navController: NavHostController,
    loginViewModel: LoginViewModel = koinInject()
) {
    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = LoginScreen.route,
        ) {
            loginNavigation(
                loginClicked = { user, psw ->
                    loginViewModel.executeLogin()
                })

        }
    }
}
