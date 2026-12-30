# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `ae28980`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-02-domain-contracts` (`accepted` tras `review-fix` Round #1 en `feature/tvm-02-domain-contracts`)
- PRs abiertas / bloqueos: `PR #4` (`tvm-02-domain-contracts` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-30 @ 51a717b`

## Handoff activo

- Objetivo: `tvm-02-domain-contracts` aceptada tras `review-fix` Round #1 (`51a717b`, paridad con `cb91431`, `QueryNormalizer` en `:domain`, *Job Story* en español, `3/3` tests JVM en verde) en PR #4.
- Notas en curso / decisiones pendientes: Todas las features configuradas con `require_review_after: ["planner", "implementer"]`; pendiente merge humano de PR #4 para desbloquear `tvm-03-data-tvmaze-cache`.
- Siguiente paso: Revisar y fusionar PR #4 en GitHub (en paralelo ya es ejecutable `tvm-04-design-system-splash`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-02-domain-contracts` | `accepted / PR #4` | `51a717b` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases, 3 `@Test` JVM y simplificación Round #1. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
