package com.example.gods_cleaning_crew.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gods_cleaning_crew.ui.dashboard.JobDashboardScreen
import com.example.gods_cleaning_crew.ui.dashboard.JobDashboardViewModel
import com.example.gods_cleaning_crew.ui.details.JobDetailsScreen
import com.example.gods_cleaning_crew.ui.scanner.SafetyScannerScreen

sealed class Screen(val route: String) {
    object JobDashboard : Screen("job_dashboard")
    object JobDetails : Screen("job_details/{jobId}") {
        const val ARG_JOB_ID = "jobId"
        fun createRoute(jobId: String) = "job_details/$jobId"
    }
    object SafetyScanner : Screen("safety_scanner")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.JobDashboard.route
    ) {
        composable(Screen.JobDashboard.route) {
            val dashboardViewModel: JobDashboardViewModel = viewModel()
            JobDashboardScreen(
                viewModel = dashboardViewModel,
                onJobClick = { jobId -> navController.navigate(Screen.JobDetails.createRoute(jobId)) },
                onSafetyScannerClick = { navController.navigate(Screen.SafetyScanner.route) }
            )
        }
        composable(
            route = Screen.JobDetails.route,
            arguments = listOf(navArgument(Screen.JobDetails.ARG_JOB_ID) { type = NavType.StringType })
        ) { backStackEntry ->
            val jobId = backStackEntry.arguments?.getString(Screen.JobDetails.ARG_JOB_ID) ?: return@composable
            JobDetailsScreen(
                jobId = jobId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.SafetyScanner.route) {
            SafetyScannerScreen(onBack = { navController.popBackStack() })
        }
    }
}
