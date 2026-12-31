# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`in_progress` — `review-fix` Round #1 en `.worktrees/impl-tvm-06-search-screen`, `PR #16`, `Closes #11`)
- PRs abiertas / bloqueos: `PR #16` (`tvm-06-search-screen` -> `develop`, pendiente de revisión/merge humano; bloquea `tvm-07-show-detail`)
- Última verificación: `2026-12-31 @ 9efbd7e`

## Handoff activo

- Objetivo: Aplicar `PR Review Round #1` (`docs/features/tvm-06-search-screen/validator/pr-review.md`): `@TVMazeAccessibilityPreview`, quitar `maxLines = 2` del banner de sincronización, separar `SearchStatusViews.kt` en 4 archivos con previews y aligerar previews de `SearchScreen.kt`.
- Notas en curso / decisiones pendientes: Checkpoint activo tras `implementer` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Completar `workflow-implementer` Round #1 y parar en checkpoint `implementer` antes de revalidar.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-06-search-screen` | `accepted / PR #16` | `9efbd7e` | `SearchScreen` M3, grid 2 col (`key(content.shows)` + Hero), estados vacío/error/sync-banner, `UiText`/`DomainErrorExt`, 8 vectores, `1 @Test` JVM y Probes 4A/4B PASS. |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
