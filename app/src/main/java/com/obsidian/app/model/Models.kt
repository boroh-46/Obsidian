package com.obsidian.app.model

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val durationMs: Long = 0L
)

data class LyricLine(
    val timeMs: Long,
    val text: String
)

data class Playlist(
    val id: String,
    val name: String,
    val tracks: List<Track> = emptyList()
)
