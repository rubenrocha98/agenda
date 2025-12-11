package com.agenda.navigation

sealed class Route(val route: String) {
    object Main: Route("main")
    object Settings: Route("settings")
    object DailyAgenda {
        // Define the route with a required path argument
        const val route = "daily_agenda_screen/{dayId}"

        // Helper function to build the final path
        fun createRoute(id: Int) = "daily_agenda_screen/$id"
    }
}