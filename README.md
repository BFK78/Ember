# Ember 🔥

An Android multiple-choice quiz app built with Jetpack Compose. Load 10 questions, answer them one at a time with instant right/wrong reveals, build a correct-answer streak, and see your results.

Ember is a dark-only, "calm near-black study environment" — a restrained palette where bold colour is spent almost entirely on the streak flame.

---

## Features

- **Splash + loading** — a system splash screen on launch, then a loading indicator while the 10 questions are prepared.
- **Question flow** — one question with four options at a time. Tapping an option:
  - reveals the correct answer **and** your pick (colour-coded),
  - fires haptic feedback (a confirm tap for right, a distinct error buzz for wrong),
  - auto-advances to the next question after a short countdown (shown as a filling ring).
- **Skip** — advances immediately without answering.
- **Streak system** — consecutive correct answers build a streak. At 3 the streak "ignites": a celebration banner + on-fire footer + a glowing flame badge. Any wrong answer resets it to 0 with a visible "streak reset" note.
- **Progress** — a per-question progress bar and a row of dots that track correct / missed / current / upcoming questions.
- **Results screen** — score (correct / total) in a circular gauge, plus longest streak and skipped count, and a **Restart** action that resets everything back to question 1.
- **Polish** — spring/animated transitions throughout, edge-to-edge layout, a custom design system, externalised strings, and a bespoke ember-flame launcher icon.

---

## Tech stack

| Area | Choice |
|------|--------|
| UI | Jetpack Compose + Material 3 |
| Architecture | MVI + Clean Architecture |
| Async | Kotlin Coroutines + Flow |
| DI | Hilt (KSP) |
| Navigation | Navigation Compose |
| Serialization | kotlinx.serialization |
| Splash | Core SplashScreen API |
| Language / build | Kotlin 2.2, Gradle Kotlin DSL + version catalog |

`minSdk 24` · `targetSdk 36` · `compileSdk 37` · Compose BOM `2026.02.01`

---

## Architecture

The app follows **MVI + Clean Architecture** in three layers, plus a shared **core** module for the design system. Dependencies point inward: `presentation → domain ← data`, and everything may depend on `core`, but `core` depends on no feature.

```
com.example.ember
├── EmberApp.kt                 # @HiltAndroidApp entry point
├── MainActivity.kt             # edge-to-edge host, sets EmberTheme + NavHost
│
├── data/                       # framework + IO details
│   ├── datasource/             # QuizApi + FakeQuizApi (reads bundled JSON, simulated latency)
│   ├── dto/                    # QuestionDto (@Serializable)
│   ├── mapper/                 # DTO → domain mapping
│   └── repository/             # QuizRepositoryImpl (+ in-memory cache)
│
├── domain/                     # pure Kotlin, no Android deps
│   ├── model/                  # Question, AnswerOutcome
│   ├── repository/             # QuizRepository interface
│   └── usecase/                # EvaluateAnswerUseCase (streak + scoring rules)
│
├── presentation/               # Compose UI + MVI state holders
│   ├── navigation/             # EmberNavHost, routes
│   ├── question/               # ViewModel, State/Intent/Effect, Route, Screen, Content
│   └── results/                # ViewModel, Route, Screen
│
├── core/                       # cross-cutting, shared by all features
│   ├── theme/                  # colours, typography, shapes, spacing (CompositionLocals)
│   └── components/             # reusable Ember* composables
│
└── di/                         # Hilt modules (DataModule)
```

### MVI, concretely (question screen)

- **State** — a single immutable `QuestionState` is the source of truth, exposed as a `StateFlow`.
- **Intent** — the only way to mutate state: `Load`, `SelectOption(index)`, `Skip`.
- **Effect** — one-shot events modelled explicitly: `NavigateToResults(...)` (emitted after Q10).
- `QuestionViewModel` reduces intents into new states and delegates streak/scoring to the use case.
- **Stateful/stateless split** — `QuestionRoute` collects state and wires callbacks; `QuestionScreen`/`QuestionScreenContent` are stateless and preview-friendly. A mapper turns `QuestionState` into a UI-facing `QuestionUiState`.

### Where the logic lives

- **`EvaluateAnswerUseCase`** owns the real business rules (streak increment/reset, longest-streak tracking, ignite-at-3), so it's covered by fast JVM unit tests.
- Trivial pass-throughs use the repository directly (no ceremony use cases). E.g. `ResultsViewModel` just reads nav args into its state.

---

## Key implementation details

- **Data loading** — `FakeQuizApi` parses a bundled `assets/questions.json` into `List<QuestionDto>` with a simulated network delay; `QuizRepositoryImpl` maps to domain models and caches the first successful load so **Restart is instant** (no re-fetch). The `QuizApi` interface is the single seam to swap in a real network source later. *(See "Notes & scope" below.)*
- **DI** — `DataModule` binds the repository with `@Binds` (constructor-injected impl) and provides the API/JSON with `@Provides`; everything is a `@Singleton` so the cache survives a Restart.
- **Design system** — theme tokens (colours, type scale, shapes, spacing) are exposed via `staticCompositionLocalOf` and consumed as `MaterialTheme.emberColors` / `emberType` / etc., keeping feature screens visually consistent and free of ad-hoc styling.
- **Animations** (all standard Compose, kept cheap):
  - progress bar springs to each new value,
  - the current streak dot pulses via an infinite transition,
  - the celebration banner glow breathes,
  - the footer morphs between *Skip* and *auto-advance* via `AnimatedContent`,
  - banners enter/exit with `AnimatedVisibility`,
  - the auto-advance countdown ring is a linear `Animatable`, owned by the screen (not the MVI state) so per-frame recomposition stays local to the footer.
- **Haptics** — `LocalHapticFeedback` with `HapticFeedbackType.Confirm` (correct) and `Reject` (wrong). No `VIBRATE` permission; respects system haptic settings.
- **Edge-to-edge** — each screen is a `Scaffold` whose `containerColor` paints the full-bleed dark background and whose `innerPadding` supplies real status/navigation-bar insets, so content never sits under the system bars.
- **Internationalisation** — all user-facing copy lives in `strings.xml` (with `%d`/`%s` placeholders for counts and answers); no hardcoded UI strings.
- **Launcher icon** — a custom adaptive icon using the ember flame on a dark gradient, with a monochrome (themed-icon) layer and a vector fallback for pre-API-26 devices.

---

## Build & run

Use the Gradle wrapper (or open the project in Android Studio and Run).

```bash
./gradlew assembleDebug        # build debug APK
./gradlew installDebug         # build + install on a connected device/emulator
./gradlew test                 # JVM unit tests
./gradlew lint                 # Android lint
```

> On Windows, use `.\gradlew.bat` with the same tasks.

---

## Testing

- **`EvaluateAnswerUseCaseTest`** — JVM unit tests covering the streak rules: extend below threshold, ignite at 3, reset on wrong while preserving longest, and growth past a previous best.

Because the streak/scoring logic lives in the pure `domain` layer, it's verified without an emulator.

---

## Notes & scope

- **Question source.** The spec references a remote JSON gist. This build ships the same schema as a bundled asset (`assets/questions.json`) read through a simulated-latency `FakeQuizApi`. The `QuizApi` / `QuizRepository` abstraction is deliberately network-agnostic, so switching to a real HTTP source is a data-layer change only (implement `QuizApi`, add the `INTERNET` permission) with no impact on domain or UI.
- **Design.** The mockups in the spec were treated as inspiration; the visual system (dark theme, ember accent, streak treatment) is original.
