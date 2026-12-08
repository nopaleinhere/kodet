---
name: kodet-dev
description: >-
  Use this skill when adding new features, screens, Gradle modules, ViewModels,
  navigation routes, Koin DI modules, platform implementations, or UI components
  in the Kodet Kotlin Multiplatform (Android & iOS) codebase so all additions
  strictly follow existing project architecture and design rules.
---

# Kodet Development Skill

Follow these rules and workflows whenever extending or modifying the **Kodet** Kotlin Multiplatform (KMP + Compose Multiplatform) application.

## Core Project Rules

1. **Multi-Module Architecture**
   - Keep shared infrastructure in `:core:*` (`common`, `model`, `ui`, `datastore`, `database`) and product capabilities in `:feature:*` (`scan`, `write`, `overview`, `history`, `settings`).
   - Feature modules may depend on `:core:*` modules, never on other `:feature:*` modules or `:composeApp`.
   - Use **Type-Safe Project Accessors** (`implementation(projects.core.ui)`) and version catalog entries from `gradle/libs.versions.toml` — never hardcode dependency versions.
   - Apply internal convention plugins from `buildLogic`: `alias(libs.plugins.kotlinMultiplatformPlugin)` and (for UI modules) `alias(libs.plugins.composeMultiplatformPlugin)`.

2. **Package & Branding Convention**
   - App branding and Android entrypoint use **Kodet** (`com.sedate.kodet` in `androidApp`, `rootProject.name = "Kodet"`).
   - Shared KMP modules (`composeApp`, `core/*`, `feature/*`) currently use the `com.sedate.qrku.*` package namespace. Match the existing package structure of the module you are editing unless performing a coordinated package migration.

3. **UI & Design System (`:core:ui`)**
   - Wrap screens in `BaseUi(...)` instead of raw `Scaffold` when building standard screens.
   - Use `MaterialTheme.colorScheme` / `KodetColors` (from `SeColor.kt`) and `SeTextStyle` / `MaterialTheme.typography` (from `SeTypography.kt`). Support both Light and Dark themes (`SeTheme`).
   - Reuse `:core:ui` Material components (`SeAppBar`, `SeButton`, `SeDialog`, `SeDropdown`, `SeToggle`) before creating custom ones.
   - Use `SeDimen.Dp*` for spacing/sizing and `SeConst` companion constants (`String.EMPTY`, `Int.ZERO`, `Float.ONE`, etc.) to avoid magic literals.
   - Place shared strings and drawables in `core/ui/src/commonMain/composeResources/` (`values/strings.xml`, `drawable/`).

4. **State Management & ViewModels**
   - Annotate ViewModels and UI state holders with `@Stable`.
   - Expose reactive screen state as `StateFlow<UiState<T>>` (from `:core:common`) using `stateIn(viewModelScope, ...)` and collect in Compose with `collectAsStateWithLifecycle()`.
   - Inject ViewModels in navigation entries via `koinViewModel()`.

5. **Navigation 3 (`Routes` & `Navigator`)**
   - Define `@Serializable` route types in `core/ui/.../navigation/Routes.kt` under a feature route group (`data object <Feature>Route : Routes`).
   - Expose each feature's navigation graph as an extension function: `fun EntryProviderScope<Routes>.<feature>Flow(...)`.
   - Register the flow in `composeApp/.../navigation/RootNavGraph.kt`.
   - Only add to `SeDestination` enum if the route is a top-level bottom navigation tab.

6. **Dependency Injection (Koin)**
   - Common bindings go in `<feature>/src/commonMain/.../di/<Feature>Module.kt` and are registered in `composeApp/.../di/AppModule.kt` (`initKoin`).
   - Platform-specific bindings go in `androidMain/.../di/Android<Feature>Module.kt` and `iosMain/.../di/Ios<Feature>Module.kt`, registered in the respective `composeApp/src/{androidMain,iosMain}/.../di/PlatformModule.kt`.
   - Prefer interface contracts in `commonMain/.../contract/` with platform implementations bound in Koin (or `expect`/`actual` when platform Compose UI is required).

---

## Workflows

### A. Add a New Feature Module (`:feature:<name>`)

1. **Register Module**: Add `include(":feature:<name>")` to `settings.gradle.kts` and `implementation(projects.feature.<name>)` to `composeApp/build.gradle.kts`.
2. **Create `build.gradle.kts`**: Use the convention plugins (`kotlinMultiplatformPlugin`, `composeMultiplatformPlugin`), set `androidLibrary { namespace = "com.sedate.qrku.feature.<name>" }`, and add only needed `:core:*` and `libs.koin.core` dependencies.
3. **Scaffold Standard Packages** under `src/commonMain/kotlin/com/sedate/qrku/feature/<name>/`:
   - `contract/` (optional platform contracts)
   - `data/` (optional mappers/repositories)
   - `di/<Name>Module.kt`
   - `navigation/<Name>Navigation.kt`
   - `ui/components/`
   - `ui/view/<Name>View.kt`
   - `viewmodel/<Name>ViewModel.kt`
4. **Wire Routes**: Add `@Serializable` route(s) to `Routes.kt` (and `SeDestination.kt` if top-level tab).
5. **Wire Navigation**: Implement `EntryProviderScope<Routes>.<name>Flow(...)` and call it inside `RootNavGraph.kt`.
6. **Wire DI**: Register `<name>Module` in `composeApp/.../di/AppModule.kt` (and platform modules in both `androidMain` & `iosMain` `PlatformModule.kt` if applicable).

### B. Add a Screen to an Existing Feature

1. Add a new `@Serializable` child route inside the feature's route object in `Routes.kt`.
2. Add the `entry<FeatureRoute.NewScreen> { ... }` block in `<Feature>Navigation.kt`.
3. Create the ViewModel (if needed), register it in `<Feature>Module.kt`, and build the UI in `ui/view/` using `BaseUi`, `SeTheme`/`KodetColors`, `SeDimen`, and `Se*` components.
4. Trigger navigation using `navigator.navigate(FeatureRoute.NewScreen(...))` and `navigator.pop()`.

### C. Add Platform-Specific Behavior (Android / iOS)

- **Business logic / OS APIs**: Define an interface in `commonMain/.../contract/`, implement in `androidMain` and `iosMain`, and bind via Koin `android<Feature>Module` / `ios<Feature>Module`.
- **Platform Composable UI**: Declare `@Composable expect fun ...` in `commonMain` and provide `actual` implementations in both `androidMain` and `iosMain` (note: `-Xexpect-actual-classes` is enabled globally in `KotlinMultiplatformPlugin`).

---

## Verification

Before finishing any change, verify the build compiles cleanly:

- Windows PowerShell:
  ```powershell
  .\gradlew.bat :androidApp:assembleDebug
  ```
- macOS / Linux:
  ```bash
  ./gradlew :androidApp:assembleDebug
  ```
- For targeted module checks (faster iteration):
  ```powershell
  .\gradlew.bat :feature:<name>:compileAndroidMain :composeApp:compileAndroidMain
  ```

---

## Detailed References

Load these only when you need concrete templates, token tables, or exact file locations:

- [Architecture, Modules, DI & Navigation Reference](./references/architecture-and-modules.md)
- [UI, Design Tokens & Components Reference](./references/ui-and-design-system.md)
