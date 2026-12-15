# Security policy

## Supported versions

Only the **latest release** receives fixes. Please update before reporting.

## Reporting a vulnerability

**Do not open a public issue for security problems.**

Report privately using one of these:

1. GitHub: **Security → Report a vulnerability**
   (https://github.com/tirth-patel06/codeforces-app/security/advisories/new)
2. Email: **2006tirthpatel@gmail.com** with the subject "Security: CodeforcesApp"

Please include what you found, how to reproduce it, and the app build number.
You can expect an answer within about **7 days**. We will keep you updated, fix the problem
as quickly as we can, and credit you in the release notes if you wish.

## Scope

In scope: the app's code, its update mechanism, widgets, and the build workflow.
Out of scope: problems in Codeforces itself (report those to Codeforces), and problems that
need a rooted or already-compromised phone.

## About the signing key

The repository contains a **demo** signing key (`keystore/`) so the project builds out of the box.
Anyone can use it, so builds signed with it are not trustworthy for distribution. The official
releases should be signed with a private key stored in GitHub Secrets. See
[docs/SIGNING.md](docs/SIGNING.md).

## Good practice for users

- Install the app only from this repository's **Releases** page.
- Never share your Codeforces password or cookies in issues.
