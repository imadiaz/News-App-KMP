package com.bookapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import com.bookapp.presentation.news.NewsScreen
import com.bookapp.presentation.theme.NewsAppTheme

@Composable
@Preview
fun App() {
    NewsAppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text("News app")
                    }
                )
            }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                NewsScreen()
            }
        }
    }
}
