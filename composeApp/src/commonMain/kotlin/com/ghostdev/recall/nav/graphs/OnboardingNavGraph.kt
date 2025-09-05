package com.ghostdev.recall.nav.graphs

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.ghostdev.recall.domain.models.User
import com.ghostdev.recall.nav.NavDestinations
import com.ghostdev.recall.ui.screens.SplashScreen
import com.ghostdev.recall.ui.screens.forgotpassword.ForgotPasswordScreen
import com.ghostdev.recall.ui.screens.onboarding.OnboardingScreen
import com.ghostdev.recall.ui.screens.signin.SignInScreen
import com.ghostdev.recall.ui.screens.signin.UserNameScreen
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import io.github.aakira.napier.Napier
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.onboardingNavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    sharedScope: SharedTransitionScope,
    snackbarHostState: SnackbarHostState
) {
    navigation<NavDestinations.Onboarding>(
        startDestination = NavDestinations.Onboarding.Splash
    ) {

        with(sharedScope) {
            composable<NavDestinations.Onboarding.Splash> { backStackEntry ->
                val authViewmodel =
                    backStackEntry.sharedKoinViewModel<AuthViewmodel>(navController)
                SplashScreen(
                    onFinish = {
                        val isUserAuthenticated = authViewmodel.isUserAuthenticated()
                        Napier.i("is User Authenticated: $isUserAuthenticated")
                        if(isUserAuthenticated){
                            navController.navigate(NavDestinations.BottomNav){
                                popUpTo(NavDestinations.Onboarding.Splash) {
                                    inclusive = true
                                }
                            }
                        }else{
                            navController.navigate(NavDestinations.Onboarding.Welcome){
                                popUpTo(NavDestinations.Onboarding.Splash) {
                                    inclusive = true
                                }
                            }
                        }
                    },
                    animatedVisibilityScope = this
                )
            }
        }

        with(sharedScope) {
            composable<NavDestinations.Onboarding.Welcome> { backStackEntry ->
                val authViewmodel =
                    backStackEntry.sharedKoinViewModel<AuthViewmodel>(navController)
                OnboardingScreen(
                    viewmodel = authViewmodel,
                    innerPadding = padding,
                    animatedVisibilityScope = this,
                    onContinueWithEmail = {
                        navController.navigate(NavDestinations.Onboarding.SignIn){
                            popUpTo(NavDestinations.Onboarding.Welcome) {
                                inclusive = true
                            }
                        }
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
            val authViewmodel =
                backStackEntry.sharedKoinViewModel<AuthViewmodel>(navController)
            SignInScreen(
                viewmodel = authViewmodel,
                snackbarHostState = snackbarHostState,
                innerPadding = padding,
                onBackClick = {
                    navController.popBackStack()
                },
                onNavigateToUserName = {
                    navController.navigate(NavDestinations.Onboarding.UserName){
                        popUpTo(NavDestinations.Onboarding.SignIn) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(NavDestinations.BottomNav){
                        popUpTo(NavDestinations.Onboarding.SignIn) {
                            inclusive = true
                        }
                    }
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
            val authViewmodel =
                backStackEntry.sharedKoinViewModel<AuthViewmodel>(navController)
            ForgotPasswordScreen(
                viewmodel = authViewmodel,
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

            val authViewmodel =
                backStackEntry.sharedKoinViewModel<AuthViewmodel>(navController)
            UserNameScreen(
                viewmodel = authViewmodel,
                snackbarHostState = snackbarHostState,
                innerPadding = padding,
                onBackClick = {
                    navController.popBackStack()
                },
                onContinueClick = {
                    navController.navigate(NavDestinations.BottomNav){
                        popUpTo(NavDestinations.Onboarding.UserName) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

@Composable
private inline fun <reified T: ViewModel> NavBackStackEntry.sharedKoinViewModel(
    navController: NavController
): T {
    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return koinViewModel(
        viewModelStoreOwner = parentEntry
    )
}
