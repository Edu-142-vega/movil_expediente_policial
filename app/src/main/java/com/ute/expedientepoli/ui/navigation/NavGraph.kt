package com.ute.expedientepoli.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ute.expedientepoli.ui.auth.LoginScreen
import com.ute.expedientepoli.ui.expediente.ExpedienteFormScreen
import com.ute.expedientepoli.ui.expediente.ExpedienteListScreen
import com.ute.expedientepoli.ui.expediente.ExpedienteViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.ExpedienteList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ExpedienteList.route) {
            val viewModel: ExpedienteViewModel = hiltViewModel()
            ExpedienteListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate(Screen.ExpedienteForm.route) },
                onDetailClick = { id -> 
                    // navController.navigate(Screen.ExpedienteDetail.createRoute(id))
                }
            )
        }

        composable(Screen.ExpedienteForm.route) {
            val viewModel: ExpedienteViewModel = hiltViewModel()
            ExpedienteFormScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }
        
        // Add more routes for Users, Types, etc.
    }
}
