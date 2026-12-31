# PR Review Log: tvm-05-search-viewmodel (PR #15)

## PR Review Round #1

### Approved Action Items (ACCEPT)

1. **`#2` — Discard queued retry before query updates (`app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchViewModel.kt:65-88`)**
   - Call `retryRequests.tryReceive()` at the start of both `onQueryChange(newQuery: String)` and `onClearQuery()` before updating `savedStateHandle` and `_query`.
   - Purpose: prevent a retry queued before the first `uiState` subscription from executing a stale or cleared query after `_query` changes.
   - Add a concise regression assertion inside the existing `SearchViewModelTest` (keeping total `SearchViewModelTest` count at 3 `@Test` methods) confirming that calling `onRetry()` before collection followed by `onClearQuery()` leaves `uiState` at `SearchContent.EmptyInitial` with zero repository calls for the cleared query.

2. **`#3` — Split `SearchContent` and `ShowCardUiModel` into separate files (`app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchUiState.kt:18-35`)**
   - Keep `SearchUiState` in `SearchUiState.kt`.
   - Move `SearchContent` (with its existing KDoc) to `app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchContent.kt`.
   - Move `ShowCardUiModel` (with its existing KDoc) to `app/src/main/java/com/albertmartorell/tvmaze/ui/search/ShowCardUiModel.kt`.
   - Keep the exact package `com.albertmartorell.tvmaze.ui.search`, public signatures, non-nullability, and zero default parameters on `ShowCardUiModel`.

3. **`#4` — Simplify `SavedStateHandle` initial query read (`app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchViewModel.kt:42`)**
   - Replace `savedStateHandle.get<String>(KEY_QUERY).orEmpty()` with `savedStateHandle[KEY_QUERY] ?: ""` (or equivalent typed local/operator read if Kotlin requires explicit inference) to match the `savedStateHandle[KEY_QUERY] = newQuery` operator style in `onQueryChange`.

4. **`#7` — Extract rating format constant (`app/src/main/java/com/albertmartorell/tvmaze/ui/search/ShowCardUiMapper.kt:12`)**
   - Extract `private const val RATING_FORMAT = "%.1f"` next to `SUBTITLE_SEPARATOR` and reuse it in `String.format(Locale.US, RATING_FORMAT, it)`.
   - Keep `Locale.US` unchanged.

### Rejected / Deferred Items (DO NOT IMPLEMENT)

- **#1** (`id=5107555960`, `author=coderabbitai[bot]`, `app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchViewModel.kt:55`) — Rejected: updating `EmptyNoResults.query` solely for case-only edits on an equivalent normalized query complicates the declarative pipeline in `spec.md` §7 and adds extra state emissions with negligible UX value.
- **#5** (`id=5107647241`, `author=albertmartorell1975`, `app/src/main/java/com/albertmartorell/tvmaze/ui/search/SearchViewModel.kt:153`) — Informational question answered directly to the developer; `SearchIntent` remains unchanged as declared in `spec.md` §7.
- **#6** (`id=5107650451`, `author=albertmartorell1975`, `app/src/main/java/com/albertmartorell/tvmaze/ui/search/ShowCardUiMapper.kt:12`) — Deferred/kept as-is per developer selection: keep `Locale.US` for deterministic dot-decimal formatting (`9.2`) matching `DESIGN.md`, `spec.md`, and CI tests.
