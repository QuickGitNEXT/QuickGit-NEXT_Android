# QuickGitNEXT-jvm

Git client for Android and desktop, in Kotlin, from one repository.

| Module | Used by | Contents |
| --- | --- | --- |
| `app` | Android | Phone, tablet and Chromebook app |
| `wear` | Android | Wear OS companion |
| `desktop` | Desktop | Compose Multiplatform app (Linux, Windows) |
| `chrome-shell` | Both | Shared UI components and themes |
| `shared-data` | Both | GitHub, GitLab, Gerrit, LFS and Markdown |
| `shared-markdown-ui` | Both | Markdown renderer (source folder, not a module) |
| `git-core` | Both | Git models, cancellable I/O, caching |

## Build

Needs JDK 17, Gradle 8.11.1 (no wrapper is committed) and an Android SDK. The SDK is
needed for desktop builds too, because `chrome-shell` has an Android target.

    gradle :app:assembleDebug :wear:compileDebugKotlin
    gradle :desktop:run

## Release

Run a workflow from the Actions tab and enter a version such as `2.7.0`.

| Workflow | Tag | Release title |
| --- | --- | --- |
| `QuickGitNEXT-jvm-android` | `V2.7.0A` | `QuickGitNEXT-jvm-android 2.7.0` |
| `QuickGitNEXT-jvm-desktop` | `V2.7.0D` | `QuickGitNEXT-jvm-desktop 2.7.0` |

Android needs these Actions secrets: `SIGNING_KEYSTORE_BASE64`, `SIGNING_STORE_PASSWORD`,
`SIGNING_KEY_ALIAS`, `SIGNING_KEY_PASSWORD`.

The in-app updaters read releases from `QuickGitNEXT/QuickGit-NEXT`. To publish elsewhere,
change `OWNER` and `REPO` in `AppUpdateManager.kt` and `DesktopAppUpdateManager.kt`.
