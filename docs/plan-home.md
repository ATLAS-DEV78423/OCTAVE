# Plan — Home page on the Octave kit (Phase 6, task 21)

Status: **done (phase complete, not wired)**. Follows `docs/octave-build-plan.md`. Scope is one phase, not the whole build.

## Verified current state (2026-12-05)

- Branch `feat/octave-ui`; `:composeApp:jvmTest` green before starting (clean baseline).
- `ui/octave/` (tokens, colour, type, shapes, theme, glass, components, dock, shell, palette,
  spotlight maths/state, search state) and `ui/spotlight/` exist and compile. **Untracked.**
- `ui/octave/OctaveShell.kt` paints Home/Library as `OctavePlaceholderPage`; Spotlight is real.
- The shell is **not yet wired into `App.kt`** — the running app still uses the older chrome.
- No device or emulator attached, so verification is unit tests + compile, not screenshots.

## This phase

Turn the Home placeholder into a real Home page driven by the existing `HomeItem` shelves.

| # | Task | Files | Verification |
|---|---|---|---|
| 1 | Pure shelf → section mapping: drop null/empty cards, pick the id, kind, subtitle and largest cover, dedupe, cap, carry the "More" browse id; greeting by hour | `ui/home/HomeSections.kt` | `HomeSectionsTest` (written first, seen failing) |
| 2 | Home page: large greeting, shelf rows of 150dp square cards with title/subtitle, loading skeletons, empty and error states, pull-to-refresh | `ui/home/OctaveHomeScreen.kt` | compile |
| 3 | Replace the Home placeholder in the shell and pass shelves + open callback through | `ui/octave/OctaveShell.kt` | compile |
| 4 | Re-run `:composeApp:jvmTest`, `:composeApp:compileKotlinJvm`, `:composeApp:compileAndroidMain` | — | all green |

## Result

- `HomeSectionsTest` (14 tests) green; full `:composeApp:jvmTest` green; JVM + Android compiles green.
- Meaningfulness proven: planting `6..12` → `7..12` failed only `greetingFollowsTheTimeOfDay`;
  dropping `distinctBy` failed only `duplicateCardsInsideAShelfAreKeptOnce`. Both reverted.
- Not verified visually: no device/emulator attached, and the shell is not wired into `App.kt`,
  so the page has never been rendered.

## Deliberately out (ponytail)

- "Continue listening" resume progress, "Made for you" mixes, avatar/greeting account menu:
  the shell has no account or resume data plumbed in yet. Home renders what the backend
  actually sends (`HomeItem` shelves) rather than inventing sections.
- Wiring the shell into `App.kt` (a separate task; it swaps the app's chrome).
- Library (task 22) and everything after it.

## Rules in force

Ponytail (smallest complete change), Super Dev Phase 5/6, TDD for the mapping logic,
full-test gate (run the suite, prove the test can fail), taste: one accent, one radius
scale, one type scale, real icons, every state present.
