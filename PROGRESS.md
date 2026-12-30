# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `2594c2f`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-03-data-tvmaze-cache` (`accepted` tras `review-fix` Round #1 en `feature/tvm-03-data-tvmaze-cache` @ `ef0705a`)
- PRs abiertas / bloqueos: `PR #6` (`tvm-03-data-tvmaze-cache` -> `develop`, pendiente de revisión/merge humano)
- Última verificación: `2026-12-30 @ ef0705a`

## Handoff activo

- Objetivo: `tvm-03-data-tvmaze-cache` aceptada tras `review-fix` Round #1 (`ef0705a`, paridad con `f29b7ff`: KDoc + purga segura en `InMemoryShowCache`, `#[xX]` en `ShowMapper`, cadena `cause` segura en `SafeCall.toDomainError`, `5/5` tests JVM + `0` lint) en PR #6.
- Notas en curso / decisiones pendientes: Todas las features configuradas con `require_review_after: ["planner", "implementer"]`; pendiente merge humano de PR #6 para desbloquear `tvm-05-search-viewmodel`.
- Siguiente paso: Revisar y fusionar PR #6 en GitHub (en paralelo ya es ejecutable `tvm-04-design-system-splash`).

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `accepted / PR #6` | `ef0705a` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM (Round #1). |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
