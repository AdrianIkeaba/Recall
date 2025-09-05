package com.ghostdev.recall.ui.screens

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.recall_logo

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.SplashScreen(
    animatedVisibilityScope: AnimatedVisibilityScope,
    onFinish: () -> Unit
) {
    LaunchedEffect(Unit) {
        // Simulate a delay for the splash screen
        delay(1500)
        onFinish()
    }

    SplashContent(
        animatedVisibilityScope = animatedVisibilityScope
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun SharedTransitionScope.SplashContent(
    animatedVisibilityScope: AnimatedVisibilityScope,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAF7)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier
                .size(342.dp)
                .sharedElement(
                    sharedContentState = rememberSharedContentState("recall-logo"),
                    animatedVisibilityScope = animatedVisibilityScope,
                    boundsTransform = { _, _ ->
                        tween(2000)
                    }
                ),
            painter = painterResource(Res.drawable.recall_logo),
            contentDescription = "Recall Logo",
        )
    }
}