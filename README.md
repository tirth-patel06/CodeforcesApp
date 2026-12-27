<div align="center">

<img src="docs/images/icon.png" width="112" alt="CodeforcesApp icon">

# CodeforcesApp

### Your Codeforces progress, one glance away.

Android home-screen widgets and an in-app browser for [Codeforces](https://codeforces.com),
powered by its public API.

[![Download APK](https://img.shields.io/badge/Download-APK-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://github.com/tirth-patel06/CodeforcesApp/releases/latest)

[![Build](https://img.shields.io/github/actions/workflow/status/tirth-patel06/CodeforcesApp/build.yml?branch=main&style=flat-square&label=build)](https://github.com/tirth-patel06/CodeforcesApp/actions/workflows/build.yml)
[![Release](https://img.shields.io/github/v/release/tirth-patel06/CodeforcesApp?style=flat-square&label=release)](https://github.com/tirth-patel06/CodeforcesApp/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/tirth-patel06/CodeforcesApp/total?style=flat-square&label=downloads&color=3DDC84)](https://github.com/tirth-patel06/CodeforcesApp/releases)
[![Stars](https://img.shields.io/github/stars/tirth-patel06/CodeforcesApp?style=flat-square&color=F2C230)](https://github.com/tirth-patel06/CodeforcesApp/stargazers)
[![Last commit](https://img.shields.io/github/last-commit/tirth-patel06/CodeforcesApp?style=flat-square)](https://github.com/tirth-patel06/CodeforcesApp/commits/main)
[![License](https://img.shields.io/badge/license-PolyForm%20Noncommercial-orange?style=flat-square)](LICENSE)
[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](#install)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org)

[**Widgets**](#widgets) &nbsp;·&nbsp; [**Install**](#install) &nbsp;·&nbsp; [**How it works**](#how-it-works) &nbsp;·&nbsp; [**FAQ**](#faq) &nbsp;·&nbsp; [**Roadmap**](#roadmap) &nbsp;·&nbsp; [**Contributing**](#contributing) &nbsp;·&nbsp; [**License**](#license)

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/hero-dark.png">
  <source media="(prefers-color-scheme: light)" srcset="docs/images/hero-light.png">
  <img alt="CodeforcesApp: nine home-screen widgets for Codeforces" src="docs/images/hero-dark.png" width="100%">
</picture>

<sub>Illustrative images with sample data. Powered by the Codeforces public website and API. Full credit to Codeforces. <a href="#credits-and-data-source">Credits</a></sub>

</div>

> [!IMPORTANT]
> **Free for lifetime.** CodeforcesApp is free for personal and community use, with no ads and no tracking.
> It may not be sold or used commercially without permission. See the [License](#license).

## Quick start

<table>
  <tr>
    <td width="33%" valign="top">
      <h3>1 &nbsp;Download</h3>
      Open the <a href="https://github.com/tirth-patel06/CodeforcesApp/releases/latest">latest release</a> on your phone and get <code>Codeforces.apk</code>.
    </td>
    <td width="33%" valign="top">
      <h3>2 &nbsp;Install and log in</h3>
      Allow <i>Install unknown apps</i> when Android asks, open the app, and log in to Codeforces once.
    </td>
    <td width="33%" valign="top">
      <h3>3 &nbsp;Add widgets</h3>
      Long-press your home screen, tap <b>Widgets</b>, and pick the ones you want from <b>CodeforcesApp</b>.
    </td>
  </tr>
</table>

## Highlights

<table>
  <tr>
    <td width="33%" valign="top"><h4>🧩 Nine widgets</h4>Contest countdown, profile, rating graph, stats, streak, difficulty, heatmap and tags. Add only the ones you like.</td>
    <td width="33%" valign="top"><h4>📊 Real analysis</h4>Built from your own submission history, on your phone. Find your weak tags in one glance.</td>
    <td width="33%" valign="top"><h4>🎨 Material You</h4>Widgets follow your wallpaper colours and light or dark mode on Android 12+.</td>
  </tr>
  <tr>
    <td valign="top"><h4>🔄 In-app updates</h4>An <i>Update available</i> popup appears when a new build is released. No store needed.</td>
    <td valign="top"><h4>🔒 Private by design</h4>No accounts, no analytics, no ads. Your password is never seen. See <a href="PRIVACY.md">PRIVACY.md</a>.</td>
    <td valign="top"><h4>🆓 Free for lifetime</h4>Source code on GitHub, free for personal and community use.</td>
  </tr>
</table>

## See it in action

<table>
  <tr>
    <td width="320" align="center">
      <img src="docs/images/demo.gif" width="300" alt="Widgets landing on an Android home screen">
    </td>
    <td valign="middle">
      <b>What you are seeing</b>
      <ol>
        <li>The <b>next contest</b> counts down on your home screen.</li>
        <li>Your <b>rating graph</b> draws your last 40 contests.</li>
        <li>The <b>difficulty</b> bars and <b>12-week heatmap</b> show how you practise.</li>
        <li><b>Top tags</b> and <b>weak tags</b> tell you what to do next.</li>
      </ol>
      <i>Tap any widget and the right Codeforces page opens inside the app.</i>
    </td>
  </tr>
</table>

<!--
  To embed the full 28-second promo video inline: edit this README on github.com,
  drag the .mp4 file into the editor, and paste the generated link on its own line here.
-->

## Widgets

Long-press your home screen, tap **Widgets**, and look for **CodeforcesApp**. Click a widget below to expand it.

<details>
<summary><b>Next contest</b> &nbsp;·&nbsp; 4×2 &nbsp;·&nbsp; <i>never miss a round</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/next-contest-dark.png">
  <img alt="Next contest widget" src="docs/images/widgets/next-contest-light.png" width="460">
</picture>

- **Shows:** Name, start time in your time zone and a live countdown for the soonest upcoming contest.
- **Tap opens:** The Contests page.
- **Updates:** About every 30 minutes, or tap the refresh icon.

</details>
<details>
<summary><b>My profile</b> &nbsp;·&nbsp; 4×2 &nbsp;·&nbsp; <i>who you are on Codeforces</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/my-profile-dark.png">
  <img alt="My profile widget" src="docs/images/widgets/my-profile-light.png" width="460">
</picture>

- **Shows:** Avatar, handle in your rank colour, rank, rating, max rating, contribution and friends.
- **Tap opens:** Your profile.
- **Updates:** About every 30 minutes, or tap the refresh icon.
- **Tip:** Shows **Login first** until you log in once inside the app.

</details>
<details>
<summary><b>Rating graph</b> &nbsp;·&nbsp; 4×2 &nbsp;·&nbsp; <i>watch your rating climb</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/rating-graph-dark.png">
  <img alt="Rating graph widget" src="docs/images/widgets/rating-graph-light.png" width="460">
</picture>

- **Shows:** Current rating, change from your last contest, your peak and a graph of your last 40 contests.
- **Tap opens:** Your profile.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Stats row</b> &nbsp;·&nbsp; 4×1 &nbsp;·&nbsp; <i>five numbers, one row</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/stats-row-dark.png">
  <img alt="Stats row widget" src="docs/images/widgets/stats-row-light.png" width="460">
</picture>

- **Shows:** Problems solved, contests, accepted %, daily streak and problems solved in the last 30 days.
- **Tap opens:** Your profile.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Streak</b> &nbsp;·&nbsp; 2×1 &nbsp;·&nbsp; <i>keep the chain alive</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/streak-dark.png">
  <img alt="Streak widget" src="docs/images/widgets/streak-light.png" width="460">
</picture>

- **Shows:** Your current daily solving streak and what you solved in 30 days.
- **Tap opens:** Your submissions.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Difficulty</b> &nbsp;·&nbsp; 4×2 &nbsp;·&nbsp; <i>where your solves sit</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/difficulty-dark.png">
  <img alt="Difficulty widget" src="docs/images/widgets/difficulty-light.png" width="460">
</picture>

- **Shows:** How many problems you solved in each rating range, from ≤1000 up to 2400+.
- **Tap opens:** The Problemset.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Activity heatmap</b> &nbsp;·&nbsp; 4×2 &nbsp;·&nbsp; <i>12 weeks at a glance</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/activity-heatmap-dark.png">
  <img alt="Activity heatmap widget" src="docs/images/widgets/activity-heatmap-light.png" width="460">
</picture>

- **Shows:** A 12-week heatmap of the days you got accepted solutions, plus active days, best day and the last 7 days.
- **Tap opens:** Your submissions.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Top tags</b> &nbsp;·&nbsp; 2×2 &nbsp;·&nbsp; <i>your strongest topics</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/top-tags-dark.png">
  <img alt="Top tags widget" src="docs/images/widgets/top-tags-light.png" width="460">
</picture>

- **Shows:** The five tags you have solved the most problems in.
- **Tap opens:** The Problemset.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.

</details>
<details>
<summary><b>Weak tags</b> &nbsp;·&nbsp; 2×2 &nbsp;·&nbsp; <i>find what to practise next</i></summary>

<br>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/widgets/weak-tags-dark.png">
  <img alt="Weak tags widget" src="docs/images/widgets/weak-tags-light.png" width="460">
</picture>

- **Shows:** The tags with the lowest solve rate (among tags you have tried at least 6 problems in).
- **Tap opens:** The Problemset, **already filtered on your weakest tag**.
- **Updates:** Every 6 hours in the background, or tap the refresh icon.
- **Tip:** This is the fastest way to decide what to practise tomorrow.

</details>

### Which widget is right for me?

| I want to... | Use |
|---|---|
| Never miss a contest | **Next contest** |
| See my rank and rating without opening anything | **My profile** or **Stats row** |
| Watch my rating over time | **Rating graph** |
| Keep a solving streak | **Streak** |
| See which difficulty I practise most | **Difficulty** |
| Check if I practised this month | **Activity heatmap** |
| Decide what to study next | **Weak tags** (then **Top tags** for your strengths) |

### Looks right on every phone

<div align="center">
  <img src="docs/images/widgets-themes.png" width="92%" alt="Widgets in dark and light mode">
</div>

On Android 12+ the background, tiles and text take their tint from your wallpaper (Material You).
On older versions widgets use a neutral light or dark theme. Both light and dark versions of every
chart are prepared, so switching your phone's theme updates the widgets instantly.

### Refresh schedule

| Widgets | Updated |
|---|---|
| Next contest, My profile | About every 30 minutes |
| Rating graph, Stats row, Streak, Difficulty, Activity heatmap, Top tags, Weak tags | Every 6 hours in the background |
| Any widget | Instantly when you tap its refresh icon, and when you log in or out |

## Install

**Requirements:** Android **7.0 (API 24)** or newer and an internet connection.
Wallpaper-based colours need Android 12+.

1. Download **`Codeforces.apk`** from the [latest release](https://github.com/tirth-patel06/CodeforcesApp/releases/latest) on your phone.
2. Open the file. If Android asks, allow **Install unknown apps** for your browser or file manager.
3. Open the app and **log in to Codeforces** once. The profile widgets use this to know your handle.
4. Add widgets from the home-screen widget picker.

> [!NOTE]
> The APK is built automatically by GitHub Actions from this repository. Each release page links to the workflow run that produced it.

<details>
<summary><b>Troubleshooting</b></summary>

<br>

| Problem | What to try |
|---|---|
| Widget says **Login first** | Open the app, log in to Codeforces, then tap the widget's refresh icon. |
| Widget says **Loading your stats…** | The first load takes 10 to 20 seconds (the API allows one request every 2 seconds). Tap refresh and wait. |
| Widgets do not update | Turn off battery saver for the app, check your internet, and tap the refresh icon. |
| "App not installed" when updating | You installed a build signed with a different key. Uninstall once and install the latest release. |
| Login keeps looping | Codeforces may show a Cloudflare check inside in-app browsers. Try again, or log in once in your phone's browser, then reopen the app. |
| Chart colours look old after a wallpaper change | Tap the refresh icon. Backgrounds update at once, charts on the next refresh. |

</details>

## Updates

When a new build is released, the app shows an **Update available** popup the next time you open it,
with release notes taken from the commit message. Tap **Update**, the APK downloads inside the app,
and Android installs it over the old version. You keep your login and widgets.

```mermaid
sequenceDiagram
    autonumber
    actor Dev as Developer
    participant GH as GitHub Actions
    participant Rel as GitHub Releases
    participant App as CodeforcesApp
    actor User
    Dev->>GH: push to main
    GH->>GH: build and sign the APK
    GH->>Rel: publish "Build N" with Codeforces.apk
    User->>App: opens the app
    App->>Rel: what is the newest build?
    Rel-->>App: Build N and release notes
    App-->>User: "Update available" popup
    User->>App: taps Update
    App->>Rel: downloads the APK
    App-->>User: Android installs the update
```

## How it works

```mermaid
flowchart LR
    subgraph CF["Codeforces"]
        WEB["Website"]
        API["Public API"]
    end
    subgraph PHONE["CodeforcesApp on your phone"]
        WV["In-app browser<br/>(login detection)"]
        JOB["Background job<br/>(WorkManager)"]
        CACHE[("Local cache")]
        WG["Home-screen widgets"]
    end
    WEB --> WV
    WV -- "your handle" --> CACHE
    API --> JOB
    JOB -- "statistics" --> CACHE
    CACHE --> WG
    WG -- "tap" --> WV
```

- **Login detection.** After each page loads, the app reads the Codeforces page header to see whether
  you are logged in and which handle you use. Your password is never seen or stored.
- **Data.** Widgets use the official [Codeforces API](https://codeforces.com/apiHelp). The analysis job downloads
  your submissions and rating history, computes the statistics on your phone and caches the result.
  It spaces requests out to respect the API rate limit.
- **Rendering.** Analysis cards are drawn into bitmaps (a light and a dark version) and the system picks the one
  that matches your theme.
- **Updates.** Every push to `main` is built by GitHub Actions and published as a GitHub Release.

More detail is in [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

### Permissions and privacy

| Permission | Why |
|---|---|
| `INTERNET` | Load Codeforces, call its API, check for updates |
| `REQUEST_INSTALL_PACKAGES` | Install an update that you approved |

No analytics, no ads, no tracking and no account on any other server. Everything the app stores
(your handle and cached statistics) stays on your phone. Read [PRIVACY.md](PRIVACY.md).

## Build from source

<details>
<summary><b>Option A: GitHub Actions (browser only, no Android Studio)</b></summary>

<br>

1. **Fork** this repository and keep it public so the updater can read releases.
2. Push any change, or open **Actions → Build APK → Run workflow**.
3. When the run is green, open **Releases** in your fork and download `Codeforces.apk`.

</details>

<details>
<summary><b>Option B: Android Studio or command line</b></summary>

<br>

Requirements: Android Studio (Koala or newer), or JDK 17 plus the Android SDK 34.

```bash
git clone https://github.com/tirth-patel06/CodeforcesApp.git
cd CodeforcesApp
gradle assembleDebug           # or press Run in Android Studio
# APK: app/build/outputs/apk/debug/app-debug.apk
```

There is no Gradle wrapper in the repository yet. Install **Gradle 8.7**, or run
`gradle wrapper --gradle-version 8.7` once to create `gradlew`. Local builds work without extra
properties; the update checker stays off until `githubRepo` is provided:

```bash
gradle assembleDebug -PbuildNumber=1 -PgithubRepo=tirth-patel06/CodeforcesApp
```

</details>

<details>
<summary><b>Signing key</b></summary>

<br>

Builds are signed so that new versions can install over old ones. A demo key lives in `keystore/`.
**For a public project, use your own private key.** See [docs/SIGNING.md](docs/SIGNING.md).

</details>

<details>
<summary><b>Project structure</b></summary>

<br>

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
├── keystore/                      Demo signing key (replace with your own)
├── docs/                          Architecture, signing guide, images
├── .github/                       Workflow, issue and PR templates, Dependabot
├── LICENSE  NOTICE  LICENSING.md  License, required notice, plain-English summary
└── README.md  CONTRIBUTING.md  CODE_OF_CONDUCT.md  SECURITY.md  PRIVACY.md  CHANGELOG.md
```

</details>

## FAQ

<details>
<summary><b>Is this the official Codeforces app?</b></summary>

<br>

No. CodeforcesApp is an independent, community-made project built on the public Codeforces website and API.
It is not affiliated with, endorsed by or sponsored by Codeforces.

</details>

<details>
<summary><b>Does the app see or store my password?</b></summary>

<br>

No. You log in on the real Codeforces page inside the app. The app only reads the public handle shown in the page header.

</details>

<details>
<summary><b>Why does Android ask me to allow "Install unknown apps"?</b></summary>

<br>

The app is installed from a GitHub release instead of an app store, and the update popup installs new builds the same way.
Android asks once, per app, for permission to install packages.

</details>

<details>
<summary><b>Why does a widget say "Login first"?</b></summary>

<br>

Most widgets show your own data, so they need your handle. Open the app, log in to Codeforces once, and tap the widget's refresh icon.

</details>

<details>
<summary><b>Why is the first load slow?</b></summary>

<br>

The analysis widgets download your whole submission history. The Codeforces API allows one request every 2 seconds,
so the first load takes 10 to 20 seconds. After that, results are cached and widgets draw instantly.

</details>

<details>
<summary><b>Can I turn off update popups?</b></summary>

<br>

The popup only appears when you open the app, and you can tap **Later** to dismiss it. Nothing is installed without your approval.

</details>

<details>
<summary><b>Is it on Google Play?</b></summary>

<br>

Not at the moment. Download it from the [Releases page](https://github.com/tirth-patel06/CodeforcesApp/releases).

</details>

<details>
<summary><b>Can I fork it, change it or use it at my company?</b></summary>

<br>

You can fork and change it for personal and community use if you keep `LICENSE` and `NOTICE`. Selling it, or using it inside a
for-profit business, needs written permission first. See [License](#license) and [LICENSING.md](LICENSING.md).

</details>

<details>
<summary><b>How do I remove it?</b></summary>

<br>

Remove the widgets from your home screen, then uninstall the app. Clearing the app's storage deletes everything it saved.

</details>

## Known limitations

- Login detection reads the Codeforces page layout. If the site changes it, widgets may keep saying "Login first" until the app is updated.
- Codeforces may show a Cloudflare check inside in-app browsers.
- After a wallpaper change, widget backgrounds update immediately, but chart colours refresh on the next update.
- Heatmap counts accepted *submissions*, not unique problems.

## Roadmap

| Status | Item |
|:--:|---|
| ✅ | Nine home-screen widgets with light, dark and Material You colours |
| ✅ | Profile analysis: rating, difficulty, heatmap, streak, top and weak tags |
| ✅ | In-app update popup backed by GitHub Releases |
| 🚧 | Contest reminder notifications |
| 🚧 | Rating-change notification after a contest |
| 💡 | More widgets: virtual contests, friends' standings, daily problem |
| 💡 | Settings screen (refresh interval, widget options) |
| 💡 | Translations |
| 💡 | Real phone screenshots in this README |
| 💡 | Gradle wrapper (`gradlew`) in the repository |

Have an idea? [Open a feature request](https://github.com/tirth-patel06/CodeforcesApp/issues/new/choose).

## Contributing

Contributions are welcome. Start with [CONTRIBUTING.md](CONTRIBUTING.md) and please follow the
[Code of Conduct](CODE_OF_CONDUCT.md). Found a security problem? See [SECURITY.md](SECURITY.md).

```mermaid
flowchart LR
    A["Fork"] --> B["Create a branch"] --> C["Make your change"] --> D["Open a pull request"] --> E["Build passes"] --> F["Merged and released"]
```

<a href="https://github.com/tirth-patel06/CodeforcesApp/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=tirth-patel06/CodeforcesApp" alt="Contributors" height="48">
</a>

## Star history

<a href="https://star-history.com/#tirth-patel06/CodeforcesApp&Date">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=tirth-patel06/CodeforcesApp&type=Date&theme=dark">
    <img alt="Star history chart" src="https://api.star-history.com/svg?repos=tirth-patel06/CodeforcesApp&type=Date" width="620">
  </picture>
</a>

## License

Licensed under the **[PolyForm Noncommercial License 1.0.0](LICENSE)**.

| ✅ Free, no permission needed | ❌ Needs written permission first |
|---|---|
| Personal use and learning | Selling the app or a modified version |
| Modifying it for your own use | Paid, ad-supported or subscription products |
| Sharing it for free, with notices kept | Use inside a for-profit company's business |
| Schools, research, charities, government | Removing notices or claiming it as your own |

**Attribution is part of the license.** Every copy or fork must keep [`LICENSE`](LICENSE) and [`NOTICE`](NOTICE),
including the `Required Notice:` line that links to this repository. Forks should also say
"Based on https://github.com/tirth-patel06/CodeforcesApp" in their README.

**Commercial use?** Ask first: open an issue or write to 2006tirthpatel@gmail.com. Details are in [LICENSING.md](LICENSING.md).

> [!NOTE]
> This is a *source-available* license. It does not allow commercial use, so it is not an OSI "open source" license.
> The code is public and free for everyone to use and learn from.

## Credits and data source

This project exists because of **[Codeforces](https://codeforces.com)**. Full credit and thanks go to the Codeforces team and
community for the platform, the contests and the public API that make this app possible.

- All contest, rating, submission and profile data shown in the app and widgets comes from the **Codeforces website and its public API**
  ([API help](https://codeforces.com/apiHelp)). This project does not own that data and does not store it anywhere except on your own phone.
- The in-app browser shows the real Codeforces website. Logging in happens on Codeforces itself.
- The name "Codeforces" is used only to **describe what the app works with**. It does not mean this project is made, run or approved by Codeforces.
- This project does not use the Codeforces logo or artwork. The launcher icon is original.
- If Codeforces (or its owners) ask for a change to the name, wording or behaviour of this project, we will respond promptly and make the change.

## Disclaimer

This is an **independent, community-made** project. It is not affiliated with, endorsed by, or sponsored by Codeforces.
"Codeforces" is a trademark of its respective owner. The app uses the public website and API according to their terms.
Please use it responsibly and respect the API rate limits.

The software is provided "as is", without warranty. See the [license](LICENSE).

## Acknowledgements

- [Codeforces](https://codeforces.com) for the platform and its public API.
- The Kotlin and AndroidX teams.
- [PolyForm Project](https://polyformproject.org) for the license.
- [Shields.io](https://shields.io), [contrib.rocks](https://contrib.rocks) and [Star History](https://star-history.com) for the badges and charts.
- Everyone who reports bugs, suggests ideas and contributes code.

<div align="center">

<br>

**If this app helps your practice, a ⭐ on the repository helps others find it.**

<sub>Made by <a href="https://github.com/tirth-patel06">Tirth Patel</a></sub>

</div>
