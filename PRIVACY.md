# Privacy

**Short version:** the app has no accounts, no ads, no analytics and no server of its own.
Nothing you do is sent to the developer.

## What the app stores on your phone

| Data | Why | Where |
|---|---|---|
| Your Codeforces handle (only the public name shown on the site) | So widgets know whose profile to show | App storage on your phone |
| Cached statistics (rating history, solved counts, tags) | So widgets load instantly and work offline | App storage on your phone |
| Login session (cookies) | Keeps you logged in to Codeforces inside the in-app browser | Android WebView storage, inside the app |
| Time of the last update check | Avoid checking too often | App storage on your phone |
| Downloaded update file (temporary) | Installing an update | App cache, deleted later |

Your **password is never read or stored** by the app. You type it into the real Codeforces page.

## What the app sends over the network

| Destination | Purpose |
|---|---|
| `codeforces.com` | The website in the app, and its public API (contests, your public profile and submissions) |
| `userpic.codeforces.org` | Your public avatar |
| `api.github.com`, `github.com`, GitHub download hosts | Checking for and downloading updates from this repository's Releases |

These services see your IP address and normal request data, like any website. See their own
privacy policies. The app does not send your data anywhere else.

## Your control

- **Delete everything:** clear the app's storage in Android settings, or uninstall the app.
- **Log out:** use the Codeforces website's logout inside the app. Widgets return to "Login first".
- **Stop updates:** the update popup only appears when you open the app. Tap **Later**.

## Children

The app does not knowingly collect personal data from anyone. It shows the Codeforces website,
which has its own rules and age requirements.

## Changes

If this policy changes, the change will be listed in [CHANGELOG.md](CHANGELOG.md).

Questions: **2006tirthpatel@gmail.com**.
