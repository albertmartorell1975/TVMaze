# Brief — tvm-02-domain-contracts

## Objetivo
Definir el contrato puro de dominio y los casos de uso de TVMaze junto a sus tests unitarios JVM (requisito obligatorio de la prueba).

## Alcance
- En `:domain`: entidad `Show` (`id`, `name`, `imageUrl`, `rating`, `genres`, `status`, `premieredYear`, `summary`), jerarquía sellada `DomainError` (`NetworkUnavailable`, `RateLimited`, `ServerError`, `NotFound`, `Unknown`), resultado tipado o contrato de `ShowRepository` (`searchShows(query: String)` y `getShowById(showId: Int)`), y normalización de consulta (`trim().lowercase()`).
- En `:usecases`: `SearchShowsUseCase` (normaliza query, exige mínimo 2 caracteres) y `GetShowDetailUseCase`.
- Tests unitarios JVM concisos (1–3 `@Test` con `FakeShowRepository` manual, sin MockK) validando `SearchShowsUseCase`: normalización, regla de mínimo 2 caracteres y propagación de resultados/errores. No añadir tests triviales para contratos o pasarelas 1:1.
