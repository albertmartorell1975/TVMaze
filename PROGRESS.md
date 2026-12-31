# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`passing` — `review-fix` Round #1 en `wt/impl-tvm-06-search-screen` @ `eafb70a`, `PR #16`, esperando checkpoint `implementer`)
- PRs abiertas / bloqueos: `PR #16` (`tvm-06-search-screen` -> `develop`, pendiente de revisión/merge humano; bloquea `tvm-07-show-detail`)
- Última verificación: `2026-12-31 @ 9efbd7e`

## Handoff activo

- Objetivo: Revisar `PR Review Round #1` (`eafb70a`: `@TVMazeAccessibilityPreview`, sin `maxLines = 2` en `SearchSyncErrorBanner`, 4 vistas separadas + `SearchPreviewSupport.kt`, previews en `SearchBarSection`/`ShowGridCard` y previews reducidas en `SearchScreen`).
- Notas en curso / decisiones pendientes: `static-audit` `0/0`, `@compiler` PASS (`34s`, `13/13` tests, `0` warnings Lint en archivos tocados). Checkpoint humano tras `implementer` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Aprobar para lanzar `workflow-validator` (Fase 3A `bug-hunt` + Fase 3B `qa-verify` en emulador) y publicar el delta en `PR #16`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-06-search-screen` | `accepted / PR #16` | `9efbd7e` | `SearchScreen` M3, grid 2 col (`key(content.shows)` + Hero), estados vacío/error/sync-banner, `UiText`/`DomainErrorExt`, 8 vectores, `1 @Test` JVM y Probes 4A/4B PASS. |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
