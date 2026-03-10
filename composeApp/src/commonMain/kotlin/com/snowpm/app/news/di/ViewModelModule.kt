package com.snowpm.app.news.di

import com.snowpm.app.news.ui.article_detail.ArticleDetailViewModel
import com.snowpm.app.news.ui.bookmark.BookmarkViewModel
import com.snowpm.app.news.ui.headline.HeadlineViewModel
import com.snowpm.app.news.ui.search.SearchViewModel
import com.snowpm.app.news.ui.setting.SettingViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewmodelModule = module {
    viewModelOf(::HeadlineViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::BookmarkViewModel)
    viewModelOf(::ArticleDetailViewModel)
    viewModelOf(::SettingViewModel)
}