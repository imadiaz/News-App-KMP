package com.bookapp.presentation.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.bookapp.data.models.NewsArticle
import com.bookapp.data.models.NewsResponse
import com.bookapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class NewsViewModel (
    private val newsRepository: NewsRepository
): GRViewModel<NewsViewModel.UiState, NewsViewModel.Action>(UiState()) {

    sealed interface Action
    data class UiState(val isLoading: Boolean = false, val news: List<NewsArticle> = emptyList())

    override fun processImpl(action: Action) {

    }

    init {
        handleGetLatestNews()
    }

    private fun handleGetLatestNews() {
        setState { copy(isLoading = true) }
        viewModelScope.launch {
            kotlin.runCatching {
                newsRepository.getLatestNews()
            }.onSuccess {
                Logger.e("test sucess ${it}")
                setState { copy(isLoading = false, news = it.results) }
            }.onFailure {
                Logger.e("test error ${it}")
                setState { copy(isLoading = false) }
            }
        }
    }
}


abstract class GRViewModel<STATE: Any, ACTION: Any>(
    initState: STATE
): ViewModel() {

    private val uiState = MutableStateFlow(initState)

    fun getStateFlow(): StateFlow<STATE> = uiState.asStateFlow()
    fun getStateValue() = getStateFlow().value


    protected abstract fun processImpl(action: ACTION)

    fun process(action: ACTION) {
        processImpl(action)
    }

    fun setState(updater: STATE.() -> STATE) {
        uiState.update { currentValue ->
            updater.invoke(currentValue).also {
                print("New state $updater")
            }
        }
    }
}