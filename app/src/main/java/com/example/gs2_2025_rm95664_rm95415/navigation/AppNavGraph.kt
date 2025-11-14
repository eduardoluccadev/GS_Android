package com.example.gs2_2025_rm95664_rm95415.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gs2_2025_rm95664_rm95415.ui.screens.ImcScreen
import com.example.gs2_2025_rm95664_rm95415.ui.screens.LoginScreen
import com.example.gs2_2025_rm95664_rm95415.ui.screens.MenuScreen
import com.example.gs2_2025_rm95664_rm95415.ui.screens.TeamScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Menu  : Screen("menu")
    object Imc   : Screen("imc")
    object Team  : Screen("team")
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Menu.route) {
            MenuScreen(
                onGoToImc = { navController.navigate(Screen.Imc.route) },
                onGoToTeam = { navController.navigate(Screen.Team.route) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Menu.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Imc.route) {
            ImcScreen(
                onBackToMenu = { navController.popBackStack() }
            )
        }

        composable(Screen.Team.route) {
            TeamScreen(
                onBackToMenu = { navController.popBackStack() }
            )
        }
    }
}
