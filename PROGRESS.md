# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `f4e1ae0`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-05-search-viewmodel` (`not_started`, `spec.md` lista en `feature/tvm-05-search-viewmodel`, en checkpoint `planner`)
- PRs abiertas / bloqueos: Ninguna (`PR #14` fusionada en `develop` @ `f4e1ae0`)
- Última verificación: `2026-12-30 @ f4e1ae0`

## Handoff activo

- Objetivo: Revisar y aprobar `docs/features/tvm-05-search-viewmodel/spec.md` (`complexity: medium`, `UI Involved: no`) en el checkpoint `planner` antes de lanzar `workflow-implementer` en `.worktrees/impl-tvm-05-search-viewmodel`.
- Notas en curso / decisiones pendientes: Esperando aprobación humana del contrato (`SearchViewModel`, `SearchUiState`/`SearchContent`/`ShowCardUiModel`, `ShowCardUiMapper` y 4 `@Test` JVM con `MainDispatcherRule` + `FakeShowRepository`).
- Siguiente paso: Aprobar el checkpoint `planner` para iniciar Stage 2 (`workflow-implementer`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` tipada y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
