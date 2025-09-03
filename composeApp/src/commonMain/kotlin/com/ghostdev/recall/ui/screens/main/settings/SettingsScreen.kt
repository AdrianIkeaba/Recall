package com.ghostdev.recall.ui.screens.main.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource

@Composable
fun SettingsScreen(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {
    SettingsContent(innerPadding = innerPadding, hazeState = hazeState)
}

@Composable
private fun SettingsContent(
    innerPadding: PaddingValues,
    hazeState: HazeState? = null
) {
    var searchText by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(0) }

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


        }

    }
}