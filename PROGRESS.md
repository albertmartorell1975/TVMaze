# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `ae28980`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-02-domain-contracts` (`accepted` en `feature/tvm-02-domain-contracts`)
- PRs abiertas / bloqueos: Ninguna (`PR #3` fusionada en `develop`)
- Última verificación: `2026-12-29 @ f1e819a`

## Handoff activo

- Objetivo: `tvm-02-domain-contracts` validada y aceptada (`f1e819a`, paridad con `19c9452`, `Fast Path`, `3/3` tests JVM en verde).
- Notas en curso / decisiones pendientes: Pendiente de revisión/merge humano de la PR en `develop`; desbloquea `tvm-03-data-tvmaze-cache` tras el merge.
- Siguiente paso: Revisar y fusionar la PR de `tvm-02-domain-contracts` (en paralelo ya es ejecutable `tvm-04-design-system-splash`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-02-domain-contracts` | `accepted` | `f1e819a` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `NormalizedQuery`, `ShowRepository`), UseCases y 3 `@Test` JVM. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
