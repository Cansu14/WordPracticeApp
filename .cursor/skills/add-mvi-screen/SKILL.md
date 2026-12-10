---
name: add-mvi-screen
description: Add a Compose Multiplatform screen with MVI (intent, state, reducer, ViewModel, UI, navigation). Use when creating a new destination, feature screen, or tab content.
---

# Add an MVI screen

Use this skill for every new screen. Do not drop a Composable that calls repositories or HTTP clients directly.

## Checklist

1. **Intent** — sealed class extending `Reducer.Intent` (`Opened`, `SubmitClicked`, `LoadFailed`, result intents like `SaveSucceeded`).
2. **State** — `@Immutable` data class extending `Reducer.State`. If the screen has mutually exclusive lifecycle phases, model them as **one sealed `{Feature}Status` field**, not separate booleans — see "State shape" below.
3. **Effect** — sealed class extending `Reducer.Effect` for one-shot UI (navigation, etc.).
4. **Reducer** — class implementing `Reducer<Intent, State, Effect>`; pure `reduce(state, intent): Pair<State, Effect?>`; no I/O.
5. **ViewModel** — class extending `BaseViewModel<Intent, State, Effect>`; inject `*UseCaseImpl` from Koin; async work feeds result intents via `sendIntent()`.
6. **UI** — `koinViewModel()`, `collectAsStateWithLifecycle()`, `sendIntent()`, collect `effect` for navigation. Dispatch on `state.status` with an **exhaustive `when`** to one stateless composable per case — see "Screen composition" below.
7. **Koin** — register reducer `factory` and `viewModel` in `di/PresentationModule.kt`.
8. **Nav** — register the destination in `presentation/root/AppRoot.kt` and add a route constant in `AppRoute`.

Put ViewModel types under `presentation/<feature>/viewmodel/`. Follow `.cursor/rules/architecture.mdc`.

## State shape

- No boolean soup: use a sealed `{Feature}Status` when phases are mutually exclusive.
- Reference: `presentation/home/viewmodel/HomeStatus.kt` (`Loading` / `Ready`).
- State holds **raw** values or **phase enums**, never pre-formatted display strings.

## Screen composition

- Split into **one stateless composable per `status` case** (e.g. `{Feature}Loading`, `{Feature}Content`), dispatched from `{Feature}Screen`.
- Case composables take only the **primitive values they need** — never the whole `{Feature}State`.
- Shared chrome only when **2+ cases** use it.
- Every case composable gets a `@Preview` (wrapped in `WordPracticeTheme { }`).
- Reference: `presentation/home/` — `HomeScreen` + `HomeLoading` / `HomeContent`.

## UI strings

- Add new copy to `presentation/i18n/UiStrings.kt` for **every** supported `UiLanguage` (currently `en` / `tr`).
- **Case composables** read copy via **`LocalUiStrings.current`** — do not pass labels/titles as `String` parameters from `{Feature}Screen`.
- **Derived copy** (errors, counts): `fun UiStrings.{feature}…()` in `presentation/i18n/{Feature}Ui.kt`; state keeps enums only.
- `@Preview`: `CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English))` when outside `AppRoot`.
- No user-facing literals in reducers, ViewModels, or state defaults.

## UI locks for every screen

- **Color tokens:** `WordPracticeTheme.colors.<token>` — never `#hex` or `Color(0x…)` in screen code; never branch on light/dark.
- **48 dp taps:** every tappable control is at least 48×48 dp.
- **start/end, not left/right:** use RTL-safe modifiers.