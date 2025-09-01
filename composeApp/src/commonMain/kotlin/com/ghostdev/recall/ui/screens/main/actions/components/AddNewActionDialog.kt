package com.ghostdev.recall.ui.screens.main.actions.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.*

enum class ActionPriorityDialog {
    HIGH, MEDIUM, LOW, NONE
}

@Composable
fun AddNewActionDialog(
    onDismiss: () -> Unit,
    onAddAction: (title: String, description: String, priority: ActionPriorityDialog, date: String, meeting: String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedPriority by remember { mutableStateOf(ActionPriorityDialog.NONE) }
    var date by remember { mutableStateOf("") }
    var selectedMeeting by remember { mutableStateOf<String?>(null) }
    var showMeetingDropdown by remember { mutableStateOf(false) }
    var showCalendar by remember { mutableStateOf(false) }

    val meetings = listOf(
        "Budget Planning Meeting",
        "Team Standup",
        "Client Strategy Session",
        "Sprint Planning",
        "Quarterly Review"
    )

    val isFormValid = title.isNotBlank() &&
            description.isNotBlank() &&
            selectedPriority != ActionPriorityDialog.NONE &&
            date.isNotBlank()

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Add New Action",
                        fontFamily = optimaFontFamily(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            painter = painterResource(Res.drawable.close_icon),
                            contentDescription = "Close",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Action Title
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Action Title",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    BasicTextField(
                        value = title,
                        onValueChange = { title = it },
                        textStyle = TextStyle(
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            color = Color.Black,
                            textAlign = TextAlign.Start
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(51.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = 1.dp,
                                color = Color(0xFFE0E0E0),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .background(Color.White)
                            .padding(horizontal = 16.dp),
                        singleLine = true,
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (title.isEmpty()) {
                                    Text(
                                        text = "What needs to be done?",
                                        fontFamily = dmSansFontFamily(),
                                        fontSize = 14.sp,
                                        color = Color(0xFF7C7D7F)
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                }

                // Description
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Description",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF999999)
                    )

                    BasicTextField(
                        value = description,
                        onValueChange = { description = it },
                        textStyle = TextStyle(
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            color = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = 1.dp,
                                color = Color(0xFFE0E0E0),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.TopStart
                            ) {
                                if (description.isEmpty()) {
                                    Text(
                                        text = "Add more details about this action...",
                                        fontFamily = dmSansFontFamily(),
                                        fontSize = 14.sp,
                                        color = Color(0xFF7C7D7F)
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                }

                // Priority
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Priority",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PriorityButton(
                            text = "HIGH",
                            subtext = "Urgent",
                            isSelected = selectedPriority == ActionPriorityDialog.HIGH,
                            selectedColor = Color(0xFFFCE8E7),
                            onClick = { selectedPriority = ActionPriorityDialog.HIGH },
                            modifier = Modifier.weight(1f)
                        )

                        PriorityButton(
                            text = "MEDIUM",
                            subtext = "Normal",
                            isSelected = selectedPriority == ActionPriorityDialog.MEDIUM,
                            selectedColor = Color(0xFFFFE8CA),
                            onClick = { selectedPriority = ActionPriorityDialog.MEDIUM },
                            modifier = Modifier.weight(1f)
                        )

                        PriorityButton(
                            text = "LOW",
                            subtext = "Later",
                            isSelected = selectedPriority == ActionPriorityDialog.LOW,
                            selectedColor = Color(0xFFE9F5E9),
                            onClick = { selectedPriority = ActionPriorityDialog.LOW },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Date Assigned
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Date Assigned",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(51.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = 1.dp,
                                color = Color(0xFFE0E0E0),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .background(Color.White)
                            .clickable {
                                // Open calendar dialog
                                showCalendar = true
                            }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = date.ifEmpty { "dd/mm/yyyy" },
                                fontFamily = dmSansFontFamily(),
                                fontSize = 14.sp,
                                color = if (date.isEmpty()) Color(0xFF7C7D7F) else Color.Black
                            )

                            Icon(
                                painter = painterResource(Res.drawable.calendar_icon),
                                contentDescription = "Calendar",
                                tint = Color(0xFF7C7D7F),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                // Source Meeting (Optional)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Source Meeting (Optional)",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB5B5B5)
                    )

                    Box {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(51.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .border(
                                    width = 1.dp,
                                    color = Color(0xFFE0E0E0),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .background(Color.White)
                                .clickable { showMeetingDropdown = !showMeetingDropdown }
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = selectedMeeting ?: "Select meeting...",
                                    fontFamily = dmSansFontFamily(),
                                    fontSize = 14.sp,
                                    color = if (selectedMeeting != null) Color.Black else Color(0xFF7C7D7F)
                                )

                                Icon(
                                    painter = painterResource(Res.drawable.arrowdown_icon),
                                    contentDescription = "Dropdown",
                                    tint = Color(0xFF7C7D7F),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Add New Action Button
                Button(
                    onClick = {
                        if (isFormValid) {
                            onAddAction(title, description, selectedPriority, date, selectedMeeting)
                        }
                    },
                    enabled = isFormValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFormValid) Color.Black else Color(0xFFE0E0E0),
                        contentColor = Color.White,
                        disabledContainerColor = Color(0xFFE0E0E0),
                        disabledContentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Text(
                        text = "Add New Action",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Calendar Dialog
            if (showCalendar) {
                CalendarDialog(
                    onDismiss = { showCalendar = false },
                    onDateSelected = { selectedDate ->
                        date = selectedDate
                        showCalendar = false
                    }
                )
            }

            // Meeting Dropdown
            if (showMeetingDropdown) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Center),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    LazyColumn {
                        itemsIndexed(meetings) { index, meeting ->
                            Text(
                                text = meeting,
                                fontFamily = dmSansFontFamily(),
                                fontSize = 14.sp,
                                color = Color.Black,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedMeeting = meeting
                                        showMeetingDropdown = false
                                    }
                                    .padding(16.dp)
                            )
                            if (index < meetings.lastIndex) {
                                HorizontalDivider(
                                    color = Color(0xFFE0E0E0),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PriorityButton(
    text: String,
    subtext: String,
    isSelected: Boolean,
    selectedColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) selectedColor else Color.White)
            .border(
                width = 1.dp,
                color = if (isSelected) {
                    when (text) {
                        "HIGH" -> Color(0xFFD32F2F)
                        "MEDIUM" -> Color(0xFFFF9800)
                        "LOW" -> Color(0xFF4CAF50)
                        else -> Color(0xFFAFAFAF)
                    }
                } else {
                    Color(0xFFAFAFAF)
                },
                shape = RoundedCornerShape(8.dp)
            )
            .clickable { onClick() }
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.wrapContentSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = text,
                fontFamily = dmSansFontFamily(),
                fontSize = 12.sp,
                lineHeight = 12.sp,
                fontWeight = FontWeight.Bold,
                color = when (text) {
                    "HIGH" -> Color(0xFFD32F2F)
                    "MEDIUM" -> Color(0xFFFF9800)
                    "LOW" -> Color(0xFF4CAF50)
                    else -> Color.Black
                },
                textAlign = TextAlign.Center
            )
            Text(
                text = subtext,
                fontFamily = dmSansFontFamily(),
                fontSize = 10.sp,
                lineHeight = 10.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF999999),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview
@Composable
private fun AddNewActionDialogPreview() {
    AddNewActionDialog(
        onDismiss = {},
        onAddAction = { _, _, _, _, _ -> }
    )
}