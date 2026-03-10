package com.snowpm.app.news.di

import com.snowpm.app.news.data.repository.LocalNewsRepository
import com.snowpm.app.news.data.repository.OnlineNewsRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::LocalNewsRepository)
    singleOf(::OnlineNewsRepository)
}