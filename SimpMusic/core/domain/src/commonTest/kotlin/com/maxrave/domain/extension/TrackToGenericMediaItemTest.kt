package com.maxrave.domain.extension

import com.maxrave.common.MERGING_DATA_TYPE
import com.maxrave.domain.data.model.browse.album.Track
import com.maxrave.domain.data.model.searchResult.songs.Thumbnail
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TrackToGenericMediaItemTest {
    @Test
    fun aLocalFileIsASongWithItsOwnUriAndNoFabricatedThumbnail() {
        val item = track(videoId = "content://media/external/audio/media/42", category = "LOCAL", thumbnails = null).toGenericMediaItem()

        assertEquals(MERGING_DATA_TYPE.SONG, item.metadata.description)
        assertEquals("content://media/external/audio/media/42", item.uri)
        assertNull(item.metadata.artworkUri)
    }

    @Test
    fun aLocalFileKeepsItsCoverArtwork() {
        val item =
            track(
                videoId = "content://media/external/audio/media/42",
                category = "LOCAL",
                thumbnails = listOf(Thumbnail(height = 0, width = 0, url = "file:///covers/a.jpg")),
            ).toGenericMediaItem()

        assertEquals(MERGING_DATA_TYPE.SONG, item.metadata.description)
        assertEquals("file:///covers/a.jpg", item.metadata.artworkUri)
    }

    @Test
    fun aStreamedVideoWithoutThumbnailsStillGetsTheYtThumbnailFallback() {
        val item = track(videoId = "dQw4w9WgXcQ", category = null, thumbnails = null).toGenericMediaItem()

        assertEquals(MERGING_DATA_TYPE.VIDEO, item.metadata.description)
        assertEquals("http://i.ytimg.com/vi/dQw4w9WgXcQ/maxresdefault.jpg", item.metadata.artworkUri)
    }

    private fun track(
        videoId: String,
        category: String?,
        thumbnails: List<Thumbnail>?,
    ) = Track(
        album = null,
        artists = null,
        duration = null,
        durationSeconds = null,
        isAvailable = true,
        isExplicit = false,
        likeStatus = null,
        thumbnails = thumbnails,
        title = "T",
        videoId = videoId,
        videoType = null,
        category = category,
        feedbackTokens = null,
        resultType = null,
    )
}
