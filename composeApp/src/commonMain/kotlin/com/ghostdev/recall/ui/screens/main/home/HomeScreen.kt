package com.ghostdev.recall.ui.screens.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.main.home.components.MeetingCard
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import org.jetbrains.compose.resources.painterResource
import recall.composeapp.generated.resources.Res
import recall.composeapp.generated.resources.search_icon
import com.ghostdev.recall.ui.screens.main.home.components.MeetingDetailsBottomSheet
import com.ghostdev.recall.ui.screens.main.home.components.toMeetingDetails

// Data model
data class Meeting(
    val title: String,
    val timeAgo: String,
    val timeRange: String,
    val speakersCount: Int,
    val status: String
)

// Fake meetings list
private val fakeMeetings = listOf(
    Meeting("Product Strategy Call", "3 days ago", "5:00pm - 7:30pm", 3, "Ready"),
    Meeting("Marketing Sync", "2 days ago", "10:00am - 11:00am", 5, "In Progress"),
    Meeting("Engineering Standup", "Today", "9:00am - 9:30am", 8, "Ready"),
    Meeting("Customer Feedback Review", "1 week ago", "1:00pm - 2:00pm", 4, "Failed"),
    Meeting("UI/UX Workshop", "5 hours ago", "2:00pm - 4:00pm", 6, "In Progress"),
    Meeting("Quarterly Planning", "Yesterday", "3:00pm - 6:00pm", 10, "Ready"),
    Meeting("Hiring Committee", "4 days ago", "11:00am - 12:00pm", 7, "Failed"),
    Meeting("Sales Kickoff", "2 weeks ago", "8:00am - 10:00am", 12, "Ready"),
    Meeting("All-Hands Meeting", "Today", "4:00pm - 5:00pm", 20, "In Progress"),
    Meeting("Finance Review", "6 days ago", "1:30pm - 3:00pm", 4, "Failed")
)

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {
    HomeContent(innerPadding = innerPadding, hazeState = hazeState)
}

@Composable
private fun HomeContent(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {
    var searchText by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(0) }
    var showMeetingDetails by remember { mutableStateOf(false) }
    var selectedMeeting by remember { mutableStateOf<Meeting?>(null) }

    if (showMeetingDetails && selectedMeeting != null) {
        MeetingDetailsBottomSheet(
            meetingDetails = selectedMeeting!!.toMeetingDetails(),
            onDismiss = {
                showMeetingDetails = false
                selectedMeeting = null
            }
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
            // Search Bar
            SearchBar(
                searchText = searchText,
                onSearchTextChanged = { searchText = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Filter Buttons
            FilterButtons(
                selectedFilter = selectedFilter,
                onFilterSelected = { selectedFilter = it }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Meeting list
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(fakeMeetings.size) { index ->
                    val meeting = fakeMeetings[index]
                    MeetingCard(
                        title = meeting.title,
                        timeAgo = meeting.timeAgo,
                        timeRange = meeting.timeRange,
                        speakersCount = meeting.speakersCount,
                        status = meeting.status,
                        onClick = {
                            selectedMeeting = meeting
                            showMeetingDetails = true
                        }
                    )
                    if (fakeMeetings.lastIndex == index) {
                        Spacer(modifier = Modifier.height(150.dp))
                    }
                }
            }
        }
    }
}
@Composable
private fun SearchBar(
    searchText: String,
    onSearchTextChanged: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.Transparent)
            .border(
                width = 1.dp,
                color = Color.Gray.copy(alpha = 0.3f),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(Res.drawable.search_icon),
                contentDescription = "Search",
                modifier = Modifier.size(20.dp),
                tint = Color.Gray
            )

            BasicTextField(
                value = searchText,
                onValueChange = onSearchTextChanged,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 12.dp),
                textStyle = TextStyle(
                    fontSize = 16.sp,
                    color = Color.Black
                ),
                decorationBox = { innerTextField ->
                    if (searchText.isEmpty()) {
                        Text(
                            text = "Search",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
private fun FilterButtons(
    selectedFilter: Int,
    onFilterSelected: (Int) -> Unit
) {
    val filterLabels = listOf("All", "Today", "This Week", "This Month")

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(filterLabels.size) { index ->
            FilterButton(
                text = filterLabels[index],
                isSelected = selectedFilter == index,
                onClick = { onFilterSelected(index) }
            )
        }
    }
}

@Composable
private fun FilterButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(
                if (isSelected) Color.Black else Color.Transparent
            )
            .border(
                width = if (isSelected) 0.dp else 1.dp,
                color = if (isSelected) Color.Transparent else Color.Black,
                shape = RoundedCornerShape(6.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}