# Brief — tvm-04-design-system-splash

## Objetivo
Crear la base visual Material 3 de TVMaze (según `DESIGN.md`), la pantalla Splash sencilla y el contenedor de navegación tipada preparado para transición Hero.

## Alcance
- `TVMazeTheme` con paleta oscura grafito (`#121619`, `#1C2228`, `#2C353D`), acento *teal* TVMaze (`#3C948B`, `#57B8AE`), error coral (`#E05A5A` sobre `#251A1C`), tipografía y formas de `DESIGN.md`.
- Splash ligero con `androidx.core:core-splashscreen` e icono vectorial simple acorde a `docs/design/concepts/splash-v1.jpg` (sin retrasos artificiales).
- Rutas tipadas (`SearchRoute`, `DetailRoute(showId: Int)`) y `NavHost` envuelto en `SharedTransitionLayout` con *edge-to-edge* listo para conectar las pantallas en las siguientes slices.
