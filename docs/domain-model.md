# Modelo de Dominio

## Conceptos principales

### `Show`
Entidad pura de dominio (sin dependencias de Android ni de red):
- `id: Int` — identificador único en TVMaze.
- `name: String` — título de la serie.
- `imageUrl: String?` — URL del póster (`medium` o `original` según pantalla; puede ser nula).
- `rating: Double?` — puntuación media sobre 10 (puede ser nula si no tiene votos).
- `genres: List<String>` — lista de géneros (puede venir vacía).
- `status: String?` — estado de emisión (p. ej. *Running*, *Ended*, mapeado a español en UI).
- `premieredYear: String?` — año de estreno extraído de `premiered` (`YYYY-MM-DD`).
- `summary: String?` — sinopsis limpia de etiquetas HTML.

### `DomainError`
Errores tipados que cruzan la frontera `:data` → `:domain` → `:app`:
- `NetworkUnavailable` — sin conexión o timeout.
- `RateLimited` — HTTP 429 de TVMaze.
- `ServerError` — respuestas 5xx o error HTTP inesperado.
- `NotFound` — serie no encontrada (HTTP 404 en `GET /shows/{id}`).
- `Unknown` — fallo inesperado de parseo o E/S.

*(Nota: `CancellationException` nunca se captura como `DomainError`; siempre se relanza para respetar la cancelación estructurada.)*

### `CacheEntry` *(interno de `:data`)*
- `shows: List<Show>`
- `storedAtMillis: Long`
- Vigencia: `(nowMillis - storedAtMillis) < ttlMillis`, con `ttlMillis = 3 * 60 * 1000L` (3 minutos).

## Relaciones

- Una `NormalizedQuery` apunta a 0 o 1 `CacheEntry` en la caché en memoria.
- Cada `CacheEntry` contiene de `0` a `N` instancias de `Show` (TVMaze suele devolver hasta 10).
- La caché también permite recuperar un `Show` por `id` si ya fue descargado en alguna búsqueda vigente, reduciendo llamadas al abrir el detalle.

## Estados y ciclos de vida

### Ciclo de vida de la pantalla de búsqueda

```mermaid
stateDiagram-v2
    [*] --> EmptyInitial: Al salir del Splash
    EmptyInitial --> Loading: query >= 2 chars tras debounce
    Loading --> Results: API o caché devuelve items
    Loading --> EmptyNoResults: API o caché devuelve lista vacía
    Loading --> FullscreenError: Error sin resultados previos
    Results --> ResultsLoading: Nueva query >= 2 chars (mantiene lista)
    ResultsLoading --> Results: Nueva respuesta con items
    ResultsLoading --> EmptyNoResults: Nueva respuesta vacía
    ResultsLoading --> ResultsWithSyncError: Error (conserva resultados previos)
    ResultsWithSyncError --> ResultsLoading: Pulsar Reintentar o nueva query
    FullscreenError --> Loading: Pulsar Reintentar o nueva query
    Results --> EmptyInitial: Borrar query (vacía)
    EmptyNoResults --> EmptyInitial: Borrar query (vacía)
    FullscreenError --> EmptyInitial: Borrar query (vacía)
```

### Ciclo de vida de la caché por consulta

1. **Consulta vacía o < 2 caracteres:** no consulta caché ni red; cancela cualquier búsqueda en curso.
2. **Acierto vigente (*Cache Hit*):** existe entrada para `NormalizedQuery` y `now - storedAt < 3 min` → devuelve los resultados sin llamar a red.
3. **Expiración (*Cache Miss / Expired*):** no existe entrada o `now - storedAt >= 3 min` → llama a `GET /search/shows?q={query}`.
   - Si responde bien → guarda la nueva `CacheEntry` con el instante actual y devuelve los resultados.
   - Si falla → no borra resultados visibles en UI ni guarda errores en caché; devuelve `DomainError`.

### Ciclo de vida de la pantalla de detalle

1. Recibe `showId: Int` por navegación tipada.
2. Busca primero el `Show` por `id` en la caché en memoria (respuesta inmediata para acompañar la transición Hero).
3. Si no está en memoria (p. ej. tras *process death*): llama a `GET /shows/{id}` como respaldo y muestra carga/error mínimo si falla.

## Escenarios clave

- **Cancelación por escritura rápida:** el usuario busca `"break"`, la petición tarda y antes de terminar escribe `"dark"`. La coroutine (y llamada HTTP) de `"break"` se cancela y sus datos jamás se pintan en pantalla.
- **Reutilización de caché:** busca `"dark"`, abre una serie, vuelve atrás o busca otra cosa y vuelve a escribir `"dark"` antes de 3 minutos → responde al instante desde memoria sin tráfico de red.
- **Fallo con resultados previos:** tiene resultados de `"breaking"`, pierde conectividad y busca `"dark"` → siguen viéndose las tarjetas de `"breaking"` y aparece el aviso inferior *"Error de sincronización"* con botón *"Reintentar"*.

## Casos borde

- **Campos nulos en TVMaze:** algunas series no tienen `image`, `rating.average`, `premiered`, `genres` o `summary`. La UI debe mostrar placeholder visual en el póster, ocultar el badge de nota si es nula y mostrar un texto discreto si falta la sinopsis.
- **HTML en `summary`:** TVMaze devuelve párrafos HTML (`<p>`, `<b>`, `<i>`). Se limpia a texto plano antes de exponerlo en dominio/UI.
- **Búsqueda con espacios o mayúsculas:** `"  Dark "` y `"dark"` comparten clave de caché.
- **Lista vacía válida:** buscar `"zzzzzz"` devuelve `200 OK` con `[]`. Se distingue claramente de un error de red y muestra estado *"Sin resultados"* (y puede cachearse o no; cachear resultados vacíos dentro del TTL también evita repetir peticiones inútiles).
- **Cancelación al limpiar el campo:** si el usuario pulsa la `X` de la barra mientras hay una petición volando, esa petición se cancela y la pantalla vuelve al estado vacío inicial.
