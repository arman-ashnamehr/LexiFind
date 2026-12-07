# LexiFind

LexiFind is a native Android app for finding vocabulary and educational content in a personal image collection. Image discovery, OCR, indexing, and search are planned to run on-device; personal images and OCR text are not uploaded.

## Project status

The Kotlin/Compose Android project is in `android/`, using package `com.lexifind.app` and a single application module. Project Foundation sub-milestones 1.1–1.5 are complete. Product workflows such as gallery discovery, OCR, and search have not started; see the [roadmap](docs/ROADMAP.md).

## Development environment

The current verified Windows development environment is recorded in [TECH_STACK.md](docs/TECH_STACK.md). It uses Android Studio, the repository's Gradle wrapper, JDK 25 for the Gradle daemon, and Android SDK platform 37. The app targets API 37 and supports API 26+. Use Android Studio's SDK Manager to install the matching SDK platform and platform tools on another workstation. Open `android/` as the Android Studio project and let Studio generate its local `local.properties`; that file contains a machine-specific SDK path and should not be edited or committed.

## Build and verification

Run these PowerShell commands from the repository root:

```powershell
Set-Location .\android
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:lintDebug
.\gradlew.bat :app:assembleRelease
```

The release build currently creates an unsigned APK because no release signing configuration is set. It is suitable for checking compilation, resource shrinking, and packaging; it is not a distributable or installable signed release. Never put signing keys or passwords in the repository.

## Physical device

On the phone, enable Developer options and USB debugging, connect it, and approve the computer's authorization prompt. Then, from `android/`:

```powershell
adb devices -l
.\gradlew.bat :app:installDebug
adb shell am start -n com.lexifind.app/.MainActivity
```

Confirm the device is listed with state `device`. If more than one device is connected, use `adb -s <serial>` with the intended device for install and launch commands.

## Android emulator

In Android Studio, use **Tools → Device Manager** to create and start an Android Virtual Device with an API level of at least 26. Then confirm it appears in `adb devices -l` and use the same `installDebug` and Activity launch commands as for a physical device. Use an API 37 image when checking behavior against the current target SDK; use lower supported API images when validating minimum-version behavior.

## Recommended milestone verification

From `android/`, run debug assembly, JVM unit tests, Android lint, and release assembly in that order. Review every failure and warning rather than suppressing findings to obtain a clean report. When a milestone affects Android framework behavior or UI, install and launch on an available emulator or device; run `:app:connectedDebugAndroidTest` when relevant instrumented tests exist and a device is available. See the [testing strategy](docs/TESTING_STRATEGY.md) for test placement and responsibilities.

## Project documentation

- [Product brief](docs/PRODUCT_BRIEF.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Technology stack](docs/TECH_STACK.md)
- [Roadmap](docs/ROADMAP.md)
- [Foundation plan](plans/MILESTONE_01_FOUNDATION.md)
- [Testing strategy](docs/TESTING_STRATEGY.md)
- [Decision records](docs/decisions/)
