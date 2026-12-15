# Changelog

All notable changes are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Builds are numbered automatically by GitHub Actions (Release "Build N").

## [Unreleased]

### Added
- Open-source release: PolyForm Noncommercial 1.0.0 license, NOTICE, LICENSING guide.
- README, CONTRIBUTING, Code of Conduct, Security policy, Privacy policy, architecture and signing docs.
- Issue forms, pull request template, Dependabot configuration.
- Optional private signing key through GitHub Secrets.
- Credits section crediting Codeforces and its public API.

### Fixed
- CI checkout now works with this SHA-256 repository (actions/checkout v7).

### Changed
- Releases are published only from the `main` branch. Pull requests build but do not release.

## Earlier work (before the first public release)

### Added
- Android app that wraps the Codeforces website (WebView, pull-to-refresh, back navigation).
- Home-screen widgets: **Next contest** and **My profile**, with login detection ("Login first").
- Analysis widgets built from your submission history: **Rating graph**, **Stats row**, **Streak**,
  **Difficulty**, **Activity heatmap**, **Top tags**, **Weak tags**.
- Widget names and preview images in the widget picker.
- Material You (wallpaper) colours and automatic light/dark mode for all widgets.
- In-app **Update available** popup with download and install, backed by GitHub Releases.
- Stable signing key so updates install over older versions.
