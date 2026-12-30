# PR Review Brief: tvm-04-design-system-splash

## PR Review Round #1

- **PR:** `#14`
- **Base SHA:** `46321ec70260d78e6d1408a165114e91cba3cf42`
- **Audit Scope:** Strictly `app/src/main/java/com/albertmartorell/tvmaze/ui/navigation/Destinations.kt` (developer-approved contract refinement synchronized in `spec.md`).

### Approved Action Items (ACCEPT)

1. **`app/src/main/java/com/albertmartorell/tvmaze/ui/navigation/Destinations.kt` (Comment `5101849257`, OWNER — developer-approved):** Replace `fun showPosterSharedElementKey(showId: Int): String = "show-poster-$showId"` with a type-safe 1-line `data class ShowPosterSharedElementKey(val showId: Int)` so shared-element keys carry zero hardcoded string literals while keeping concise 1–2 sentence English KDoc. Verify no references to `showPosterSharedElementKey` remain in Kotlin source files.

### Rejected / Deferred Items (DO NOT IMPLEMENT)

- **Comment `5101852131` (`albertmartorell1975`, `TVMazeAppState.kt:13`):** Informational question answered directly; `@Stable` is required so Compose treats the `NavHostController` holder as skippable.
- **Comment `5101875184` (`albertmartorell1975`, `TVMazeNavHost.kt:94`):** Informational question answered directly; `@OptIn(ExperimentalMaterial3Api::class)` is required by Material 3 `TopAppBar`.
- **Comment `5101890522` (`albertmartorell1975`, `Previews.kt:24`):** Informational question answered directly; device preview label stays unchanged per developer decision.
