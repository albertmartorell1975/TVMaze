# PR Review Log — tvm-02-domain-contracts

## PR Review Round #1 (PR #4 · base `83a94cb`)

### Approved Action Items (ACCEPT)
1. **`domain/src/main/java/com/albertmartorell/tvmaze/domain/model/NormalizedQuery.kt` -> `QueryNormalizer.kt`** *(owner decision, comment `5098096243`)*: Replace `@JvmInline value class NormalizedQuery` with `object QueryNormalizer` exposing `const val MIN_LENGTH: Int = 2`, `fun normalize(rawQuery: String): String = rawQuery.trim().lowercase()`, and `fun isSearchable(normalizedQuery: String): Boolean = normalizedQuery.length >= MIN_LENGTH`. Add concise 1-sentence English KDoc on `QueryNormalizer`. Delete `NormalizedQuery.kt`.
2. **`usecases/src/main/java/com/albertmartorell/tvmaze/usecases/SearchShowsUseCase.kt`**: Switch import, KDoc reference (`QueryNormalizer.MIN_LENGTH`), normalization call, and length check to `QueryNormalizer`.
3. **`docs/features/tvm-02-domain-contracts/spec.md:40-42`** *(applied by Orchestrator, CodeRabbit comment `5098192002`)*: Replace mixed English template words in the Job Story with natural Spanish (`Cuando implemento`, `quiero disponer`, `para poder construir`).

### Rejected / Deferred Items (DO NOT IMPLEMENT)
- `id=5098106030` · `author=albertmartorell1975` · `usecases/src/main/java/com/albertmartorell/tvmaze/usecases/GetShowDetailUseCase.kt:9` — Answered in chat; KDoc remains omitted on this 1:1 delegating wrapper per `kotlin-style` anti-filler rules and `spec.md` §6.
