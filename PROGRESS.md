# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `50495e6`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-04-design-system-splash` (`in_progress` — `review-fix` Round #1 en `feature/tvm-04-design-system-splash`, `PR #14`, `Closes #9`)
- PRs abiertas / bloqueos: `PR #14` (`tvm-04-design-system-splash` -> `develop`, `review-fix` Round #1 en curso; `tvm-05-search-viewmodel` ya desbloqueada en paralelo)
- Última verificación: `2026-12-30 @ da4be42`

## Handoff activo

- Objetivo: Aplicar `PR Review Round #1` en `PR #14` (`data class ShowPosterSharedElementKey(val showId: Int)` en `Destinations.kt` sin literal de texto, aprobado por el desarrollador y sincronizado en `spec.md`).
- Notas en curso / decisiones pendientes: Checkpoint `"implementer"` activo (`require_review_after: ["planner", "implementer"]`); pausa obligatoria en `passing` antes de `workflow-validator`.
- Siguiente paso: Ejecutar 🟡 `workflow-implementer` en `.worktrees/impl-tvm-04-design-system-splash` para Round #1.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-04-design-system-splash` | `accepted / PR #14` | `da4be42` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms) con `VectorDrawable`, `TVMazeNavHost` + `SharedTransitionLayout` y Level 4 Probes 4A/4B PASS. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
