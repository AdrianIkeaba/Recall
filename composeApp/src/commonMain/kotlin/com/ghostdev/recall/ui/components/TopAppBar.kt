package com.ghostdev.recall.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.placeholder_user_image

@Composable
@Preview
fun TopAppBar(
    name: String = "Adrian",
    selectedTab: Int = 0,
    onActionButtonClick: () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0xFFF9FAF7))
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .wrapContentSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when (selectedTab) {
                0 -> {
                    Image(
                        modifier = Modifier
                            .size(32.dp)
                            .scale(1f),
                        painter = painterResource(Res.drawable.placeholder_user_image),
                        contentDescription = null
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                style = SpanStyle(
                                    fontSize = 16.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Normal,
                                    fontFamily = optimaFontFamily(),
                                )
                            ) {
                                append(
                                    text = "Nice to see you, "
                                )
                            }

                            withStyle(
                                style = SpanStyle(
                                    fontSize = 16.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Medium,
                                    fontFamily = optimaFontFamily(),
                                )
                            ) {
                                append(
                                    text = "$name!"
                                )
                            }
                        }
                    )
                }
                1 -> {
                    Text(
                        text = "Your Actions",
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontFamily = optimaFontFamily(),
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    )
                }
                2 -> {
                    Text(
                        text = "Settings",
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontFamily = optimaFontFamily(),
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )

                    )
                }
                3 -> {
                    // implemented in the subscription screen top bar function
                }
                else -> {
                    Text(
                        text = "That shouldn't happen...",
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontFamily = optimaFontFamily(),
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    )
                }
            }
        }

        when (selectedTab) {
            0 -> {
                Button(
                    onClick = { onActionButtonClick() },
                    modifier = Modifier
                        .size(width = 75.dp, height = 35.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0056D2)
                    ),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "Go Pro",
                        color = Color.White,
                        fontFamily = optimaFontFamily(),
                        fontSize = 14.sp,
                        maxLines = 1
                    )
                }
            }
            1 -> {
                Text(
                    modifier = Modifier
                        .clickable { onActionButtonClick() }
                        .clip(RoundedCornerShape(50.dp))
                        .padding(4.dp),
                    text = "+ New Action",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = dmSansFontFamily(),
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )
                )
            }
            2 -> {
                Box(
                    modifier = Modifier
                        .border(
                            width = 1.dp,
                            color = Color.Black,
                            shape = RoundedCornerShape(30.dp)
                        )
                        .clickable { onActionButtonClick() }
                        .padding(vertical = 8.dp, horizontal = 16.dp)
                ) {
                    Text(
                        text = "Log out",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontFamily = dmSansFontFamily(),
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    )
                }
            }
            3 -> {
                // implemented in the subscription screen top bar function
            }
        }
    }
}