# Octave — Full Build Plan (Apple Music UI + Spotlight)

Status: **planning**. No UI code exists in the working tree yet — the previous
`composeApp`/`androidApp`/`desktopApp`/`vivoAndroidApp` modules were removed and are
recoverable from `git HEAD`. The backend modules under `core/` are intact and compile.

Sources of truth, in order:
1. `docs/Music App UI Plan Liquid Glass + Spotlight.md` — the design/behaviour spec.
2. `SimpMusic/stack.md` — the stack to rebuild on.
3. `DESIGN.md` / `pages.md` / `docs/handoff.md` — brand, feature inventory, prior notes.
4. This file — how and in what order to build and test it.

Working rules for the whole build:
- **Ponytail (full):** the smallest complete change per task. No speculative
  abstractions, no unused options, no "for later". Deferred work is named, not stubbed.
- **Super Dev (Full lane):** confirm design → plan → execute → verify on a device →
  report honestly. No code is "done" because it compiles.
- **TDD + Full-Test:** every piece of real logic starts as a failing test; the release
  gate is the full-test checklist, not a green compile.
- **Taste skills:** an App Read and three dials are committed below; one signature move
  per screen; no AI-default indigo/card-stack/template screens.
- **Compose UI libraries:** use the exact libraries already in `gradle/libs.versions.toml`
  (Compose Multiplatform, Material 3, KMPalette, Material Kolor, Coil 3, Haze, kyant0
  backdrop/shapes, Navigation Compose, Koin, Media3). No new dependency unless a task
  proves the standard library/existing library cannot do the job.

> Note: no standalone `writing-plans` skill is installed on this machine. The task
> breakdown below follows Super Dev's plan format (small tasks, exact files, one
> verification step each).

---

## 1. Current state (verified)

- `SimpMusic/settings.gradle.kts` includes only backend modules; frontend modules are
  gone from the build.
- `git status` shows the frontend files as deleted (not committed); `git show HEAD:...`
  still has the old UI, ViewModels, `androidApp` services and `desktopApp` shell.
- `SimpMusic/stack.md` documents the old frontend stack.
- Backend: `:common`, `:domain`, `:data`, `:ktorExt`, `:spotify`, `:lyricsService`,
  `:autoEqService`, `:aiService`, `:media3`, `:media3-ui`, `:media-jvm-ui`,
  `:cast`/`:cast-empty`, `:lastfm`/`:lastfm-empty`, `:crashlytics`/`:crashlytics-empty`,
  `:discord`, `:listenTogether`, `:loginSync`, `:kizzy`.
- Known pre-existing issues (not caused by the rebuild): offline `atomicfu` cache miss;
  `:ktorExt` iOS simulator expect/actual mismatch. Android/JVM builds are the gate.

---

## 2. Decisions (conflicts resolved)

| Decision | Choice | Why |
|---|---|---|
| Design spec | Follow `Music App UI Plan Liquid Glass + Spotlight.md` | Newest, most detailed, user-named. |
| Navigation | Dock = **Home · Spotlight · Library** + separate Search circle; Settings behind the Home avatar | Spec §4. Supersedes the older 5-tab `DESIGN.md`. |
| Local files | Local becomes a **Library filter/section** and lists downloaded songs + local playlists. Arbitrary “import an MP3 folder” does **not** exist in the backend and is out of scope unless requested | Keeps the 3-tab + Search dock; only real, existing data is shown. |
| Platform | Android first; keep `:composeApp` KMP so desktop/iOS can follow | Spec §1, `stack.md`. |
| Theme | Dark first, light later; dynamic palette from artwork | Spec §1. |
| Font | Inter (one family), system fallback | Open licence, already selected in `DESIGN.md`; closest practical Apple-adjacent face. |
| Glass | `kyant0 backdrop` + `shapes` for liquid glass, Haze for blur fallback, flat tier below API 31 | `stack.md`; spec §3. |
| Colour | KMPalette swatches → Material Kolor dark scheme | `stack.md`; spec §2.1. |
| Build variants | Keep full/FOSS gating (`isFullBuild`) | `stack.md`. |
| Existing non-UI code | Port ViewModels, DI, expect/actual helpers from `git HEAD`; rewrite the visual layer | Ponytail: do not rewrite working logic. |
| Pinned feed | Needs a small **new** local store (DataStore or Room) — no pin API exists today | Verified in §15. |

---

## 3. App Read, dials, and anti-slop commitments (taste)

**APP READ:** premium consumer music player for one-handed phone use; calm,
content-first, Apple-Music language built with Compose (not a web page in an app).
Platforms: Android first-class, desktop later. Posture: unified-brand content with a
custom glass chrome.

**Dials:** `DESIGN_EXPRESSION 8` · `MOTION_INTENSITY 7` · `VISUAL_DENSITY 4`.
Rationale: the glass dock, custom transitions and Spotlight are the product; content
stays quiet.

**Signature element:** the Spotlight 3D card stack with its continuous palette blend.
Only one bold move per screen: Spotlight owns the stack, Now Playing owns the animated
mesh gradient, every other screen stays restrained.

**Anti-slop rules for this build**
- No indigo/violet default. Accent comes from artwork, fallback is a neutral brand seed.
- Cards are not the only grouping tool: use inset groups, hairlines and whitespace.
- One accent per surface; one radius scale; one type scale.
- Real icons from `SimpIcons`, never emoji or hand-drawn one-offs.
- Every data screen has loading / empty / error / offline states.
- Touch targets ≥ 48dp; text contrast ≥ 4.5:1; reduced-motion honoured.

**Durable design artifact:** after Phase 1, write the committed tokens and dials into
`SimpMusic/MOBILE-DESIGN.md` (or `docs/design-system.md`) so later sessions do not drift.

---

## 4. Scope

### In scope (this plan)
- Recreate the KMP shared module and Android app shell.
- Octave design system: tokens, type, shapes, motion, dynamic color, glass in 3 tiers.
- Dock + Search morph + mini player + Now Playing.
- Spotlight stack (For You / New Releases / Pinned) with gestures and states.
- Home, Search (idle/charts/genres/results), Library, album/playlist detail.
- Lyrics and Queue sheets, Profile/Settings.
- Feature-parity re-homing of the existing 27 screens (podcasts, analytics, wrapped,
  listen together, login, radio, etc.) onto the Octave kit.
- Unit tests for all pure logic; Compose/UI tests where the toolchain allows; device
  smoke test; accessibility and performance pass.

### Deliberately out (ponytail)
- Desktop and vivo shells (recover `:desktopApp`/`:vivoAndroidApp` later from `git HEAD`).
- Light theme (dark-first; light is a follow-up).
- Tier-A shader refraction on unsupported devices (Tier B/C fallback instead).
- iOS targets (still commented out).
- New backend features (charts/genres/history endpoints may already exist — verify).

### Deferred, with a reason
- `:vivoAndroidApp` — only needed for vivo distribution, mirrors `:androidApp`.
- Three Spotlight feeds can ship as: New Releases + Pinned in Phase 3, For You added in
  Phase 8 once history/recommendation data is confirmed. The UI contract is defined now.

---

## 5. Target architecture

```mermaid
flowchart TD
  Shell[androidApp shell<br/>MainActivity, Application, services] --> Nav[OctaveNavGraph]
  Nav --> Dock[Glass Dock + Search Morph]
  Dock --> Home[Home]
  Dock --> Spotlight[Spotlight stack]
  Dock --> Library[Library]
  Dock --> Search[Search]
  Home --> Mini[Glass Mini Player]
  Spotlight --> Mini
  Library --> Mini
  Search --> Mini
  Mini --> NowPlaying[Now Playing]
  NowPlaying --> Lyrics[Lyrics sheet]
  NowPlaying --> Queue[Queue sheet]
  Home --> Detail[Album / Playlist detail]
  Spotlight --> Detail
  Search --> Detail
  Detail --> NowPlaying
  Palette[KMPalette + Material Kolor<br/>ArtworkPalette + cache] --> Theme[OctaveTheme]
  Theme --> Dock
  Theme --> Mini
  Theme --> Home
  Theme --> Spotlight
  Theme --> NowPlaying
  Backend[core: domain/data/services/media3] --> ViewModels
  ViewModels --> Home
  ViewModels --> Spotlight
  ViewModels --> NowPlaying
```

Direction: `androidApp` → `:composeApp` → `core/*`. Never the reverse.

**State flow:** backend repositories/usecases → ViewModels (`StateFlow<UiState>`) →
screens. Palette is derived from the artwork URL / current track and cached; it is a UI
concern and never written back to the backend.

**Navigation:** `navigation-compose` routes for Home, Spotlight, Library, Search, Detail
(type + id), Now Playing, Settings, and the legacy feature routes. The dock is custom
chrome, not Material `NavigationBar`. Now Playing is a full-screen destination with a
shared-element transition from the mini player.

---

## 6. Module and file map

### Modules to recreate
| Module | Purpose |
|---|---|
| `:composeApp` | KMP library (android + jvm) — all shared UI, ViewModels, navigation, theme. |
| `:androidApp` | Android application shell — Application, MainActivity, services, widgets, manifest. |
| `:vivoAndroidApp` / `:desktopApp` | Deferred; recover from `git HEAD` when needed. |

`settings.gradle.kts` adds `:composeApp` and `:androidApp` back (plus project dirs if
non-standard). `composeApp/build.gradle.kts` mirrors the recovered file, minus anything
only the deferred shells needed.

### Octave design system (new)
```
composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/octave/
  OctaveTokens.kt        // spacing, radii, motion, glass constants
  OctaveColor.kt         // semantic colours, light/dark/AMOLED
  OctaveTypography.kt    // Inter ramp: 34/28/22/17/15/13
  OctaveShapes.kt        // card 28, pill, sheet 32, thumb 8–12
  OctaveTheme.kt         // OctaveTheme, LocalOctaveColors, ColorScheme mapping
  OctaveGlass.kt         // GlassSurface, 3 tiers, rim, shadow, press scale
  OctaveComponents.kt    // TopBar, LargeTitle, SectionTitle, Row, Pill, IconButton,
                         // Button, Artwork, EmptyState, Divider, Group
  OctaveDock.kt          // 3 tabs + search circle, lens indicator, collapse
  OctaveSearchMorph.kt   // dock ↔ search field morph
  OctaveMiniPlayer.kt    // pill, marquee, progress, swipe, expand
  OctaveShell.kt         // scaffold: content padding above mini player + dock
```

### Palette
```
ui/palette/ArtworkPalette.kt   // seed selection + contrast enforcement + scheme build
ui/palette/PaletteCache.kt     // LRU ~100, keyed by cover URL
ui/palette/PaletteProvider.kt  // debounce, prefetch next 3, drag blend
```

### Screens
```
ui/spotlight/SpotlightScreen.kt  SpotlightStack.kt  SpotlightCard.kt  SpotlightState.kt
ui/home/HomeScreen.kt
ui/search/SearchScreen.kt  ChartsScreen.kt  GenreScreen.kt
ui/library/LibraryScreen.kt
ui/detail/AlbumDetailScreen.kt  PlaylistDetailScreen.kt  TrackRow.kt
ui/player/NowPlayingScreen.kt  LyricsSheet.kt  QueueSheet.kt
ui/settings/ProfileSettingsScreen.kt
ui/navigation/OctaveNavGraph.kt  Destinations.kt
```

### Reused/ported
- `ui/component/*`, `ui/icon/*`, `viewModel/*`, `di/ViewModelModule.kt`,
  `expect/*`, `extension/*`, `pagination/*`, platform entry points — recover from
  `git HEAD`, delete the promo/review/blog dialogs the handoff lists as removed, and
  re-skin the rest on the Octave kit.

---

## 7. Design system contract

### 7.1 Dynamic colour pipeline
1. Coil loads artwork; analyse a ~128px copy.
2. KMPalette returns swatches; pick by population + chroma (vibrant → dark vibrant →
   muted).
3. Reject low-chroma / near-white / near-black seeds; fall back to the neutral brand
   seed. Grayscale covers must never wash out the UI.
4. Material Kolor builds the dark scheme:
   - background gradient: seed tone 8–14 + second swatch;
   - glass tint: tone 30–40 at 14–22% alpha;
   - accent: tone 70–80;
   - text: near-white / 70% secondary.
5. Composite text over the real background + tint; if contrast < 4.5:1 raise the scrim
   (max 0.45), then shift text lightness.
6. LRU cache ~100; precompute the next 3 Spotlight cards off the main thread.
7. 500ms background crossfade, 300ms accent/glass; blend two schemes by drag progress.
8. 250ms debounce when skipping tracks.

### 7.2 Glass tiers
| Tier | Contains | When |
|---|---|---|
| A | blur + saturation + lens refraction (runtime shader, API 33+) | capable devices |
| B | blur + saturation + tint + rim | mid-range / API 31+ |
| C | flat tint ~85% + rim + shadow | API < 31, battery saver, Reduce transparency |

Tier chosen at launch from API + a short frame-time probe; downgrade live if frames
drop. Settings exposes Auto / High / Balanced / Reduced.

One glass surface = backdrop capture → blur 16–24dp (sheets 32–40dp) → saturation
1.3–1.6× → edge refraction (12–16dp) → tint → 1dp specular rim → soft tinted shadow.
Never more than two glass layers; dock and mini player share one capture.

### 7.3 Motion tokens
Press 100–120ms · Quick 200ms · Standard 300ms · Emphasized 450–500ms · snappy
(damping .75/stiffness 500) · smooth (.85/300) · bouncy (.65/400) · ease-out
(.05,.7,.1,1) · ease-in (.3,0,.8,.15). All transforms on graphics layers; never animate
blur radius per frame.

---

## 8. Screen build notes (details live in the spec)

- **Spotlight:** segmented glass control; stack centred in the space above the mini
  player + dock; 4 composed cards; scale `1 - .07i`, offset `-16dp*i`, alpha `1 - .22i`,
  tilt `4°*i`, scrim `.15i`; front card 78% width; swipe threshold p > .3 or 900dp/s;
  counter pill; end card; long-press popover; first-run hint.
- **Home:** greeting + glass avatar; Continue listening snap carousel; Made for you;
  Recently played; Because you listened to; top albums/artists; neutral dark + faint
  tint; 40ms stagger; skeletons; pull-to-refresh.
- **Search:** idle large title, recents, charts row, 2-col genre grid; typing shows
  suggestions only; submit shows results with filter chips; save query on submit.
- **Library:** large title + glass create/sort; filter pills (Playlists, Albums,
  Artists, Songs, Downloaded, **Local**); pinned shortcuts; grid/list; alphabet scroller.
- **Detail:** transparent → glass top bar over first 120dp; 280dp parallax hero;
  palette gradient; Play/Shuffle/Pin/Download/More; 64dp rows; equalizer on playing row;
  swipe to queue/like; playlist reorder.
- **Now Playing:** animated mesh gradient; drag handle + source; large cover (0.88↔1.0);
  4→12dp scrubber; 72dp glass play/pause with icon morph; swipe cover for track change;
  swipe down to mini player; Lyrics/Queue glass sheets at ~60%→full.
- **Settings:** grouped list from the avatar: Appearance (dynamic colour, glass quality,
  reduce motion), Playback, Storage, Account, About.

---

## 9. Test strategy (TDD + full-test)

### Pyramid
| Layer | What | Tooling |
|---|---|---|
| Static | compile, lint, unused code | Gradle `compile*`, `lint` |
| Unit (bulk) | palette seed/contrast/cache, stack geometry, gesture threshold, tier resolver, time/format, search state, queue math, debounce | `kotlin.test` in `commonTest`, run by `:composeApp:jvmTest` |
| Integration | ViewModel + fake repository (Spotlight feeds, search submit, queue) | `commonTest` with fakes |
| UI/component | glass components render/respond, dock/mini player states, Spotlight semantics | Compose UI test (`androidTest`) where the toolchain supports it |
| E2E/manual | install, open five tabs, play, swipe stack, expand player | `adb` script + screenshots on a device/emulator |
| Accessibility | contrast, touch targets, TalkBack actions for the stack, font scaling | manual + Compose semantics checks |
| Performance | steady frame time, glass tier downgrade, 4-card composition | frame-time probe + device profiling |
| Security | dependency scan, no secrets | `osv-scanner`/Gradle dependency check as available |

Tests describe **intended behaviour** from the spec, never the current code. A failing
test is a finding; never weaken it to pass. Every bug fix gets a regression test.

### Required tests before "done"
- `ArtworkPaletteTest`: white/black/grayscale/low-contrast/vivid seeds → valid scheme;
  contrast always ≥ 4.5:1.
- `PaletteCacheTest`: LRU eviction, hit/miss, prefetch does not duplicate.
- `SpotlightStackMathTest`: scale/offset/alpha/tilt/scrim for i = 0..3; threshold and
  commit/cancel for drag p and velocity.
- `GlassTierResolverTest`: API/battery/Reduce-transparency → A/B/C; live downgrade.
- `SpotlightStateTest`: segment switch resets to card 0; end-of-stack; empty/error.
- `SearchStateTest`: no results before submit; submit appends recent; filter switch.
- `QueueStateTest` / `DurationFormatTest`: shuffle/next/prev, time formatting.

### Prove the tests are meaningful
- Run the suite; record pass/fail/skip.
- Plant a deliberate bug in palette contrast and stack threshold; confirm tests fail.
- Run the suite twice (and a random order where supported) to catch flakiness.
- Independent review of the tests against the spec.

### Full-test release gate
Build from clean checkout → install → smoke the main path → accessibility basics →
no debug leftovers/TODOs → dependency scan clean → honest GO / GO-with-risks / NO-GO
report in `docs/test-report.md`.

---

## 10. Phased task plan

Each task names files and one verification. Tasks marked **[indep]** can run in
parallel; everything else is sequential. Write the test first for tasks marked **[TDD]**.

### Phase 0 — Scaffold (verify the stack works end to end)
1. Recreate `:composeApp` + `:androidApp` from `git HEAD`; add them to
   `settings.gradle.kts`; strip deferred-shell-only config.
   Verify: `./gradlew :composeApp:compileKotlinJvm`.
2. Port the app shell (`MainActivity`, `Application`, services, manifest, DI) and the
   non-visual ViewModels/expect helpers; delete promo/review/blog dialogs.
   Verify: `./gradlew :androidApp:assembleDebug`.
3. Add `OctaveTheme` skeleton + a single "Hello" screen in `App.kt`.
   Verify: install and see it launch: `./gradlew :androidApp:installDebug`.

### Phase 1 — Foundations (tokens + dynamic colour)
4. **[TDD]** `OctaveTokens.kt` + `OctaveShapes.kt` + `OctaveTypography.kt`.
   Verify: unit test asserts the scale/radii constants and `jvmTest` passes.
5. **[TDD]** `ArtworkPalette.kt` + `PaletteCache.kt` — seed selection, contrast guard,
   scheme build, LRU. Verify: `:composeApp:jvmTest --tests "*ArtworkPaletteTest"`.
6. `OctaveTheme.kt` + `MOBILE-DESIGN.md`; wire theme into `App.kt`.
   Verify: compile + a 30-cover sample screen manually checked on device.
7. **[TDD]** `GlassTierResolver.kt` + settings toggle state.
   Verify: `GlassTierResolverTest`.

### Phase 2 — Glass components
8. `OctaveGlass.kt` — one surface, 3 tiers, rim/shadow/press. **[indep]**
   Verify: preview screen renders all tiers; compile.
9. `OctaveComponents.kt` — top bar, large title, section title, row, pill, icon button,
   capsule button, artwork, empty state, divider, group. **[indep]**
   Verify: a component gallery screen; screenshots reviewed.
10. `OctaveDock.kt` + `OctaveSearchMorph.kt` + `OctaveShell.kt`. **[indep]**
    Verify: dock tabs switch, search morph opens/closes, content padding correct.

### Phase 3 — Spotlight (signature; do not build the rest first)
11. **[TDD]** `SpotlightStackMath.kt` + `SpotlightState.kt`.
    Verify: `SpotlightStackMathTest`, `SpotlightStateTest`.
12. `SpotlightCard.kt` + `SpotlightStack.kt` with 4-card recycling and palette blend.
    Verify: fake 20 items; drag/commit/cancel/end cards on device.
13. `SpotlightScreen.kt` — segmented control, info block, chips, Play/Shuffle/More,
    loading/error/empty, first-run hint. Verify: fake data run + screenshots.
14. Wire a fake feed so the page is reachable from the dock.
    Verify: swipe through 20 cards, colour blends, no jank.

### Phase 4 — Detail + shared element
15. `OctaveNavGraph.kt` + routes for detail (album/playlist).
    Verify: navigation tests/compile + manual back stack.
16. `AlbumDetailScreen.kt` / `PlaylistDetailScreen.kt` / `TrackRow.kt`, glass top bar,
    parallax hero, chips, actions, equalizer.
    Verify: open from Spotlight, play/shuffle, rows render.
17. Shared-element card→detail and mini→Now Playing transitions.
    Verify: 450ms expand, back returns.

### Phase 5 — Now Playing + mini player expansion
18. `OctaveMiniPlayer.kt` — artwork, marquee, play/pause, next, progress, swipe.
    Verify: expand/collapse, track change tint.
19. `NowPlayingScreen.kt` — gradient, cover scale, scrubber, transport, volume,
    swipe-down dismiss. Verify: play/pause/seek/next on device.
20. `LyricsSheet.kt` + `QueueSheet.kt` — synced lyrics, seek, auto-scroll; reorder/remove.
    Verify: sheets drag to 60%/full; lyric sync.

### Phase 6 — Home + Library
21. `HomeScreen.kt` — carousel, mixes, recently played, recommendations, top albums.
    Verify: real backend data, loading/empty/error, pull-to-refresh.
22. `LibraryScreen.kt` — filters (Playlists, Albums, Artists, Songs, Downloaded, Local playlists), grid/list, sort, alphabet.
    Verify: each filter; downloaded songs and local playlists play. (No arbitrary MP3-folder scan exists — do not build one here.)

### Phase 7 — Search
23. **[TDD]** `SearchState.kt` — idle/typing/submitted, recents, filters.
    Verify: `SearchStateTest`.
24. `SearchScreen.kt` + `ChartsScreen.kt` + `GenreScreen.kt`.
    Verify: charts/genres open, results only after submit, filter crossfade.

### Phase 8 — Feed completion + Settings
25. **For You** feed — compose from `getMixedForYou()` playlists + Home shelves / listening history; fallback to New Releases when empty. **Pinned** — add a small local pinned store and Pin actions on detail pages.
    Verify: signed-in and signed-out runs; pinned items survive restart.
26. `ProfileSettingsScreen.kt` — Appearance (dynamic colour, glass quality, reduce
    motion), Playback, Storage, Account, About.
    Verify: toggles actually change behaviour (tier, motion, palette).

### Phase 9 — Feature parity + polish
27. Re-home the remaining screens (podcasts, analytics, wrapped, listen together, radio,
    login, local playlist, browse, more albums, credits) on the Octave kit.
    Verify: each route opens and its primary action works.
28. Accessibility pass: 4.5:1 text, 48dp targets, TalkBack actions for the stack,
    reduced motion, font scaling. Verify: manual checklist + semantics tests.
29. Performance pass: 4-card composition, downsampled images, palette prefetch, frame
    monitor auto-downgrade, no per-frame blur. Verify: device profile, steady frames.

### Phase 10 — Full-test + release gate
30. Run the complete suite; record baseline; prove tests catch planted bugs.
    Verify: `./gradlew :composeApp:jvmTest` + UI tests + device smoke.
31. Build clean, install, run the main path, dependency scan, remove leftovers.
    Verify: `assembleDebug`/`assembleRelease`, smoke script.
32. Write `docs/test-report.md` with GO / GO-with-risks / NO-GO and honest limits.

---

## 11. Execution mode

Recommendation: **B — sub-agent-driven, sequential**, one fresh sub-agent per task with
a spec+quality review after each. The phases are dependent (tokens → glass → Spotlight →
detail → player), and the visual work needs controlled iteration. Parallel (A) only for
the clearly independent Phase 2 components (8, 9, 10) if desired. Inline (C) is a
fallback for a single developer session.

Before any code: create a branch (`feat/octave-ui`), record the clean baseline
(`:composeApp:jvmTest` after scaffold), and never touch `core/` unless a task proves it
necessary.

---

## 12. Risks and open questions

| Risk / question | Impact | Mitigation / action |
|---|---|---|
| `kyant0 backdrop` API not verified | Glass may need rework | Task 8 starts with a small spike; fall back to Haze Tier B. |
| Shared-element support in CMP 1.13 | Transitions may be limited | Verify early (task 17); otherwise use animated overlay + scale/fade. |
| Spotlight feed data (For You / charts / genres) | Sections may be empty | Verify backend endpoints before Phase 3; ship New Releases + Pinned first, fall back as spec says. |
| Tier A shader performance | Jank on mid-range | Tiers from day one; frame probe; auto-downgrade. |
| All dp/ms values are starting points | Feel may be off | Tune on a real device; keep them in `OctaveTokens`. |
| Full scope is large | Long build | Phase order makes a usable app after Phase 6; later phases complete parity. |
| “Local MP3 folder import” does not exist | Scope creep if assumed | Verified §15: only downloaded songs + local playlists exist. Local filter shows those; arbitrary folder import is a new feature. |
| `core` submodule changes | Two-repo commits | Avoid unless needed; the new UI should read backend APIs as-is. |

Open questions to confirm before Phase 3:
1. **Pinned** is the only feed with no backend support — confirm adding a small local store is acceptable.
2. Confirm the spec's 3-tab + Search circle replaces the old 5-tab shell (Settings then lives
   behind the Home avatar).

---

## 15. Backend verification (searched 2026-12-04)

Checked `SimpMusic/core/domain` and `SimpMusic/core/data`; no UI assumptions.

| Spotlight need | Verdict | Evidence |
|---|---|---|
| **New Releases** | **Ready** | `HomeRepository.getNewRelease(newReleaseString, musicVideoString)`; impl `HomeRepositoryImpl.getNewRelease` → `YouTube.newRelease()` → `parseNewRelease`. |
| **For You** | **Partial — build from existing pieces** | `PlaylistRepository.getMixedForYou()` → `YouTube.getMixedForYou()` parsed into `PlaylistsResult`; `HomeRepository.getHomeData(...)` returns `HomeItem` shelves; `TasteRepository.tasteProfile` + `Taste` hold listening-taste data. There is no single “For You feed” endpoint, so compose the segment and fall back to New Releases. |
| **Pinned** | **Not implemented** | No pin/pinned repository, entity or DataStore key exists in `core`. Needs a small new local store (DataStore or Room) + Pin action. |
| **Charts** | **Ready** | `HomeRepository.getChartData(countryCode)` (`FEmusic_charts`), `PlaylistRepository.getChartPlaylist()`, models under `data/model/home/chart/`. |
| **Genres / Moods** | **Ready** | `HomeRepository.getMoodAndGenresData()`, `getMoodData(params)`, `getGenreData(params)`, `getMoodCategoryArtwork(params)`; caches in `DataStoreManager`. |
| **Search history** | **Ready** | `SearchRepository.getSearchHistory()`, `insertSearchHistory()`, `deleteSearchHistory()`. |
| **Local music** | **Partial — downloaded/local playlists only** | `SongRepository.getDownloadedSongs()`, `getDownloadingSongs()`; `LocalPlaylistRepository` (local playlists, not a folder scanner). Playback already accepts `content://` local files: `LocalFileAwareDataSourceFactory` in `core/media/media3/.../Media3ServiceModule.kt`. No `ACTION_OPEN_DOCUMENT_TREE` / folder-scan code exists in the backend or the old app shell. |
| **Home feed** | **Ready** | `HomeRepository.getHomeData` / `getHomeDataContinue`; `HomeDataCombine`, `HomeResponse`. |

**Consequences for the plan**
- Phase 3 can ship **New Releases + Pinned** on real data immediately; **For You** composes
  `getMixedForYou` + Home shelves and falls back to New Releases.
- **Pinned** is the one new backend-adjacent piece: a tiny local store and Pin actions.
- **Local** in the Library filter means *downloaded songs + local playlists*, not “import an MP3
  folder”. Do not design an SAF scan in v1.
- Charts and genres are fully backed; the Search idle page can be built without new endpoints.

---

## 13. Definition of done

- App launches on a device; the five main surfaces (Home, Spotlight, Search, Library,
  Now Playing) work with real backend data.
- Spotlight swipes at 60fps, palette blends continuously, end card and empty/error states
  work.
- Glass renders in all three tiers; settings switch them; Reduce motion is honoured.
- Contrast ≥ 4.5:1 on the 30-cover palette sample; touch targets ≥ 48dp.
- Unit tests pass; UI/device smoke passes; no debug leftovers, TODOs, dead files, or
  unused deps.
- `docs/test-report.md` gives an honest verdict and lists what was not tested.
- `stack.md` and the design docs still match the built code.

---

## 14. Commands (once the modules are recreated)

```bash
cd SimpMusic
./gradlew :composeApp:jvmTest                 # unit/integration logic
./gradlew :composeApp:compileKotlinJvm        # JVM compile
./gradlew :composeApp:compileAndroidMain      # Android compile
./gradlew :androidApp:assembleDebug           # APK
./gradlew :androidApp:installDebug            # device/emulator
adb shell am start -n com.maxrave.simpmusic.dev/com.maxrave.simpmusic.MainActivity
adb exec-out screencap -p > /tmp/octave.png   # visual check
```

(Local `adb`: `/home/stanley/Android/Sdk/platform-tools/adb`.)
