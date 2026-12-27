package com.example.gsbmobile

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gsbmobile.ui.navigation.AppNavigationBar
import com.example.gsbmobile.ui.auth.LoginScreen
import com.example.gsbmobile.ui.auth.RegisterScreen
import com.example.gsbmobile.ui.screens.OnStartupScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gsbmobile.data.vm.SessionViewModel

/**
 * Point d’entrée de l’interface : démarrage, inscription, connexion et partie connectée.
 */
@Composable
fun GsbMobileApp() {
    val navController = rememberNavController()
    val session: SessionViewModel = viewModel()
    val openMain: () -> Unit = {
        navController.navigate("main") {
            popUpTo("start") { inclusive = true }
        }
    }

    NavHost(navController = navController, startDestination = "start") {
        composable("start") {
            OnStartupScreen(
                onLoginClick = { navController.navigate("login") },
                onRegisterClick = { navController.navigate("register") }
            )
        }
        composable("login") {
            LoginScreen(
                onBackClick = { navController.popBackStack() },
                onLoginClick = {
                    user -> session.currentUser = user
                    openMain()
                },
                onRegisterClick = {
                    navController.navigate("register") { popUpTo("start") }
                }
            )
        }
        composable("register") {
            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onRegisterClick = { navController.navigate("login")},
                onLoginClick = {
                    navController.navigate("login") { popUpTo("start") }
                }
            )
        }
        composable("main") {
            AppNavigationBar(currentUser = session.currentUser)
        }
    }
}