# Riesgos y Preguntas Abiertas

## Bloqueantes para la siguiente fase

Ninguno. El alcance, el modelo de dominio, la caché, la cancelación y la dirección visual están cerrados para pasar a `@harness-starter`.

## Decisiones para fase de implementación

- **Cliente HTTP y serialización:** elegir entre Retrofit + OkHttp + Kotlinx Serialization o Ktor Client al planificar la capa `:data`. *(Recomendación: Retrofit + OkHttp + Kotlinx Serialization por simplicidad, soporte nativo de cancelación en `suspend` y familiaridad en entrevistas Android.)*
- **Limpieza de HTML en `summary`:** usar regex/utilidad pura en Kotlin dentro de `:data` (sin `android.text.Html`) para mantener los tests de `:data` y `:domain` 100 % JVM puros.
- **Splash screen:** usar la API oficial `androidx.core:core-splashscreen` para evitar pantallas puente artificiales y mantener el arranque instantáneo.
- **Mapeo de estados de emisión:** traducir al español los valores habituales de TVMaze (`Running` → *En emisión*, `Ended` → *Finalizada*, `To Be Determined` → *Por confirmar*, `In Development` → *En desarrollo*) con fallback al texto original.

## Futuro / fuera de MVP

- Persistencia en disco con Room (la caché se encapsula tras una interfaz en `:data` para poder sustituirla sin afectar al resto de capas).
- Paginación (solo aplicable si se incorporase un catálogo general `GET /shows?page=N`).
- Soporte tablet / modo horizontal y tema claro/oscuro seleccionable.

## Supuestos

- La prueba se evaluará en un emulador o dispositivo móvil Android (API 26+) en orientación vertical y con acceso a internet hacia `api.tvmaze.com`.
- El plazo de entrega es el domingo 3; la simplicidad y la claridad del código tienen prioridad sobre adornos extra.

## Riesgos

| Riesgo | Impacto | Mitigación |
| --- | --- | --- |
| **Rate limit de TVMaze** (~20 req / 10 s por IP) | Respuestas HTTP 429 si se escribe rápido o se repiten consultas | Umbral mínimo de 2 caracteres + *debounce* (~350 ms) + caché en memoria (TTL 3 min) + manejo explícito de 429 como error recuperable |
| **Respuestas fuera de orden en búsquedas rápidas** | Mostrar resultados de una consulta anterior | `flatMapLatest` / cancelación cooperativa de coroutines + propagación intacta de `CancellationException` + tests unitarios específicos |
| **Pérdida de memoria (*process death*) en Detalle** | Pantalla vacía si el usuario vuelve tras matar el proceso | Pasar solo `showId` por navegación y hacer *fallback* a `GET /shows/{id}` si no existe en caché en memoria |
| **Datos incompletos en TVMaze** (`image`, `rating`, `summary` nulos) | UI rota o textos con etiquetas `<p>` | Modelo nullable bien tipado, saneado de HTML y placeholders limpios |
| **Complejidad accidental en transición Hero** | Fallos de composición o pruebas visuales frágiles | Usar `SharedTransitionLayout` oficial de Compose (Compose 1.7+) con claves estables por `show.id` y mantener el layout desacoplado |

## Tareas de verificación pendientes

- Confirmar versiones compatibles en `gradle/libs.versions.toml` al incorporar Compose BOM, Hilt, Navigation Compose, Coil y Retrofit con AGP `9.5.3`.
