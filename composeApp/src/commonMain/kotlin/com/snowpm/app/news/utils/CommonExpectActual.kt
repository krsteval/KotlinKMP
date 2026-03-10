package com.snowpm.app.news.utils

import androidx.compose.runtime.Composable
import androidx.room.RoomDatabase
import com.snowpm.app.news.data.database.NewsDatabase

expect fun shareLink(url: String)

expect fun randomUUIDStr(): String

expect fun getType(): Type

@Composable
expect fun getScreenSize(): Size

expect fun getDatabaseBuilder(): RoomDatabase.Builder<NewsDatabase>