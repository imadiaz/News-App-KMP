package com.bookapp.di


import com.bookapp.data.network.NewsApiService
import com.bookapp.data.network.NewsApiServiceImpl
import com.bookapp.data.network.createHttpClient
import com.bookapp.domain.repository.NewsRepository
import com.bookapp.domain.repository.NewsRepositoryImpl
import com.bookapp.presentation.news.NewsViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule = module {
    single { createHttpClient() }
    single<CoroutineDispatcher> { Dispatchers.IO }
    single<NewsApiService> { NewsApiServiceImpl(get()) }
    single<NewsRepository> { NewsRepositoryImpl(get(), get()) }

}

val viewModelsModule = module {
    viewModel {
        NewsViewModel(get())
    }
}


object KoinInitializer {
    fun init(appDeclaration: KoinAppDeclaration = {}, ) {
        startKoin {
            appDeclaration()
            modules(appModule, viewModelsModule)
        }
    }

    fun initIOS() = init()
}