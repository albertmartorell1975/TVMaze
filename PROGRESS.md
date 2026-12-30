# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `50495e6`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-04-design-system-splash` (`in_progress` en `.worktrees/impl-tvm-04-design-system-splash`, Issue `#9`)
- PRs abiertas / bloqueos: Ninguna (`PR #6` fusionada en `develop @ 50495e6`)
- Última verificación: `2026-12-30 @ 50495e6`

## Handoff activo

- Objetivo: Implementar `tvm-04-design-system-splash` (`complexity: medium`, `UI Involved: yes`, Issue `#9`) con Splash Opción A (0 ms bloqueo + *fade-out* ~250 ms) y blindaje anti-salt blanc (`#121619` en Splash, `windowBackground`, `colorBackground` y `Surface`).
- Notas en curso / decisiones pendientes: Checkpoint `"planner"` aprobado; próximo stop en `"implementer"` (`status: "passing"`) antes de lanzar `workflow-validator`.
- Siguiente paso: Ejecutar 🟡 `workflow-implementer` dentro de `.worktrees/impl-tvm-04-design-system-splash`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
