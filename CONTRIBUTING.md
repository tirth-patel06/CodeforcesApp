# Contributing

Thank you for helping! Bug reports, ideas, documentation fixes and code are all welcome.
By taking part you agree to follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Ways to help

- **Report a bug** using the *Bug report* issue form.
- **Suggest a feature or widget** using the *Feature request* form.
- **Improve the docs**, fix typos, add real screenshots or translations.
- **Send code**, see below.

## Before you start

1. Search existing issues and pull requests.
2. For anything bigger than a small fix, **open an issue first** so we can agree on the approach.
3. Read [LICENSING.md](LICENSING.md). This project is free for noncommercial use and cannot be sold.

## Development setup

You can work in Android Studio, or only with a browser and GitHub Actions:

1. Fork the repository and create a branch: `git checkout -b fix/short-description`.
2. Make your change.
3. Open a pull request. The **Build APK** workflow must pass (it runs on every pull request).
4. Download the APK from the workflow run to test on your phone.

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) for how the code is organised.

## Code guidelines

- Kotlin, 4-space indentation (see `.editorconfig`).
- Keep widgets **light**: no heavy work on the main thread, and use WorkManager for network jobs.
- Respect the Codeforces API limit of **one request per two seconds**.
- Colours must work in **light and dark** mode. Use the `widget_*` colour resources or `Palette`.
- Do not add trackers, ads, analytics or other network destinations without discussion.
- Start new Kotlin files with the header:

  ```kotlin
  // SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
  // See LICENSE and NOTICE in the repository root.
  ```
- Update [CHANGELOG.md](CHANGELOG.md) under **Unreleased**.

## Commit messages and releases

Every push to `main` is built and published as a release, and **the commit message becomes the
"What's new" text in the app's update popup**. Write short, clear messages, for example:
`Add streak widget`, `Fix login detection after site update`.

## Pull request checklist

The pull request template lists everything. In short: it builds, you tested it, you updated the
changelog, and you accept the contributor terms below.

## Contributor terms

By submitting a contribution (pull request, patch, issue attachment with code, etc.) you confirm that:

1. You wrote it yourself, or you have the right to submit it.
2. You license your contribution under the same
   **[PolyForm Noncommercial License 1.0.0](LICENSE)** as the rest of the project.
3. You grant the project maintainer a perpetual, worldwide, non-exclusive, royalty-free,
   irrevocable license to use, modify, sublicense and distribute your contribution as part of the
   project, **including under separate commercial license agreements** that the maintainer may
   grant. This allows commercial-permission requests to be answered without asking every contributor.
4. You keep the copyright in your contribution, and you are credited in the project history.

If you do not agree with these terms, please do not submit code (issues and ideas are still welcome).

*These terms are a plain-language agreement, not legal advice.*
