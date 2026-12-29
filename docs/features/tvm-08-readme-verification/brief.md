# Brief — tvm-08-readme-verification

## Objetivo
Redactar el `README.md` entregable de la prueba técnica en español natural y conciso, y realizar la verificación final integral del proyecto.

## Alcance
- `README.md` claro y directo (sin relleno): API pública elegida (TVMaze y por qué), requisitos y cómo ejecutar la app y todos los tests (`./gradlew testDebugUnitTest :domain:test :usecases:test`), decisiones principales de arquitectura (`:domain`, `:usecases`, `:data`, `:app`), concurrencia/cancelación (`debounce` + `flatMapLatest`), caché en memoria (TTL 3 min + `TimeProvider`) y exclusiones conscientes (sin Room ni paginación).
- Validación final completa (`./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug assembleDebug`) verificando cobertura de todos los requisitos de Iberia.
