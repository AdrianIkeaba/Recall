package com.ghostdev.recall.ui.screens.main.settings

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.main.settings.components.AppearanceDialog
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.DarkGray
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.Yellow
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.arrow_right
import recall.composeapp.generated.resources.checkmark_icon
import recall.composeapp.generated.resources.light_up
import recall.composeapp.generated.resources.profile_outline
import recall.composeapp.generated.resources.security
import recall.composeapp.generated.resources.star

@Preview
@Composable
fun PreviewSettingsScreen() {
    SettingsScreen(
        innerPadding = PaddingValues(5.dp),
        onNavigateToSubscriptionScreen = { },
        onNavigateToSecurityScreen = { },
        onNavigateToPersonalScreen = { }
    )
}

@Composable
fun SettingsScreen(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null,
    onNavigateToSubscriptionScreen: () -> Unit,
    onNavigateToSecurityScreen: () -> Unit,
    onNavigateToPersonalScreen: () -> Unit
) {
    SettingsContent(
        innerPadding = innerPadding,
        hazeState = hazeState,
        onNavigateToSubscriptionScreen = onNavigateToSubscriptionScreen,
        onNavigateToSecurityScreen = onNavigateToSecurityScreen,
        onNavigateToPersonalScreen = onNavigateToPersonalScreen
    )
}



@Composable
private fun SettingsContent(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null,
    onNavigateToSubscriptionScreen: () -> Unit,
    onNavigateToSecurityScreen: () -> Unit,
    onNavigateToPersonalScreen: () -> Unit
) {

    var shouldShowAppearanceDialog by remember { mutableStateOf(false) }

    if(shouldShowAppearanceDialog){
        AppearanceDialog(
            onDismiss = { shouldShowAppearanceDialog = false }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAF7))
            .let { modifier ->
                if (hazeState != null) {
                    modifier.hazeSource(hazeState)
                } else {
                    modifier
                }
            }
            .padding(innerPadding)
            .padding(horizontal = 16.dp)
            .padding(vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Black)
                    .padding(vertical = 14.dp, horizontal = 12.dp)
            ){
                Column{
                    Text(
                        text = "Upgrade to Pro",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = White,
                    )
                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "and get insightful summaries",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal,
                        color = White
                    )
                    Spacer(modifier = Modifier.height(0.5.dp))
                    Text(
                        text = "and smart analysis",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal,
                        color = White,
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // personal
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{
                        onNavigateToPersonalScreen()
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
                        contentDescription = "Personal",
                        modifier = Modifier.size(22.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Personal",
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

            Spacer(modifier = Modifier.height(8.dp))

            // Appearance
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{ shouldShowAppearanceDialog = true }
                    .padding(vertical = 16.dp, horizontal = 12.dp)
            ){
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Icon(
                        painter = painterResource(Res.drawable.light_up),
                        contentDescription = "Personal",
                        modifier = Modifier.size(22.dp),
                        tint = Color.Black
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Appearance",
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

            Spacer(modifier = Modifier.height(8.dp))

            // Subscription
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{ onNavigateToSubscriptionScreen() }
                    .padding(vertical = 16.dp, horizontal = 12.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Icon(
                        painter = painterResource(Res.drawable.star),
                        contentDescription = "Subscription",
                        modifier = Modifier.size(22.dp),
                        tint = Yellow
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Subscription",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Black
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Free Plan",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = DarkGray
                        )

                    }
                    Icon(
                        painter = painterResource(Res.drawable.arrow_right),
                        contentDescription = "Personal",
                        modifier = Modifier
                            .size(16.dp),
                        tint = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Security & login
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .clickable{ onNavigateToSecurityScreen() }
                    .padding(vertical = 16.dp, horizontal = 12.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Icon(
                        painter = painterResource(Res.drawable.security),
                        contentDescription = "Security & login",
                        modifier = Modifier.size(22.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Security & login",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Black,
                        modifier = Modifier
                            .weight(1f)
                    )
                    Icon(
                        painter = painterResource(Res.drawable.arrow_right),
                        contentDescription = "go",
                        modifier = Modifier
                            .size(16.dp),
                        tint = Color.Black
                    )
                }
            }

        }
    }
}