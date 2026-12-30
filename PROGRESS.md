# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `2594c2f`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-03-data-tvmaze-cache` (`in_progress` en `feature/tvm-03-data-tvmaze-cache`, Stage 2 `workflow-implementer`)
- PRs abiertas / bloqueos: Ninguna (`PR #3`, `PR #4` y `PR #5` fusionadas en `develop`)
- Última verificación: `2026-12-30 @ 2594c2f`

## Handoff activo

- Objetivo: Implementar `:data` (`TvMazeApi`, DTOs, `ShowMapper`/`HtmlSanitizer`, `InMemoryShowCache`, `TimeProvider`, `ShowRepositoryImpl`, módulos Hilt y 5 `@Test` JVM) en `.worktrees/impl-tvm-03-data-tvmaze-cache`.
- Notas en curso / decisiones pendientes: Checkpoint humano tras `"implementer"` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Esperar resultado de `workflow-implementer`, pasar a `"passing"` y detenerse en checkpoint `"implementer"`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
