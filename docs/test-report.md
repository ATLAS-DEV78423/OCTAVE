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
