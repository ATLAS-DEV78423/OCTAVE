package com.maxrave.simpmusic.ui.local

import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.StateFlow

/**
 * Owns the imported folder and its scanned index. Android implements it with SAF and
 * MediaMetadataRetriever; Desktop returns an empty controller so the Local tab can be
 * hidden there without branching inside the screen.
 */
interface LocalMusicController {
    val library: StateFlow<LocalLibrary>
    val scanning: StateFlow<Boolean>
    val error: StateFlow<String?>

    /** Persists read access to [treeUri], then rescans that folder. */
    fun importFolder(treeUri: String)

    /** Re-reads the saved folder; unchanged files keep their cached tags. */
    fun rescan()
}

@Composable
expect fun rememberLocalMusicController(): LocalMusicController
