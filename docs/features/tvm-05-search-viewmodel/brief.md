# Brief — tvm-05-search-viewmodel

## Objetivo
Implementar el estado y la lógica de concurrencia de la búsqueda en `SearchViewModel` con cancelación real de tareas y tests unitarios JVM.

## Alcance
- Inicialización pasiva (arranca en estado vacío inicial sin llamada automática a red).
- Flujo de consulta con mínimo 2 caracteres, *debounce* (~350 ms), `distinctUntilChanged()` y cancelación cooperativa (`flatMapLatest`) para que una nueva búsqueda cancele inmediatamente la anterior y nunca pinte resultados antiguos.
- Gestión de estados según `docs/domain-model.md`: vacío inicial, cargando, resultados, sin resultados, error a pantalla completa (sin resultados previos) y error de sincronización inferior conservando resultados previos + acción `onRetry()` y `onClearQuery()`.
- Tests unitarios JVM concisos (2–3 `@Test` con `MainDispatcherRule` + `kotlinx-coroutines-test` y `FakeShowRepository`, sin Robolectric) demostrando cancelación real de búsquedas superpuestas, debounce, conservación de resultados ante error de sincronización y reintento.
