package com.ghostdev.recall.ui.screens.security

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.security.components.ChangePasswordDialog
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.GrayBackground
import com.ghostdev.recall.ui.theme.LightGray
import com.ghostdev.recall.ui.theme.Purple
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.arrow_left
import recall.composeapp.generated.resources.key
import recall.composeapp.generated.resources.arrow_right
import recall.composeapp.generated.resources.profile_outline


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.SecurityScreen(
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onBackClick: () -> Unit
) {
    SecurityScreenContent(
        innerPadding = innerPadding,
        animatedVisibilityScope = animatedVisibilityScope,
        onBackClick = onBackClick,
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun SharedTransitionScope.SecurityScreenContent(
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onBackClick: () -> Unit
){

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GrayBackground)
            .padding(innerPadding)
            .padding(horizontal = 15.dp)
    ){
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            topBar = {
                TopBar(
                    onBackClick = { onBackClick() }
                )
            },
            containerColor = Color.Transparent
        ){ scaffoldPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(scaffoldPadding)
            ){
                Column {
                    LoggedInDetails()

                    Spacer(modifier = Modifier.height(30.dp))

                    ChangePassword()
                }



            }
        }
    }
}

@Composable
private fun LoggedInDetails(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(LightGray)
            .padding(14.dp)
    ){
        Column(
            modifier  = Modifier
                .fillMaxWidth()
        ){
            Text(
                text = "Where you're logged in",
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Black
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{

                    }
                    .padding(vertical = 16.dp, horizontal = 12.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Icon(
                        painter = painterResource(Res.drawable.profile_outline),
                        contentDescription = "logged in",
                        modifier = Modifier.size(22.dp),
                        tint = Color.Black
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "iPhone 16 - Lagos, Nigeria",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Black,
                        modifier = Modifier
                            .weight(1f)
                    )
                }
            }

        }
    }
}

@Composable
private fun ChangePassword(){

    var showChangePasswordDialog by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    if(showChangePasswordDialog){
        ChangePasswordDialog(
            password = password,
            onPasswordChange = {
                password = it
            },
            confirmPassword = confirmPassword,
            onConfirmPasswordChange = {
                confirmPassword = it
            },
            onDismiss = { showChangePasswordDialog = false }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(LightGray)
            .padding(14.dp)
    ){
        Column(
            modifier  = Modifier
                .fillMaxWidth()
        ){
            Text(
                text = "Password",
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Black
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{
                        showChangePasswordDialog = true
                    }
                    .padding(vertical = 16.dp, horizontal = 12.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Icon(
                        painter = painterResource(Res.drawable.key),
                        contentDescription = "logged in",
                        modifier = Modifier.size(19.dp),
                        tint = Color.Black
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Change Password",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Black,
                        modifier = Modifier
                            .weight(1f)
                    )
                    Icon(
                        painter = painterResource(Res.drawable.arrow_right),
                        contentDescription = "Personal",
                        modifier = Modifier
                            .size(16.dp),
                        tint = Color.Black
                    )
                }
            }

        }
    }
}

@Composable
private fun TopBar(
    onBackClick: () -> Unit
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 25.dp)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(
                painter = painterResource(Res.drawable.arrow_left),
                contentDescription = "back",
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onBackClick() },
                tint = Color.Black
            )
            Spacer(modifier = Modifier.width(7.dp))
            Text(
                text = "Security",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = optimaFontFamily(),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}
