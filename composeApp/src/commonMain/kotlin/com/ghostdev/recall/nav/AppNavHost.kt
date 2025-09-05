package com.ghostdev.recall.nav

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.ghostdev.recall.nav.graphs.bottomNavigationGraph
import com.ghostdev.recall.nav.graphs.onboardingNavGraph
import com.ghostdev.recall.nav.graphs.personalNavGraph
import com.ghostdev.recall.nav.graphs.securityNavGraph
import com.ghostdev.recall.nav.graphs.subscriptionNavGraph

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavHost(
    innerPadding: PaddingValues = PaddingValues(),
    snackbarHostState: SnackbarHostState
) {
    SharedTransitionLayout {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = NavDestinations.Onboarding,
        ) {
            onboardingNavGraph(navController, innerPadding, this@SharedTransitionLayout, snackbarHostState)
            bottomNavigationGraph(navController, innerPadding)
            subscriptionNavGraph(navController, innerPadding, this@SharedTransitionLayout)
            securityNavGraph(navController, innerPadding, this@SharedTransitionLayout)
            personalNavGraph(navController, innerPadding, this@SharedTransitionLayout)
        }
    }
}