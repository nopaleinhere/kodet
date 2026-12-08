# UI, Design Tokens & Components Reference

All shared UI tokens, layouts, and Material wrappers live in `:core:ui` (`core/ui/src/commonMain/kotlin/com/sedate/qrku/core/ui/`).

## Base Layout (`BaseUi`)

Use `BaseUi` (`core/ui/.../base/BaseUi.kt`) as the root container for screens:

```kotlin
BaseUi(
	appBar = { SeAppBar(...) },
	tabBar = { /* optional */ },
	bottomBar = { /* optional pinned bottom action */ },
	content = { contentPadding ->
		// Apply contentPadding to LazyColumn / scrollable container
	}
)
```

`BaseUi` automatically handles theme background, `imePadding()`, `WindowInsets.navigationBars.union(WindowInsets.ime)` for the bottom bar, and calculates bottom content padding dynamically.

## Color Tokens (`SeColor.kt` / `KodetColors`)

Always prefer `MaterialTheme.colorScheme.*` (which automatically adapts to Light and Dark `SeTheme`) or `KodetColors.*` for semantic accents:

| Role | Light (`LightColorScheme`) | Dark (`DarkColorScheme`) |
| :--- | :--- | :--- |
| Primary (Sky Blue) | `KodetColors.Primary` (`#0284C7`) | `KodetColors.DarkPrimary` (`#38BDF8`) |
| Secondary (Warm Amber) | `KodetColors.Amber` (`#B45309`) | `#F59E0B` |
| Tertiary / Success (Emerald) | `KodetColors.Success` (`#059669`) | `KodetColors.DarkSuccess` (`#34D399`) |
| Error / Danger (Rose) | `KodetColors.Danger` (`#DC2626`) | `KodetColors.DarkDanger` (`#F87171`) |
| Background (Slate) | `KodetColors.Background` (`#F1F5F9`) | `KodetColors.DarkBackground` (`#0B0F17`) |
| Surface (Card) | `KodetColors.Surface` (`#FFFFFF`) | `KodetColors.DarkSurface` (`#131A26`) |
| Surface Variant | `KodetColors.SurfaceVariant` (`#E2E8F0`) | `KodetColors.DarkSurfaceVariant` (`#1C2536`) |
| Outline Variant (Hairline) | `KodetColors.Border` | `KodetColors.DarkBorder` |

Avoid adding new legacy color aliases (`lightGray`, `Grey100`, etc.) — use `MaterialTheme.colorScheme` or `KodetColors`.

## Typography (`SeTypography.kt`)

Use `MaterialTheme.typography.*` or `SeTextStyle.*`:
- Headings: `H1` (30sp), `H2` (24sp), `H3` (22sp), `H4` (18sp), `H5` (16.5sp), `H6` (15sp)
- Body: `BodyLarge` (15sp), `BodyMedium` (13.5sp), `BodySmall` (12sp)
- Labels: `LabelLarge` (14sp), `LabelMedium` (12sp), `LabelSmall` (11sp)
- Buttons: `ButtonLarge` (15sp), `ButtonMedium` (14sp), `ButtonSmall` (13.5sp)

## Dimensions & Constants

- **Dimensions**: Use `SeDimen.Dp0`..`SeDimen.Dp320` (`core/ui/.../utils/SeDimen.kt`) instead of raw `.dp` literals.
- **Primitive Constants**: Use `SeConst` companion extensions (`core/common/.../constants/SeConst.kt`), e.g. `String.EMPTY`, `Int.ZERO`, `Int.TWO_HUNDRED`, `Float.ONE`, `Long.ZERO`.

## Reusable Components (`core/ui/.../material/`)

Inspect and reuse existing `Se*` components before introducing new UI primitives:
- `material/appbar/SeAppBar.kt` (+ `AppBarState`, `AppBarType`)
- `material/button/SeButton.kt`
- `material/dialog/SeDialog.kt`
- `material/dropdown/SeDropdown.kt`
- `material/toggle/SeToggle.kt`
- `utils/Clickable.kt` (custom clickable helpers)

## Resources & Localization

- Strings: `core/ui/src/commonMain/composeResources/values/strings.xml`
- Drawables: `core/ui/src/commonMain/composeResources/drawable/`
- Never hardcode user-facing strings inside Composables; add them to `strings.xml` and load with `stringResource(Res.string.<key>)`.
