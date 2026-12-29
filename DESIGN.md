---
name: TVMaze Android Design Direction
description: Material 3 oscuro y minimalista inspirado en el acento teal de TVMaze, orientado a móvil en vertical y español.
designAssets:
  sourceOfTruth: []
  generatedConcepts:
    - path: docs/design/concepts/splash-v1.jpg
      role: Pantalla de presentación inicial (Splash)
      status: inspiration
    - path: docs/design/concepts/search-empty-v1.jpg
      role: Estado vacío inicial al entrar en búsqueda
      status: inspiration
    - path: docs/design/concepts/search-results-v1.jpg
      role: Resultados de búsqueda en grid de 2 columnas
      status: inspiration
    - path: docs/design/concepts/search-error-fullscreen-v1.jpg
      role: Error de conectividad a pantalla completa sin resultados previos
      status: inspiration
    - path: docs/design/concepts/search-results-sync-error-v1.jpg
      role: Aviso inferior de error de sincronización manteniendo resultados previos
      status: inspiration
    - path: docs/design/concepts/show-detail-v1.jpg
      role: Pantalla de detalle con 5 campos clave y transición Hero
      status: inspiration
colors:
  primary: "#3C948B"
  primaryLight: "#57B8AE"
  background: "#121619"
  surface: "#1C2228"
  surfaceBorder: "#2C353D"
  textPrimary: "#F1F5F7"
  textSecondary: "#9AA6B2"
  error: "#E05A5A"
  errorSurface: "#251A1C"
  ratingStar: "#F2C94C"
typography:
  h1:
    fontFamily: Roboto / Default Sans
    fontSize: 24sp
    fontWeight: 700
  title:
    fontFamily: Roboto / Default Sans
    fontSize: 16sp
    fontWeight: 600
  body:
    fontFamily: Roboto / Default Sans
    fontSize: 14sp
    fontWeight: 400
  label:
    fontFamily: Roboto / Default Sans
    fontSize: 12sp
    fontWeight: 500
rounded:
  sm: 8dp
  md: 16dp
  pill: 999dp
spacing:
  xs: 4dp
  sm: 8dp
  md: 16dp
  lg: 24dp
components:
  search-bar:
    backgroundColor: "{colors.surface}"
    borderColor: "{colors.surfaceBorder}"
    focusedBorderColor: "{colors.primary}"
    rounded: "{rounded.pill}"
  show-card:
    backgroundColor: "{colors.surface}"
    rounded: "{rounded.md}"
  button-primary:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.background}"
    rounded: "{rounded.pill}"
  sync-error-banner:
    backgroundColor: "{colors.errorSurface}"
    borderColor: "{colors.error}"
    rounded: "{rounded.md}"
---

# Dirección de Diseño — TVMaze

## Resumen

Interfaz limpia, directa y sin ruido visual en Material 3. Combina superficies oscuras en grafito (inspiradas en las capturas de referencia aportadas) con el verde *teal* característico de TVMaze (`#3C948B`). Toda la UI está en español y pensada exclusivamente para móvil en vertical (*portrait*).

## Referencias de diseño existentes

- **Capturas de referencia (Rick & Morty):** aportadas en conversación durante el descubrimiento.
- **Autoridad:** solo inspiración de estructura (grid de 2 columnas con tarjetas limpias, jerarquía de detalle y pantalla de error centrada).
- **Notas:** descartar elementos que no aplican a TVMaze (favoritos, filtros superiores, paginador flotante y listado de episodios).

## Conceptos visuales generados

| Imagen | Rol | Estado |
| --- | --- | --- |
| `docs/design/concepts/splash-v1.jpg` | Pantalla Splash minimalista | Inspiración aceptada |
| `docs/design/concepts/search-empty-v1.jpg` | Estado vacío inicial tras el Splash | Inspiración aceptada |
| `docs/design/concepts/search-results-v1.jpg` | Grid de resultados (2 columnas, máx. 4 campos/card) | Inspiración aceptada |
| `docs/design/concepts/search-error-fullscreen-v1.jpg` | Error de red a pantalla completa | Inspiración aceptada |
| `docs/design/concepts/search-results-sync-error-v1.jpg` | Error de sincronización inferior conservando resultados | Inspiración aceptada |
| `docs/design/concepts/show-detail-v1.jpg` | Detalle de serie (máx. 5 campos + transición Hero) | Inspiración aceptada |

Notas de generación:
- Generados en 2 lotes de 3 con Nano Banana (9:16 portrait, paleta `#121619` / `#1C2228` / `#3C948B` / `#E05A5A`, textos en español).
- Son referencia direccional, no plantilla pixel-perfect: cuando haya conflicto, mandan los tokens y reglas de este documento.

## Personalidad visual

- **Limpia y directa:** foco total en los pósteres y la legibilidad; cero decoración superflua.
- **Feedback claro:** estados de carga discretos, errores comprensibles y acciones de reintento obvias.

## Colores

- **Fondo principal (`#121619`):** grafito oscuro con alto contraste para pósteres y texto.
- **Tarjetas y campos (`#1C2228`, borde `#2C353D`):** separación sutil sin sombras pesadas.
- **Acento TVMaze (`#3C948B` / `#57B8AE`):** foco de barra de búsqueda, icono de marca, badge de puntuación y botón *Reintentar*.
- **Error (`#E05A5A` sobre `#251A1C`):** reservado para estados de sin conexión y banner de error de sincronización.

## Tipografía

Tipografía nativa de Material 3 (Roboto / Sans del sistema) sin fuentes externas pesadas:
- Títulos de pantalla y serie: `SemiBold` / `Bold` en `#F1F5F7`.
- Metadatos (género, año, subtítulos): `Regular` / `Medium` en `#9AA6B2`.
- Sinopsis: cuerpo `14sp` con interlineado cómodo (`20sp`).

## Layout y pantallas principales

1. **Splash:** pantalla de entrada sencilla con icono TVMaze y título (implementación ligera usando `androidx.core:core-splashscreen` o vista mínima sin retrasos artificiales).
2. **Búsqueda (pantalla principal):**
   - Cabecera compacta con icono + `TVMaze`.
   - Barra de búsqueda tipo píldora con icono de lupa y botón `X` para limpiar.
   - **Estado vacío inicial:** icono centrado + *"Encuentra tu próxima serie"* + *"Escribe el título de una serie para empezar a buscar"*.
   - **Resultados:** `LazyVerticalGrid` de **2 columnas** (`16dp` margen lateral, `12dp` entre tarjetas). Cada tarjeta muestra como máximo **4 campos**: póster vertical (ratio ~2:3), badge flotante de puntuación (`★ 9.2`, oculto si es nulo), título (máx. 2 líneas con elipsis) y línea corta de género principal + año.
   - **Sin resultados:** estado vacío centrado indicando que no hubo coincidencias para la búsqueda.
   - **Error sin resultados previos:** icono de señal cortada + *"Sin conexión"* + mensaje breve + botón ancho **Reintentar**.
   - **Error con resultados previos:** mantiene visible el grid anterior y muestra abajo un banner flotante con borde coral (*"Error de sincronización"* + botón **Reintentar**).
3. **Detalle:**
   - Barra superior limpia con botón Atrás y título *"Detalle"*.
   - **Máximo 5 campos:** (1) póster vertical grande centrado con **transición Hero** (`SharedTransitionLayout` / `sharedElement`) desde la tarjeta, (2) título de la serie, (3) píldora de puntuación (`★`), (4) fila de *chips* con géneros y estado de emisión, (5) tarjeta de *"Sinopsis"* con texto limpio.

## Formas y espaciado

- Retícula base de `8dp` (`16dp` padding horizontal estándar).
- Tarjetas con esquinas redondeadas `16dp`; póster interior `12dp`; barra de búsqueda, chips y botones principales en formato píldora.
- Respeto estricto a *edge-to-edge* (`statusBarsPadding` / `navigationBarsPadding` / `imePadding`).

## Línea base de accesibilidad

- Objetivos táctiles mínimos de `48dp x 48dp` (botón Atrás, limpiar búsqueda, tarjetas, botón Reintentar).
- `contentDescription` en español para iconos con acción (`"Volver"`, `"Limpiar búsqueda"`, póster de cada serie) y `null` para iconos puramente decorativos.
- Contraste AA verificado entre texto `#F1F5F7` / `#9AA6B2` sobre superficies `#121619` / `#1C2228`, y texto oscuro `#121619` sobre botón primario `#3C948B` (5,02:1).

## Qué hacer y qué evitar

- **Hacer:** mantener la jerarquía limpia de 4 campos en tarjeta y 5 en detalle; usar placeholder sobrio cuando TVMaze no devuelva póster; preservar *edge-to-edge*.
- **Evitar:** añadir favoritos, barras inferiores, pestañas o datos secundarios que no pide la prueba; meter los mockups de `docs/design/concepts/` dentro de `res/drawable/`.

## Android Resource Conversion Policy

1. **Carpeta objetivo:** solo los recursos gráficos finales (PNG/JPEG de iconos o ilustraciones) ubicados en `docs/features/<feature-id>/ui/resources/` (o `docs/ui/resources/`) se convierten a formato `.webp` en `app/src/main/res/drawable/ic_<name>.webp` (topología *Layer-Based*). Los iconos simples de UI usan `Icons.Rounded` o `VectorDrawable` XML.
2. **Exclusión:** las capturas y mockups de pantalla completa (`docs/design/concepts/*.jpg` y `docs/features/<feature-id>/ui/screens/`) son únicamente referencia visual y **nunca** deben convertirse ni copiarse a `res/drawable/`.
