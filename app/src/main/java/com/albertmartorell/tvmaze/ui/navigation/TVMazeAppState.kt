package com.albertmartorell.tvmaze.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

/**
 * Navigation state holder encapsulating NavHostController and intent-driven
 * transitions so screen composables remain framework-agnostic.
 */
@Stable
class TVMazeAppState(
    val navController: NavHostController,
) {
    /**
     * Navigates to the detail destination for the given show ID without stacking
     * duplicate copies on top.
     */
    fun navigateToDetail(showId: Int) {
        navController.navigate(DetailRoute(showId = showId)) {
            launchSingleTop = true
        }
    }

    /**
     * Navigates up in the backstack, returning true if navigation succeeded.
     */
    fun navigateBack(): Boolean = navController.navigateUp()
}

/**
 * Creates and remembers a [TVMazeAppState] scoped to the current composition.
 */
@Composable
fun rememberTVMazeAppState(
    navController: NavHostController = rememberNavController(),
): TVMazeAppState = remember(navController) {
    TVMazeAppState(navController = navController)
}
