package com.ghostdev.recall

import androidx.compose.ui.window.ComposeUIViewController
import com.ghostdev.recall.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }