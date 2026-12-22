# SimpMusic — Pages (Screens)

Complete inventory of screens/pages in the SimpMusic app (Compose Multiplatform, Kotlin). Derived from the navigation destinations in `SimpMusic/composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/navigation/` and the screen composables under `ui/screen/`.

## Bottom-bar tabs (top-level destinations)

| Page | Screen file | Notes |
|---|---|---|
| Home | `ui/screen/home/HomeScreen.kt` | Main feed, recommendations, charts. |
| Search | `ui/screen/other/SearchScreen.kt` | Search across songs, artists, albums, playlists, podcasts. |
| Library | `ui/screen/library/LibraryScreen.kt` | Saved songs, playlists, albums, artists, podcasts. |
| Mix for You | `ui/screen/library/MixForYouScreen.kt` | Personalized mixes (shown only when signed in to YouTube). |
| Analytics | `ui/screen/home/analytics/AnalyticsScreen.kt` | Listening stats (local tracking). Force dark. |
| Wrapped | `ui/screen/home/wrapped/WrappedScreen.kt` | Year-in-review reel. Force dark. Reached from Analytics. |

## Player

| Page | Screen file | Notes |
|---|---|---|
| Fullscreen Player | `ui/screen/player/FullscreenPlayer.kt` (+ `.android.kt`/`.jvm.kt`) | Now-playing fullscreen with multiple layouts (Spotify, Apple Music, SoundCloud, M3 Expressive). Force dark. |
| Mini Player | `ui/screen/MiniPlayer.kt` | Persistent mini player bar. |

## Home graph

| Page | Screen file | Notes |
|---|---|---|
| Mood | `ui/screen/home/MoodScreen.kt` | Mood/genre browsing. |
| Listen Together | `ui/screen/home/ListenTogetherScreen.kt` | Shared listening session. |
| Listen Together Settings | `ui/screen/home/ListenTogetherSettingsScreen.kt` | Settings for Listen Together. |
| Radio Builder | `ui/screen/other/RadioBuilderScreen.kt` | Build a radio from seed. |
| Notifications | `ui/screen/home/NotificationScreen.kt` | Notification center. |
| Settings | `ui/screen/home/SettingScreen.kt` | App settings. |
| App Logs | `ui/screen/other/AppLogScreen.kt` | View app logs. |
| Credits | `ui/screen/other/CreditScreen.kt` | Credits / about. |

## Library graph

| Page | Screen file | Notes |
|---|---|---|
| Library Dynamic Playlist | `ui/screen/library/LibraryDynamicPlaylistScreen.kt` | Dynamic playlist view (type-driven). |

## List / content graph

| Page | Screen file | Notes |
|---|---|---|
| Album | `ui/screen/other/AlbumScreen.kt` | Album details. Force dark. |
| Artist | `ui/screen/other/ArtistScreen.kt` | Artist page. Force dark. |
| Playlist | `ui/screen/other/PlaylistScreen.kt` | Playlist details. Force dark. |
| Podcast | `ui/screen/other/PodcastsScreen.kt` | Podcast details. Force dark. |
| Browse | `ui/screen/other/BrowseScreen.kt` | Browse category/hub. |
| More Albums | `ui/screen/other/MoreAlbumsScreen.kt` | Expanded album list for an artist. |
| Local Playlist | `ui/screen/library/LocalPlaylistScreen.kt` | Offline/local playlist. Force dark. |

## Login graph

| Page | Screen file | Notes |
|---|---|---|
| Login | `ui/screen/login/LogInScreen.kt` | Main login entry. |
| Spotify Login | `ui/screen/login/SpotifyLoginScreen.kt` | Spotify auth flow. |
| Discord Login | `ui/screen/login/DiscordLoginScreen.kt` / `DiscordOAuthLoginScreen.kt` | Discord auth (WebView or OAuth depending on build). |
| Last.fm Login | `ui/screen/login/LastfmLoginScreen.kt` | Last.fm scrobbling auth. |

## Analytics sub-screens

| Page | Screen file | Notes |
|---|---|---|
| Analytics (wrapped cards) | `ui/screen/home/wrapped/WrappedScreen.kt` | Year-in-review reel. |
| Not Enough Data | `ui/screen/home/wrapped/WrappedNotEnoughDataScreen.kt` | Shown when insufficient listening data. |

## Special / gate screens

| Page | Screen file | Notes |
|---|---|---|
| Unofficial Build | `ui/screen/other/UnofficialBuildScreen.kt` | Shown for non-official builds instead of the app. |

## Supporting (not standalone pages)

- Wrapped cards: `ui/screen/home/wrapped/cards/*` (WrappedOpeningCard, WrappedTopTracksCard, WrappedTopArtistsCard, WrappedTopAlbumsCard, WrappedBiggestDayCard, WrappedClockCard, WrappedDecadesCard, WrappedMinutesCard, WrappedTypeCard, WrappedShareCard).
- Player content layouts: `ui/screen/player/content/*` (NowPlayingContentSpotify, NowPlayingContentAppleMusic, NowPlayingContentSoundCloud, NowPlayingContentM3Expressive, NowPlayingContentState).
- Analytics charts/formatting: `ui/screen/home/analytics/AnalyticsCharts.kt`, `AnalyticsFormat.kt`, `ListeningReceipt.kt`.

## Total navigation destinations: 27

Home (11) + Library (3) + List (7) + Login (4) + Player (1) + Search (1) = 27 distinct routes.
