package com.ghostdev.recall.nav

import kotlinx.serialization.Serializable


@Serializable
sealed class NavDestinations {

    @Serializable
    data object Onboarding {
        @Serializable
        data object Splash

        @Serializable
        data object Welcome

        @Serializable
        data object SignIn

        @Serializable
        data object ForgotPassword

        @Serializable
        data object UserName
    }

    @Serializable
    data object BottomNav {
        @Serializable
        data object Home

        @Serializable
        data object Actions

        @Serializable
        data object Settings
    }

    @Serializable
    data object Record


    @Serializable
    data object SubscriptionNav{
        @Serializable
        data object Subscription
    }

    @Serializable
    data object SecurityNav{
        @Serializable
        data object Security
    }

    @Serializable
    data object PersonalNav{
        @Serializable
        data object Personal
    }

}