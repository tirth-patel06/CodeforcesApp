# Signing key guide

Android installs an update over an existing app **only if both are signed with the same key**.
That is why every build must use a stable key instead of a new random one.

## The demo key (default)

The folder `keystore/` contains a demo key (password `android`, alias `codeforces`) so the
project builds right after cloning and in forks. **It is public.** Anyone can sign an app with it,
so do not rely on it for the official releases of a public project.

## Recommended: use your own private key

Do this once, ideally **before** many people install the app.

### 1. Create the key (on your computer)

You need `keytool` (included with Android Studio and every JDK).

```bash
keytool -genkeypair -v -keystore release.keystore -alias codeforces \
  -keyalg RSA -keysize 2048 -validity 36500
```

Choose strong passwords and **back up the file and the passwords somewhere safe**.
If you lose them you can never publish an update that installs over existing installs.

### 2. Convert it to text

| System | Command |
|---|---|
| Linux | `base64 -w0 release.keystore` |
| macOS | `base64 -i release.keystore` |
| Windows (PowerShell) | `[Convert]::ToBase64String([IO.File]::ReadAllBytes("release.keystore"))` |

### 3. Add four repository secrets

GitHub → **Settings → Secrets and variables → Actions → New repository secret**

| Secret | Value |
|---|---|
| `KEYSTORE_BASE64` | the long text from step 2 |
| `KEYSTORE_PASSWORD` | the keystore password |
| `KEY_ALIAS` | `codeforces` (or the alias you chose) |
| `KEY_PASSWORD` | the key password |

### 4. Remove the demo key

Delete the `keystore/` folder from the repository and commit. The workflow now signs every build
with your private key. Builds from forks and pull requests have no access to your secrets and
fall back to Android's default debug key, which is fine for testing.

### 5. Reinstall once

The new key differs from the demo key, so **uninstall the old app once** and install the new one.
After that, all updates install normally.

## Local builds with your key

Set the same names as environment variables before running Gradle:

```bash
export KEYSTORE_PATH=/path/to/release.keystore
export KEYSTORE_PASSWORD=...
export KEY_ALIAS=codeforces
export KEY_PASSWORD=...
gradle assembleDebug
```

Never commit `release.keystore`, `*.jks`, or passwords. They are already in `.gitignore`.
