package com.maxrave.simpmusic.ui.detail

import com.maxrave.simpmusic.ui.media.MediaKind
import com.maxrave.simpmusic.ui.media.MediaTrack
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DetailItemsTest {
    private fun track(id: String, seconds: Int? = 225, explicit: Boolean = false) =
        MediaTrack(id = id, title = id, durationSeconds = seconds, explicit = explicit)

    private fun album(tracks: List<MediaTrack> = listOf(track("a"), track("b")), year: Int? = 1997) =
        DetailUi(
            id = "album-1",
            title = "OK Computer",
            subtitle = "Radiohead",
            artworkUrl = null,
            kind = MediaKind.ALBUM,
            year = year,
            tracks = tracks,
        )

    @Test
    fun anAlbumChipsAreTypeYearCountAndLength() {
        assertEquals(listOf("Album", "1997", "2 songs", "7:30"), album().chips)
    }

    @Test
    fun aPlaylistShowsItsOwnerInsteadOfAYear() {
        val playlist =
            DetailUi(
                id = "p",
                title = "Late nights",
                subtitle = null,
                artworkUrl = null,
                kind = MediaKind.PLAYLIST,
                owner = "Stanley",
                tracks = listOf(track("a")),
            )
        assertEquals(listOf("Playlist", "Stanley", "1 song", "3:45"), playlist.chips)
    }

    @Test
    fun explicitTracksAddAnExplicitChip() {
        val detail = album(tracks = listOf(track("a"), track("b", explicit = true)))
        assertTrue(detail.chips.contains("Explicit"))
    }

    @Test
    fun unknownDurationsLeaveOutTheLengthAndEmptyTrackListsAreNotCounted() {
        val detail = album(tracks = emptyList(), year = null)
        assertEquals(listOf("Album"), detail.chips)
        val unknown = album(tracks = listOf(track("a", seconds = null)))
        assertEquals(listOf("Album", "1997", "1 song"), unknown.chips)
    }

    @Test
    fun kindLabelsReadNaturally() {
        assertEquals("Album", MediaKind.ALBUM.detailLabel)
        assertEquals("Playlist", MediaKind.PLAYLIST.detailLabel)
        assertEquals("Podcast", MediaKind.PODCAST.detailLabel)
    }

    @Test
    fun theHeaderSubtitleFallsBackToTheOwner() {
        val detail =
            DetailUi(
                id = "p",
                title = "Late nights",
                subtitle = null,
                artworkUrl = null,
                kind = MediaKind.PLAYLIST,
                owner = "Stanley",
            )
        assertEquals("Stanley", detail.headerSubtitle)
    }
}
