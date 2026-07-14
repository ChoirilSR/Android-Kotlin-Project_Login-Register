package com.example.ujian.ui.theme.ujian.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ujian.ui.theme.ujian.screen.Home
import com.example.ujian.ui.theme.ujian.screen.Login
import com.example.ujian.ui.theme.ujian.screen.Register
import com.example.ujian.ui.theme.ujian.screen.Welcome
import com.example.ujian.ui.theme.ujian.viewmodel.UserViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    userViewModel: UserViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome")
        {
            Welcome(navController)

        }

        composable("login")
        {
            Login(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        composable("register")
        {
            Register(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        composable(
            route = "home/{username}"
        ) { backStackEntry ->

            val username = backStackEntry.arguments?.getString("username") ?: ""

            Home(
                navController = navController,
                username = username
            )
        }
    }
}
