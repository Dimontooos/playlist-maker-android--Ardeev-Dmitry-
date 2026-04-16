package com.example.myapplication

enum class PlaylistScreen(val route: String) {
    Main("main"),
    Songs("songs"),
    Playlists("playlists"),
    Favorites("favorites"),
    NewPlaylist("new_playlist"),
    PlaylistDetails("playlist_details/{playlistId}"),
    TrackDetails("track_details/{trackId}"),
    Settings("settings");

    companion object {
        fun playlistDetailsRoute(playlistId: Long): String = "playlist_details/$playlistId"
        fun trackDetailsRoute(trackId: Long): String = "track_details/$trackId"
    }
}
