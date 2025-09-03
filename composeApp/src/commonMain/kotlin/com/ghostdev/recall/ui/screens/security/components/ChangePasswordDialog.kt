package com.ghostdev.recall.ui.screens.security.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.LightGray
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.circle_check_fill
import recall.composeapp.generated.resources.circle_outline
import recall.composeapp.generated.resources.dark_mode

@Preview
@Composable
fun ChangePasswordDialog(
    password: String,
    onPasswordChange: (String) -> Unit,
    confirmPassword: String,
    onConfirmPasswordChange: (String) -> Unit,
    onDismiss: () -> Unit,
){

    Dialog(onDismissRequest = onDismiss){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(LightGray)
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ){
            Column {
                Text(
                    text = "Change Password",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Black,
                )

                Spacer(modifier = Modifier.height(12.dp))

                // New password
                OutlinedTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    placeholder = {
                        Text(
                            text = "New password",
                            fontSize = 14.sp,
                            color = Color(0xFF7C7D7F)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                        focusedBorderColor = Color.Black,
                        unfocusedContainerColor = White,
                        focusedContainerColor = White
                    ),
                    textStyle = TextStyle(
                        fontFamily = dmSansFontFamily(),
                        fontSize = 14.sp,
                        color = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true
                )
                
                Spacer(modifier = Modifier.height(8.dp))

                // Confirm New Password
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    placeholder = {
                        Text(
                            text = "Confirm new password",
                            fontSize = 14.sp,
                            color = Color(0xFF7C7D7F)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                        focusedBorderColor = Color.Black,
                        unfocusedContainerColor = White,
                        focusedContainerColor = White
                    ),
                    textStyle = TextStyle(
                        fontFamily = dmSansFontFamily(),
                        fontSize = 14.sp,
                        color = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true
                )
            }
        }
    }
}
