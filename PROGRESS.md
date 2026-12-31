# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`in_progress` — implementando en `.worktrees/impl-tvm-06-search-screen` desde `feature/tvm-06-search-screen`, Issue `#11`)
- PRs abiertas / bloqueos: Ninguna PR bloqueante abierta (`PR #14` y `PR #15` fusionadas en `develop`)
- Última verificación: `2026-12-31 @ 8279911`

## Handoff activo

- Objetivo: Implementar `SearchScreen`, componentes Compose (`key(content.shows)`), `UiText`/`DomainErrorExt`, 8 `VectorDrawable` XML, conexión en `TVMazeNavHost` y `1 @Test` JVM (`DomainErrorExtTest`).
- Notas en curso / decisiones pendientes: `spec.md` aprobada (`complexity: medium`, `UI Involved: yes`); checkpoint activo tras `implementer`.
- Siguiente paso: Completar implementación, `static-audit` y `@compiler` en el worktree para revisión en el checkpoint `implementer`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
