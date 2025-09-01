package com.ghostdev.recall.ui.screens.main.actions.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.YearMonth
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.painterResource
import recall.composeapp.generated.resources.*
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlinx.datetime.format
import kotlinx.datetime.format.char


@OptIn(ExperimentalTime::class, ExperimentalTime::class)
@Composable
fun CalendarDialog(
    onDismiss: () -> Unit,
    onDateSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }
    var currentMonth by remember { 
        val today = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
        mutableStateOf(YearMonth(today.year, today.month))
    }
    val localDateFormatter = LocalDate.Format {
        day()
        char('/')
        monthNumber()
        char('/')
        year()
    }

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(20.dp)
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
                        text = "Select Date",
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

                // Month/Year navigation
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { 
                            currentMonth = currentMonth.minus(1, DateTimeUnit.MONTH)
                        }
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.arrowdown_icon),
                            contentDescription = "Previous month",
                            tint = Color.Black,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(90f)
                        )
                    }
                    
                    Text(
                        text = "${currentMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${currentMonth.year}",
                        fontFamily = dmSansFontFamily(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    
                    IconButton(
                        onClick = { 
                            currentMonth = currentMonth.plus(1, DateTimeUnit.MONTH)
                        }
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.arrowdown_icon),
                            contentDescription = "Next month",
                            tint = Color.Black,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(-90f)
                        )
                    }
                }

                // Days of week header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val daysOfWeek = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
                    daysOfWeek.forEach { day ->
                        Text(
                            text = day,
                            fontFamily = dmSansFontFamily(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF7C7D7F),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Calendar grid
                val daysInMonth = getDaysInMonth(currentMonth)
                
                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(daysInMonth) { day ->
                        if (day != null) {
                            val isSelected = selectedDate == day
                            val isToday = day == Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
                            
                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isSelected -> Color(0xFF2196F3)
                                            isToday -> Color(0xFFE3F2FD)
                                            else -> Color.Transparent
                                        }
                                    )
                                    .border(
                                        width = if (isToday && !isSelected) 1.dp else 0.dp,
                                        color = Color(0xFF2196F3),
                                        shape = CircleShape
                                    )
                                    .clickable { selectedDate = day }
                                    .padding(4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = day.day.toString(),
                                    fontFamily = dmSansFontFamily(),
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected || isToday) FontWeight.Medium else FontWeight.Normal,
                                    color = when {
                                        isSelected -> Color.White
                                        isToday -> Color(0xFF2196F3)
                                        else -> Color.Black
                                    },
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            // Empty space for days not in current month
                            Spacer(modifier = Modifier.aspectRatio(1f))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color(0xFFE0E0E0)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(
                            text = "Cancel",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    Button(
                        onClick = {
                            selectedDate?.let { date ->
                                // Not an error, will run - caused by an old error report that hasn't cleared.
                                val formattedDate = date.format(localDateFormatter)
                                onDateSelected(formattedDate)
                            }
                        },
                        enabled = selectedDate != null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedDate != null) Color.Black else Color(0xFFE0E0E0),
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFFE0E0E0),
                            disabledContentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(
                            text = "Done",
                            fontFamily = dmSansFontFamily(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

// Helper function to get days in month with proper grid layout
private fun getDaysInMonth(yearMonth: YearMonth): List<LocalDate?> {
    val firstDayOfMonth = LocalDate(yearMonth.year, yearMonth.month, 1)
    val daysInMonth = yearMonth.numberOfDays
    val firstDayOfWeek = firstDayOfMonth.dayOfWeek.ordinal // 0 = Monday, 6 = Sunday
    
    // Adjust for Sunday-first week (0 = Sunday, 6 = Saturday)
    val adjustedFirstDay = if (firstDayOfWeek == 6) 0 else firstDayOfWeek + 1
    
    val result = mutableListOf<LocalDate?>()
    
    // Add empty spaces for days before the first day of the month
    repeat(adjustedFirstDay) {
        result.add(null)
    }
    
    // Add all days of the month
    for (day in 1..daysInMonth) {
        result.add(LocalDate(yearMonth.year, yearMonth.month, day))
    }
    
    return result
}