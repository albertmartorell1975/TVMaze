# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Siguiente feature lista: `tvm-02-domain-contracts` *(bloqueada hasta merge de PR #3)*
- PRs abiertas / bloqueos: `PR #3` (`tvm-01-project-bootstrap` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-29 @ 33f9a6f`

## Handoff activo

- Objetivo: `tvm-01-project-bootstrap` aceptada tras `review-fix` Round #1 (`33f9a6f`, validada sobre `98cab88`) en `feature/tvm-01-project-bootstrap` (PR #3).
- Notas en curso / decisiones pendientes: Dependencias agrupadas por configuración en `:app` y `:data`; Java 17 mantenido en los 4 módulos.
- Siguiente paso: Revisar y fusionar PR #3 en GitHub antes de iniciar `tvm-02-domain-contracts` / `tvm-04-design-system-splash`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-01-project-bootstrap` | `accepted / PR #3` | `33f9a6f` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red, *edge-to-edge* y ordenación Round #1. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
