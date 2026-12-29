# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Siguiente feature lista: `tvm-02-domain-contracts` *(bloqueada hasta merge de PR #3)*
- PRs abiertas / bloqueos: `PR #3` (`tvm-01-project-bootstrap` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-29 @ d36b061`

## Handoff activo

- Objetivo: `tvm-01-project-bootstrap` en `review-fix` Round #1 (`PR #3`, `status: in_progress`).
- Notas en curso / decisiones pendientes: Ordenar bloques `dependencies` en `app/build.gradle.kts` y `data/build.gradle.kts` (mantener Java 17). Checkpoint tras `implementer` activo.
- Siguiente paso: Aplicar Round #1 en `.worktrees/impl-tvm-01-project-bootstrap` y pausar en checkpoint `implementer` antes de re-validar.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-01-project-bootstrap` | `accepted / PR #3` | `d36b061` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge*. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
