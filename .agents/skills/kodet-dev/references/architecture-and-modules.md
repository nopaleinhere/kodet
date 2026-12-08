# Architecture, Modules, DI & Navigation Reference

## Module Dependency Graph

```text
:androidApp / iosApp
        │
        ▼
   :composeApp  (App, AppState, RootNavGraph, AppModule, PlatformModule)
     ├── :feature:scan
     ├── :feature:write
     ├── :feature:overview
     ├── :feature:history
     ├── :feature:settings
     └── :core:*
           ├── :core:ui         (BaseUi, SeTheme, Se* components, Routes, Navigator, composeResources)
           ├── :core:common     (SeConst, UiState, AppDispatcher, Validator, ResultFormatter)
           ├── :core:model      (Domain/UI data models, SeTheme enum, SettingsData)
           ├── :core:datastore  (DataStore preferences)
           └── :core:database   (Room KMP database & DAOs)
```

## Feature `build.gradle.kts` Template

```kotlin
plugins {
	alias(libs.plugins.kotlinMultiplatformPlugin)
	alias(libs.plugins.composeMultiplatformPlugin)
}

kotlin {
	androidLibrary {
		namespace = "com.sedate.qrku.feature.<name>"
	}

	sourceSets {
		commonMain.dependencies {
			implementation(projects.core.common)
			implementation(projects.core.model)
			implementation(projects.core.ui)

			implementation(libs.koin.core)
		}
	}
}
```

> `KotlinMultiplatformPlugin` automatically configures Android `compileSdk`/`minSdk`, `JvmTarget.JVM_21`, `iosArm64` + `iosSimulatorArm64` frameworks, and `-Xexpect-actual-classes`.

## ViewModel & `UiState` Pattern

```kotlin
package com.sedate.qrku.feature.<name>.viewmodel

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sedate.qrku.core.common.state.UiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@Stable
class ExampleViewModel(
	// inject repositories / preferences / contracts via Koin
) : ViewModel() {
	val uiState: StateFlow<UiState<ExampleData>> =
		sourceFlow
			.stateIn(
				scope = viewModelScope,
				started = SharingStarted.WhileSubscribed(5_000),
				initialValue = UiState.Loading
			)
}
```

## Koin DI Wiring

1. **Common feature module** (`feature/<name>/src/commonMain/.../di/<Name>Module.kt`):
   ```kotlin
   val exampleModule = module {
   	factory { ExampleViewModel(get()) }
   }
   ```
2. **Register common module** in `composeApp/src/commonMain/kotlin/com/sedate/qrku/di/AppModule.kt` inside `initKoin { modules(...) }`.
3. **Platform modules** (when feature has Android/iOS contracts):
   - Android: `composeApp/src/androidMain/kotlin/com/sedate/qrku/di/PlatformModule.kt`
   - iOS: `composeApp/src/iosMain/kotlin/com/sedate/qrku/di/PlatformModule.kt`

## Navigation 3 Wiring

1. **Define Route** in `core/ui/src/commonMain/kotlin/com/sedate/qrku/core/ui/navigation/Routes.kt`:
   ```kotlin
   @Serializable
   data object ExampleRoute : Routes {
   	@Serializable
   	data object Main : Routes

   	@Serializable
   	data class Detail(val id: String) : Routes
   }
   ```
2. **Define Flow** in `feature/<name>/src/commonMain/.../navigation/<Name>Navigation.kt`:
   ```kotlin
   fun EntryProviderScope<Routes>.exampleFlow(
   	navigator: Navigator,
   	innerPadding: PaddingValues
   ) {
   	entry<ExampleRoute.Main> {
   		val viewModel: ExampleViewModel = koinViewModel()
   		val uiState by viewModel.uiState.collectAsStateWithLifecycle()

   		when (val state = uiState) {
   			is UiState.Loading -> {}
   			is UiState.Success -> ExampleView(
   				contentPadding = innerPadding,
   				data = state.data,
   				onNavigateDetail = { id -> navigator.navigate(ExampleRoute.Detail(id)) }
   			)
   			is UiState.Error -> {}
   		}
   	}
   }
   ```
3. **Register Flow** in `composeApp/src/commonMain/kotlin/com/sedate/qrku/navigation/RootNavGraph.kt` inside `entryProvider { ... }`.
4. **Top-Level Tab (Optional)**: Add entry to `SeDestination` in `core/ui/.../navigation/SeDestination.kt`. `AppState.shouldShowBottomBar()` automatically shows the bottom bar only when the active route matches a `SeDestination`.

## `Navigator` API (`core/ui/.../navigation/Navigator.kt`)

- `navigate(route: Routes)` — push route onto back stack
- `pop()` — pop current route
- `navigateToTopLevelDestination(destination: SeDestination)` — switch bottom tab
- `replace(route: Routes)` — replace current top route
- `resetTo(route: Routes)` — clear stack and navigate to route
