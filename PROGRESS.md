# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `f4e1ae0`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-05-search-viewmodel` (`accepted` en `feature/tvm-05-search-viewmodel` @ `b9e0281`, `PR #15`, `Closes #10`)
- PRs abiertas / bloqueos: `PR #15` (`tvm-05-search-viewmodel` -> `develop`, pendiente de revisión/merge humano; bloquea `tvm-06-search-screen`)
- Última verificación: `2026-12-31 @ b9e0281`

## Handoff activo

- Objetivo: `tvm-05-search-viewmodel` aceptada y publicada en `PR #15` (`b9e0281`, paridad con `d181f38`: `SearchViewModel` pasivo con `flatMapLatest`, debounce 350 ms, `SavedStateHandle`, `ShowCardUiMapper`, `4/4` tests JVM, `static-audit` `0` blockers, `@compiler` PASS).
- Notas en curso / decisiones pendientes: Esperando revisión/merge humano de `PR #15` (Issue `#10`).
- Siguiente paso: Revisar y fusionar `PR #15` en GitHub para desbloquear `tvm-06-search-screen` (o ejecutar `review-fix` si hay comentarios).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-05-search-viewmodel` | `accepted / PR #15` | `b9e0281` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM verificados. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` tipada y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
