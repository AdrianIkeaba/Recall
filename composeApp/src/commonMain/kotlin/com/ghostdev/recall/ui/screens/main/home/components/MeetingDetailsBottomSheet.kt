package com.ghostdev.recall.ui.screens.main.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.main.home.Meeting
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import com.ghostdev.recall.ui.theme.optimaFontFamily
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.*
import kotlinx.coroutines.launch

data class MeetingDetails(
    val title: String,
    val date: String,
    val speakersCount: Int,
    val duration: String
)

data class TranscriptItemData(
    val speakerName: String,
    val timestamp: String,
    val content: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeetingDetailsBottomSheet(
    meetingDetails: MeetingDetails,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = { it != SheetValue.Hidden }
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = bottomSheetState,
        containerColor = Color.White,
        modifier = modifier
            .fillMaxHeight()
            .offset(y = 44.dp)
    ) {
        MeetingDetailsContent(
            meetingDetails = meetingDetails,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MeetingDetailsContent(
    meetingDetails: MeetingDetails,
    modifier: Modifier = Modifier,
) {
    val titles = listOf("Transcript", "Summary", "Recall chat")
    val pagerState = rememberPagerState(pageCount = { titles.size })
    val coroutineScope = rememberCoroutineScope()

    val fakeMeetingTranscript = listOf(
        TranscriptItemData(
            speakerName = "Sarah Johnson",
            timestamp = "0:25",
            content = "Welcome everyone to our product strategy call. Today we'll be discussing our Q4 roadmap and key initiatives for the upcoming launch."
        ),

        TranscriptItemData(speakerName = "Mike Chen",
            timestamp = "0:45",
            content = "Thanks Sarah. I've prepared some market analysis data that shows our competitors are moving faster than expected in the mobile space."
        ),

        TranscriptItemData(
            speakerName = "Sarah Johnson",
            timestamp = "1:15",
            content = "That's concerning. Can you walk us through the specific areas where they're gaining ground?"
        ),

        TranscriptItemData(
            speakerName = "Mike Chen",
            timestamp = "1:32",
            content = "Absolutely. The biggest threat is in mobile user acquisition. They've increased their marketing spend by 300% in Q3."
        ),

        TranscriptItemData(
            speakerName = "Mike Chen",
            timestamp = "1:32",
            content = "Absolutely. The biggest threat is in mobile user acquisition. They've increased their marketing spend by 300% in Q3."
        ),

        TranscriptItemData(
            speakerName = "Mike Chen",
            timestamp = "1:32",
            content = "Absolutely. The biggest threat is in mobile user acquisition. They've increased their marketing spend by 300% in Q3."
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(bottom = 60.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Header with title and more icon
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = meetingDetails.title,
                fontFamily = optimaFontFamily(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = { /* Handle more options */ },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.vert_more_icon),
                    contentDescription = "More options",
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Meeting info row - only show in header, not duplicated in transcript
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Date
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.calendar_icon),
                    contentDescription = "Date",
                    tint = Color(0xFF999999),
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = meetingDetails.date,
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    color = Color(0xFF999999),
                    fontWeight = FontWeight.Normal
                )
            }

            // Speakers
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.speakers_icon),
                    contentDescription = "Speakers",
                    tint = Color(0xFF999999),
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "${meetingDetails.speakersCount} speakers",
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    color = Color(0xFF999999),
                    fontWeight = FontWeight.Normal
                )
            }

            // Duration
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.clock_icon),
                    contentDescription = "Duration",
                    tint = Color(0xFF999999),
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = meetingDetails.duration,
                    fontFamily = dmSansFontFamily(),
                    fontSize = 14.sp,
                    color = Color(0xFF999999),
                    fontWeight = FontWeight.Normal
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Tab Row
        TabRow(
            selectedTabIndex = pagerState.currentPage,
            containerColor = Color.Transparent,
            contentColor = Color.Black,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[pagerState.currentPage]),
                    color = Color.Black,
                    height = 2.dp
                )
            },
            divider = {
                HorizontalDivider(
                    color = Color(0xFFE0E0E0),
                    thickness = 1.dp
                )
            }
        ) {
            titles.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = {
                        Text(
                            text = title,
                            color = if (pagerState.currentPage == index) Color.Black else Color(0xFF999999),
                            fontFamily = dmSansFontFamily(),
                            fontSize = 16.sp,
                            fontWeight = if (pagerState.currentPage == index) FontWeight.Medium else FontWeight.Normal
                        )
                    }
                )
            }
        }

        // Horizontal Pager for tab content
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> TranscriptContent(
                    transcriptItems = fakeMeetingTranscript
                )
                1 -> SummaryContent()
                2 -> RecallChatContent()
            }
        }
    }
}

@Composable
private fun TranscriptContent(
    modifier: Modifier = Modifier,
    transcriptItems: List<TranscriptItemData>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Sample transcript content - no duplicate meeting info
        items(transcriptItems.size) { index ->
            val item = transcriptItems[index]
            TranscriptItem(
                speakerName = item.speakerName,
                timestamp = item.timestamp,
                content = item.content
            )
        }
    }
}

@Composable
private fun TranscriptItem(
    speakerName: String,
    timestamp: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = speakerName,
                fontFamily = dmSansFontFamily(),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Icon(
                painter = painterResource(Res.drawable.edit_icon),
                contentDescription = "Edit name",
                tint = Color(0xFF999999),
                modifier = Modifier.size(24.dp)
            )
        }

        Text(
            text = timestamp,
            fontFamily = dmSansFontFamily(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = Color(0xFF999999)
        )

        Text(
            text = content,
            fontFamily = dmSansFontFamily(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun SummaryContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Summary",
                fontFamily = dmSansFontFamily(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            Text(
                text = "Summary content will be displayed here",
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                color = Color(0xFF999999)
            )
        }
    }
}

@Composable
private fun RecallChatContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Recall Chat",
                fontFamily = dmSansFontFamily(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            Text(
                text = "Chat interface will be available here",
                fontFamily = dmSansFontFamily(),
                fontSize = 14.sp,
                color = Color(0xFF999999)
            )
        }
    }
}

// Extension function to convert Meeting to MeetingDetails
fun Meeting.toMeetingDetails(): MeetingDetails {
    return MeetingDetails(
        title = this.title,
        date = "Fri, 06/07 - 2:30pm", // Format the date properly
        speakersCount = this.speakersCount,
        duration = "1h 21m" // Format duration properly
    )
}

@Preview
@Composable
private fun MeetingDetailsBottomSheetPreview() {
    val sampleMeeting = MeetingDetails(
        title = "Product Strategy Call",
        date = "Fri, 06/07 - 2:30pm",
        speakersCount = 3,
        duration = "1h 21m"
    )

    MeetingDetailsBottomSheet(
        meetingDetails = sampleMeeting,
        onDismiss = {}
    )
}