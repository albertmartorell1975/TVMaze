# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `6d996fa`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-03-data-tvmaze-cache` (`spec.md` generada en `feature/tvm-03-data-tvmaze-cache`, pendiente revisión tras `planner`)
- PRs abiertas / bloqueos: Ninguna (`PR #3` y `PR #4` fusionadas en `develop`)
- Última verificación: `2026-12-30 @ 6d996fa`

## Handoff activo

- Objetivo: Revisar `docs/features/tvm-03-data-tvmaze-cache/spec.md` (`complexity: medium`, 10 archivos `:data` + 5 `@Test` JVM con *fakes* manuales, sin UI) antes de lanzar `workflow-implementer`.
- Notas en curso / decisiones pendientes: Checkpoint humano tras `"planner"` y `"implementer"` (`require_review_after: ["planner", "implementer"]`); sin preguntas bloqueantes.
- Siguiente paso: Aprobar `spec.md` de `tvm-03-data-tvmaze-cache` para iniciar Stage 2 (`workflow-implementer`) en worktree aislado.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
