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
import com.ghostdev.recall.ui.screens.SplashScreen
import com.ghostdev.recall.ui.screens.subscription.SubscriptionScreen

@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.subscriptionNavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    sharedScope: SharedTransitionScope
) {
    navigation<NavDestinations.SubscriptionNav>(
        startDestination = NavDestinations.SubscriptionNav.Subscription
    ) {
        with(sharedScope){
            composable<NavDestinations.SubscriptionNav.Subscription>(
                enterTransition = {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
                },
                exitTransition = {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
                }
            ){ backStackEntry ->
                SubscriptionScreen(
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