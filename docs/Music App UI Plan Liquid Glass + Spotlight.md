# Music App UI Plan: Liquid Glass + Spotlight

A full Apple Music-style app with a liquid glass dock, a dynamic color system driven by cover art, and a signature vertical-stack page called Spotlight. Written so an AI agent can build it phase by phase.

## 1. Decisions and assumptions

**Decided by you**

- A full music app with all the normal pages: Home, Library, Search, album and playlist pages, Now Playing.
- The whole color scheme is dynamic and follows the cover art of the current item.
- Bottom dock: Home, Spotlight, Library, plus a separate circular Search button. A mini player floats above it.
- Spotlight replaces the old New tab. It is a vertical swipe-down stack of about 20 albums and playlists with a 3D depth effect. No big date headline; the stack sits a little higher, centered in the freed space. Tapping a card opens its track list with Play and Shuffle.
- Charts and genres live on the Search page. Search results appear only after the user searches.

**Assumed by me (change any that are wrong)**

- Android first, using the SimpMusic stack (Compose Multiplatform, Material Kolor, KMPalette, Coil 3, kyant0 backdrop, Haze). Desktop later.
- Dark theme first, because glass over dark backgrounds is the easiest to keep readable. Light theme later.
- Spotlight gets its items from three feeds (section 6.2). This is my recommendation, not something you chose.
- Numbers in this plan (dp, milliseconds, alpha values) are starting points to tune on a real device.

## 2. Design foundations

### 2.1 Dynamic color pipeline

1. **Load.** Coil loads the cover. Downsample to about 128px for analysis only.
2. **Extract.** KMPalette returns swatches. Choose the seed color by population and chroma, preferring vibrant, then dark vibrant, then muted.
3. **Reject bad seeds.** If chroma is too low, or the color is near pure white or black, take the next swatch. If none qualify, use a neutral brand seed. Grayscale and white covers must never produce a washed-out UI.
4. **Generate.** Material Kolor builds a dark scheme from the seed. Roles used:
   - Background gradient: seed at tone 8 to 14, with a soft second color from the second-best swatch.
   - Glass tint: seed at tone 30 to 40, applied at 14 to 22% alpha.
   - Accent (Play button, active tab, progress): tone 70 to 80.
   - Text: primary near-white, secondary at 70% alpha.
5. **Check contrast.** Composite the text over the real background plus glass tint. If contrast is below 4.5:1, raise the scrim alpha (up to 0.45), then shift text lightness. Never ship text that fails.
6. **Cache.** Store the generated scheme per cover (LRU, about 100 entries). Precompute schemes for the next 3 cards in the stack on a background dispatcher so swiping never waits.
7. **Animate.** Background crossfade 500ms, accents and glass tint 300ms. During a stack drag, blend between the front card's scheme and the next card's scheme in proportion to drag progress, so the color changes continuously under your finger.
8. **Debounce.** If tracks change quickly (skipping), wait 250ms before starting a palette change so the UI does not flicker.

**Where the tint comes from:** the currently playing track everywhere, except on Spotlight and detail pages where it comes from the card or album being viewed. With nothing playing, use the neutral theme.

### 2.2 Type, shape, spacing

- Large titles 34sp bold; section titles 22sp semibold; body 16sp; captions 12sp.
- Corner radii: cards 28dp, chips full pill, buttons full pill, sheets 32dp top corners, cover thumbnails 8 to 12dp.
- Spacing scale: 4, 8, 12, 16, 24, 32. Screen side margin 16dp (20dp on Spotlight).

### 2.3 Motion tokens

| Token | Value | Used for |
| --- | --- | --- |
| Press | 100 to 120ms | Button press scale, ripples |
| Quick | 200ms | Chips, toggles, icon morphs |
| Standard | 300ms | Tab content, sheet content |
| Emphasized | 450 to 500ms | Color crossfade, shared-element expand |
| Spring snappy | damping 0.75, stiffness 500 | Card commit, button feedback |
| Spring smooth | damping 0.85, stiffness 300 | Stack reflow, sheets |
| Spring bouncy | damping 0.65, stiffness 400 | Dock indicator, cover scale on play |
| Ease-out (enter) | cubic-bezier(0.05, 0.7, 0.1, 1) | Elements arriving |
| Ease-in (exit) | cubic-bezier(0.3, 0, 0.8, 0.15) | Elements leaving |

## 3. The liquid glass system

Glass is used only on floating chrome: the dock, the mini player, chips, round buttons, sheets, and popover menus. Never on regular content rows or cards. Never more than two glass layers stacked.

### 3.1 Anatomy of one glass surface (bottom to top)

1. **Backdrop capture.** The content behind the surface is captured as a layer. The dock and mini player share one capture to save work. Use the kyant0 backdrop library's capture and draw modifiers; the agent must read that library's docs and samples for the exact API, since I have not verified it.
2. **Blur.** 16 to 24dp radius for the dock and mini player, 32 to 40dp for sheets.
3. **Saturation and brightness.** Boost saturation about 1.3 to 1.6x and lift brightness slightly so colors behind glow through.
4. **Lens refraction.** Content near the edge of the surface bends inward over roughly the outer 12 to 16dp, which is what makes it read as liquid rather than frosted. Subtle amount; too much looks like a fisheye. Apply to the dock, mini player, and round buttons.
5. **Tint.** Palette color at 14 to 22% alpha over the blurred layer.
6. **Specular rim.** A 1dp stroke with a gradient: white at about 55% alpha at the top-left fading to about 5% at the bottom-right. Add a faint inner highlight along the top edge.
7. **Shadow.** Soft drop shadow, 16 to 24dp blur, about 18% black, 6dp downward offset, slightly tinted by the palette.

### 3.2 Three quality tiers (automatic fallback)

- **Tier A, full liquid glass:** blur plus lens refraction. The refraction effect needs shader support (custom runtime shaders arrive in Android 13, API 33, as far as I know; the agent should confirm). Use on capable devices only.
- **Tier B, blur glass:** blur, saturation, tint, rim, no refraction. Use Haze or the library's blur path on mid-range devices.
- **Tier C, flat translucent:** a solid tint at about 85% alpha with the rim stroke and shadow. Use below API 31, on low-end devices, in battery saver, or when Reduce transparency is on.

Choose the tier at launch from API level and a short frame-time probe, and downgrade live if dropped frames exceed a threshold. Settings offers Glass quality: Auto, High, Balanced, Reduced.

### 3.3 Glass micro-interactions

- **Press:** the surface scales to 0.97 in 110ms and the refraction strengthens slightly; release springs back (snappy).
- **Dock indicator:** the active-tab highlight is a small glass lens. When you drag across the dock it follows your finger, stretches about 8% along the motion direction, then snaps to the nearest tab with the bouncy spring. Tapping a tab slides it over the same way.
- **Light follows touch (optional):** the specular highlight shifts a few degrees toward the touch point.
- **Legibility:** any text on glass gets a faint scrim behind it. Glass never carries long text.

## 4. App shell and navigation

### 4.1 Dock

- Floating glass pill, 64dp tall, 16dp from the sides, 12dp above the gesture bar inset.
- Tabs: Home, Spotlight, Library. Search is a separate 64dp glass circle on the right.
- Active tab: icon fills, label shows, glass lens indicator behind it. On select the icon scales 1.0 to 1.15 and back in 250ms, with a light haptic tick.
- Spotlight needs its own icon (stacked cards), not a copy of an Apple icon.
- **Collapse on scroll:** on scrolling pages (Home, Library, Search results), scrolling down shrinks the dock to a compact pill showing only the active icon, and scrolling up restores it (300ms, smooth spring). Spotlight does not scroll, so its dock stays full.
- **Hidden states:** the dock slides down and fades (200ms) when Now Playing is fully open, and while the keyboard is up in Search.

### 4.2 Mini player

- Glass pill, 56dp tall, 8dp above the dock. Contents: cover (12dp radius), title and artist (marquee if too long), play/pause, next. A thin progress line runs along the bottom edge.
- Tap or swipe up: expands to Now Playing using a shared-element transition (the cover grows into the big cover, the pill's tint becomes the full background, 450ms emphasized).
- Swipe left or right on the pill: previous or next track; the cover slides out and the new one slides in (250ms).
- On a track change the pill tint animates to the new palette over 500ms.
- Long-press: menu (Add to playlist, Go to album, Go to artist).
- **Space rule:** when the stack page is active, the mini player and dock together take about 130dp. The stack must be laid out in the space above them, not behind them.

### 4.3 Tab transitions

Outgoing content fades to 0 while shifting up 8dp; incoming content fades in from 8dp below (300ms standard, ease-out). Spotlight's background colors crossfade independently so the color never snaps.

### 4.4 Search morph

Tapping the Search circle morphs the dock: the three tabs fold into one small glass icon on the left, and the search circle widens into a text field (400ms smooth spring, shape morph, not a fade). Focus opens the keyboard. Back or the left icon reverses it.

## 5. Page: Home

The practical page: what you listened to and what is next. It should not duplicate Spotlight.

- **Top bar:** greeting (Good evening) and a glass avatar circle that opens Profile and Settings.
- **Continue listening:** horizontal snap carousel, about 2.3 cards visible, each showing cover, title, and a small resume progress bar.
- **Made for you:** row of mix cards, 150dp squares.
- **Recently played:** 2-row compact grid (cover plus title).
- **Because you listened to \[artist\]:** row of albums.
- **Your top albums and artists:** rows, lower on the page.
- **Background:** neutral dark with a faint tint from the current track's palette.
- **Animation:** sections fade in with a 40ms stagger on first load; skeleton shimmer cards while loading; covers fade in over 200ms when loaded.
- **Pull to refresh** is allowed here (it is not allowed on Spotlight).

## 6. Page: Spotlight (the signature page)

### 6.1 Layout, top to bottom

1. **Segmented control** at the top (glass), three segments: For You, New Releases, Pinned. Same style as the reference screenshot.
2. **Stack area**, vertically centered in the space between the control and the mini player. The old date headline is gone, so the stack sits slightly higher than it would otherwise.
3. **Info block** under the stack: title (24sp bold), subtitle, and a row of glass chips.
4. **Actions row:** Play (filled accent pill), Shuffle (glass pill), More (glass circle).
5. Mini player and dock below.

### 6.2 What feeds the stack (my recommendation)

Each segment holds up to 20 items, mixing albums and playlists:

- **For You:** recommendations from the user's listening history. On first launch with no history, show New Releases instead and label it clearly.
- **New Releases:** new albums from artists the user listens to or follows, topped up with general new releases.
- **Pinned:** things the user pinned from any album or playlist page (Pin button in the detail page). If empty, show an empty state explaining how to pin.

Switching segments reloads the stack with a quick fade (200ms) and resets to the first card.

### 6.3 Stack geometry (3D depth)

Show the front card plus 3 behind it. Cards behind sit above and slightly behind the front card, like the reference. For layer index i (0 is the front):

- Scale: 1 - 0.07 x i
- Vertical offset: up by 16dp x i
- Alpha: 1 - 0.22 x i
- Tilt back (X rotation): 4 degrees x i, with a camera distance large enough to look subtle, transform origin at the top center
- Darkening scrim: 0.15 x i, and slightly reduced saturation, so depth reads clearly
- Each card has its own soft shadow

Cover size: front card about 78% of screen width, square. Squares are shorter than the reference's posters, so if the peeking edges feel cramped, increase the vertical offset to 20dp.

Only 4 cards are composed at a time; the other items are recycled. Load a 600px image for the front card and 300px for the ones behind. Prefetch the next 3.

### 6.4 Swipe-down gesture

- Progress p = drag distance divided by about 90% of the card height, clamped from 0 to 1.
- **While dragging:** the front card follows the finger down, tilts about 2 degrees, scales to 0.96, and fades after p passes 0.5. Cards behind interpolate toward the next layer's values using p. The background color blends toward the next card's color by p.
- **Commit** if p is greater than 0.3 or the fling velocity is above about 900dp/s. The front card exits, the next card springs forward (smooth spring), and a new card enters at the back. A light haptic fires when the threshold is crossed and a softer one when the card settles.
- **Cancel:** otherwise the card springs back (snappy).
- **Swipe up:** the previous card returns from below, reversing the motion.
- **Ends of the stack:** at the first card, swiping up gives rubber-band resistance. After the last card, show an end card: "You're all caught up" with a button to Library.
- **Counter:** a small glass pill showing "3 / 20" at the side of the stack.
- **Hit area:** the gesture only starts on the card and the area around it. Ignore touches that begin in the top 24dp so the system notification shade is not triggered by accident.

### 6.5 Other interactions

- **Tap the front card:** it expands into the detail page (shared element, 450ms), with the cover moving into position and the background becoming the detail page's gradient.
- **Long-press:** haptic, the card lifts slightly (scale 1.03), and a glass popover appears: Play next, Add to queue, Pin, Go to artist, Share.
- **Play on the card:** starts playback immediately; the mini player slides up (300ms) if it was not visible.
- **Chips:** type (Album or Playlist), then year or owner, track count, total duration, and Lossless or Explicit if the data has it.
- **First-run hint:** the front card nudges down 24dp and back twice, with a glass hint "Swipe down for next". Shown once only.

### 6.6 Background

- Blurred, scaled-up copy of the front cover (about 1.6x scale, 60dp blur) under a palette gradient and a dark scrim.
- Color crossfades in 500ms per card change, or continuously during the drag.
- Optional: a very slow drift (30 seconds per loop, tiny amplitude) so the background feels alive. Turn it off in Reduce motion.

### 6.7 States

- **Loading:** skeleton cards in the same stack geometry with a slow shimmer.
- **Error or offline:** a glass card in the stack position with a Retry button and the last cached stack if available.
- **Empty For You:** fall back to New Releases. **Empty Pinned:** instructional empty state.

## 7. Page: Album or Playlist detail

One template with small variations.

- **Top bar:** transparent at first; as you scroll it becomes glass, with blur ramping from 0 to full over the first 120dp, and the title fades in.
- **Hero:** cover about 280dp, parallax at 0.5x scroll speed, and a small zoom if the user overscrolls downward. Background gradient from the palette.
- **Info:** title (28sp bold), artist (album) or owner (playlist), a metadata line (year, track count, duration).
- **Buttons:** Play (accent pill, 52dp), Shuffle (glass pill), Pin (glass circle), Download, More.
- **Track rows (64dp):** index or small cover, title, artist, Explicit badge, duration, overflow menu. The currently playing row shows animated equalizer bars in the accent color.
- **Row gestures:** swipe right to add to queue, swipe left to like (glass action reveal, haptic at the threshold). Press shows a soft highlight sweep.
- **Playlist extras:** edit, reorder by drag, remove track.
- **Footer:** release date, label, total duration. Then a More by this artist row.
- **Shuffle** starts a random track with shuffle on; **Play** starts at track 1.

## 8. Page: Search (with charts and genres)

### 8.1 Idle state (nothing typed)

- Large title "Search".
- **Recent searches:** chips with a clear button.
- **Charts:** horizontal row of chart cards (for example Top Songs, Top Albums, New This Week), each with its own gradient cover. Tapping opens a chart page: ranked list with big rank numerals and up/down movement arrows, and a Play all button.
- **Genres:** 2-column grid of rounded tiles, each with its own color. Tapping opens a genre page: top albums, playlists, and new releases for that genre.

### 8.2 While typing

Show suggestions only: recent searches and autocomplete text. No result list yet.

### 8.3 After the user searches (submit)

- Results appear only now. Save the query to recent searches at this point, not on each keystroke.
- **Filter chips:** All, Songs, Albums, Artists, Playlists.
- **All view:** a large Top result card, then Songs (first 4), Albums row, Artists row, Playlists row.
- Tapping a song plays it and queues the other results from that list. Long-press opens the same popover as elsewhere.
- **States:** skeleton shimmer while loading, "No results" with spelling tips, and an offline message.
- **Animation:** results fade and rise 12dp with a 30ms stagger; filter chip changes crossfade the list (200ms).

## 9. Page: Library

- Large title "Library" with a glass + button (create playlist) and a sort menu.
- Filter chips: Playlists, Albums, Artists, Songs, Downloaded.
- Pinned shortcuts at the top: Liked Songs and Downloaded.
- Grid or list toggle. Alphabet fast-scroller on long lists.
- Pull to refresh is allowed. Rows use the same swipe actions as the detail page.

## 10. Page: Now Playing

- **Background:** slow animated mesh gradient from 3 palette colors over a blurred cover. Very low amplitude.
- **Layout:** drag handle and "Playing from \[source\]", large cover, title and artist with Like and More, scrubber, transport controls, bottom row (Lyrics, Output device, Queue), volume.
- **Cover scale:** about 0.88 when paused, 1.0 when playing (bouncy spring, 400ms).
- **Scrubber:** 4dp track that thickens to 12dp while touched, with time labels. Haptic tick at the start and end of a drag.
- **Play/pause:** 72dp glass circle with a morphing icon (200ms).
- **Track change:** swipe the cover horizontally for next or previous (300ms); on any change the new cover slides in and the palette crossfades.
- **Dismiss:** swipe down to shrink back into the mini player (shared element).
- **Lyrics and Queue:** open as glass sheets that rise to about 60% height, draggable to full screen.

### 10.1 Lyrics

Synced lines in large type. The active line is full opacity; others at 40% with a 2dp blur. Auto-scroll keeps the active line centered (smooth spring). Tapping a line seeks to it. If lyrics are unsynced, show static text. If none exist, show a simple empty state.

### 10.2 Queue

"Playing next" list with drag handles (haptic on pick-up and drop), swipe to remove, a Clear button, and an Autoplay section below.

## 11. Profile and Settings

Opened from the Home avatar. Sections: Appearance (Dynamic color on/off, Glass quality, Reduce motion), Playback, Storage, Account, About. Plain list design, minimal glass.

## 12. Motion catalog (summary)

| Interaction | Motion | Duration |
| --- | --- | --- |
| Card swipe commit | Exit down plus spring forward | spring smooth |
| Card cancel | Spring back | spring snappy |
| Color change | Background and tint crossfade | 500ms / 300ms |
| Tap card to detail | Shared-element expand | 450ms |
| Mini player to Now Playing | Shared-element expand | 450ms |
| Tab switch | Fade plus 8dp shift | 300ms |
| Dock indicator | Stretching lens with spring | spring bouncy |
| Search morph | Dock to search field | 400ms |
| Button press | Scale 0.97 | 110ms |
| Play/pause | Icon morph | 200ms |
| Cover play/pause | Scale 0.88 to 1.0 | spring bouncy |
| List arrival | Fade and rise with stagger | 200 to 300ms |

## 13. Performance rules

- Target a steady 60fps, 120 where the device supports it. Test on a mid-range phone, not just a flagship.
- At most two glass layers stacked. Share one backdrop capture between the dock and mini player.
- Do not animate blur radius every frame; animate alpha or swap between pre-set levels instead.
- Do stack transforms in graphics layers so they do not trigger recomposition on every frame.
- Compose only 4 stack cards; downsample images; precompute palettes in the background; cache everything keyed by cover.
- Add a live frame-time monitor that downgrades the glass tier automatically.

## 14. Accessibility

- Contrast of 4.5:1 for text, enforced by the color pipeline.
- Touch targets of at least 48dp.
- Reduce motion: replace stack and shared-element motion with plain crossfades, and stop background drift.
- TalkBack: the stack exposes "Next album" and "Previous album" actions, plus on-screen buttons, because swiping is not available to everyone.
- Honor font scaling. Do not rely on color alone for state. Provide a haptics toggle.

## 15. Build order

1. **Foundations:** tokens, color pipeline, tested on about 30 diverse covers (white, black, grayscale, low-contrast, very colorful).
2. **Glass components:** dock, mini player, chip, round button, in all three tiers.
3. **Spotlight with fake data.** This is the signature page. Do not build the rest until it feels right on a real device.
4. **Detail page** and the shared-element transition.
5. **Now Playing** and mini player expansion.
6. **Home and Library.**
7. **Search:** idle (charts, genres), suggestions, results.
8. **Lyrics, Queue, Settings, polish.**
9. **Performance and accessibility pass;** then tablet and desktop layouts.

## 16. Where this plan could be wrong

- **Data availability.** For You needs listening history, and Charts and Genres need a data source. I have only seen your frontend stack file, not what the backend actually provides. Check that before designing around them.
- **Three Spotlight feeds is my idea.** If you want something simpler, one feed (New Releases plus Pinned) is easier to build.
- **Tinting everything from the playing track** can look chaotic when users skip fast. The 250ms debounce helps; test it.
- **Glass cost.** Whether Tier A runs smoothly on your target devices is unknown until you test. Build the tiers from day one.
- **Closeness to Apple Music.** The dock, mini player, and tab layout are very similar. Your differences are the dynamic color system and Spotlight, so keep icons, names, and details your own.
- **All numbers here are starting values.** Tune them on a real phone.
