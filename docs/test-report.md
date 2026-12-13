# Test report — Octave wiring, rebrand, local playback

Date: 2026-12-05

## What changed

- **Wiring.** Phones now start on the Octave shell (`OctaveDestination`) instead of the old
  five-tab home. `OctaveApp` feeds it real data: Home shelves and New Releases from
  `HomeViewModel`, Library from `LibraryViewModel` (`LibraryMapping.kt`), and the app's one
  `MiniPlayer` + `SharedViewModel` playback. The dock's search field opens the existing Search
  screen; the Home header opens Settings; cards open the existing album/playlist/artist routes.
- **Brand.** App name, notification channel, all 30 locale string files, store title and
  description, and the user-facing Kotlin strings now say **Octave**. Package ids, class names,
  URLs and the upstream attribution are untouched.

## Checks run

| Check | Result |
|---|---|
| `./gradlew :composeApp:jvmTest` | **190 tests, 0 failures, 0 skipped** |
| `./gradlew :composeApp:compileKotlinJvm` | pass |
| `./gradlew :composeApp:compileAndroidMain` | pass |
| `./gradlew :androidApp:assembleDebug` | pass (APK built) |
| `adb devices` | **no device/emulator attached** |

`LibraryMappingTest` covers playlist de-duplication across sources, albums staying out of the
playlist filter, and song fields surviving the mapping. `LocalMusicUiTest` covers the local
index merge (cached tags/art reused, changed files re-tagged, removed files dropped), playback
order (album → track → title, untagged albums last), and the row/queue mapping (URI as media id,
artwork, fallback artist).

## Not verified

- **Nothing was rendered.** No device or emulator is attached, so the dock, mini player,
  Spotlight stack, palette and the phone start flow have not been seen running.
- Playback from a library row is wired (`SharedViewModel.loadMediaItem`), but only the compile
  and unit tests cover it — not a real play.
- Spotlight's Play/Shuffle buttons stay hidden (`onPlay`/`onShuffle` are null); tapping a card
  opens its detail page instead.
- Library "Songs" and "Artists" are built from the recently-added feed only; there is no
  all-songs source in `LibraryViewModel` yet, so those filters fill in with history.
- The dock's search submits into the old Search screen (the new `OctaveSearchScreen` is not
  routed from the dock yet).
- No tablet/desktop change: those still use the rail and panels.
- **Local playback is not device-tested.** The SAF picker, folder walk, tag/cover extraction and
  the local queue compile and the pure parts are unit-tested, but no device was attached, so no
  folder was actually scanned and no file was actually played.
- The local queue is intentionally not saved for restart; a content:// id in the recent-songs
  store would point at a file that may have moved.

## Update — 2026-12-13 (debug pass, Phase 1)

The workspace had moved (`~/Projects/OCTAVE` → USB `STANLEY/OCTAVE`), which poisoned the Gradle
caches with absolute paths from the old location: `:androidApp:assembleDebug` failed in
`:androidApp:mergeLibDexDebug`, then in the stale `executionHistory.bin`. Deleting the project
`.gradle/` and every module `build/` and rebuilding with `--no-configuration-cache` fixed it —
no app code was wrong. Clean those caches after any future move of this tree.

| Check | Result |
|---|---|
| `./gradlew :composeApp:jvmTest` | **204 tests, 0 failures, 0 skipped** (191 baseline + 13 new: pinned mapping, play-endpoint resolution, light palette) |
| `./gradlew :domain:jvmTest --tests '*TrackToGenericMediaItemTest*'` | pass (the untracked test now in the tree) |
| `./gradlew :composeApp:compileAndroidMain` | pass |
| `./gradlew :androidApp:assembleDebug` | pass (after cache clean) |
| Emulator (Pixel_9a, x86_64 debug APK) | **run this time** — see below |

Emulator flows verified with screenshots and logcat (0 `FATAL EXCEPTION`):

- Launch lands on Spotlight; **no upstream update dialog** (check repointed to the fork repo,
  which 404s until it publishes a release).
- Spotlight **Play** starts the front card (Tamil Hits → first track, media session PLAYING);
  Play/Shuffle sit clear of the mini-player after the bottom-space fix.
- Detail **Pin** (like) → Spotlight **Pinned** segment now shows the pinned playlist
  (previously hardcoded empty).
- **Mini-player overlay** appears on detail and search-results pages while playing.
- **Light theme**: Settings → Theme → Light recolours the Octave shell (Home verified light
  with readable text; palette contrast covered by unit tests).
- Detail rows: duration no longer touches long titles.

Not verified: real phone hardware (emulator only); tablet/desktop shells (unchanged);
local-folder import/playback on device (Local tab empty-state seen; no folder scanned);
playback correctness beyond media-session state + audible-emulator smoke; Phase 2 items
(all-songs Library source, Search charts/genres wiring, Mix/Analytics phone entry points).

## Update — 2026-12-13, Phase 2 (verified on the user's phone)

Phase 2 added: Library Songs/Artists merged from `getAllSongs`/`getFollowedArtists` (new
`LibraryViewModel` flows, Koin `ArtistRepository` injected); Search idle Charts row and Genres
grid fed from the Home chart and mood data, genre page wired to `OctaveGenreScreen` (generic
shelves); gated Mix-for-You/Analytics rows on the Octave profile; dead Octave settings and
standalone player screens deleted (chart screen deleted too — no previous-rank data exists).

| Check | Result |
|---|---|
| `./gradlew :composeApp:jvmTest` | **202 tests, 0 failures** (Phase 1's 204 − 11 in the deleted dead screens' tests + 9 new: library merge, chart/genre cards, genre sections, profile gates) |
| `./gradlew :androidApp:assembleDebug` | pass |
| User's phone (CPH2219, fresh `.dev` install — old `.dev` build uninstalled with permission; the release app untouched) | Search idle shows Charts + Genres with real data; genre page loads hero + shelves; chart tap opens the ranked playlist; Library Songs lists the played song, Artists shows its (correct) empty state; profile renders gated groups correctly when signed out; 0 crashes |

Not verified on device: the Analytics profile row appearing (needs local tracking toggled on in
Settings — gate logic is unit-tested); Mix-for-You row (needs a YouTube sign-in); tapping a
genre song card to play it; local-folder import on hardware.

## Update — 2026-12-13, Offline tab + queue cleanup

Library gained an **Offline** filter merging downloaded songs with local-folder tracks
(`LibraryData.offline`); its Shuffle button plays one truly shuffled mixed queue
(`offlineShuffleQueue`, downloaded tracks resolve offline from the download cache, local tracks
play as files; queue named "Offline" via a new `playLocalQueue` name parameter). Queue cleanup
(visual only, no ordering/tap logic touched): `QueueBottomSheet` now uses `SheetSurface`, shows
the queue count, both queue lists show drag handles, and the Apple Music queue pills gained
content descriptions.

| Check | Result |
|---|---|
| `./gradlew :composeApp:jvmTest` | **207 tests, 0 failures** (+3 offline-shuffle, +2 offline-merge) |
| `./gradlew :composeApp:compileAndroidMain` | pass |

Verified on the user's phone (CPH2219) in a follow-up pass: seeded local files
(`Music/OctaveTest/`, incl. three generated WAVs) scanned into the Local tab (1,462 tracks);
two songs downloaded in-app (DB `downloadState=3` for both Dilruba versions); Library →
**Offline** renders the merged list with the Shuffle pill; tapping Shuffle started a truly
random mixed queue (media session PLAYING, first track a random local file, queue named
"Offline"); the Apple Music queue shows the new drag handles. 0 app crashes (the one
`FATAL EXCEPTION` in logcat was inside the `uiautomator dump` tool's own process). The Classic queue
sheet's `SheetSurface` rendering was not separately screenshot-verified (default player style
is Apple Music; the flat fallback is the previous card unchanged).

## Update — 2026-12-13, search pill keyboard gap fix

Reported on-device: tapping the dock search button made the search pill jump too high,
leaving a large gap above the keyboard. Root cause was the default `adjustPan` soft-input
mode panning the whole window while Compose also padded by the IME inset (double lift;
drawn content sat ~550px above its layout bounds, confirmed by OCR vs accessibility bounds
on the phone). Fixed with `android:windowSoftInputMode="adjustResize"` on `MainActivity`,
plus canonical inset handling in `OctaveShell` (static status/cutout padding on the root;
`windowInsetsPadding(ime ∪ navigationBars)` on the dock column instead of manual
`getBottom()` math). Verified on the phone: morph field now sits directly above the keyboard
(OCR positions match layout bounds), collapsed dock unchanged, 0 app crashes, 207/207 tests.
