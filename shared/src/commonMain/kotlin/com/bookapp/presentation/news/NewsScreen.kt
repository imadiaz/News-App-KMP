package com.bookapp.presentation.news

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bookapp.presentation.components.NewsArticleCard
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NewsScreen(
    newsViewModel: NewsViewModel = koinViewModel()
) {
    val uiState by newsViewModel.getStateFlow().collectAsStateWithLifecycle()
    Column {
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn {
                items(uiState.news, key = { it.articleId }) {
                    NewsArticleCard(
                        article = it,
                        onBookmarkClick = {

                        },
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}