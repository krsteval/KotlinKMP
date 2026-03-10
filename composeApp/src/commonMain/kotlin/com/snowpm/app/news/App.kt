package com.snowpm.app.news

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.snowpm.app.news.theme.NewsAppTheme
import com.snowpm.app.news.ui.MainScreen
import com.snowpm.app.news.ui.setting.SettingViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun App() {
    val settingViewModel = koinViewModel<SettingViewModel>()
    val currentTheme by settingViewModel.currentTheme.collectAsState()
    NewsAppTheme(currentTheme) {
        MainScreen(settingViewModel)
    }
}