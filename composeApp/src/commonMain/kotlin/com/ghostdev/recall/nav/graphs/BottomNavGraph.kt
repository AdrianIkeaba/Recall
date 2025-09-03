package com.ghostdev.recall.nav.graphs

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.ghostdev.recall.nav.NavDestinations
import com.ghostdev.recall.ui.components.BottomNavBar
import com.ghostdev.recall.ui.components.TopAppBar
import com.ghostdev.recall.ui.screens.main.actions.ActionsScreen
import com.ghostdev.recall.ui.screens.main.actions.components.AddNewActionDialog
import com.ghostdev.recall.ui.screens.main.home.HomeScreen
import com.ghostdev.recall.ui.screens.main.settings.SettingsScreen
import com.ghostdev.recall.ui.screens.subscription.SubscriptionScreen
import dev.chrisbanes.haze.rememberHazeState

fun NavGraphBuilder.bottomNavigationGraph(
    navController: NavController,
    innerPadding: PaddingValues
) {
    navigation<NavDestinations.BottomNav>(
        startDestination = NavDestinations.BottomNav.Home
    ) {
        composable<NavDestinations.BottomNav.Home> {
            BottomNavContainer(
                navController = navController,
                innerPadding = innerPadding
            )
        }
    }
}

@Composable
private fun BottomNavContainer(
    navController: NavController,
    innerPadding: PaddingValues
) {
    // Create a separate nav controller for bottom nav destinations
    val bottomNavController = rememberNavController()
    val hazeState = rememberHazeState(blurEnabled = true)

    val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var showDialog by remember { mutableStateOf(false) }

    // Determine selected tab based on current route
    val selectedTab = when (currentRoute) {
        NavDestinations.BottomNav.Home::class.qualifiedName -> 0
        NavDestinations.BottomNav.Actions::class.qualifiedName -> 1
        NavDestinations.BottomNav.Settings::class.qualifiedName -> 2
        else -> 0
    }

    if (showDialog) {
        AddNewActionDialog(
            onDismiss = { showDialog = false },
            onAddAction = { title, description, priority, date, meeting ->
                // TODO(Save Action)
                showDialog = false
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding()),
            topBar = {
                TopAppBar(
                    name = "Adrian",
                    selectedTab = selectedTab,
                    onActionButtonClick = {
                        when(selectedTab) {
                            0 -> { }
                            1 -> showDialog = true
                            2 -> { }
                            3 -> { }
                            else -> { }
                        }
                    }
                )
            },
            bottomBar = {
                // Empty - we'll overlay our custom bottom bar
            },
            containerColor = Color.Transparent
        ) { scaffoldPadding ->

            // Navigation host for bottom nav screens - this is where content switches
            NavHost(
                navController = bottomNavController,
                startDestination = NavDestinations.BottomNav.Home,
                modifier = Modifier.padding(scaffoldPadding)
            ) {
                composable<NavDestinations.BottomNav.Home>(
                    enterTransition = {
                        slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
                    },
                    exitTransition = {
                        slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
                    }
                ) {
                    HomeScreen(
                        innerPadding = PaddingValues(0.dp),
                        hazeState = hazeState
                    )
                }

                composable<NavDestinations.BottomNav.Actions>(
                    enterTransition = {
                        slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
                    },
                    exitTransition = {
                        slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
                    }
                ) {
                    ActionsScreen(
                        innerPadding = PaddingValues(0.dp),
                        hazeState = hazeState
                    )
                }

                composable<NavDestinations.BottomNav.Settings>(
                    enterTransition = {
                        slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
                    },
                    exitTransition = {
                        slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
                    }
                ) {
                    SettingsScreen(
                        innerPadding = PaddingValues(0.dp),
                        hazeState = hazeState,
                        onNavigateToSubscriptionScreen = {
                            navController.navigate(NavDestinations.SubscriptionNav)
                        },
                        onNavigateToSecurityScreen = {
                            navController.navigate(NavDestinations.SecurityNav)
                        },
                        onNavigateToPersonalScreen = {
                            navController.navigate(NavDestinations.PersonalNav)
                        }
                    )
                }
            }
        }

        // GLOBAL Bottom Navigation - This stays persistent across all tabs

        // Gradient overlay for bottom navigation area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.White.copy(alpha = 0.8f),
                            Color.White
                        ),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        )

        // Bottom Navigation Bar - GLOBAL and persistent
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        ) {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { tabIndex ->
                    val destination = when (tabIndex) {
                        0 -> NavDestinations.BottomNav.Home
                        1 -> NavDestinations.BottomNav.Actions
                        2 -> NavDestinations.BottomNav.Settings
                        3 -> {
                            // Handle record button
                            // You can navigate to main navController for record screen
                            // navController.navigate(NavDestinations.Record)
                            return@BottomNavBar
                        }
                        else -> NavDestinations.BottomNav.Home
                    }

                    bottomNavController.navigate(destination) {
                        // Pop up to start destination to avoid building large stack
                        popUpTo(NavDestinations.BottomNav.Home) {
                            saveState = true
                        }
                        // Avoid multiple copies of same destination
                        launchSingleTop = true
                        // Restore state when reselecting previously selected item
                        restoreState = true
                    }
                },
                hazeState = hazeState
            )
        }

    }
}