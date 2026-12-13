# NightHaven Engineering Rules (`AGENTS.md`)

## Toolchain & Verification
- **Build + Unit Tests**:
  `$env:JAVA_HOME='D:\jdk21'; $env:ANDROID_HOME='D:\Android\sdk'; $env:GRADLE_USER_HOME='D:\cache\.gradle'; D:\gradle-8.12.1\bin\gradle.bat testDebugUnitTest assembleRelease --no-daemon`
- **Real-Device Hot Update (Redmi K70E)**:
  `D:\Android\sdk\platform-tools\adb.exe -s GMCIN7AYW865Q8KN install -r app\build\outputs\apk\release\app-release.apk`
- Keep pure Kotlin business logic in `domain/` with JUnit 4 unit tests (zero Android framework deps).

## Non-Negotiable Product Invariants
- **Physical Air-Gap**: Never add `android.permission.INTERNET` or set `canRetrieveWindowContent="true"`.
- **HyperOS Gestures**: Never register `CATEGORY_HOME`; keep Sanctuary in `TYPE_APPLICATION_OVERLAY` (`fitInsetsTypes = 0`).
- **Safety & Anti-Shame**: Incoming cellular/emergency/VoIP calls must always bypass overlays; never add punitive streak resets.

## Git & Release Discipline
- **Atomic Local Commits**: Immediately after every verified feature slice (tests green + release build + ADB smoke check), create a clean, compilable local `git commit` so any change can be reverted cleanly.
- **Explicit Publish Gate**: Never `git push`, tag, or publish a GitHub Release until the user confirms real-device testing.
- **Secrets**: Never commit `keystore.properties` or `.jks` files.
