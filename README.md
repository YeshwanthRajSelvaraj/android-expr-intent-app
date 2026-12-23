# Quick Tools

Evaluate a short expression and hand a web address to the browser without embedding a web engine.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/quick-tools-android-app/releases/tag/lab-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

An implicit intent asks Android to find an installed app that can handle a URI. Calculator arithmetic runs locally.

```mermaid
flowchart TD
    A["Keypad or URL field"] -->|User Input / Trigger| B["MainActivity"]
    B -->|Validation & Processing| C["Expression parser or ACTION_VIEW"]
    C -->|Persistence / System Output| D["Numeric result or browser chooser"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![CalculatorBrowser annotated](docs/CalculatorBrowser-annotated.png) | ![CalculatorBrowser result](docs/CalculatorBrowser-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Expression Display | Shows the live arithmetic expression and evaluated result. |
| **2** | Calculator Keypad | Inputs operands and operators into the local expression evaluator. |
| **3** | Target URL Field | Accepts a web address or quick-chip preset for browser handoff. |
| **4** | Open Website (ACTION_VIEW) | Dispatches an implicit Intent with ACTION_VIEW to the system browser. |


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.lab.quicktools` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/quick-tools-android-app.git
cd quick-tools-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Tap 7 + 5 = and expect 12. Try division by zero and check for an error. Enter example.org and open it. A browser and network access are needed for the last step.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

### Source Provenance

Reconstructed from the standalone Android APK using its Java bytecode and layout resources, with build files and manifest recreated cleanly.

Debug builds are provided for local testing and verification.
