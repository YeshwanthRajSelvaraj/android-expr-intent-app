# Quick Tools

Evaluate a short expression and hand a web address to the browser without embedding a web engine.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-expr-intent-app/releases/tag/lab-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

An implicit intent asks Android to find an installed app that can handle a URI. Calculator arithmetic runs locally.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        K["Calculator Keypad"]
        U["URL Input & Quick Chips"]
    end
    subgraph Core["Application Layer"]
        M["MainActivity Controller"]
        P["Expression Evaluator"]
        I["Intent Builder (ACTION_VIEW)"]
    end
    subgraph Out["System / Output"]
        R["Live Result Display"]
        B["External Browser Chooser"]
    end
    K --> M --> P --> R
    U --> M --> I --> B
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components |
| **Core APIs & Libraries** | Local Expression Parser, Implicit Intent (ACTION_VIEW) |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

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


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.lab.quicktools` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-expr-intent-app.git
cd android-expr-intent-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Tap 7 + 5 = and expect 12. Try division by zero and check for an error. Enter example.org and open it. A browser and network access are needed for the last step.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

### Source Provenance

Reconstructed from the standalone Android APK using its bytecode and layout resources, with Gradle build files and manifests recreated cleanly.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
