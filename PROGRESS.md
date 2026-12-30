# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `2594c2f`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-03-data-tvmaze-cache` (`accepted` en `feature/tvm-03-data-tvmaze-cache` @ `b336586`)
- PRs abiertas / bloqueos: `PR #6` (`tvm-03-data-tvmaze-cache` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-30 @ b336586`

## Handoff activo

- Objetivo: `tvm-03-data-tvmaze-cache` aceptada (`b336586`, paridad verificada con `9f17e4c`, `:data` completo, caché TTL 3 min, `HtmlSanitizer` puro, Hilt aislado, `5/5` tests JVM + `lintDebug` + `assembleDebug` OK) en PR #6.
- Notas en curso / decisiones pendientes: Todas las features configuradas con `require_review_after: ["planner", "implementer"]`; pendiente revisión/merge humano de PR #6 para desbloquear `tvm-05-search-viewmodel`.
- Siguiente paso: Revisar y fusionar PR #6 en GitHub (en paralelo ya es ejecutable `tvm-04-design-system-splash`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `accepted / PR #6` | `b336586` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro, caché TTL 3 min (`ConcurrentHashMap` + `TimeProvider`), Hilt `@Provides`/`@Binds` y 5 `@Test` JVM. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
