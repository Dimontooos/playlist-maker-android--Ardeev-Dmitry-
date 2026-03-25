package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.creator.Creator
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.api.TracksRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class SearchViewModel(
    private val tracksRepository: TracksRepository,
    private val searchHistoryRepository: SearchHistoryRepository = Creator.getSearchHistoryRepository(),
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    private val _historyList = MutableStateFlow<List<String>>(emptyList())
    private var lastFailedQuery: String? = null

    val searchScreenState = _searchScreenState.asStateFlow()
    val historyList = _historyList.asStateFlow()

    init {
        viewModelScope.launch {
            searchHistoryRepository.getHistoryRequests().collect { history ->
                _historyList.value = history
            }
        }

        viewModelScope.launch {
            _searchQuery
                .debounce(1000)
                .distinctUntilChanged()
                .collect { query ->
                    val normalizedQuery = normalizeQuery(query)
                    if (normalizedQuery.isNotEmpty()) {
                        performSearch(normalizedQuery)
                    } else {
                        _searchScreenState.update { SearchState.Initial }
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    fun search(whatSearch: String) {
        val normalizedQuery = normalizeQuery(whatSearch)
        if (normalizedQuery.isEmpty()) return
        performSearch(normalizedQuery)
    }

    private fun performSearch(request: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _searchScreenState.update { SearchState.Searching }
                searchHistoryRepository.addToHistory(request)
                val list = tracksRepository.searchTracks(expression = request)
                lastFailedQuery = null
                _searchScreenState.update { SearchState.Success(list = list) }
            } catch (e: IOException) {
                lastFailedQuery = request
                _searchScreenState.update { SearchState.Fail(e.message.toString()) }
            }
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _searchScreenState.update { SearchState.Initial }
    }

    fun clear() {
        clearSearch()
    }

    fun retryLastRequest() {
        val query = lastFailedQuery ?: return
        performSearch(query)
    }

    private fun normalizeQuery(query: String): String {
        return query
            .trim()
            .replace("\\s+".toRegex(), " ")
    }

    companion object {
        fun getViewModelFactory(
            tracksRepository: TracksRepository = Creator.getTracksRepository(),
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return SearchViewModel(tracksRepository) as T
                }
            }
    }
}
