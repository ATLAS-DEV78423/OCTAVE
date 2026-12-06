package com.maxrave.simpmusic.ui.detail

import com.maxrave.simpmusic.ui.media.MediaKind
import com.maxrave.simpmusic.ui.media.MediaTrack
import com.maxrave.simpmusic.ui.media.totalTimeLabel

/** One album/playlist detail page's data (design spec §7). */
data class DetailUi(
    val id: String,
    val title: String,
    val subtitle: String?,
    val artworkUrl: String?,
    val kind: MediaKind,
    val year: Int? = null,
    val owner: String? = null,
    val tracks: List<MediaTrack> = emptyList(),
    val pinned: Boolean = false,
) {
    val headerSubtitle: String? get() = subtitle ?: owner

    /** Type, year (album) or owner (playlist), track count, length, explicit. */
    val chips: List<String>
        get() =
            buildList {
                add(kind.detailLabel)
                when {
                    kind == MediaKind.ALBUM -> year?.let { add(it.toString()) }
                    else -> owner?.takeIf { it.isNotBlank() }?.let { add(it) }
                }
                if (tracks.isNotEmpty()) {
                    add(if (tracks.size == 1) "1 song" else "${tracks.size} songs")
                }
                totalTimeLabel(tracks).takeIf { it.isNotEmpty() }?.let { add(it) }
                if (tracks.any { it.explicit }) add("Explicit")
            }
}

val MediaKind.detailLabel: String
    get() =
        when (this) {
            MediaKind.ALBUM -> "Album"
            MediaKind.PLAYLIST -> "Playlist"
            MediaKind.ARTIST -> "Artist"
            MediaKind.SONG -> "Song"
            MediaKind.PODCAST -> "Podcast"
            MediaKind.EPISODE -> "Episode"
        }
