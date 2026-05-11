package com.example.gurujiastro.core.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gurujiastro.core.common.Routes
import com.example.gurujiastro.core.presentation.auth.ForgetPasswordScreen
import com.example.gurujiastro.core.presentation.auth.LoginScreen
import com.example.gurujiastro.core.presentation.auth.LoginWithOtpScreen
import com.example.gurujiastro.core.presentation.auth.OtpScreen
import com.example.gurujiastro.core.presentation.screens.Dashboard
import com.example.gurujiastro.core.presentation.screens.HomeScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Navigation() {

    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.DASHBOARD) {
        composable(Routes.DASHBOARD) {
            Dashboard(navController)
        }
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }
        composable(Routes.ByOtpSignIn) {
            LoginWithOtpScreen(navController)
        }
        composable(Routes.MAINSCREEN) {
            HomeScreen()
        }

        composable(Routes.FORGET_PASSWORD) {
            ForgetPasswordScreen(navController)
        }
        composable(
            "${Routes.OTPSCREEN}/{number}/{otp}",
            arguments = listOf(
                navArgument("number") { type = NavType.StringType },
                navArgument("otp") { type = NavType.StringType })) { backEntry ->
            val number = backEntry.arguments?.getString("number") ?: ""
            val otp = backEntry.arguments?.getString("otp") ?: ""
            OtpScreen(navController, number, otp)
        }
    }

}