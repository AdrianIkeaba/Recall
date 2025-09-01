package com.ghostdev.recall.ui.screens.main.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.components.noRippleClickable
import com.ghostdev.recall.ui.screens.main.actions.components.ActionPriority
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.export_icon
import recall.composeapp.generated.resources.speakers_icon

@Composable
fun MeetingCard(
    title: String = "Product Strategy Call",
    timeAgo: String = "3 days ago",
    timeRange: String = "5:00pm - 7:30pm",
    speakersCount: Int = 3,
    status: String = "Ready",
    onExportClick: () -> Unit = {},
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Pick colors based on status
    val (statusColor, backgroundColor) = when (status) {
        "Ready" -> Color(0xFF319F43) to Color(0xFF319F43).copy(alpha = 0.3f)
        "In Progress" -> Color(0xFFF8BD00) to Color(0xFFF8BD00).copy(alpha = 0.3f)
        "Failed" -> Color(0xFFE33629) to Color(0xFFE33629).copy(alpha = 0.3f)
        else -> Color.Black to Color.Gray.copy(alpha = 0.3f)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(12.dp)
            )
            .noRippleClickable {
                onClick()
            }
            .padding(16.dp)
    ) {
        Column {
            // Header with title and status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    overflow = TextOverflow.Ellipsis,
                    fontFamily = optimaFontFamily(),
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Status badge
                Box(
                    modifier = Modifier
                        .background(
                            color = backgroundColor,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = dmSansFontFamily(),
                        color = statusColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Time information
            Text(
                text = "$timeAgo at $timeRange",
                fontSize = 14.sp,
                color = Color.Black,
                fontFamily = dmSansFontFamily(),
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Divider
            HorizontalDivider(
                color = Color.Gray.copy(alpha = 0.3f),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom section with speakers and export button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Speakers info
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(RoundedCornerShape(12.dp))
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.speakers_icon),
                            contentDescription = "Number of speakers",
                            modifier = Modifier.fillMaxSize(),
                            tint = Color(0xFF9E9E9E)
                        )
                    }

                    Spacer(modifier = Modifier.size(12.dp))

                    Text(
                        text = "$speakersCount speakers",
                        fontSize = 14.sp,
                        color = Color.Black,
                        fontFamily = dmSansFontFamily(),
                        fontWeight = FontWeight.Normal
                    )
                }

                // Export button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color.Gray.copy(alpha = 0.6f))
                        .clickable { onExportClick() }
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Export",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Normal,
                            fontFamily = dmSansFontFamily(),
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.size(4.dp))

                        Icon(
                            painter = painterResource(Res.drawable.export_icon),
                            contentDescription = "Export",
                            modifier = Modifier.size(16.dp),
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun MeetingCardPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFFF9FAF7))
            .padding(16.dp)
    ) {
        MeetingCard()
    }
}