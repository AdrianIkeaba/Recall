package com.ghostdev.recall.ui.screens.main.actions.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.checkmark_icon

enum class ActionPriority {
    HIGH,
    MEDIUM,
    LOW
}

enum class ActionStatus {
    PENDING,
    COMPLETED
}

@Composable
fun ActionItems(
    title: String,
    meetingTitle: String,
    description: String,
    date: String,
    priority: ActionPriority,
    status: ActionStatus,
    onCompleteClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header Row - Title and Priority
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    fontFamily = dmSansFontFamily(),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    lineHeight = 22.sp
                )

                Spacer(
                    modifier = Modifier.size(8.dp)
                )

                // Priority Badge
                Box(
                    modifier = Modifier
                        .background(
                            color = when (priority) {
                                ActionPriority.HIGH -> Color(0xFFFFEBEE)
                                ActionPriority.MEDIUM -> Color(0xFFFFF3E0)
                                ActionPriority.LOW -> Color(0xFFE8F5E8)
                            },
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = priority.name,
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = when (priority) {
                            ActionPriority.HIGH -> Color(0xFFD32F2F)
                            ActionPriority.MEDIUM -> Color(0xFFFF9800)
                            ActionPriority.LOW -> Color(0xFF4CAF50)
                        }
                    )
                }
            }

            // Meeting Title
            Text(
                text = meetingTitle,
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF666666)
            )

            // Description
            Text(
                text = description,
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF888888),
                lineHeight = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Row - Date and Complete Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = date,
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF888888)
                )

                when (status) {
                    ActionStatus.PENDING -> {
                        Button(
                            onClick = onCompleteClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent,
                                contentColor = Color.Black
                            ),
                            modifier = Modifier
                                .height(44.dp)
                                .border(
                                    width = 1.dp,
                                    color = Color(0xFFE0E0E0),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.checkmark_icon),
                                contentDescription = "Complete",
                                modifier = Modifier.size(16.dp),
                                tint = Color.Black
                            )
                            Text(
                                text = "Complete",
                                fontFamily = dmSansFontFamily(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                    ActionStatus.COMPLETED -> {
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFE8F5E8),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.checkmark_icon),
                                    contentDescription = "Completed",
                                    modifier = Modifier.size(16.dp),
                                    tint = Color(0xFF4CAF50)
                                )
                                Text(
                                    text = "Complete",
                                    fontFamily = dmSansFontFamily(),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF4CAF50)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun ActionItemsPreview() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF9FAF7))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Pending High Priority Action
        ActionItems(
            title = "Review Q4 budget proposal and provide feedback",
            meetingTitle = "Budget Planning Meeting",
            description = "John requested detailed feedback on the marketing and operations budget allocation for Q4. Focus on ROI projections.",
            date = "21-08-2025",
            priority = ActionPriority.HIGH,
            status = ActionStatus.PENDING,
            onCompleteClick = { /* Handle completion */ }
        )

        // Completed Medium Priority Action
        ActionItems(
            title = "Prepare presentation for client meeting",
            meetingTitle = "Client Strategy Session",
            description = "Create slides covering project timeline, deliverables, and budget breakdown for the upcoming client presentation.",
            date = "20-08-2025",
            priority = ActionPriority.MEDIUM,
            status = ActionStatus.COMPLETED
        )

        // Pending Low Priority Action
        ActionItems(
            title = "Update team documentation",
            meetingTitle = "Team Standup",
            description = "Review and update the project documentation to reflect recent changes in workflow and processes.",
            date = "19-08-2025",
            priority = ActionPriority.LOW,
            status = ActionStatus.PENDING,
            onCompleteClick = { /* Handle completion */ }
        )
    }
}