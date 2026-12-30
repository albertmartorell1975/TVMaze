# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `ae28980`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-02-domain-contracts` (`review-fix` Round #1 `in_progress` en PR #4)
- PRs abiertas / bloqueos: `PR #4` (`tvm-02-domain-contracts` -> `develop`, `review-fix` Round #1 en curso)
- Última verificación: `2026-12-29 @ f1e819a`

## Handoff activo

- Objetivo: `review-fix` Round #1 en PR #4 — simplificar `NormalizedQuery` a `object QueryNormalizer` y pasar el *Job Story* de `spec.md` a español.
- Notas en curso / decisiones pendientes: Pausa obligatoria tras `workflow-implementer` (`require_review_after: ["planner", "implementer"]`).
- Siguiente paso: Aplicar delta en `.worktrees/impl-tvm-02-domain-contracts` y detenerse en el checkpoint de `implementer`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-02-domain-contracts` | `accepted / PR #4` | `f1e819a` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `NormalizedQuery`, `ShowRepository`), UseCases y 3 `@Test` JVM. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
