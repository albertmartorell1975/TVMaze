# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `ae28980`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-02-domain-contracts` (`in_progress` en `feature/tvm-02-domain-contracts`)
- PRs abiertas / bloqueos: Ninguna (`PR #3` fusionada en `develop`)
- Última verificación: `2026-12-29 @ 33f9a6f`

## Handoff activo

- Objetivo: Especificación `docs/features/tvm-02-domain-contracts/spec.md` generada por `workflow-planner` (`complexity: low`, `UI Involved: no`, elegible para *Fast Path*).
- Notas en curso / decisiones pendientes: `spec.md` aprobada; implementación en `.worktrees/impl-tvm-02-domain-contracts` (`:domain`, `:usecases` y 3 `@Test` JVM con `FakeShowRepository`).
- Siguiente paso: Completar implementación y validación de solo lectura (Fase 3A `bug-hunt` + Fase 3B *Fast Path* `qa-verify`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
