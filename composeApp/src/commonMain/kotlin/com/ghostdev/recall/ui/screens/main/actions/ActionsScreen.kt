package com.ghostdev.recall.ui.screens.main.actions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.screens.main.actions.components.ActionItems
import com.ghostdev.recall.ui.screens.main.actions.components.ActionPriority
import com.ghostdev.recall.ui.screens.main.actions.components.ActionStatus
import com.ghostdev.recall.ui.screens.main.actions.components.AddNewActionDialog
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.launch

@Composable
fun ActionsScreen(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {

    ActionsContent(
        innerPadding = innerPadding,
        hazeState = hazeState,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ActionsContent(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {
    val titles = listOf("Pending", "Completed")
    val pagerState = rememberPagerState(pageCount = { titles.size })
    val coroutineScope = rememberCoroutineScope()

    // Fake dataset: remembered at screen scope so both tabs see same list
    val actions = remember { sampleActions() }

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
            // Tab Row
            SecondaryTabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = Color.Transparent,
                indicator = {
                    TabRowDefaults.SecondaryIndicator(
                        Modifier
                            .tabIndicatorOffset(selectedTabIndex = pagerState.currentPage)
                            .height(3.dp),
                        color = Color.Black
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
                                color = if (pagerState.currentPage == index) Color.Black else Color.Gray,
                                fontFamily = dmSansFontFamily(),
                                fontSize = 14.sp,
                                fontWeight = if (pagerState.currentPage == index) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        selectedContentColor = Color.Black,
                        unselectedContentColor = Color.Gray,
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Horizontal Pager - Content switches here
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                when (page) {
                    0 -> PendingContent(actions)
                    1 -> CompletedContent(actions)
                }
            }
        }
    }
}

private data class ActionItem(
    val id: Int,
    val title: String,
    val meetingTitle: String,
    val description: String,
    val date: String,
    val priority: ActionPriority,
    var status: ActionStatus
)

@Composable
private fun PendingContent(actions: MutableList<ActionItem>) {
    val pending = actions.filter { it.status != ActionStatus.COMPLETED }

    if (pending.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No pending actions",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        }
    } else {
        LazyColumn(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)) {
            items(pending.size, key = { pending[it].id }) { index ->
                ActionItems(
                    title = pending[index].title,
                    meetingTitle = pending[index].meetingTitle,
                    description = pending[index].description,
                    date = pending[index].date,
                    priority = pending[index].priority,
                    status = pending[index].status,
                    onCompleteClick = {
                        val idx = actions.indexOfFirst { it.id == pending[index].id }
                        if (idx >= 0) {
                            actions[idx] = actions[idx].copy(status = ActionStatus.COMPLETED)
                        }
                    },
                    modifier = Modifier
                )
                if (pending.lastIndex == index) {
                    Spacer(modifier = Modifier.height(120.dp))
                }
            }
        }
    }
}

@Composable
private fun CompletedContent(actions: MutableList<ActionItem>) {
    val completed = actions.filter { it.status == ActionStatus.COMPLETED }

    if (completed.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No completed actions",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        }
    } else {
        LazyColumn(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)) {
            items(completed.size, key = { completed[it].id }) { index ->
                ActionItems(
                    title = completed[index].title,
                    meetingTitle = completed[index].meetingTitle,
                    description = completed[index].description,
                    date = completed[index].date,
                    priority = completed[index].priority,
                    status = completed[index].status,
                    modifier = Modifier
                )
                if (completed.lastIndex == index) {
                    Spacer(modifier = Modifier.height(120.dp))
                }
            }
        }
    }
}

private fun sampleActions(): MutableList<ActionItem> {
    // 7 fake items: 4 pending, 3 completed
    val list = mutableStateListOf(
        ActionItem(1, "Review Q4 budget proposal and provide feedback", "Budget Planning Meeting", "Provide detailed feedback focusing on ROI projections.", "21-08-2025", ActionPriority.HIGH, ActionStatus.PENDING),
        ActionItem(2, "Prepare presentation for client meeting", "Client Strategy Session", "Slides for timeline, deliverables, budget.", "20-08-2025", ActionPriority.MEDIUM, ActionStatus.COMPLETED),
        ActionItem(3, "Update team documentation", "Team Standup", "Update docs to reflect recent workflow changes.", "19-08-2025", ActionPriority.LOW, ActionStatus.PENDING),
        ActionItem(4, "Follow up with vendor on contract renewal", "Procurement Update", "Confirm revised pricing and terms.", "18-08-2025", ActionPriority.MEDIUM, ActionStatus.PENDING),
        ActionItem(5, "Schedule Q3 retro", "Sprint Planning", "Poll team and lock in date/time.", "17-08-2025", ActionPriority.LOW, ActionStatus.COMPLETED),
        ActionItem(6, "Draft hiring plan for new roles", "Headcount Review", "Outline responsibilities and timelines.", "16-08-2025", ActionPriority.HIGH, ActionStatus.PENDING),
        ActionItem(7, "Share meeting notes with stakeholders", "Weekly Sync", "Summarize key decisions and action items.", "15-08-2025", ActionPriority.MEDIUM, ActionStatus.COMPLETED),
    )
    return list
}