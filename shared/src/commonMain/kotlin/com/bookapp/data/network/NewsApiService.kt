package com.bookapp.data.network

import com.bookapp.data.models.NewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import com.bookapp.BuildKonfig

private val API_KEY = BuildKonfig.NEWS_API_KEY
//https://newsdata.io/api/1
private val BASE_URL = BuildKonfig.NEWS_BASE_URL

interface NewsApiService {
    suspend fun getLatestNews(): NetworkResult<NewsResponse>
}

class NewsApiServiceImpl (private val httpClient: HttpClient): NewsApiService {

    override suspend fun getLatestNews(): NetworkResult<NewsResponse> {
        return httpClient.safeRequest {
            get("${BASE_URL}/latest") {
                url {
                    parameters.append("apikey", API_KEY)
                    parameters.append("country","MX")
                }
            }
        }
    }
}