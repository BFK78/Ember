# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

**Ember** is an Android MCQ quiz app (currently a fresh Android Studio Compose template — the quiz app is being built out from scratch). The full assignment spec lives in `specs/R0-MCQ_Quiz.docx`.

### What the app must do (from the spec)
- **Launch & load:** on start, fetch/parse a JSON list of 10 questions into `List<Question>` (each = text + four options + correct answer). Show a splash/loading indicator while data is prepared.
  - JSON source: `https://gist.githubusercontent.com/dr-samrat/53846277a8fcb034e482906ccc0d12b2/raw`
- **Question screen:** show current question + four options. Tapping an option reveals both the correct answer and the user's pick, then auto-advances after ~2s. A **Skip** action advances immediately.
- **Streak logic:** track consecutive correct answers; light up a streak badge at 3; any wrong answer resets to 0. Make it engaging.
- **Results screen (after Q10):** show correct/total, longest streak, optionally skipped count. Offer **Restart** (reset all counters, back to Q1).
- **UX bar is high:** animations, gestures (e.g. swipe to navigate), consistent colors/typography/spacing, Material components, accessibility. Delight matters — this is a graded take-home.

The design images in the spec are inspiration only, not a constraint.

## Architecture (agreed conventions — follow these)

The app follows **MVI + Clean Architecture**. When building features, keep three distinct layers:

- **data** — Room entities/DAOs, the JSON/network source, DTOs, and repository *implementations*. Maps DTO/entity ↔ domain models here.
- **domain** — pure Kotlin: domain models, repository *interfaces*, and use cases. No Android/framework deps.
- **ui/presentation** — Compose screens + MVI state holders (ViewModel exposing a single immutable `State`, receiving `Intent`/`Event`, emitting one-shot effects).

Alongside the three feature layers there is a **core** module that sits outside all of them and is shared by every feature. It holds the design system and theming — colors, typography, spacing, reusable Compose components, and other cross-cutting building blocks — so features stay visually consistent. Core must not depend on any feature; features (and their layers) depend on core.

Key rules for this codebase:
- **Use cases only when there is real business logic** (streak calculation, scoring, quiz progression, etc.). Do **not** create a use case that merely delegates a call to a repository — in that case the ViewModel talks to the repository directly.
- MVI: each screen has one immutable state object, intents are the only way to mutate it, and side effects (navigation, timed auto-advance) are modeled explicitly, not done ad hoc in composables.
- Use modern Android/Kotlin throughout: Coroutines + Flow, Room for persistence, and the standard Compose/Material3 stack already present.

## Current state of the repo

- Single Gradle module `:app`, package/namespace `com.example.ember`.
- Only the template exists: `MainActivity.kt` (a `Greeting` composable) and `ui/theme/`. No feature code, DI, networking, or persistence yet.
- **Dependencies must be added as you go.** The version catalog `gradle/libs.versions.toml` currently has only Compose/Material3/lifecycle/test libs — Room, a networking/JSON stack (e.g. Retrofit/Ktor + kotlinx.serialization/Moshi), a DI framework (e.g. Hilt), and `kotlinx-coroutines` are **not** present and need adding there (declare versions + libs in the catalog, then reference via `libs.*`, matching the existing style).
- Build config uses Gradle Kotlin DSL with the version-catalog pattern; `minSdk 24`, `targetSdk`/`compileSdk 36`, Java 11, Kotlin 2.2, Compose compiler via the `kotlin-compose` plugin.

## Commands

Use the Gradle wrapper. In this environment the Bash tool works with `./gradlew`; from PowerShell use `.\gradlew.bat` (same tasks).

```bash
./gradlew assembleDebug              # build debug APK
./gradlew installDebug               # build + install on connected device/emulator
./gradlew test                       # JVM unit tests (app/src/test)
./gradlew test --tests "com.example.ember.SomeTest"   # single unit test class
./gradlew connectedAndroidTest       # instrumented tests (needs device/emulator)
./gradlew lint                       # Android lint
./gradlew build                      # full build incl. checks
```

Put pure logic (streak/scoring/progression) in the `domain` layer so it can be covered by fast JVM unit tests in `app/src/test` without an emulator.
