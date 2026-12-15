<div align="center">

# CodeforcesApp

**An Android app and set of home-screen widgets powered by the [Codeforces](https://codeforces.com) public API.**
Your contests, rating, streak and weak topics, one glance away.

<sub>Powered by the Codeforces public website and API. Full credit to Codeforces. [Credits](#credits-and-data-source)</sub>

[![Build](https://github.com/tirth-patel06/codeforces-app/actions/workflows/build.yml/badge.svg)](https://github.com/tirth-patel06/codeforces-app/actions/workflows/build.yml)
[![Latest release](https://img.shields.io/github/v/release/tirth-patel06/codeforces-app?label=release)](https://github.com/tirth-patel06/codeforces-app/releases/latest)
[![License: PolyForm Noncommercial](https://img.shields.io/badge/license-PolyForm%20Noncommercial%201.0.0-orange)](LICENSE)
[![Platform](https://img.shields.io/badge/Android-7.0%2B-3DDC84?logo=android&logoColor=white)](#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)

[Download](https://github.com/tirth-patel06/codeforces-app/releases/latest) ·
[Widgets](#widgets) ·
[Build from source](#build-from-source) ·
[Contributing](CONTRIBUTING.md) ·
[License](#license)

</div>

> **Free for everyone, forever.** Free for personal and community use. It may not be
> sold or used commercially without permission. See [License](#license).

---

## Table of contents

- [Why this project](#why-this-project)
- [Features](#features)
- [Widgets](#widgets)
- [Install](#install)
- [Updates](#updates)
- [Build from source](#build-from-source)
- [Project structure](#project-structure)
- [How it works](#how-it-works)
- [Permissions and privacy](#permissions-and-privacy)
- [Known limitations](#known-limitations)
- [Roadmap](#roadmap)
- [Contributing](#contributing)
- [License](#license)
- [Credits and data source](#credits-and-data-source)
- [Disclaimer](#disclaimer)
- [Acknowledgements](#acknowledgements)

## Why this project

Codeforces has no official mobile app. Phone browsers work, but they are slow to
reach and give you no quick overview. This project wraps the website in an app
and adds **light, themeable widgets** that put the information you check most
on your home screen, without opening anything.

## Features

- **Full Codeforces website in an app**: login, pull-to-refresh, back button, zoom.
- **Nine optional home-screen widgets.** Pick only the ones you need.
- **Profile analysis built from your own history**: rating graph, solved-by-difficulty,
  12-week activity heatmap, streak, top tags and weak tags.
- **Smart shortcuts**: tapping a widget opens the right page inside the app. The
  *Weak tags* widget opens the problemset filtered on your weakest tag.
- **Material You colours**: widgets follow your wallpaper colours and light/dark mode on Android 12+.
- **In-app updates**: an "Update available" popup appears when a new build is released.
- **Private by design**: no accounts, no analytics, no ads. See [PRIVACY.md](PRIVACY.md).

## Widgets

Long-press your home screen, tap **Widgets**, and look for **Codeforces**.

![Widget overview](docs/images/widgets.png)

*Illustrative previews with sample data. Real widgets use your data and your phone's colours.*

| Widget | Size | Shows | Tap opens |
|---|---|---|---|
| **Next contest** | 4x2 | Name, start time (your time zone) and countdown of the next contest | Contests |
| **My profile** | 4x2 | Avatar, handle in rank colour, rating, max rating, contribution | Profile |
| **Rating graph** | 4x2 | Current rating, last contest change, graph of your last 40 contests | Profile |
| **Stats row** | 4x1 | Solved, contests, accepted %, streak, last 30 days | Profile |
| **Streak** | 2x1 | Daily solving streak and problems solved in 30 days | Submissions |
| **Difficulty** | 4x2 | Problems solved per rating range | Problemset |
| **Activity heatmap** | 4x2 | 12-week solving heatmap, active days, best day | Submissions |
| **Top tags** | 2x2 | Your five most-solved tags | Problemset |
| **Weak tags** | 2x2 | Tags with the lowest solve rate | Problemset filtered on your weakest tag |

Every widget has a small refresh icon (or **Refresh** button). Widgets that need your
handle show **"Login first"** until you log in once inside the app.

## Install

### Requirements

- Android **7.0 (API 24)** or newer. Wallpaper-based colours need Android 12+;
  older versions use a neutral light/dark theme.
- Internet connection.

### Steps

1. Open the [latest release](https://github.com/tirth-patel06/codeforces-app/releases/latest)
   on your phone and download **`Codeforces.apk`**.
2. Open the file. If Android asks, allow **Install unknown apps** for your browser or file manager.
3. Open the app and **log in to Codeforces** once. The profile widgets use this to know who you are.
4. Add widgets from the home-screen widget picker.

> The APK is built automatically by GitHub Actions from this repository. You can
> verify that by comparing it with the workflow run attached to the release.

## Updates

When a new build is released, the app shows an **Update available** popup the next
time you open it, with release notes taken from the commit message. Tap **Update**,
the APK downloads inside the app, then Android installs it over the old version.
You keep your login and widgets.

The first time, Android asks you to allow **Install unknown apps** for this app.

## Build from source

You do **not** need Android Studio. Pick whichever option suits you.

### Option A: GitHub Actions (browser only)

1. **Fork** this repository (keep it public so the updater can read releases).
2. Push any change, or open **Actions → Build APK → Run workflow**.
3. When the run is green, open **Releases** in your fork and download `Codeforces.apk`.

### Option B: Android Studio

Requirements: Android Studio (Koala or newer) or JDK 17 plus the Android SDK 34.

```bash
git clone https://github.com/tirth-patel06/codeforces-app.git
cd codeforces-app
gradle assembleDebug           # or press Run in Android Studio
# APK: app/build/outputs/apk/debug/app-debug.apk
```

There is no Gradle wrapper in the repository yet. Install **Gradle 8.7**, or run
`gradle wrapper --gradle-version 8.7` once to create `gradlew`. (The CI installs Gradle automatically.)
Android Studio can also open the project directly.
Local builds work without extra properties; the update checker stays off until `githubRepo` is provided:

```bash
gradle assembleDebug -PbuildNumber=1 -PgithubRepo=tirth-patel06/codeforces-app
```

### Signing key

Builds are signed so that new versions can install over old ones. A demo key lives in
`keystore/`. **For a public project, use your own private key.** See [docs/SIGNING.md](docs/SIGNING.md).

## Project structure

```text
.
├── app/src/main/
│   ├── java/com/example/codeforces/
│   │   ├── MainActivity.kt        WebView, login detection, deep links, update check
│   │   ├── ContestWidget.kt       Next contest widget (Codeforces public API)
│   │   ├── ProfileWidget.kt       Profile widget (user.info)
│   │   ├── AnalysisWorker.kt      Background job: downloads and analyses your history
│   │   ├── AnalysisCards.kt       The 7 small analysis widgets (shared provider logic)
│   │   ├── AnalysisRenderer.kt    Draws each card into a bitmap
│   │   ├── Palette.kt             Light/dark and Material You colours for the bitmaps
│   │   ├── UpdateManager.kt       "Update available" popup, download and install
│   │   └── CfUtil.kt              Rank colours and small helpers
│   └── res/                       Layouts, widget definitions, themes, previews
├── keystore/                      Demo signing key (replace with your own, see docs)
├── docs/                          Architecture, signing guide, images
├── .github/                       Workflow, issue and PR templates, Dependabot
├── LICENSE  NOTICE  LICENSING.md  License, required notice, plain-English summary
└── README.md  CONTRIBUTING.md  CODE_OF_CONDUCT.md  SECURITY.md  PRIVACY.md  CHANGELOG.md
```

## How it works

- **Login detection.** After each page loads, the app reads the Codeforces page header to see
  whether you are logged in and which handle you use. Your password is never seen or stored.
- **Data.** Widgets use the official [Codeforces API](https://codeforces.com/apiHelp).
  The analysis job downloads your submissions and rating history, computes the statistics on
  your phone and caches the result. It spaces requests out to respect the API rate limit.
- **Rendering.** Analysis cards are drawn into bitmaps (a light and a dark version), and the
  system picks the one that matches your theme.
- **Updates.** Every push to `main` is built by GitHub Actions and published as a GitHub Release.
  The app compares its build number with the newest release.

Details are in [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Permissions and privacy

| Permission | Why |
|---|---|
| `INTERNET` | Load Codeforces, call its API, check for updates |
| `REQUEST_INSTALL_PACKAGES` | Install an update that you approved |

No analytics, no ads, no tracking, no account on any other server. Everything the app stores
(handle, cached statistics) stays on your phone. Read [PRIVACY.md](PRIVACY.md).

## Known limitations

- Login detection reads the Codeforces page layout. If the site changes it, widgets may keep
  saying "Login first" until the app is updated.
- Codeforces may show a Cloudflare check inside WebViews. If login loops, try again or use the
  mobile browser once, then reopen the app.
- After a **wallpaper** change, widget backgrounds update immediately, but chart colours refresh
  on the next update (tap the refresh icon).
- The first analysis load takes 10 to 20 seconds because the API allows one request every two seconds.
- Accepted-submission counts in the heatmap count accepted *submissions*, not unique problems.

## Roadmap

Ideas welcome. Open an issue to discuss before starting big work.

- [ ] Contest reminder notifications
- [ ] Rating-change notification after a contest
- [ ] More widgets (virtual contests, friends' standings, daily problem)
- [ ] Settings screen (refresh interval, widget options)
- [ ] Translations
- [ ] Real screenshots in this README
- [ ] Add the Gradle wrapper (`gradlew`) to the repository

## Contributing

Contributions are welcome. Start with [CONTRIBUTING.md](CONTRIBUTING.md) and please follow the
[Code of Conduct](CODE_OF_CONDUCT.md). Found a security problem? See [SECURITY.md](SECURITY.md).

## License

Licensed under the **[PolyForm Noncommercial License 1.0.0](LICENSE)**.

| ✅ Free, no permission needed | ❌ Needs written permission first |
|---|---|
| Personal use and learning | Selling the app or a modified version |
| Modifying it for your own use | Paid, ad-supported or subscription products |
| Sharing it for free, with notices kept | Use inside a for-profit company's business |
| Schools, research, charities, government | Removing notices or claiming it as your own |

**Attribution is part of the license.** Every copy or fork must keep [`LICENSE`](LICENSE) and
[`NOTICE`](NOTICE), including the `Required Notice:` line that links to this repository.
Forks should also say "Based on https://github.com/tirth-patel06/codeforces-app" in their README.

**Commercial use?** Ask first: open an issue or write to 2006tirthpatel@gmail.com. Details are in
[LICENSING.md](LICENSING.md).

> This is a *source-available* license (it does not allow commercial use, so it is not an
> OSI "open source" license). The code is public and free for everyone to use and learn from.

## Credits and data source

This project exists because of **[Codeforces](https://codeforces.com)**. Full credit and thanks go to
the Codeforces team and community for the platform, the contests and the public API that make this
app possible.

- All contest, rating, submission and profile data shown in the app and widgets comes from the
  **Codeforces website and its public API** ([API help](https://codeforces.com/apiHelp)).
  This project does not own that data and does not store it anywhere except on your own phone.
- The in-app browser shows the real Codeforces website. Logging in happens on Codeforces itself.
- The name "Codeforces" is used only to **describe what the app works with**. It does not mean this
  project is made, run or approved by Codeforces.
- This project does not use the Codeforces logo or artwork. The launcher icon is original.
- If Codeforces (or its owners) ask for a change to the name, wording or behaviour of this project,
  we will respond promptly and make the change.

## Disclaimer

This is an **independent, community-made** project. It is not affiliated with, endorsed by, or
sponsored by Codeforces. "Codeforces" is a trademark of its respective owner. The app uses the
public website and API according to their terms. Please use it responsibly and respect the
API rate limits.

The software is provided "as is", without warranty. See the [license](LICENSE).

## Acknowledgements

- [Codeforces](https://codeforces.com) for the platform and its public API.
- The Kotlin and AndroidX teams.
- [PolyForm Project](https://polyformproject.org) for the license.
- Everyone who reports bugs, suggests ideas and contributes code.

---

<div align="center">

If this app helps your practice, a ⭐ on the repository helps others find it.

</div>
