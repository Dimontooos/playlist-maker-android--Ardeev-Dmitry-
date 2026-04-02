package com.practicum.playlistmaker.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class SearchHistoryPreferences(
    private val dataStore: DataStore<Preferences>,
    private val coroutineScope: CoroutineScope = CoroutineScope(
        CoroutineName("search-history-preferences") + SupervisorJob() + Dispatchers.IO,
    ),
) {
    fun addEntry(word: String) {
        val normalized = word.trim()
        if (normalized.isEmpty()) return

        coroutineScope.launch {
            dataStore.edit { preferences ->
                val historyString = preferences[preferencesKey].orEmpty()
                val history = parseEntries(historyString).toMutableList()

                history.removeAll { it.equals(normalized, ignoreCase = true) }
                history.add(0, normalized)

                preferences[preferencesKey] = history.take(MAX_ENTRIES).joinToString(SEPARATOR)
            }
        }
    }

    suspend fun getEntries(): List<String> {
        val preferences = dataStore.data.first()
        return parseEntries(preferences[preferencesKey].orEmpty())
    }

    fun observeEntries(): Flow<List<String>> {
        return dataStore.data.map { preferences ->
            parseEntries(preferences[preferencesKey].orEmpty())
        }
    }

    private fun parseEntries(raw: String): List<String> {
        if (raw.isBlank()) return emptyList()
        return raw
            .split(SEPARATOR)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .take(MAX_ENTRIES)
    }

    private companion object {
        const val MAX_ENTRIES = 10
        const val SEPARATOR = ","
        val preferencesKey = stringPreferencesKey("search_history")
    }
}
