# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `50495e6`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-04-design-system-splash` (`not_started`, `spec.md` lista en `feature/tvm-04-design-system-splash`, Issue `#9`, pausa en checkpoint `"planner"`)
- PRs abiertas / bloqueos: Ninguna (`PR #6` fusionada en `develop @ 50495e6`)
- Última verificación: `2026-12-30 @ 50495e6`

## Handoff activo

- Objetivo: Revisar y aprobar `docs/features/tvm-04-design-system-splash/spec.md` (`complexity: medium`, `UI Involved: yes`, Issue `#9`) antes de lanzar `workflow-implementer` en `.worktrees/impl-tvm-04-design-system-splash`.
- Notas en curso / decisiones pendientes: Checkpoint humano `"planner"` activo (`require_review_after: ["planner", "implementer"]`); 0 assets raster (solo `VectorDrawable` XML para Splash y Atrás) y 0 nuevos `@Test` por capa puramente declarativa.
- Siguiente paso: Aprobar `spec.md` para iniciar Fase 2 (`workflow-implementer`) en el worktree aislado.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
| `2026-12-29` | `tvm-01-project-bootstrap` | `merged / PR #3` | `ae28980` | Bootstrap multimódulo (`:domain`, `:usecases`, `:data`, `:app`), Compose, Hilt `2.61` + Kotlin `2.4.21`, red y *edge-to-edge* fusionados en `develop`. |
| `2026-12-29` | `harness-init` | `done` | `39564fa` | Inicializados `AGENTS.md`, `PROGRESS.md`, `CONSTRAINTS.md`, `feature_list.json`, `.github/workflows/gate.yml` y `.gitattributes`. |
