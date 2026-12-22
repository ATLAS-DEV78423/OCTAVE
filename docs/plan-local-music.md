# Plan — local MP3 / audio playback (Android)

Status: **implemented.** Verification and limits are in `docs/test-report.md`.

## Decisions (from the user)

| Question | Answer |
|---|---|
| Where files come from | One folder chosen with the SAF tree picker; read permission persisted; recursive scan |
| Where it lives in the UI | A fourth **Local** tab in the Octave dock (Home · Spotlight · Library · Local + search) |
| Formats | Common audio: MP3, M4A/AAC, FLAC, OGG/Opus, WAV |
| Platforms | Android only; Desktop hides the tab and the importer is a no-op |

## What already works

- Media3 already routes `content:`, `file:`, `asset:` and `android.resource:` URIs to a plain
  `DefaultDataSource` (`LocalFileAwareDataSourceFactory`) instead of the YouTube stream resolver.
- The extractor factory already includes `Mp3Extractor`, `WavExtractor`, `OggExtractor`, plus
  MP4/FLAC, so these files decode.
- `MediaServiceHandlerImpl.getDataOfNowPlayingState` already has a local branch that publishes
  metadata instead of looking a song up on YouTube.

## What is missing (the work)

1. **Discovery** — no folder picker, no scan, no persistence, no metadata/artwork extraction.
2. **A local queue** — `loadMediaItem(SongEntity)` inserts the track into Room and asks YouTube
   for related tracks. Local files must bypass both.
3. **UI** — no Local tab, no list, no play/shuffle, no import state.
4. **Artwork handoff** — the local branch currently nulls `thumbnails`, so Now Playing would show
   no cover even when the file embeds one.

## Architecture

```
SAF tree picker ──► AndroidLocalMusicController (androidMain)
                     ├─ takePersistableUriPermission
                     ├─ DocumentFile recursive scan (IO dispatcher)
                     ├─ MediaMetadataRetriever per file (title/artist/album/duration/track/art)
                     ├─ embedded art ──► cacheDir/local_covers/<hash>.jpg  (file:// URI)
                     └─ LocalLibrary ──► filesDir/local_music.json (kotlinx.serialization)
                                             │
LocalMusicState (common) ◄───────────────────┘
        │
LocalMusicScreen ──► play(index) / shuffle ──► SharedViewModel.playLocalTracks
                                                     │
                                          BaseViewModel ──► MediaPlayerHandler.playLocalQueue
                                                     │
                                     MediaServiceHandlerImpl (Android)
                                       setQueueData(LOCAL) + player items, no Room insert,
                                       no getRelated, no YouTube lookup
```

### Data model (commonMain, serializable)

`LocalTrack`: `uri`, `title`, `artist`, `album`, `durationSeconds`, `trackNumber`, `artworkUri`,
`mimeType`, `sizeBytes`, `modifiedAt`.
`LocalLibrary`: `folderUri`, `folderName`, `tracks`.

Pure, testable functions:
- `mergeScanned(previous, scanned)` — reuse tags for files whose `uri + size + modifiedAt` are
  unchanged, drop files that disappeared, keep the new art URI.
- `sortedForPlayback(tracks)` — album, then track number, then title.
- `LocalTrack.toMediaTrack()` and `LocalTrack.toQueueTrack()` — the UI row and the Media3 queue
  item (`videoId = uri`, artwork in `thumbnails`).

### Persistence and rescan

- JSON index in `filesDir/local_music.json`; loaded at startup so the tab is instant.
- Auto-rescan on open/launch when the folder URI still has permission: unchanged files keep their
  cached metadata (no re-tagging), new files are tagged, removed files disappear.
- Revoked permission clears the folder and shows "Folder access was lost — choose it again".

## Files

| File | Purpose |
|---|---|
| `ui/local/LocalMusicUi.kt` (new, common) | Serializable models, merge/sort/mapping, duration labels |
| `ui/local/LocalMusicScreen.kt` (new, common) | Large title, import/rescan/play/shuffle, rows, empty/loading/error |
| `ui/local/LocalMusicController.kt` (new, common) | `LocalMusicController` interface + `rememberLocalMusicController()` expect |
| `ui/local/LocalMusicController.android.kt` (new, android) | SAF persist, DocumentFile scan, MediaMetadataRetriever, art cache, JSON |
| `ui/local/LocalMusicController.jvm.kt` (new, jvm) | No-op controller (tab hidden on Desktop) |
| `expect/ui/FilePicker.kt` + actuals | `folderPickerResult` (OpenDocumentTree on Android) |
| `ui/octave/OctaveTab`/`OctaveDock`/`OctaveShell` | Add the Local tab + page |
| `ui/octave/OctaveApp.kt` | Feed the controller, play/shuffle callbacks |
| `viewModel/base/BaseViewModel.kt` (core) | `playLocalTracks(tracks, startIndex)` |
| `mediaservice/handler/MediaPlayerHandler.kt` (core) | `playLocalQueue(...)` default no-op |
| `MediaServiceHandlerImpl.kt` (core, Android) | Queue build without Room/network; keep artwork; skip recent-save for local |
| `commonTest/.../ui/local/LocalMusicUiTest.kt` | Merge, sort, mapping, queue-track tests |

## Order (each step verified)

1. **TDD models** — `LocalMusicUi.kt` + tests first (merge/sort/mapping), run `jvmTest`.
2. **Controller contract** — expect/actual interface, JVM no-op; compile.
3. **Android importer** — picker actual, persist, scan, retriever, art cache, JSON.
4. **Playback** — handler method + BaseViewModel + local branch artwork/skip-recent; compile.
5. **UI + wiring** — Local screen, dock tab, shell, OctaveApp callbacks.
6. **Verify** — `jvmTest`, `compileKotlinJvm`, `compileAndroidMain`, `assembleDebug`; update docs.
   No device is attached, so the run is compile/test only and will be reported as such.

## Rules

- Ponytail: no database, no new dependency, no settings screen; the JSON index is the smallest
  thing that keeps metadata.
- Read-only over the user's files; nothing is written back to the chosen folder.
- Local plays never touch Room, YouTube, related-track lookup, or the recent-songs store.
- Every state the tab can be in (no folder, scanning, empty folder, lost permission, error, list)
  is drawn, not left blank.
