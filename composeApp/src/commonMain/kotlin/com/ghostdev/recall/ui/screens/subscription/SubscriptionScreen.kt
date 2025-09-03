package com.ghostdev.recall.ui.screens.subscription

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.GrayBackground
import com.ghostdev.recall.ui.theme.Purple
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.arrow_left
import recall.composeapp.generated.resources.checkmark_icon
import recall.composeapp.generated.resources.circle_check_fill
import recall.composeapp.generated.resources.crown


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.SubscriptionScreen(
    innerPadding: PaddingValues,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onBackClick: () -> Unit
) {
    SubscriptionScreenContent(
        innerPadding = innerPadding,
        animatedVisibilityScope = animatedVisibilityScope,
        onBackClick = onBackClick,
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
fun SharedTransitionScope.SubscriptionScreenContent(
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
                SubscriptionCard()
            }
        }
    }
}

@Composable
private fun SubscriptionCard(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(White)
            .padding(14.dp)
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ){
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                // Icon
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(Purple.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ){
                    Icon(
                        painter = painterResource(Res.drawable.crown),
                        contentDescription = "subscription",
                        modifier = Modifier.size(22.dp),
                        tint = Purple
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                // pro || $9.99 /month
                Column(
                    modifier = Modifier
                        .weight(1f)
                ){
                    // Pro
                    Text(
                        text = "Pro",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Black
                    )
                    Spacer(modifier = Modifier.height(2.dp))

                    // $9.99 /month
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            text = "$9.99",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = Black
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "/month",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = Black.copy(alpha = 0.4f)
                        )
                    }
                }

                // Icon
                Icon(
                    painter = painterResource(Res.drawable.circle_check_fill),
                    contentDescription = "subscription",
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            // Unlimited meetings
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Unlimited meetings",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Everything in Plus
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Everything in Plus",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Unlimited AI chat history
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Unlimited AI chat history",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Custom export templates
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Custom export templates",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Remove Fey branding from exports
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Remove Fey branding from exports",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Meeting bot (Coming soon)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    painter = painterResource(Res.drawable.checkmark_icon),
                    contentDescription = "check",
                    modifier = Modifier
                        .size(16.dp),
                    tint = Color.Green
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Meeting bot (Coming soon)",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black.copy(alpha = 0.4f)
                )
            }

//            Spacer(modifier = Modifier.height(10.dp))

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
                text = "Subscription",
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
