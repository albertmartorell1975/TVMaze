# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `f4e1ae0`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-05-search-viewmodel` (`passing` — `review-fix` Round #1 @ `c1633ed`, en checkpoint `implementer`)
- PRs abiertas / bloqueos: `PR #15` (`tvm-05-search-viewmodel` -> `develop`, `review-fix` Round #1; bloquea `tvm-06-search-screen`)
- Última verificación: `2026-12-31 @ c1633ed`

## Handoff activo

- Objetivo: Revisar el delta `PR Review Round #1` (`wt/impl-tvm-05-search-viewmodel` @ `c1633ed`: `#2`, `#3`, `#4`, `#7`; `static-audit` `0/0`, `4/4` tests JVM, `lintDebug` y `assembleDebug` PASS) en el checkpoint `implementer`.
- Notas en curso / decisiones pendientes: Esperando aprobación humana antes de lanzar `workflow-validator` (Phase 3A `bug-hunt` + Phase 3B `qa-verify` con Fast Path elegible).
- Siguiente paso: Aprobar el checkpoint `implementer` para validar el delta de Round #1.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-05-search-viewmodel` | `accepted / PR #15` | `b9e0281` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM verificados. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` tipada y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
