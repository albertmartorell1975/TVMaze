# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`not_started` — especificación `docs/features/tvm-06-search-screen/spec.md` generada en `feature/tvm-06-search-screen`, Issue `#11`, esperando checkpoint humano `planner`)
- PRs abiertas / bloqueos: Ninguna PR bloqueante abierta (`PR #14` y `PR #15` fusionadas en `develop`)
- Última verificación: `2026-12-31 @ 8279911`

## Handoff activo

- Objetivo: Revisar y aprobar `docs/features/tvm-06-search-screen/spec.md` (`complexity: medium`, `UI Involved: yes`, 8 `VectorDrawable` XML, cero assets raster, 1 `@Test` JVM para `DomainErrorExt`).
- Notas en curso / decisiones pendientes: Checkpoint humano tras `planner` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Aprobar `spec.md` para hidratar `.worktrees/impl-tvm-06-search-screen` y lanzar `workflow-implementer`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
