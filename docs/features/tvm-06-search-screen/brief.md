# Brief — tvm-06-search-screen

## Objetivo
Implementar la pantalla principal de búsqueda en Jetpack Compose siguiendo `DESIGN.md` y los conceptos aceptados en `docs/design/concepts/search-*.jpg`.

## Alcance
- Cabecera compacta TVMaze + barra de búsqueda tipo píldora en español con botón limpiar (`X`).
- Estado vacío inicial a pantalla completa (`search-empty-v1.jpg`).
- Grid de 2 columnas (`LazyVerticalGrid` con `key = { it.id }`) donde cada tarjeta muestra como máximo 4 campos: póster vertical con clave de elemento compartido (`sharedElement`), badge de puntuación (oculto si es nulo), título y género principal + año (`search-results-v1.jpg`).
- Estado sin resultados, error a pantalla completa con botón **Reintentar** (`search-error-fullscreen-v1.jpg`) y banner inferior flotante de **Error de sincronización** con **Reintentar** conservando el grid previo (`search-results-sync-error-v1.jpg`).
- Accesibilidad en español (`contentDescription`, objetivos ≥ 48dp) y respeto a `imePadding` / *edge-to-edge*.
