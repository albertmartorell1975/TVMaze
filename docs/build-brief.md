# Build Brief — TVMaze

## Problema

Construir una aplicación Android sencilla y bien estructurada para la prueba técnica de Iberia que demuestre en la práctica:
- Separación clara por capas (`:domain`, `:usecases`, `:data`, `:app`).
- UI 100 % en Jetpack Compose con Material 3.
- Búsqueda contra una API pública real con cancelación efectiva de peticiones en curso.
- Caché en memoria por consulta con expiración temporal (TTL).
- Tests unitarios útiles y código claro, fácil de explicar en entrevista.

## Punto de partida

Proyecto Android vacío creado en Android Studio (`com.albertmartorell.tvmaze`, `minSdk 26`, `compileSdk 37`), sin código de aplicación ni dependencias de Compose/red configuradas todavía.

## Usuarios objetivo

- **Usuario final:** persona que busca series de TV en móvil (solo orientación vertical) y consulta su ficha básica.
- **Evaluador técnico (Iberia):** ingeniero Android que revisará arquitectura, concurrencia, caché, tests y README antes de la entrevista técnica.

## Objetivos

1. Permitir buscar series contra la API pública de TVMaze (`GET /search/shows?q={query}`) a partir de **2 caracteres**, con *debounce* (~350 ms) para cuidar el *rate limit* (~20 req / 10 s).
2. Cancelar de inmediato cualquier búsqueda anterior mediante `flatMapLatest` cuando el usuario lanza una nueva, evitando resultados fuera de orden.
3. Cachear en memoria los resultados por consulta normalizada con un **TTL de 3 minutos** (sin llamada de red si la entrada sigue vigente; refresco desde red al expirar).
4. Mostrar el detalle de la serie seleccionada con al menos 3 campos relevantes (máximo 5, imagen incluida) y transición Hero desde el póster de la tarjeta.
5. Gestionar los estados de vacío y error con claridad:
   - Pantalla de presentación (*splash*) breve al abrir la app.
   - Estado vacío a pantalla completa al entrar por primera vez (sin llamada automática al arrancar).
   - Error a pantalla completa con botón **Reintentar** si falla la búsqueda sin resultados previos.
   - Aviso inferior de **Error de sincronización** con botón **Reintentar** si falla una nueva búsqueda cuando ya existen resultados visibles.
6. Entregar tests unitarios concisos con *fakes* manuales en `:usecases` (`FakeShowRepository`), `:data` (hit de caché y expiración por TTL) y `:app` (cancelación y estados en `SearchViewModel`), más un `README.md` directo y claro.

## Fuera de alcance (Non-Goals)

- **Sin Room ni persistencia en disco:** caché estrictamente en memoria; el requisito no pide almacenamiento local.
- **Sin paginación:** `GET /search/shows` de TVMaze devuelve directamente los ~10 resultados más relevantes sin parámetro `page`. Se usa `LazyVerticalGrid` por buena práctica de rendimiento.
- **Sin multi-idioma ni rotación:** UI únicamente en español y bloqueada en orientación *portrait* para móvil.
- **Sin funcionalidades extra:** nada de favoritos, filtros por chips, episodios, reparto, cuentas de usuario ni autenticación.
- **Sin soporte específico de tema claro/oscuro dinámico:** paleta única oscura limpia inspirada en TVMaze.

## Corte vertical del MVP

1. **Splash** sencillo de entrada → navega a Búsqueda.
2. **Búsqueda** → empieza en estado vacío; al escribir ≥ 2 caracteres aplica *debounce* (~350 ms), cancela peticiones previas, consulta caché (TTL 3 min) o red, y pinta resultados en grid de 2 columnas (máx. 4 campos por tarjeta). Maneja "sin resultados", error inicial a pantalla completa y error inferior conservando resultados previos.
3. **Detalle** → al pulsar una tarjeta, transición Hero del póster hacia la ficha de la serie (máx. 5 campos: imagen, título, puntuación, géneros/estado y sinopsis limpia de HTML). Carga por `showId` desde caché en memoria con *fallback* a `GET /shows/{id}` si no está disponible.

## Plan de validación

- **Tests JVM en `:usecases`:** lógica de consulta (mínimo 2 caracteres, normalización, propagación de resultados y errores) usando un `FakeShowRepository` manual (sin MockK).
- **Tests JVM en `:data`:** acierto de caché sin llamada de red dentro del TTL, expiración tras superar los 3 minutos (con `FakeTimeProvider` determinista) y actualización de caché desde red.
- **Tests JVM en `:app` (`SearchViewModel`):** cancelación real vía `flatMapLatest` cuando entra una nueva búsqueda antes de terminar la anterior, verificación de que no se emiten resultados obsoletos, y comportamiento de error conservando resultados previos (sin Robolectric ni tests instrumentados de UI).
- **Verificación de build:** `./gradlew testDebugUnitTest lintDebug assembleDebug` y prueba manual en emulador/dispositivo (búsqueda rápida, modo avión con/sin resultados previos, transición Hero al detalle).

## Criterios de éxito

- Cumple todos los requisitos funcionales y técnicos de la prueba de Iberia sin sobreingeniería.
- `testDebugUnitTest`, `lintDebug` y `assembleDebug` pasan en verde.
- La app arranca sin claves ni configuración manual y cualquier revisor puede compilarla y entender el código en pocos minutos.
- `README.md` explica brevemente la API elegida, cómo ejecutar app/tests y las decisiones de arquitectura, caché y cancelación.

## Notas operativas y de entorno

- **API pública:** `https://api.tvmaze.com` (sin API key ni autenticación).
- **Observabilidad:** logs acotados únicamente a `debug` en errores de red/caché; sin telemetría ni PII.
