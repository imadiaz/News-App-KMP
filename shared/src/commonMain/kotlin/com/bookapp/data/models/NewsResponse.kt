package com.bookapp.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    @SerialName("status")
    val status: String,

    @SerialName("totalResults")
    val totalResults: Int,

    @SerialName("results")
    val results: List<NewsArticle>,

    @SerialName("nextPage")
    val nextPage: String? = null
)


fun NewsArticle.language(): String {
    return if (language.equals("ES", true)) {
        "Español"
    } else {
        language.orEmpty()
    }
}

@Serializable
data class
NewsArticle(
    @SerialName("article_id")
    val articleId: String,

    @SerialName("title")
    val title: String,

    @SerialName("link")
    val link: String,

    @SerialName("description")
    val description: String? = null,

    @SerialName("content")
    val content: String? = null,

    @SerialName("pubDate")
    val pubDate: String,

    @SerialName("pubDateTZ")
    val pubDateTZ: String? = null,

    @SerialName("fetched_at")
    val fetchedAt: String? = null,

    @SerialName("source_id")
    val sourceId: String,

    @SerialName("source_name")
    val sourceName: String? = null,

    @SerialName("source_priority")
    val sourcePriority: Int? = null,

    @SerialName("source_url")
    val sourceUrl: String? = null,

    @SerialName("source_icon")
    val sourceIcon: String? = null,

    @SerialName("image_url")
    val imageUrl: String? = null,

    @SerialName("video_url")
    val videoUrl: String? = null,

    @SerialName("creator")
    val creator: List<String>? = null,

    @SerialName("keywords")
    val keywords: List<String>? = null,

    @SerialName("language")
    val language: String? = null,

    @SerialName("country")
    val country: List<String>? = null,

    @SerialName("category")
    val category: List<String>? = null,

    @SerialName("datatype")
    val datatype: String? = null,

    @SerialName("ai_summary")
    val aiSummary: String? = null,

   // @SerialName("ai_tag")
   // val aiTag: List<String>? = null,

   // @SerialName("ai_region")
   // val aiRegion: List<String>? = null,

  //  @SerialName("ai_org")
  //  val aiOrg: List<String>? = null,

    @SerialName("sentiment")
    val sentiment: String? = null,


    @SerialName("symbol")
    val symbol: String? = null,

    @SerialName("coin")
    val coin: String? = null,

    @SerialName("duplicate")
    val duplicate: Boolean? = null
)
