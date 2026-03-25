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
        TrackDto(
            trackName = "\u0420\u0436\u0430\u0432\u044b\u0435 \u0442\u0440\u0443\u0431\u044b",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 175000,
        ),
        TrackDto(
            trackName = "\u041f\u043e\u0434\u044a\u0435\u0437\u0434\u043d\u044b\u0439 \u0431\u043b\u044e\u0437",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 241000,
        ),
        TrackDto(
            trackName = "\u0421\u0430\u043d\u0442\u0435\u0445\u043d\u0438\u043a",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 312000,
        ),
        TrackDto(
            trackName = "\u0425\u043e\u043b\u043e\u0434\u043d\u044b\u0439 \u043a\u0430\u0444\u0435\u043b\u044c",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 361000,
        ),
        TrackDto(
            trackName = "\u0413\u043e\u0440\u043e\u0434\u0441\u043a\u0430\u044f \u043a\u0430\u043d\u0430\u043b\u0438\u0437\u0430\u0446\u0438\u044f",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 251000,
        ),
        TrackDto(
            trackName = "\u0421\u043c\u0435\u043d\u0430 \u0437\u0430\u043a\u043e\u043d\u0447\u0435\u043d\u0430",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 181000,
        ),
        TrackDto(
            trackName = "\u0411\u0435\u0442\u043e\u043d\u043d\u044b\u0439 \u0434\u0432\u043e\u0440",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 372000,
        ),
        TrackDto(
            trackName = "\u041f\u0430\u043d\u0435\u043b\u044c\u043d\u044b\u0439 \u0440\u043e\u043c\u0430\u043d\u0441",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 249000,
        ),
        TrackDto(
            trackName = "\u041d\u043e\u0447\u043d\u043e\u0439 \u0416\u042d\u041a",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 258000,
        ),
        TrackDto(
            trackName = "\u041f\u043e\u0441\u043b\u0435\u0434\u043d\u0438\u0439 \u043f\u043e\u0434\u044a\u0435\u0437\u0434",
            artistName = "\u041a\u0430\u0437\u0451\u043d\u043d\u044b\u0439 \u0423\u043d\u0438\u0442\u0430\u0437",
            trackTimeMillis = 286000,
        ),
    )

    private fun normalize(value: String?): String {
        return value.orEmpty().trim().lowercase().replace('ё', 'е')
    }

    fun search(request: String): List<TrackDto> {
        val query = normalize(request)
        if (query.isEmpty()) return listTracks

        return listTracks.filter {
            normalize(it.trackName).contains(query) || normalize(it.artistName).contains(query)
        }
    }
}
