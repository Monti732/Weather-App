package com.example.basicweatherapp.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.basicweatherapp.R
import com.example.basicweatherapp.ui.components.BottomNavItem
import com.example.basicweatherapp.ui.components.BottomNavigationBar
import com.example.basicweatherapp.ui.viewmodel.ForecastViewModel
import com.example.basicweatherapp.ui.viewmodel.HomeViewModel
import com.example.basicweatherapp.ui.views.ForecastView
import com.example.basicweatherapp.ui.views.HomeView

/**
 * @param navController navigation controller
 * @param startDestination начало navigation graph
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: Screen = Screen.Home
) {
    val bottomNavItems = remember {
        listOf(
            BottomNavItem(Screen.Home, R.drawable.home, "Home"),
            BottomNavItem(Screen.Forecast, R.drawable.compass, "Forecasts"),
        )
    }

    val backStackEntry= navController.currentBackStackEntryAsState().value
    var currentRoute = remember(backStackEntry) {
        Screen.Companion.fromRoute(backStackEntry?.destination?.route ?: "")
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigationBar(
                items = bottomNavItems,
                onItemClick = { index ->
                    val screen = bottomNavItems[index].route
                    navigateToTab(navController, screen)
                },
                selectedItem = currentRoute
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.fillMaxSize(),
        ) {
            composable<Screen.Home> {
                val homeViewModel: HomeViewModel = hiltViewModel()
                HomeView(viewModel = homeViewModel)
            }

            composable<Screen.Forecast> {
                val forecastViewModel: ForecastViewModel = hiltViewModel()
                ForecastView(viewModel = forecastViewModel)
            }
        }
    }
}

/**
 * @param navController navigation controller
 * @param screen экран на который нужно перейти
 */
private fun navigateToTab(navController: NavController, screen: Screen) {
    navController.navigate(screen) {
        navController.graph.startDestinationRoute?.let { route ->
            popUpTo(route) {
                saveState = true
            }
        }
        launchSingleTop = true
        restoreState = true
    }
}