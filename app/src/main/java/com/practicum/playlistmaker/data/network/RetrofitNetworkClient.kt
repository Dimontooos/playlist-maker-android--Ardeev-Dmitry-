package com.practicum.playlistmaker.data.network

import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.data.dto.TracksSearchResponse
import com.practicum.playlistmaker.domain.api.NetworkClient

class RetrofitNetworkClient(
    private val api: ITunesSearchApi,
) : NetworkClient {

    override fun doRequest(dto: Any): TracksSearchResponse {
        if (dto !is TracksSearchRequest) {
            return TracksSearchResponse().apply { resultCode = 400 }
        }

        return try {
            val response = api.search(dto.expression).execute()
            if (response.isSuccessful) {
                response.body()?.apply { resultCode = 200 } ?: TracksSearchResponse().apply { resultCode = 500 }
            } else {
                TracksSearchResponse().apply { resultCode = response.code() }
            }
        } catch (_: Throwable) {
            TracksSearchResponse().apply { resultCode = -1 }
        }
    }
}
