# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`passing` en `wt/impl-tvm-06-search-screen` @ `d66ef79`, Issue `#11`, esperando checkpoint humano `implementer`)
- PRs abiertas / bloqueos: Ninguna PR bloqueante abierta (`PR #14` y `PR #15` fusionadas en `develop`)
- Última verificación: `2026-12-31 @ 8279911`

## Handoff activo

- Objetivo: Revisar la implementación de `tvm-06-search-screen` (`d66ef79`: 17 archivos, 8 `VectorDrawable` XML, `UiText`/`DomainErrorExt`, `SearchScreen` + `key(content.shows)`, `TVMazeNavHost` y `1 @Test` JVM).
- Notas en curso / decisiones pendientes: `static-audit` `0/0` y `@compiler` PASS (`13/13` tests, `0` warnings Lint en archivos tocados, `assembleDebug` OK). Checkpoint humano tras `implementer` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Aprobar para lanzar `workflow-validator` (Fase 3A `bug-hunt` + Fase 3B `qa-verify` + Probes 4A/4B en emulador).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
