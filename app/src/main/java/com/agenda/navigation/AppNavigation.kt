package com.agenda.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.agenda.ui.screens.DailyAgendaScreen
import com.agenda.ui.screens.MainScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = Route.Main.route
    ) {
        composable(route = Route.Main.route) {
            MainScreen(
                navigateToDay = {id ->
                    navController.navigate(Route.DailyAgenda.createRoute(id))                }
            )
        }
        composable(
            route = Route.DailyAgenda.route,
            arguments = listOf(navArgument("dayId") { type = NavType.IntType })
        ) { backStackEntry ->

            // 3. Retrieve the ID from the backStackEntry
            val dayId = backStackEntry.arguments?.getInt("dayId") ?: 0

            // Pass the retrieved ID to your Composable
            DailyAgendaScreen(id = dayId)
        }

    }
}