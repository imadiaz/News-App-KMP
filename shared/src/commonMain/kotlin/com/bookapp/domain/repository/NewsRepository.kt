package com.bookapp.domain.repository

import com.bookapp.data.models.NewsResponse
import com.bookapp.data.network.NetworkResult
import com.bookapp.data.network.NewsApiService
import com.bookapp.data.network.NewsApiServiceImpl
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

interface NewsRepository {
    suspend fun getLatestNews(): NewsResponse
}


class NewsRepositoryImpl(
    private val apiService: NewsApiService,
    private val dispatcher: CoroutineDispatcher
): NewsRepository {

    override suspend fun getLatestNews(): NewsResponse = withContext(dispatcher) {
        return@withContext when(val response = apiService.getLatestNews()) {
            is NetworkResult.Failure -> {
                print("Error result ${response.errorMessage}")
                throw Exception(response.errorMessage)
            }
            is NetworkResult.Success -> {
                response.data
            }
        }
    }
}