# Brief — tvm-03-data-tvmaze-cache

## Objetivo
Implementar la capa `:data` contra la API pública de TVMaze (`https://api.tvmaze.com`) con caché en memoria por consulta (TTL 3 minutos) y tests deterministas (requisito obligatorio de la prueba).

## Alcance
- Cliente Retrofit con `GET /search/shows?q={query}` y `GET /shows/{id}`, DTOs serializables y saneado de etiquetas HTML en `summary` con lógica Kotlin pura (sin `android.text.Html`).
- `TimeProvider` inyectable + `ShowCacheDataSource` / `InMemoryShowCache` *thread-safe* (`ConcurrentHashMap` o `Mutex`, clave normalizada, TTL 3 minutos, búsqueda de `Show` por `id` en caché).
- `ShowRepositoryImpl`: acierto de caché sin llamada de red dentro del TTL, refresco desde red al expirar, propagación intacta de `CancellationException` y mapeo de errores HTTP/IO (incl. 429) a `DomainError`.
- Módulos Hilt para Retrofit/OkHttp, caché y binding de `ShowRepository`.
- Tests unitarios JVM concisos (2–3 `@Test` con `FakeTvMazeApi` y `FakeTimeProvider`): hit de caché sin red dentro del TTL, expiración tras 3 minutos con refresco, lookup por `showId` con fallback, y mapeo de errores + propagación de `CancellationException`.
