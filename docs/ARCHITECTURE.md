# Architecture

A small single-module Android app (Kotlin, minSdk 24). No backend: everything runs on the phone.

## Components

| Component | File | Responsibility |
|---|---|---|
| App screen | `MainActivity.kt` | Hosts the WebView, handles deep links from widgets, detects login state, triggers the update check |
| Next contest widget | `ContestWidget.kt` | Calls `contest.list`, shows the soonest upcoming contest, caches it |
| Profile widget | `ProfileWidget.kt` | Calls `user.info`, shows rating and rank, caches the avatar |
| Analysis job | `AnalysisWorker.kt` | WorkManager job: downloads rating history and all submissions, computes statistics, stores them as JSON |
| Analysis widgets | `AnalysisCards.kt` | One base class plus 7 tiny providers. They read the cached JSON and show one card each |
| Card drawing | `AnalysisRenderer.kt`, `Palette.kt` | Draws each card into a bitmap using light or dark colours |
| Updater | `UpdateManager.kt` | Reads the newest GitHub Release, shows the popup, downloads and launches the installer |
| Helpers | `CfUtil.kt` | Rank colours and text helpers |

## Data flow

```text
 Codeforces website ──(WebView)──► MainActivity ──► detects handle ──► SharedPreferences "cf_profile"
                                                          │
                                       broadcast "refresh"│
                                                          ▼
 Codeforces API ──► AnalysisWorker (WorkManager) ──► JSON cache "cf_analysis"
                                                          │
                                                          ▼
                        AnalysisCards ──► AnalysisRenderer ──► RemoteViews (bitmaps) ──► home screen
```

- **Login detection.** After a page loads, a short JavaScript snippet reads the page header:
  logged-in pages show a link to `/profile/<handle>`. The handle (or its absence) is saved.
  Changing it refreshes the widgets.
- **Caching.** Widgets only read caches when drawing, so they are fast and work offline.
  The analysis job refreshes every 6 hours and on demand.
- **API etiquette.** Codeforces allows about one request per two seconds. The analysis job waits
  between calls and retries on failure.
- **Theming.** `res/values*/colors.xml` define the widget surface colours (wallpaper-based on
  Android 12+). Card bitmaps are drawn twice (light and dark). `layout/` and `layout-night/` choose
  which one is visible, so switching theme needs no re-render.
- **Memory.** Bitmaps are small (at most 720x320 px) to stay far below the RemoteViews limit.

## Update flow

```text
 push to main ─► GitHub Actions builds the APK ─► publishes Release "Build N" (APK attached)
                                                         │
 app opens ─► UpdateManager asks api.github.com ─► newer build number? ─► popup ─► download ─► installer
```

- The build number comes from `github.run_number` and is compiled in as `BuildConfig.BUILD_NUMBER`.
- `versionCode = 100 + build number`, so every build is a valid Android update.
- Updates only install if the new APK has the **same signing key** (see [SIGNING.md](SIGNING.md)).

## Widget colours at a glance

| Resource | Light (Android 12+) | Dark (Android 12+) |
|---|---|---|
| `widget_bg` | neutral1 50 | neutral1 900 |
| `widget_tile` / `widget_btn` | accent2 100 | accent2 800 |
| `widget_text` | neutral1 900 | neutral1 50 |
| `widget_muted` | neutral2 600 | neutral2 300 |
| `widget_accent` | accent1 600 | accent1 200 |

Older Android versions use fixed neutral colours from `values/` and `values-night/`.

## Adding a new analysis widget

1. Add a value to `AnalysisRenderer.Kind` and a `draw...` function.
2. Add a tiny provider class and an entry in `AnalysisCards.PROVIDERS`.
3. Add a `res/xml/<name>_widget_info.xml`, a `<receiver>` in the manifest, strings and a preview image.
4. Update the widget table in `README.md` and `CHANGELOG.md`.
