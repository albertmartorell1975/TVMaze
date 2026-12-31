# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`accepted` tras `review-fix` Round #1 en `feature/tvm-06-search-screen` @ `5b3c999`, `PR #16`, `Closes #11`)
- PRs abiertas / bloqueos: `PR #16` (`tvm-06-search-screen` -> `develop`, pendiente de revisión/merge humano; bloquea `tvm-07-show-detail`)
- Última verificación: `2026-12-31 @ 5b3c999`

## Handoff activo

- Objetivo: `tvm-06-search-screen` aceptada tras `review-fix` Round #1 (`5b3c999`, paridad con `15256e4`: `@TVMazeAccessibilityPreview`, `SearchSyncErrorBanner` sin truncamiento a `2.0x`, 7 componentes/previews en `ui/search/components/`, previews reducidas en `SearchScreen`, `static-audit` `0/0`, `@compiler` PASS `5s`, Probes 4A/4B PASS) en `PR #16`.
- Notas en curso / decisiones pendientes: Esperando revisión/merge humano de `PR #16` (Issue `#11`).
- Siguiente paso: Revisar y fusionar `PR #16` en GitHub para desbloquear `tvm-07-show-detail`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-06-search-screen` | `accepted / PR #16` | `5b3c999` | `SearchScreen` M3, grid 2 col (`key(content.shows)` + Hero), `ui/search/components/` con previews, `@TVMazeAccessibilityPreview`, banner `2.0x` sin truncar y Probes 4A/4B PASS. |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
