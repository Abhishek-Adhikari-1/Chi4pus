package com.chi4pus.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.chi4pus.navigation.*
import com.chi4pus.ui.components.MyBottomNavigation
import com.chi4pus.viewmodel.AuthViewModel

@Composable
fun MainApp(authViewModel: AuthViewModel = viewModel()) {
    val isLoggedIn = authViewModel.isLoggedIn
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val selectedGraph = when {
        currentRoute?.startsWith(Routes.HOME) == true -> Routes.HOME_GRAPH
        currentRoute?.startsWith(Routes.ROUTINES) == true -> Routes.ROUTINES_GRAPH
        currentRoute?.startsWith(Routes.LEARNING) == true -> Routes.LEARNING_GRAPH
        currentRoute?.startsWith(Routes.NOTICE) == true -> Routes.NOTICE_GRAPH
        currentRoute?.startsWith(Routes.PROFILE) == true -> Routes.PROFILE_GRAPH
        else -> Routes.HOME_GRAPH
    }

    val showBottomBar = isLoggedIn && currentRoute in screensWithBottomBar

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                MyBottomNavigation(
                    items = bottomNavItems,
                    selectedGraph = selectedGraph,
                    onItemSelected = { item ->
                        navController.navigate(item.graph) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onFabClick = {
                        navController.navigate(Routes.LEARNING_GRAPH) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    favItemIndex= 2
                )
            }
        }
    ) { innerPadding ->
        AppNavGraph(
            navController = navController,
            modifier = Modifier.padding(
                bottom = innerPadding.calculateBottomPadding()
            ),
            topPadding = innerPadding.calculateTopPadding(),
            isLoggedIn = isLoggedIn,
            onLoginSuccess = authViewModel::onLoginSuccess
        )
    }
}