# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `50495e6`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-04-design-system-splash` (`accepted` en `feature/tvm-04-design-system-splash` @ `da4be42`, `PR #14`, `Closes #9`)
- PRs abiertas / bloqueos: `PR #14` (`tvm-04-design-system-splash` -> `develop`, pendiente de revisión/merge humano; `tvm-05-search-viewmodel` ya desbloqueada en paralelo)
- Última verificación: `2026-12-30 @ da4be42`

## Handoff activo

- Objetivo: `tvm-04-design-system-splash` publicada en `PR #14` (`da4be42`, paridad con `ba2f55e`: `TVMazeTheme`, Splash Opción A 250 ms *fade-out* + `#121619`, `TVMazeNavHost` + `SharedTransitionLayout`, `static-audit` `0/0`, `@compiler` PASS, Level 4 Probes 4A/4B PASS en `emulator-5554`).
- Notas en curso / decisiones pendientes: Esperando revisión/merge humano de `PR #14` (Issue `#9`); en paralelo ya es ejecutable `tvm-05-search-viewmodel` (Issue `#10`).
- Siguiente paso: Revisar y fusionar `PR #14` en GitHub o iniciar `tvm-05-search-viewmodel`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-04-design-system-splash` | `accepted / PR #14` | `da4be42` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms) con `VectorDrawable`, `TVMazeNavHost` + `SharedTransitionLayout` y Level 4 Probes 4A/4B PASS. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
