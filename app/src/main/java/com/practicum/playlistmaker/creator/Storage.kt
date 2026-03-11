package com.practicum.playlistmaker.creator

import com.practicum.playlistmaker.data.dto.TrackDto

class Storage {
    private val listTracks = listOf(
        TrackDto(
            trackName = "\u0412\u043b\u0430\u0434\u0438\u0432\u043e\u0441\u0442\u043e\u043a 2000",
            artistName = "\u041c\u0443\u043c\u0438\u0439 \u0422\u0440\u043e\u043b\u043b\u044c",
            trackTimeMillis = 158000,
        ),
        TrackDto(
            trackName = "\u0413\u0440\u0443\u043f\u043f\u0430 \u043a\u0440\u043e\u0432\u0438",
            artistName = "\u041a\u0438\u043d\u043e",
            trackTimeMillis = 283000,
        ),
        TrackDto(
            trackName = "\u041d\u0435 \u0441\u043c\u043e\u0442\u0440\u0438 \u043d\u0430\u0437\u0430\u0434",
            artistName = "\u0410\u0440\u0438\u044f",
            trackTimeMillis = 312000,
        ),
        TrackDto(
            trackName = "\u0417\u0432\u0435\u0437\u0434\u0430 \u043f\u043e \u0438\u043c\u0435\u043d\u0438 \u0421\u043e\u043b\u043d\u0446\u0435",
            artistName = "\u041a\u0438\u043d\u043e",
            trackTimeMillis = 225000,
        ),
        TrackDto(
            trackName = "\u041b\u043e\u043d\u0434\u043e\u043d",
            artistName = "\u0410\u043a\u0432\u0430\u0440\u0438\u0443\u043c",
            trackTimeMillis = 272000,
        ),
        TrackDto(
            trackName = "\u041d\u0430 \u0437\u0430\u0440\u0435",
            artistName = "\u0410\u043b\u044c\u044f\u043d\u0441",
            trackTimeMillis = 230000,
        ),
        TrackDto(
            trackName = "\u041f\u0435\u0440\u0435\u043c\u0435\u043d",
            artistName = "\u041a\u0438\u043d\u043e",
            trackTimeMillis = 296000,
        ),
        TrackDto(
            trackName = "\u0420\u043e\u0437\u043e\u0432\u044b\u0439 \u0444\u043b\u0430\u043c\u0438\u043d\u0433\u043e",
            artistName = "\u0421\u043f\u043b\u0438\u043d",
            trackTimeMillis = 195000,
        ),
        TrackDto(
            trackName = "\u0422\u0430\u043d\u0446\u0435\u0432\u0430\u0442\u044c",
            artistName = "\u041c\u0435\u043b\u044c\u043d\u0438\u0446\u0430",
            trackTimeMillis = 222000,
        ),
        TrackDto(
            trackName = "\u0427\u0451\u0440\u043d\u044b\u0439 \u0431\u0443\u043c\u0435\u0440",
            artistName = "\u0421\u0435\u0440\u0435\u0433\u0430",
            trackTimeMillis = 241000,
        ),
    )

    fun search(request: String): List<TrackDto> {
        return listTracks.filter {
            it.trackName.lowercase().contains(request.lowercase())
        }
    }
}
