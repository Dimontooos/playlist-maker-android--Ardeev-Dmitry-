package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import kotlinx.coroutines.flow.Flow

class SearchHistoryRepositoryImpl(
    private val preferences: SearchHistoryPreferences,
) : SearchHistoryRepository {

    override suspend fun getHistoryRequests(): Flow<List<String>> {
        return preferences.observeEntries()
    }

    override fun addToHistory(word: String) {
        if (word.isBlank()) return
        preferences.addEntry(word)
    }
}
