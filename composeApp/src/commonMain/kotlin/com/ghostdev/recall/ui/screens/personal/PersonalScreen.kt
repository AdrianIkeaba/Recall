package com.ghostdev.recall.ui.screens.personal

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.personal.components.ChangeEmailDialog
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.GrayBackground
import com.ghostdev.recall.ui.theme.LightGray
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.arrow_left
import recall.composeapp.generated.resources.key
import recall.composeapp.generated.resources.arrow_right
import recall.composeapp.generated.resources.placeholder_user_image
import recall.composeapp.generated.resources.profile_outline


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.PersonalScreen(
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onBackClick: () -> Unit
) {
    PersonalScreenContent(
        innerPadding = innerPadding,
        animatedVisibilityScope = animatedVisibilityScope,
        onBackClick = onBackClick,
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun SharedTransitionScope.PersonalScreenContent(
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
                    TopSection()

                    Spacer(modifier = Modifier.height(30.dp))

                    ChangeEmail()
                }



            }
        }
    }
}

@Preview
@Composable
private fun TopSection(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp)
    ){
        Row(
            modifier  = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ){
            Image(
                modifier = Modifier
                    .size(56.dp)
                    .scale(1f),
                painter = painterResource(Res.drawable.placeholder_user_image),
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(15.dp))
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.Center
            ){
                Text(
                    text = "Kosiso Okoye",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Black
                )
                Text(
                    text = "kosiokoye@gmail.com",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Black.copy(alpha = 0.4f)
                )
            }
        }
    }
}

@Composable
private fun ChangeEmail(){

    var showChangeEmailDialog by remember { mutableStateOf(false) }
    var email by remember { mutableStateOf("") }
    var confirmEmail by remember { mutableStateOf("") }

    if(showChangeEmailDialog){
        ChangeEmailDialog(
            email = email,
            onEmailChange = {
                email = it
            },
            confirmEmail = confirmEmail,
            onConfirmEmailChange = {
                confirmEmail = it
            },
            onDismiss = { showChangeEmailDialog = false }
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
                text = "Email",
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
                        showChangeEmailDialog = true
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
                        text = "Change Email",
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
                text = "Personal",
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
