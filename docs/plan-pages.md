# Plan — the remaining Octave pages

Status: **pages built and wired for phones**. Follows `docs/octave-build-plan.md` and `docs/plan-home.md`.
The shell is now the phone start destination (`OctaveDestination` → `ui/octave/OctaveApp.kt`)
and the app is rebranded to Octave; see `docs/test-report.md`.

## Order and files

| # | Page | Pure logic (TDD) | Screen |
|---|---|---|---|
| 1 | Shared models | `ui/media/MediaUi.kt` — `MediaCard`, `MediaTrack`, `timeLabel`, `totalTimeLabel` | — |
| 2 | Library | `ui/library/LibrarySections.kt` — filter, alphabetise | `ui/library/OctaveLibraryScreen.kt` |
| 3 | Search | `ui/search/SearchResults.kt` — filter groups, top result | `ui/search/OctaveSearchScreen.kt` |
| 4 | Album / playlist detail | `ui/detail/DetailItems.kt` — chips, totals | `ui/detail/OctaveDetailScreen.kt` |
| 5 | Now Playing | `ui/player/NowPlayingUi.kt` — progress, labels, active lyric | `ui/player/OctaveNowPlayingScreen.kt`, `LyricsSheet.kt`, `QueueSheet.kt` |
| 6 | Mini player | — | `ui/octave/OctaveMiniPlayer.kt` |
| 7 | Profile / Settings | — | `ui/settings/OctaveSettingsScreen.kt` |
| 8 | Shell | — | `ui/octave/OctaveShell.kt`: Library placeholder → real page |

## Rules

- Pages take plain UI models (`MediaCard` / `MediaTrack`), not backend entities; mapping happens
  when the shell is wired. This keeps them buildable while the old app stays untouched.
- Ponytail: one card size, one type scale, real `SimpIcons`, every data page has loading / empty /
  error states. No speculative options.
- Deferred and named, not stubbed: shared-element transitions, swipe-to-queue/like, drag reorder,
  dynamic-colour plumbing into the pages (they inherit `OctaveTheme`), charts/genre destination
  pages behind Search.

## Verification

`:composeApp:jvmTest` — 172 tests, 0 failures, 0 skipped (43 of them new this phase).
`:composeApp:compileKotlinJvm` and `:composeApp:compileAndroidMain` both pass.

Meaningfulness check: four bugs planted in the new logic (hour label, Downloaded filter,
active lyric boundary, top-result order). Five tests failed, one per intended behaviour plus the
total-length test that reuses the label. All reverted, suite green again.

No device is attached and nothing is wired into `App.kt`, so **no page has been rendered**.

## Deferred, with a reason

- Shared-element transitions, swipe-to-queue/like, playlist drag reorder, mini-player
  swipe/expand — they need the shell wired to a live player, not a standalone screen.
- Charts and genre destination pages (§8.1) — Search shows the chart row and genre grid;
  tapping them needs the routing task.
- Playback / Storage / Account sub-screens — Settings links to them but their content is the
  existing app's settings, not rebuilt here.
- Dynamic-colour plumbing and window insets — the pages read `OctaveTheme`; the app has to
  supply the palette and the insets at wire-up.
