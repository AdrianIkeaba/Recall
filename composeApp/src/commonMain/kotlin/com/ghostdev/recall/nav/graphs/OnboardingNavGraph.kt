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
import com.ghostdev.recall.ui.screens.forgotpassword.ForgotPasswordScreen
import com.ghostdev.recall.ui.screens.onboarding.OnboardingScreen
import com.ghostdev.recall.ui.screens.signin.SignInScreen
import com.ghostdev.recall.ui.screens.signin.UserNameScreen

@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.onboardingNavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    sharedScope: SharedTransitionScope
) {
    navigation<NavDestinations.Onboarding>(
        startDestination = NavDestinations.Onboarding.Splash
    ) {
        with(sharedScope) {
            composable<NavDestinations.Onboarding.Splash> { backStackEntry ->
                SplashScreen(
                    onFinish = {
                        navController.navigate(NavDestinations.Onboarding.Welcome)
                    },
                    animatedVisibilityScope = this
                )
            }
        }

        with(sharedScope) {
            composable<NavDestinations.Onboarding.Welcome> { backStackEntry ->
                OnboardingScreen(
                    innerPadding = padding,
                    animatedVisibilityScope = this,
                    onContinueWithEmail = {
                        navController.navigate(NavDestinations.Onboarding.SignIn)
                    },
                    onContinueWithGoogle = {
                        // Handle Google sign-in
                    }
                )
            }
        }

        composable<NavDestinations.Onboarding.SignIn>(
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
            },
            exitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
            }
        ) { backStackEntry ->
            SignInScreen(
                innerPadding = padding,
                onBackClick = {
                    navController.popBackStack()
                },
                onContinueClick = {
                    navController.navigate(NavDestinations.Onboarding.UserName)
                },
                onForgotPasswordClick = {
                    navController.navigate(NavDestinations.Onboarding.ForgotPassword)
                }
            )
        }

        composable<NavDestinations.Onboarding.ForgotPassword>(
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
            },
            exitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
            }
        ) { backStackEntry ->
            ForgotPasswordScreen(
                innerPadding = padding,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<NavDestinations.Onboarding.UserName>(
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left)
            },
            exitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right)
            }
        ) { backStackEntry ->
            UserNameScreen(
                innerPadding = padding,
                onBackClick = {
                    navController.popBackStack()
                },
                onContinueClick = {
                    navController.navigate(NavDestinations.BottomNav)
                }
            )
        }
    }
}
