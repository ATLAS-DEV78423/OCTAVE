# Handoff — Octave frontend redo

## What this is
SimpMusic's backend (Koin, Ktor, Media3, Room, the `core` submodule) with a rebuilt Android UI
called **Octave**, modelled on Apple Music. Plus one new feature: local MP3 folder playback.

## Where the design lives
- `SimpMusic/composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/octave/` — the design system.
  - `OctaveColor.kt` — semantic tokens + light/dark/AMOLED palettes.
  - `OctaveTypography.kt` — Inter + the Apple type scale.
  - `OctaveShapes.kt` — radii.
  - `OctaveTheme.kt` — standalone theme composable + artwork-accent normaliser.
  - `OctaveComponents.kt` — **the page kit**: `OctaveTopBar`, `OctaveLargeTitle`,
    `OctaveSectionTitle`, `OctaveGroup`, `OctaveDivider`, `OctaveRow`, `OctavePill`,
    `OctaveIconButton`, `OctaveButton`, `OctaveArtwork`, `OctaveEmptyState`.
  - `OctaveTab.kt`, `OctaveBottomBar.kt`, `OctaveMiniPlayer.kt`, `OctaveShell.kt`,
    `OctavePhoneChrome.kt` — chrome.
- `ui/theme/Theme.kt` — `AppTheme` now builds `OctavePalette` and provides `LocalOctaveColors`.
- `ui/theme/Typo.kt` — the `typo()` scale every existing screen calls, retuned.

## Key wiring points
- `App.kt` — phone `bottomBar` is `OctavePhoneChrome`.
- `AppNavigationGraph.kt` — registers `LocalDestination`.
- Default Now Playing style is now `APPLE_MUSIC` (set in
  `core/data/.../DataStoreManagerImpl.kt`, `NowPlayingScreen.kt`, `SettingScreen.kt`).
  **The `core` submodule is modified**, so it needs its own commit.

## How to build
```bash
cd SimpMusic
./gradlew :composeApp:compileKotlinJvm
./gradlew :composeApp:compileAndroidMain
```
`local.properties` holds `sdk.dir`.

## Page state
- **On the kit:** Home, Search, Library, Local, Radio Builder, Notifications, Mood, the five login
  screens, Settings (grouped cards + `SettingTopBar`).
- **Already bespoke Apple-style upstream (audited, token-driven):** Album, Artist, Playlist,
  Podcasts, Analytics, Wrapped, Listen Together, Now Playing (Apple Music layout is the default).

## New generation (branch `feat/octave-ui`, untracked)
A second, standalone design system now lives beside the one above:
`ui/octave/` (tokens, colour, type, shapes, theme, `OctaveGlass` in three tiers, components,
`OctaveDock`, `OctaveShell`, `ArtworkPalette`/`PaletteCache`, Spotlight maths/state, `SearchState`)
and `ui/spotlight/` (stack page). Tests live in `composeApp/src/commonTest/.../ui/`.

- **Pages built on plain UI models** (`ui/media/MediaUi.kt`: `MediaCard`, `MediaTrack`,
  `timeLabel`, `totalTimeLabel`) — backend mapping happens at wire-up.
- **Home** (`ui/home/`): shelves from `HomeItem`, 150dp rows, skeleton / empty / error / refresh.
- **Library** (`ui/library/`): filter pills, 2-column grid and track rows, A–Z / Z–A sort,
  Downloaded filter, per-filter empty states. In the shell.
- **Search** (`ui/search/`): recents, charts row, genre grid, suggestions while typing, then
  results only after submit, filter chips, top result, no-results and error states.
- **Album / playlist detail** (`ui/detail/`): parallax cover, glass top bar after 120dp,
  chips, Play / Shuffle / Pin / More, 64dp rows, equalizer on the playing row.
- **Now Playing** (`ui/player/`): palette gradient, breathing cover, scrubber + labels,
  transport, Lyrics / Queue. `LyricsSheet` (synced, seek-on-tap, auto-scroll) and `QueueSheet`
  (remove, clear).
- **Mini player** (`ui/octave/OctaveMiniPlayer.kt`) and **Settings** (`ui/settings/`) with
  working dynamic-colour / glass-quality / reduce-motion controls.
- **The shell is still not wired into `App.kt`**, so none of this renders in the app yet.
  No shared-element transitions, no window-inset handling, no dynamic palette supplied to pages.
- `docs/plan-home.md` and `docs/plan-pages.md` record the phase plans and verification.

## What is left
1. **The phone shell is wired** — `OctaveDestination` is the phone start destination, fed by
   `ui/octave/OctaveApp.kt` from `HomeViewModel`/`LibraryViewModel` with the existing mini player.
   The app name and all user-facing strings now say **Octave**. See `docs/test-report.md` for the
   exact checks and the limits.
2. **Tablet/desktop shell** — phone uses the new dock; the desktop sidebar and panels still use
   the previous chrome.
3. **Nothing has been run on a device or emulator** — the whole redesign is unverified visually.
   Playback, the local folder import, and the new chrome all need a real run.
4. **Library filters** — Songs and Artists come from the recently-added feed only; there is no
   all-songs source in `LibraryViewModel` yet.
5. **Search** — the dock opens the old Search screen; `OctaveSearchScreen` (charts/genres) still
   needs its route.

## Device run (phone)
```bash
cd SimpMusic
./gradlew :androidApp:installDebug   # phone on USB, debugging on
```
`adb` is at `/home/stanley/Android/Sdk/platform-tools/adb` (not on PATH). An APK
(`:androidApp:assembleDebug`) is only needed to sideload without a cable. Debug builds skip the
`UnofficialBuildScreen` gate (`MainActivity` calls `checkOfficialBuild` only when `!BuildConfig.DEBUG`).

## Local folder playback — now implemented

A fourth **Local** dock tab imports one folder through SAF (`ACTION_OPEN_DOCUMENT_TREE`, read
permission persisted) and recursively scans it for MP3/M4A/AAC/FLAC/OGG/Opus/WAV. Tags come from
`MediaMetadataRetriever`; embedded covers are copied to `cacheDir/local_covers/` and passed on as
`file://` URIs. The index lives in `filesDir/local_music.json`, so a restart is instant and only
new/changed files are re-tagged. Playback goes through a dedicated local queue
(`MediaPlayerHandler.playLocalQueue`): no Room insert, no YouTube related lookup, no recent-songs
write. See `docs/plan-local-music.md` and `docs/test-report.md` (not device-tested).

### Earlier notes (pre-OCTAVE shell)

## Local folder playback — what was actually missing
The UI and the queue call were in place, but a file would not have played:
1. `Media3ServiceModule` wrapped **every** source in `ResolvingDataSource`, which replaces the
   request URI with a YouTube stream URL keyed on the media id — a `content://` document became
   "Failed to resolve stream URL". `LocalFileAwareDataSourceFactory` now routes `content`, `file`,
   `asset` and `android.resource` to a plain `DefaultDataSource` (no resolver, no cache).
2. The custom `ExtractorsFactory` had no MP3 parser. Added `Mp3Extractor`, `WavExtractor`,
   `OggExtractor` (after the streaming ones, so stream sniffing is unchanged).
3. `MediaServiceHandlerImpl.getDataOfNowPlayingState` wrote the track into the songs table, which put
   a `content://` id into Recently played. Local files now publish their metadata and leave the
   library alone.

## Popups removed
Launch-time nags are gone: the in-app notification-permission dialog, the
review prompt, the kotlin-footguns star prompt, the blog promo dialog, the share-lyrics request,
the "you should log in" warning, and the promotional launch banner (`PromoBanner`).
Kept on request: the update-available dialog in `App.kt` (still raised only when the release tag is
newer, so dev/beta builds ahead of it are not asked to downgrade). Deleted
components: `PromoBanner.kt`, `ReviewDialog.kt`, `FootgunsStarDialog.kt`, `BlogPromoDialog.kt`,
`ShareSavedLyricsDialog.kt`; the `Local*` composition locals that only the banner read are gone too.
Still user-triggered, so still present: sleep-timer alert, loading dialogs, sync/delete/import
confirmations, equalizer help, vote-lyrics and share sheets.

## Known gap from the 5-tab chrome
`MixForYouDestination` and `AnalyticsDestination` are still registered, but their only entry points
were the old bottom bars. On a phone the Octave chrome has no way to reach them; they are reachable
on tablet/desktop through the rail until that shell is ported.

## Debug pass — 2026-12-13 (Phase 1 done; Phase 2 pending)

Verified on the Pixel_9a emulator (first visual run of the redesign): Home, Spotlight, Search +
results, Library, Local, Octave detail, playback, old-style Now Playing all render with real data;
0 crashes in logcat. `:composeApp:jvmTest` 204/204. See `docs/test-report.md` update.

Fixed in this pass:

- **Build after moving the workspace:** `assembleDebug` failed with absolute paths from the old
  checkout (`/home/stanley/Projects/OCTAVE/...`) baked into `.gradle` + module `build/` caches.
  Clean those (and use `--no-configuration-cache` once) after any move of this tree.
- **Spotlight Pinned** was hardcoded empty. It now lists the liked albums/playlists (`Pin` on a
  detail page is the like toggle; `SpotlightItems.toPinnedSpotlightItems`, TDD-covered).
- **Spotlight Play/Shuffle** were never wired. Cards now carry `playEndpoint`; Play/Shuffle go
  through `BaseViewModel.playFromEndpoint` with YouTube's shuffle params
  (`SpotlightItem.resolvePlayEndpoint`); cards with no endpoint (local playlists) open their page.
- **No mini-player on pushed destinations** (search results, detail, profile played invisibly).
  `OctaveMiniPlayerBar` is now shared by the shell and an `App.kt` overlay on non-shell
  destinations (phone only, hidden on the shell itself and in fullscreen).
- **Light theme was ignored** by the Octave routes (`isDark = true` hardcoded). `ArtworkPalette`
  gained light builds (`build`/`buildImmersive(isDark)`, `neutralLight`) and routes read the app
  theme via `isDarkAppTheme()`.
- **Update dialog:** the GitHub check now queries the fork (`ATLAS-DEV78423/Octave-Android`)
  instead of upstream SimpMusic, which Octave is permanently "behind" — it nagged on every launch
  and offered to replace Octave with upstream. Fork has no release yet, so no dialog until it does.
  This change is in the `core` submodule (`Ytmusic.kt`) and needs its own commit there.
- **Spotlight actions clipped behind the mini-player:** the shell reserved 64+64dp for dock +
  mini-player; the real chrome is dock 64+2×12 lift, mini bar 52+8, plus the navigation-bar inset.
- Detail track rows: duration now always has a gap before it (long titles ran into the time).

Phase 2 (same day, done): Library Songs now merge `SongRepository.getAllSongs` and Artists merge
`ArtistRepository.getFollowedArtists()` (both new `LibraryViewModel` flows) with the recently-added
feed. Search idle shows the real Charts row (Home chart playlists → playlist page; the chart parser
carries no previous-rank/movement data, so the built `OctaveChartScreen` was deleted rather than
fed invented badges) and the Genres grid (mood sections → `OctaveGenreScreen`, refactored to the
generic localised shelves the backend actually returns; song-shelf entries play via the shared
player). The Octave profile gained a gated **Listening** group: Mix for You when signed in to
YouTube, Analytics when local tracking is on — the same gates the old bottom bars used. Dead code
deleted: the Octave settings screen and the whole standalone Octave player (`ui/player/`, the app
keeps the feature-complete player with its styles/lyrics/queue/comments).

Later the same day: an **Offline** Library filter merges downloaded songs with local-folder
tracks, and its Shuffle button plays one truly shuffled mixed queue (`offlineShuffleQueue`;
downloaded tracks resolve offline from the download cache). The queue surfaces got a visual
cleanup only (`SheetSurface`, queue count, drag handles, pill labels — no ordering logic
touched). Tablet/desktop shell, shared-element transitions and swipe gestures remain deferred.
