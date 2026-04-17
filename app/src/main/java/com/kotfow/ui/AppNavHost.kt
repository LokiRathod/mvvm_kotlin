package com.kotfow.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kotfow.ui.screens.HomeScreen
import com.kotfow.ui.screens.LoginScreen
import com.kotfow.ui.screens.OtpScreen
import com.kotfow.ui.screens.ProfileScreen
import com.kotfow.viewmodel.LoginNavEvent
import com.kotfow.viewmodel.LoginViewModel
import com.kotfow.viewmodel.OtpNavEvent
import com.kotfow.viewmodel.OtpViewModel

object Routes {
    const val Login = "login"
    const val Otp = "otp/{sessionId}"
    const val Home = "home"
    const val Profile = "profile"

    fun otp(sessionId: String) = "otp/$sessionId"
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Login,
    ) {
        composable(Routes.Login) {
            val vm: LoginViewModel = hiltViewModel()

            LaunchedEffect(vm) {
                vm.navEvents.collect { event ->
                    when (event) {
                        is LoginNavEvent.ToOtp -> navController.navigate(Routes.otp(event.otpSessionId))
                    }
                }
            }

            LoginScreen(
                viewModel = vm,
            )
        }

        composable(
            route = Routes.Otp,
            arguments = listOf(navArgument("sessionId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val sessionId = remember(backStackEntry) {
                backStackEntry.arguments?.getString("sessionId").orEmpty()
            }
            val vm: OtpViewModel = hiltViewModel()

            LaunchedEffect(vm) {
                vm.navEvents.collect { event ->
                    when (event) {
                        OtpNavEvent.ToHome -> {
                            navController.navigate(Routes.Home) {
                                popUpTo(Routes.Login) { inclusive = true }
                            }
                        }
                    }
                }
            }

            OtpScreen(
                viewModel = vm,
                sessionId = sessionId,
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.Home) {
            HomeScreen(
                onProfile = { navController.navigate(Routes.Profile) },
            )
        }

        composable(Routes.Profile) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Home) { inclusive = true }
                        launchSingleTop = true
                    }
                },
            )
        }
    }
}
