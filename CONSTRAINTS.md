# Restricciones Operativas

Reglas duraderas `MUST` y `MUST NOT` específicas del proyecto TVMaze. No duplicar guías generales ya recogidas en `AGENTS.md` o `.agents/skills`.

- **MUST**: Redactar toda la documentación (`spec.md`, `README.md`, descripciones de PR) en español natural, directo, conciso y con tono humano, sin verbosidad ni relleno.
- **MUST**: Seguir el presupuesto estricto de `testing-setup`: pocos tests JVM puros de alto valor con *fakes* manuales (`JUnit` + `kotlinx-coroutines-test`), sin MockK/Mockito, sin Robolectric ni tests instrumentados de UI.
- **MUST**: Mantener `:domain` y `:usecases` como módulos Kotlin puros, sin dependencias de Android (`android.*`) ni de librerías de red.
- **MUST**: Usar caché en memoria por consulta normalizada (`trim().lowercase()`) con TTL de 3 minutos y un reloj inyectable (`TimeProvider`) para tests JVM deterministas.
- **MUST**: Propagar siempre `CancellationException` sin capturarla como error de dominio ni mostrar errores falsos en UI al cancelar búsquedas en curso.
- **MUST**: Limpiar etiquetas HTML de `summary` en `:data` con lógica Kotlin pura (sin `android.text.Html`) para mantener los tests de `:data` 100 % JVM.
- **MUST**: Mantener la UI íntegramente en español, orientada a móvil en vertical (*portrait*) y fiel a la jerarquía de `DESIGN.md` (máx. 4 campos por tarjeta, máx. 5 en detalle).
- **MUST**: Conservar los resultados previos visibles en búsqueda cuando falle una nueva sincronización y mostrar el aviso inferior con botón *Reintentar*.
- **MUST NOT**: Añadir Room ni persistencia en disco en este MVP.
- **MUST NOT**: Convertir ni copiar los conceptos de pantalla completa (`docs/design/concepts/*.jpg` o `docs/features/<id>/ui/screens/`) dentro de `res/drawable/`.
- **MUST NOT**: Añadir funcionalidades fuera de alcance (favoritos, filtros extra, paginación, cuentas de usuario o reparto/episodios).
