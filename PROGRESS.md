# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Siguiente feature lista: `tvm-02-domain-contracts` *(bloqueada hasta merge de PR #3)*
- PRs abiertas / bloqueos: `PR #3` (`tvm-01-project-bootstrap` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-29 @ d36b061`

## Handoff activo

- Objetivo: `tvm-01-project-bootstrap` aceptada (`d36b061`, validada sobre `b62ae4e`) y consolidada en `feature/tvm-01-project-bootstrap`.
- Notas en curso / decisiones pendientes: Pines compatibles confirmados (`kotlin 2.4.21` para Hilt `2.61`, `compose-bom 2026.09.00` y `coil 3.6.1` para `android-37.0`). Gate canónico actualizado en `AGENTS.md` y `.github/workflows/gate.yml`.
- Siguiente paso: Revisar y fusionar PR #3 en GitHub (o ejecutar `review-fix` si hay comentarios) antes de iniciar `tvm-02-domain-contracts` / `tvm-04-design-system-splash`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-29` | `tvm-01-project-bootstrap` | `accepted / PR #3` | `d36b061` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge*. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
