package com.ghostdev.recall.nav.graphs

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.ghostdev.recall.nav.NavDestinations
import com.ghostdev.recall.ui.screens.main.settings.PersonalScreen

@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.personalNavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    sharedScope: SharedTransitionScope
) {
    navigation<NavDestinations.PersonalNav>(
        startDestination = NavDestinations.PersonalNav.Personal
    ) {
        with(sharedScope) {
            composable<NavDestinations.PersonalNav.Personal>(
                enterTransition = {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
                },
                exitTransition = {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
                }
            ){ backStackEntry ->
                PersonalScreen(
                    innerPadding = padding,
                    animatedVisibilityScope = this,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }

}