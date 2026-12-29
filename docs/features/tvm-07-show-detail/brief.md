# Brief — tvm-07-show-detail

## Objetivo
Implementar la pantalla de detalle de serie (`ShowDetailViewModel` + `ShowDetailScreen`) con transición Hero desde la lista y tests unitarios del ViewModel.

## Alcance
- `ShowDetailViewModel` recibe `showId` vía `SavedStateHandle` / ruta tipada y consulta `GetShowDetailUseCase` (respuesta instantánea desde caché en memoria con *fallback* a `GET /shows/{id}` ante *process death*).
- `ShowDetailScreen` fiel a `DESIGN.md` y `docs/design/concepts/show-detail-v1.jpg`: barra superior con botón Atrás y título *"Detalle"*, y máximo **5 campos**: póster vertical centrado con transición Hero (`sharedElement`), título, píldora de puntuación (`★`), chips de géneros y estado traducido al español, y tarjeta de sinopsis limpia.
- Manejo limpio de carga/error si el fallback remoto falla; sin tests redundantes de UI (solo 1–2 tests JVM de `ShowDetailViewModel` si aporta cobertura real del fallback remoto/error).
