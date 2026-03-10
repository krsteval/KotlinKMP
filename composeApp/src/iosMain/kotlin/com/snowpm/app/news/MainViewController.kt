package com.snowpm.app.news

import androidx.compose.ui.window.ComposeUIViewController
import com.snowpm.app.news.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}