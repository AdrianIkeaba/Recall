package com.ghostdev.recall.ui.screens.main.settings.components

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
import androidx.compose.ui.window.Dialog
import com.ghostdev.recall.ui.theme.Black
import com.ghostdev.recall.ui.theme.LightGray
import com.ghostdev.recall.ui.theme.White
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.arrow_right
import recall.composeapp.generated.resources.checkmark_icon
import recall.composeapp.generated.resources.circle_check_fill
import recall.composeapp.generated.resources.circle_outline
import recall.composeapp.generated.resources.dark_mode
import recall.composeapp.generated.resources.light_up
import recall.composeapp.generated.resources.profile_outline

@Preview
@Composable
fun AppearanceDialog(
    onDismiss: () -> Unit,
){

    var isLightSelected by remember { mutableStateOf(false) }
    var isDarkSelected by remember { mutableStateOf(false) }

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
                    text = "Select Appearance",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Black,
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Light
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(White)
                        .clickable{
                            isLightSelected = !isLightSelected
                            isDarkSelected = false
                        }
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
                            contentDescription = "Light",
                            modifier = Modifier.size(22.dp),
                            tint = Color.Black
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Light",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Black,
                            modifier = Modifier
                                .weight(1f)
                        )
                        if(isLightSelected){
                            Icon(
                                painter = painterResource(Res.drawable.circle_check_fill),
                                contentDescription = "light",
                                modifier = Modifier
                                    .size(22.dp),
                                tint = Color.Black
                            )
                        }else{
                            Icon(
                                painter = painterResource(Res.drawable.circle_outline),
                                contentDescription = "light",
                                modifier = Modifier
                                    .size(22.dp),
                                tint = Color.Black
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))

                // Dark
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(White)
                        .clickable{
                            isDarkSelected = !isDarkSelected
                            isLightSelected = false
                        }
                        .padding(vertical = 16.dp, horizontal = 12.dp)
                ){
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Icon(
                            painter = painterResource(Res.drawable.dark_mode),
                            contentDescription = "Dark",
                            modifier = Modifier.size(22.dp),
                            tint = Color.Black
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Dark",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Black,
                            modifier = Modifier
                                .weight(1f)
                        )
                        if(isDarkSelected){
                            Icon(
                                painter = painterResource(Res.drawable.circle_check_fill),
                                contentDescription = "Dark",
                                modifier = Modifier
                                    .size(22.dp),
                                tint = Color.Black
                            )
                        }else{
                            Icon(
                                painter = painterResource(Res.drawable.circle_outline),
                                contentDescription = "Dark",
                                modifier = Modifier
                                    .size(22.dp),
                                tint = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}
