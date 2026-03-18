package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import kotlinx.coroutines.flow.Flow

class SearchHistoryRepositoryImpl(
    private val database: DatabaseMock,
) : SearchHistoryRepository {

    override suspend fun getHistoryRequests(): Flow<List<String>> {
        return database.getHistoryRequests()
    }

    override fun addToHistory(word: String) {
        if (word.isBlank()) return
        database.addToHistory(word = word)
    }
}
