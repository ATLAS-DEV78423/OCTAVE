# Design Brief — Octave UI Redesign

Keep the SimpMusic backend; rebuild the Android UI. New brand identity: **Octave** (Apple Music-inspired).

## Decisions

| Area | Choice |
|---|---|
| Platform | Android first (desktop later) |
| Visual direction | Apple Music-inspired |
| Color | Dynamic palette extracted from artwork (Material You-style), with a brand fallback |
| Navigation | Bottom tab bar — Home · Search · Library · Local · Settings |
| Scope | Layouts + theme (keep features, re-skin and restructure key screens) |
| Local MP3 | Import one folder; app accesses it, lists tracks, plays and shuffles on demand |
| Priority screens | Home, Search, Library, Now Playing |
| Motion | Subtle & polished |
| Brand | **Octave** — new name + identity |
| Typography | Inter (or SF Pro where permissible) |
| Now Playing | Single Apple Music-style layout |
| Mini player | Docked bar above the tab bar |

## Foundations

### Typography
- **Inter** (open, Apple-adjacent). SF Pro only if licensing allows; do not bundle Apple fonts.
- Scale: Display 34/40, Title 28/34, Headline 22/28, Body 17/24, Subhead 15/20, Caption 12/16.
- Tight tracking on large titles, generous line-height on body.

### Color
- On Now Playing, extract a palette (dominant + vibrant + muted) from the artwork and drive gradients/backdrops.
- Home/Library/Search use a brand seed with dynamic tinting where artwork is present.
- Both light and dark; follow system by default.
- Blurred, large-radius artwork backdrop on Now Playing and artist/album headers.

### Shape & elevation
- Large radii: cards 20–24dp, buttons 14–16dp, sheets 28dp.
- Soft shadows; avoid harsh borders.
- Translucent "glass" tab bar and mini-player (subtle, not heavy).

### Motion
- Subtle spring transitions (damping ~0.8), 200–320ms.
- Shared-element artwork from mini-player → Now Playing.
- Fade + slide for tab switches; no flashy effects.

## Navigation & structure
- **Bottom tab bar:** Home, Search, Library, Local, Settings.
- **Docked mini-player** above the tab bar; tap to expand to Now Playing.
- **Now Playing (fullscreen):** full-bleed artwork, blurred backdrop, title/artist, scrubber, transport controls at the bottom, swipe up for lyrics/queue.
- Secondary features (Listen Together, Radio Builder, Wrapped, Analytics, Podcasts) are kept and reachable from Home/Settings/Library, redesigned to match.

## Local MP3
- Single-folder import via Android SAF (`ACTION_OPEN_DOCUMENT_TREE`) with persisted permission.
- Scan the folder for audio files, read metadata (MediaMetadataRetriever / Media3), store in the existing Room/local DB.
- Local tab: list tracks, albums, artists; play all, shuffle, add to queue.
- Re-scan on launch and on demand; handle revoked permissions gracefully.

## Implementation notes
- Reuse existing backend: Koin DI, Ktor services, Media3 ExoPlayer, Room (core submodule).
- Replace the `ui/` layer: new theme, components, screen composables; keep ViewModels/domain calls.
- Keep navigation-compile-safe routes; restructure `AppNavigationGraph` for the 5-tab shell.

## Implementation status — first pass

New, self-contained package at `SimpMusic/composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/octave/` (does not touch the existing UI, so the app keeps working):

| File | Purpose |
|---|---|
| `OctaveColor.kt` | Semantic tokens + light/dark/AMOLED palettes and `LocalOctaveColors`. |
| `OctaveTypography.kt` | Inter type scale mapped onto Material 3 slots. |
| `OctaveShapes.kt` | Apple-style radii + `OctaveArtworkShape`. |
| `OctaveTheme.kt` | `OctaveTheme` composable, `ColorScheme` mapping, artwork accent normaliser. |
| `OctaveTab.kt` | The 5 tabs (Home, Search, Library, Local, Settings) with SimpIcons. |
| `OctaveBottomBar.kt` | Translucent 5-tab bar with animated accent. |
| `OctaveMiniPlayer.kt` | Docked mini-player (artwork, title/artist, play/pause, next, progress). |
| `OctaveShell.kt` | Scaffold that pins mini-player + tab bar and exposes content padding. |

Inter fonts (`inter_regular/medium/semibold/bold.ttf`) were added to `composeResources/font/`.

Next: wire `OctaveShell` into `App.kt`, add the Local tab/route, and move the screens onto `OctaveTheme`.

## Open questions
- Logo / wordmark for Octave (pending).
- ~~Default theme~~ → follow system.
- Desktop is out of scope for v1 (Android first).

## Apple design references available
Global skills installed: `apple-hig-foundations`, `apple-hig-components`, `apple-hig-patterns`, `apple-hig-platforms`, `apple-hig-technologies`, `apple-design`, `design-with-apple-hig`, `hig-*` (typography, color, dark-mode, motion, tab-bars, lists, text-fields, …), `ios-design-guidelines`, `ios-screens`, `mobile-ios-design`, `swiftui-ui-patterns`, `swiftui-liquid-glass`.
