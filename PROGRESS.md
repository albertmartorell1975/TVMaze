# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `50495e6`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-04-design-system-splash` (`accepted` tras `review-fix` Round #1 en `feature/tvm-04-design-system-splash` @ `7444b71`, `PR #14`, `Closes #9`)
- PRs abiertas / bloqueos: `PR #14` (`tvm-04-design-system-splash` -> `develop`, pendiente de revisión/merge humano; `tvm-05-search-viewmodel` ya desbloqueada en paralelo)
- Última verificación: `2026-12-30 @ 7444b71`

## Handoff activo

- Objetivo: `tvm-04-design-system-splash` aceptada tras `review-fix` Round #1 (`7444b71`, paridad con `6b4b0ae`: `data class ShowPosterSharedElementKey(val showId: Int)` en `Destinations.kt`, `static-audit` `0/0`, `@compiler` PASS `2s`, Level 4 Fast Path heredado de `da4be42`) en `PR #14`.
- Notas en curso / decisiones pendientes: Esperando revisión/merge humano de `PR #14` (Issue `#9`); en paralelo ya es ejecutable `tvm-05-search-viewmodel` (Issue `#10`).
- Siguiente paso: Revisar y fusionar `PR #14` en GitHub o iniciar `tvm-05-search-viewmodel`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-04-design-system-splash` | `accepted / PR #14` | `7444b71` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` tipada (Round #1) y Probes 4A/4B PASS. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
