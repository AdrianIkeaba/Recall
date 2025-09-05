package com.ghostdev.recall.ui.screens.forgotpassword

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.components.BaseFilledButton
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.back_icon


@Composable
fun ForgotPasswordScreen(
    viewmodel : AuthViewmodel,
    innerPadding: PaddingValues,
    onBackClick: () -> Unit,
    onResetClick: (String, Boolean, Boolean) -> Unit = { _, _, _ -> },
) {
    val customTextSelectionColors = TextSelectionColors(
        handleColor = Color.Black,
        backgroundColor = Color.Black.copy(alpha = 0.15f)
    )

    CompositionLocalProvider(
        LocalTextSelectionColors provides customTextSelectionColors
    ) {
        ForgotPasswordContent(
            innerPadding = innerPadding,
            viewmodel = viewmodel,
            onBackClick = onBackClick,
            onResetClick = onResetClick,
        )
    }
}

@Composable
private fun ForgotPasswordContent(
    innerPadding: PaddingValues,
    viewmodel : AuthViewmodel,
    onBackClick: () -> Unit,
    onResetClick: (String, Boolean, Boolean) -> Unit,
) {
    var email by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var isEnabled by remember { mutableStateOf(true) }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(isLoading) {
        if (isLoading) {
            // Simulate API call delay
            delay(2000)

            // Show snackbar
            coroutineScope.launch {
                snackbarHostState.showSnackbar(
                    message = "Password reset link sent! Check your inbox",
                    duration = SnackbarDuration.Long
                )
            }

            // Reset states
            isLoading = false
            isEnabled = true
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = {
                    Snackbar(
                        snackbarData = it,
                        containerColor = Color(0xFF3A3A3A)
                    )
                }
            )
        },
        containerColor = Color(0xFFF9FAF7)
    ) { scaffoldPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF9FAF7))
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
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
                        text = "Forgot your\npassword?",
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
                            onValueChange = { email = it },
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
                            singleLine = true,
                            enabled = isEnabled
                        )
                    }

                    // Reset Password Button
                    BaseFilledButton(
                        modifier = Modifier
                            .fillMaxWidth(),
                        text = if (isLoading) "Sending..." else "Reset Password",
                        buttonColor = Color.Black,
                        enabled = isEnabled && email.isNotBlank(),
                        isLoading = isLoading,
                        onClick = {
                            isLoading = true
                            isEnabled = false
                            onResetClick(email, false, true) // enabled = false, loading = true
                        }
                    )

                    Spacer(
                        modifier = Modifier.weight(1f)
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
}