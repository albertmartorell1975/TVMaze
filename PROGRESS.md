# Tablero de Progreso

## Estado actual

- Raíz del repositorio: `c:\Users\JoanGN\AndroidStudioProjects\TVMaze` (rama base: `develop` @ `8279911`)
- Gate de verificación canónico: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
- Feature activa: `tvm-06-search-screen` (`accepted` en `feature/tvm-06-search-screen` @ `9efbd7e`, Issue `#11`, pendiente de publicar PR)
- PRs abiertas / bloqueos: Pendiente de abrir PR para `tvm-06-search-screen` (bloqueará `tvm-07-show-detail` hasta su merge)
- Última verificación: `2026-12-31 @ 9efbd7e`

## Handoff activo

- Objetivo: `tvm-06-search-screen` aceptada (`9efbd7e`, paridad con `675830a`: `SearchScreen`, `SearchBarSection`, `ShowGridCard` con `key(content.shows)` y `ShowPosterSharedElementKey`, `SearchStatusViews`, `UiText`/`DomainErrorExt`, 8 `VectorDrawable` XML, `TVMazeNavHost`, `1 @Test` JVM, `static-audit` `0/0`, `@compiler` PASS, Probes 4A/4B PASS).
- Notas en curso / decisiones pendientes: Publicando PR contra `develop` (Issue `#11`).
- Siguiente paso: Revisar y fusionar la PR de `tvm-06-search-screen` en GitHub para desbloquear `tvm-07-show-detail`.

## Hitos recientes (Últimos 5 — FIFO)

| Fecha | Feature | Estado / PR | SHA | Resumen |
| :--- | :--- | :--- | :--- | :--- |
| `2026-12-31` | `tvm-06-search-screen` | `accepted` | `9efbd7e` | `SearchScreen` M3, grid 2 col (`key(content.shows)` + Hero), estados vacío/error/sync-banner, `UiText`/`DomainErrorExt`, 8 vectores, `1 @Test` JVM y Probes 4A/4B PASS. |
| `2026-12-31` | `tvm-05-search-viewmodel` | `merged / PR #15` | `8279911` | `SearchViewModel` pasivo (`flatMapLatest`, debounce 350 ms, `syncError`, `onRetry` idempotente, `SavedStateHandle`), `ShowCardUiMapper` y `4 @Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-04-design-system-splash` | `merged / PR #14` | `f4e1ae0` | `TVMazeTheme` M3 oscuro, Splash Opción A (*fade-out* 250 ms), `TVMazeNavHost` + `SharedTransitionLayout`, `ShowPosterSharedElementKey` y Probes 4A/4B PASS fusionados en `develop`. |
| `2026-12-30` | `tvm-03-data-tvmaze-cache` | `merged / PR #6` | `50495e6` | Cliente Retrofit TVMaze, `HtmlSanitizer` puro (`#[xX]`), caché TTL 3 min con purga en escritura, `SafeCall` cadena `cause`, Hilt y 5 `@Test` JVM fusionados en `develop`. |
| `2026-12-30` | `tvm-02-domain-contracts` | `merged / PR #4` | `6d996fa` | Contratos puros `:domain` (`Show`, `DomainError`, `Result`, `QueryNormalizer`, `ShowRepository`), UseCases y 3 `@Test` JVM fusionados en `develop`. |
