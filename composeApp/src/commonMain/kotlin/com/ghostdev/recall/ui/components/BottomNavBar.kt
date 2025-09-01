package com.ghostdev.recall.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInputScale
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import recall.composeapp.generated.resources.*

@Composable
@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalHazeApi::class,
    ExperimentalFoundationApi::class,
)
fun BottomNavBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    hazeState: HazeState,
    modifier: Modifier = Modifier,
    items: List<NavItem> = listOf(
        NavItem("Home", painterResource(Res.drawable.home_selected), painterResource(Res.drawable.home_unselected)),
        NavItem("Actions", painterResource(Res.drawable.actions_selected), painterResource(Res.drawable.actions_unselected)),
        NavItem("Settings", painterResource(Res.drawable.settings_selected), painterResource(Res.drawable.settings_unselected))
    )
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 60.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Nav pill
        Box(
            modifier = Modifier
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(50.dp),
                    clip = true,
                    spotColor = Color.Gray.copy(alpha = 0.55f),
                )
                .wrapContentWidth()
                .clip(RoundedCornerShape(50.dp))
                .background(Color.White.copy(alpha = 0.2f))
                .hazeEffect(hazeState) { inputScale = HazeInputScale.Auto }
                .border(
                    width = 1.dp,
                    color = Color.White,
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(vertical = 4.dp, horizontal = 6.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->
                    NavBarItem(
                        item = item,
                        isSelected = selectedTab == index,
                        onClick = { onTabSelected(index) }
                    )
                }
            }
        }

        Spacer(Modifier.width(24.dp))

        // Record button
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color.Black)
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.15f),
                    shape = CircleShape
                )
                .clickable { onTabSelected(items.size) },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(Res.drawable.record_icon),
                contentDescription = "Record",
                modifier = Modifier.size(28.dp),
                tint = Color.White.copy(alpha = 0.95f)
            )
        }
    }
}


@Composable
private fun NavBarItem(
    item: NavItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .noRippleClickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = if (isSelected) item.selectedIcon else item.unselectedIcon,
            contentDescription = item.label,
            modifier = Modifier.size(28.dp),
            tint = if (isSelected) Color.Black else Color(0xFF9E9E9E)
        )
    }
}

data class NavItem(
    val label: String,
    val selectedIcon: Painter,
    val unselectedIcon: Painter
)

@Preview
@Composable
private fun BottomNavBarPreview() {
    val hazeState = dev.chrisbanes.haze.rememberHazeState(blurEnabled = true)
    BottomNavBar(
        selectedTab = 0,
        onTabSelected = {},
        hazeState = hazeState
    )
}
