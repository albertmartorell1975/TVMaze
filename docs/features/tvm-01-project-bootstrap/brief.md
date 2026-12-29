# Brief — tvm-01-project-bootstrap

## Objetivo
Preparar la estructura multimódulo *Layer-Based* (`:domain`, `:usecases`, `:data`, `:app`) y el catálogo de dependencias (`gradle/libs.versions.toml`) sin lógica de negocio todavía.

## Alcance
- Añadir módulos `:domain`, `:usecases` (Kotlin JVM puros, sin Android) y `:data` (Android Library o Kotlin + Hilt) en `settings.gradle.kts`.
- Configurar Compose BOM, Material 3, Navigation Compose, Hilt + KSP, Coroutines, Retrofit + OkHttp + Kotlinx Serialization, Coil, Core SplashScreen y librerías mínimas de test JVM (`JUnit` + `kotlinx-coroutines-test`, sin MockK/Robolectric/Espresso) compatibles con AGP `9.5.3` y `compileSdk 37`.
- Crear `@HiltAndroidApp`, `MainActivity` mínima con *edge-to-edge*, bloqueo de orientación en `portrait` y permiso `INTERNET`.
- Confirmar que `./gradlew testDebugUnitTest lintDebug assembleDebug` compila en verde.
