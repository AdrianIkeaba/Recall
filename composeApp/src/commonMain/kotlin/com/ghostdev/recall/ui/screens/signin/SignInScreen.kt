package com.ghostdev.recall.ui.screens.signin

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ghostdev.recall.ui.components.BaseFilledButton
import com.ghostdev.recall.ui.components.noRippleClickable
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import io.github.aakira.napier.Napier
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.back_icon


@Composable
fun SignInScreen(
    viewmodel : AuthViewmodel,
    snackbarHostState: SnackbarHostState,
    innerPadding: PaddingValues,
    onBackClick: () -> Unit,
    onForgotPasswordClick: () -> Unit = {},
    onNavigateToUserName: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {}
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val annotatedString = buildAnnotatedString {
        withStyle(style = SpanStyle(color = Color.Black)) {
            append("By continuing, you agree to our ")
        }

        pushStringAnnotation(tag = "terms", annotation = "terms_of_service")
        withStyle(style = SpanStyle(color = Color(0xFF0056D2))) {
            append("Terms of Service")
        }
        pop()

        withStyle(style = SpanStyle(color = Color.Black)) {
            append(" and ")
        }

        pushStringAnnotation(tag = "privacy", annotation = "privacy_policy")
        withStyle(style = SpanStyle(color = Color(0xFF0056D2))) {
            append("Privacy Policy")
        }
        pop()
    }

    val customTextSelectionColors = TextSelectionColors(
        handleColor = Color.Black,
        backgroundColor = Color.Black.copy(alpha = 0.15f)
    )

    CompositionLocalProvider(
        LocalTextSelectionColors provides customTextSelectionColors
    ) {
        SignInContent(
            viewmodel = viewmodel,
            snackbarHostState = snackbarHostState,
            innerPadding = innerPadding,
            email = email,
            password = password,
            onEmailChange = {
                email = it
            },
            onPasswordChange = {
                password = it
            },
            onBackClick = onBackClick,
            annotatedString = annotatedString,
            onForgotPasswordClick = onForgotPasswordClick,
            onNavigateToUserName = onNavigateToUserName,
            onNavigateToHome = onNavigateToHome,
            onTermsClick = onTermsClick,
            onPrivacyClick = onPrivacyClick
        )
    }
}

@Composable
private fun SignInContent(
    viewmodel : AuthViewmodel,
    snackbarHostState: SnackbarHostState,
    innerPadding: PaddingValues,
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    annotatedString: AnnotatedString,
    onBackClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onNavigateToUserName: () -> Unit,
    onNavigateToHome: () -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    // Check if both fields are filled
    val isButtonEnabled = email.isNotBlank() && password.isNotBlank()
    val scope = rememberCoroutineScope()
    val uiState by viewmodel.uiState.collectAsState()

    LaunchedEffect(uiState){
        when{
            uiState.isLoading ->{
                Napier.i("SignIn User is loading1")
            }
            uiState.navigateToHome -> {
                Napier.i("SignIn User is successful, nav to home")
                onNavigateToHome()
                viewmodel.resetUiState()
            }
            uiState.navigateToNameInput -> {
                Napier.i("SignIn User is successful, nav to user name")
                onNavigateToUserName()
                viewmodel.resetUiState()
            }
            uiState.errorMessage != null -> {
                Napier.i("SignIn User failed: ${uiState.errorMessage}")
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = "SignIn User failed: ${uiState.errorMessage}"
                    )
                }
                viewmodel.resetUiState()
            }
            else -> {}
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAF7))
            .padding(innerPadding)
            .padding(horizontal = 16.dp)
            .padding(vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Top Bar with Back Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    painter = painterResource(Res.drawable.back_icon),
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .align(Alignment.CenterStart)
                        .clickable { onBackClick() }
                )
            }

            // Main Content
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                // Title
                Text(
                    text = "Let's get\nyou in!",
                    fontSize = 45.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = optimaFontFamily(),
                    color = Color.Black,
                    lineHeight = 45.sp,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Email Field
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Email",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = onEmailChange,
                        placeholder = {
                            Text(
                                text = "Enter your email.",
                                color = Color(0xFF7C7D7F)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                            focusedBorderColor = Color.Black,
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent
                        ),
                        textStyle = TextStyle(
                            fontFamily = dmSansFontFamily(),
                            fontSize = 16.sp,
                            color = Color.Black
                        ),
                        shape = RoundedCornerShape(6.dp),
                        singleLine = true
                    )
                }

                // Password Field
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Password",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = onPasswordChange,
                        placeholder = {
                            Text(
                                text = "Enter your password.",
                                color = Color(0xFF7C7D7F)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                            focusedBorderColor = Color.Black,
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent
                        ),
                        textStyle = TextStyle(
                            fontFamily = dmSansFontFamily(),
                            fontSize = 16.sp,
                            color = Color.Black
                        ),
                        shape = RoundedCornerShape(6.dp),
                        singleLine = true
                    )
                }

                // Forgot Password
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        modifier = Modifier
                            .noRippleClickable { onForgotPasswordClick() }
                            .align(Alignment.CenterEnd),
                        text = "Forgot password?",
                        color = Color(0xFF0056D2),
                        fontSize = 14.sp
                    )
                }

                // Continue Button
                BaseFilledButton(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = "Continue",
                    buttonColor = Color.Black,
                    enabled = isButtonEnabled,
                    isLoading = uiState.isLoading,
                    onClick = {
                        viewmodel.signInWithEmail(email, password)
                    }
                )

                Spacer(modifier = Modifier.weight(1f))

                // Terms and Privacy
                ClickableText(
                    text = annotatedString,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    onClick = { offset ->
                        annotatedString.getStringAnnotations(
                            tag = "terms",
                            start = offset,
                            end = offset
                        ).firstOrNull()?.let {
                            onTermsClick()
                        }

                        annotatedString.getStringAnnotations(
                            tag = "privacy",
                            start = offset,
                            end = offset
                        ).firstOrNull()?.let {
                            onPrivacyClick()
                        }
                    }
                )


            }
        }
        AnimatedVisibility(
            visible = false,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
        ) {
            Surface(
                color = Color(0xFFFFEBEE),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Placeholder Error Message",
                        color = Color.Red,
                        fontSize = 14.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}