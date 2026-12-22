# Octave UI — Build Plan

Goal: keep SimpMusic's backend, replace the Android UI with the Octave (Apple Music-inspired) design, and add local MP3 folder playback.

## Decisions (from the design interview)
- Android first; name **Octave**.
- Apple Music-inspired, Inter, artwork-driven accent, subtle motion.
- 5-tab bottom bar: Home · Search · Library · Local · Settings.
- Docked mini-player; single Apple Music-style Now Playing.
- One imported folder for local MP3.
- Execution mode: inline; ponytail active (smallest complete change).

## Done
1. Global design tokens — Octave palette, Inter typography, shapes. ✅
2. Octave shell components — tab bar, mini-player, scaffold. ✅
3. Phone navigation — 5 tabs wired to existing destinations + mini-player. ✅
4. Local MP3 — SAF folder picker, persisted permission, recursive scan, metadata, play/shuffle. ✅
5. **App theme now renders the Octave palette** (`AppTheme` builds `OctavePalette` light/dark/AMOLED
   and maps it onto `ColorScheme`), plus `LocalOctaveColors` for the new components. ✅
6. **Type scale retuned to the Apple ramp** — 34/28/22/17/15/13 with tight tracking on titles. ✅
7. **Shared Octave component layer** — `OctaveComponents.kt`: top bar, large title, section title,
   inset group, divider, row, pill, icon button, capsule button, artwork, empty state, press spring. ✅
8. **Shared list primitives restyled** — song/playlist/artist rows (52dp art, 8/16dp rhythm,
   Apple type), section "More / Play all" → accent "See All" treatment, chips → solid capsule pills
   with accent selection and no outline. ✅
9. **Now Playing defaults to the Apple Music layout** (stored default in `core` +
   `NowPlayingScreen` + `SettingScreen` initial values). ✅
10. Verified: `:composeApp:compileKotlinJvm` and `:composeApp:compileAndroidMain` both pass. ✅
11. **Home rebuilt on the kit** — a scrolling `OctaveLargeTitle` over the artwork-tinted glow with
    the greeting as subtitle, the mood filter as an `OctavePill` strip (replacing the Spotify
    avatar/chip/create row), and a slim pinned bar that fades the inline "Home" title in once the
    large one scrolls away. Shelves keep their own cards but sit on the Octave margins. ✅
12. **Search rebuilt on the kit** — pinned large "Search" title, a quiet-fill 14dp search field,
    results filters as `OctavePill`s, suggestion rows as `OctaveRow`s, recents as one inset
    `OctaveGroup`, browse categories as Apple-style square tiles (full-bleed art, bottom scrim,
    bold white name), and empty/error states from `OctaveEmptyState`. ✅

13. **Library rebuilt on the kit** — a 46dp large "Library" bar (account + Listen Together trailing)
    and the filter row as `OctavePill`s, replacing the M3 `TopAppBar` + Spotify chips. The 8 tab
    bodies keep their own lists/grids. ✅
14. **Detail pages audited** — Album, Artist, Playlist, Podcasts, Analytics and Wrapped were already
    bespoke Apple-style (edge-to-edge artwork hero, palette-tinted page, glass buttons, pager
    cards) and inherit the new palette/type, so only their shared primitives changed. ✅
15. **Every remaining page bar moved to the kit** — Radio Builder, Notifications, Mood, and all five
    login screens now use `OctaveTopBar` / `OctaveIconButton` / `OctaveEmptyState`. ✅
16. **Local tab rebuilt on the kit** — `OctaveLargeTitle`, capsule actions, `OctaveRow` track rows
    and real empty states, replacing the hand-rolled 34sp header and ad-hoc rows. ✅

## Not done in this pass
- Tablet/desktop shell (the phone `bottomBar` is Octave; the desktop sidebar/panels are not).
- **No visual verification on a device/emulator** — nothing has been seen rendering.
- Settings already used Apple-style grouped cards upstream, so it needed no structural change.
- Tablet/desktop shell still uses the previous bars.
- No visual verification on a device/emulator — nothing has been seen rendering.
