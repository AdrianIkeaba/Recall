package com.ghostdev.recall

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ghostdev.recall.nav.AppNavHost
import com.ghostdev.recall.ui.theme.dmSansTypography
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme(
        typography = dmSansTypography(),
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
        ) { padding ->
            AppNavHost(padding)
        }
    }
}