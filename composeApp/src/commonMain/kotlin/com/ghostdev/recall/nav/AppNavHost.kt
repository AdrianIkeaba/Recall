package com.ghostdev.recall.nav

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.ghostdev.recall.nav.graphs.bottomNavigationGraph
import com.ghostdev.recall.nav.graphs.onboardingNavGraph

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavHost(
    innerPadding: PaddingValues = PaddingValues()
) {
    SharedTransitionLayout {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = NavDestinations.Onboarding,
        ) {
            onboardingNavGraph(navController, innerPadding, this@SharedTransitionLayout)
            bottomNavigationGraph(navController, innerPadding)
        }
    }
}