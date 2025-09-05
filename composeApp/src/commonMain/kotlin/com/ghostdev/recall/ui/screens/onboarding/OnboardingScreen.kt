package com.ghostdev.recall.ui.screens.onboarding

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.components.BaseFilledButton
import com.ghostdev.recall.ui.components.BaseOutlinedButton
import com.ghostdev.recall.ui.theme.optimaFontFamily
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import org.jetbrains.compose.resources.painterResource
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.onboarding_image
import recall.composeapp.generated.resources.recall_logo

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.OnboardingScreen(
    viewmodel : AuthViewmodel,
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onContinueWithEmail: () -> Unit,
    onContinueWithGoogle: () -> Unit
) {
    OnboardingContent(
        innerPadding = innerPadding,
        animatedVisibilityScope = animatedVisibilityScope,
        onContinueWithEmail = onContinueWithEmail,
        onContinueWithGoogle = onContinueWithGoogle
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun SharedTransitionScope.OnboardingContent(
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onContinueWithEmail: () -> Unit,
    onContinueWithGoogle: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAF7))
            .padding(innerPadding),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                Image(
                    modifier = Modifier
                        .size(64.dp)
                        .sharedElement(
                            sharedContentState = rememberSharedContentState("recall-logo"),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = { _, _ ->
                                tween(1000)
                            }
                        ),
                    painter = painterResource(Res.drawable.recall_logo),
                    contentDescription = "Recall Logo",
                )
            }

            Column(
                modifier = Modifier
                    .wrapContentSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "This is Recall.",
                    style = TextStyle(
                        fontFamily = optimaFontFamily(),
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        fontSize = 30.sp
                    )
                )

                Text(
                    text = "From talk to action, automatically",
                    style = TextStyle(
                        fontFamily = optimaFontFamily(),
                        fontWeight = FontWeight.Normal,
                        color = Color.Black,
                        fontSize = 18.sp
                    )
                )
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(331f/ 241f),
                painter = painterResource(Res.drawable.onboarding_image),
                contentDescription = "Onboarding Image"
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                BaseOutlinedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    text = "Continue with Email",
                    enabled = true,
                    onClick = {
                        onContinueWithEmail()
                    }
                )

                BaseFilledButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    text = "Continue with Google",
                    buttonColor = Color.Black,
                    enabled = true,
                    onClick = {
                        onContinueWithGoogle()
                    }
                )

            }
        }
    }
}