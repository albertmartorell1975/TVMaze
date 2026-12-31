# Validation Report: tvm-05-search-viewmodel

> 🟢 **Validator**: `[VALIDATOR · workflow-validator]`
> **Verdict**: `accept`
> **Reviewed SHA**: `d181f38` (`d181f3839688faa835c531040b466f4431650cf5`)
> **Published Code SHA**: `b9e0281` *(bit-for-bit code-tree parity verified against `d181f38`)*
> **Mode**: `Full 4-Level` (`Phase 3B: qa-verify`, `complexity: medium`, `Fast Path: false`)
> **Spec Contract**: `docs/features/tvm-05-search-viewmodel/spec.md`
> **Iteration**: 1

---

## 1. 4-Level Validation Matrix

| Validation Level | Status (`PASS` / `FAIL` / `SKIPPED` / `FAST-PATH`) | Summary & Evidence |
| :--- | :--- | :--- |
| **1. Spec Contract, Behavior & Anti-Slop** | `PASS` | Los 4 Acceptance Scenarios (inicialización pasiva, umbral `< 2`, *debounce* 350 ms, deduplicación normalizada, cancelación cooperativa vía `flatMapLatest`, `onClearQuery()` inmediato, `EmptyNoResults`, `FullscreenError`, `syncError` conservando resultados previos, `onRetry()` idempotente sin *debounce*, restauración con `SavedStateHandle` y `ShowCardUiModel` sin nulos/defaults) se cumplen con lógica real. Diff mínimo y proporcionado (7 archivos en `:app`, 651 líneas); KDoc concisa en inglés solo en contratos públicos y 0 KDoc en zonas prohibidas. |
| **2. Security & Scope Discipline** | `PASS` | Alcance `WIP=1` exacto respecto a `Expected File Changes` (solo `:app`, 0 cambios en `:domain`, `:usecases`, `:data`, `AndroidManifest.xml`, `strings.xml`, navegación ni Gradle). Sin secretos, logs de PII ni datos sensibles en `SavedStateHandle` (solo `String` ligero `KEY_QUERY` privado, limpiado con `remove()`). |
| **3. `static-audit`, Compiler/Tests, Architecture, Perf & Memory** | `PASS` | `static-audit.mjs` en `PASS` (`0` blockers, `4` warnings confirmados como falsos positivos, `0` `UNDECLARED_DIFF_SKILLS`, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`). Gate `@compiler` + `assembleDebug` verde con grafo Hilt validado; reejecución forzada (`--rerun`) de los `4/4` tests nuevos en `:app` en verde; Lint XML/SARIF sin incidencias en archivos tocados (`0` errores/warnings). Cumple arquitectura MVVM pasiva, coroutines/Flow, Hilt, Proceso Muerto (#18), Lens B de memoria/ciclo de vida y presupuesto estricto (`4 @Test`, máx. `3/clase`, sin MockK/Robolectric). |
| **4. Runtime, Activity Recreation & Process Death** | `SKIPPED` | `N/A` (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). Esta slice no introduce pantallas Compose ni rutas; la restauración de `SavedStateHandle` se valida en JVM caja negra aquí y los Probes 4A/4B en emulador corresponden a `tvm-06-search-screen` (`spec.md` §5 y §8). |

---

## 2. Findings

### 2.1 Blocking Findings (Critical / High / Medium)
No se han identificado hallazgos bloqueantes.

### 2.2 Code & Abstractions To Remove (Anti-Slop)
Ninguno — el diff es mínimo, directo y proporcionado a la especificación (217 líneas de producción y 434 de tests JVM sin wrappers especulativos, código muerto ni KDoc innecesaria).

### 2.3 Follow-ups, Spec-Smell Advisories & Non-Blocking Observations (Low / Out-of-Scope)
- **[Low · Nota heredada de Phase 3A]** `ShowCardUiMapper.kt:14`: `genres.firstOrNull()?.takeIf(String::isNotBlank)` devuelve `null` si el primer género estuviera en blanco aunque hubiera un segundo género válido. En producción es seguro porque `ShowMapper.kt:18` ya recorta y filtra géneros en blanco en `:data`; si se toca en el futuro, `genres.firstOrNull(String::isNotBlank)` sería ligeramente más defensivo sin coste extra.
- **[Low · Simplificación opcional]** `SearchViewModel.kt:46, 85, 157`: `retryCounter` y `SearchIntent.Retry.attempt` no se leen en ningún punto porque `distinctUntilChanged` ya deja pasar cualquier `SearchIntent.Retry` (`current !is SearchIntent.Retry && ...`). Se ajusta literalmente a `spec.md` §7 y no supone riesgo ni coste apreciable; en un refactor futuro podría simplificarse si se desea.

### 2.4 ⚠️ Runtime Anomalies (Pre-Existing / Out-of-Scope ANRs & Crashes)
N/A — Level 4 no ejecutado (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). No se observaron crashes ni ANRs.

---

## 3. Security Assessment Summary
* **Status**: `No issues found`
* **Details**:
  - **Componentes Android e Intents (`android-intent-security`)**: `AndroidManifest.xml`, actividades, servicios y navegación permanecen sin cambios.
  - **Secretos y configuración**: Cero claves, URLs privadas, lecturas de archivos locales (`local.properties`/`.env`) o `System.getenv` en código o tests.
  - **Almacenamiento y privacidad (`SavedStateHandle`)**: Solo persiste la cadena de búsqueda del usuario bajo clave privada `KEY_QUERY = "search_query"`, con limpieza explícita mediante `savedStateHandle.remove<String>(KEY_QUERY)` cuando el texto queda en blanco o se ejecuta `onClearQuery()`. No almacena secretos ni listas grandes (sin riesgo de `TransactionTooLargeException`).
  - **Frontera de errores y logs**: Cero llamadas a `Log.*`; los errores se mantienen tipados en `DomainError` sin exponer excepciones técnicas ni textos localizados en el ViewModel.

---

## 3.1 Per-Test Value & Falsifiability Audit

Presupuesto cumplido: `4 @Test` totales (`1` en `ShowCardUiMapperTest`, `3` en `SearchViewModelTest`; tope `<= 3/clase`, `<= 6` por slice), 100 % JVM con `FakeShowRepository` manual y `MainDispatcherRule`, sin MockK/Mockito, sin Robolectric y sin duplicación entre capas.

| `@Test` | Subject & Real Complexity | Production Line That Breaks If Inverted | Verdict (`KEEP` / `CONSOLIDATE` / `DELETE`) |
| :--- | :--- | :--- | :---: |
| `ShowCardUiMapperTest.toCardUiModel_formatsFullAndPartialShowFieldsWithoutNulls` | Formateo de presentación (`Locale.US` `"%.1f"`, separador `" · "` con combinaciones completas/parciales/nulas/en blanco y mapeo sin nulos) | `ShowCardUiMapper.kt#L11-L16` | `KEEP` |
| `SearchViewModelTest.initialState_isPassive_andQueryThresholdDebounceAndNormalizationFilterCalls` | Inicialización pasiva (`SharingStarted.Lazily`), umbral `< 2`, *debounce* exacto de 350 ms (349 ms vs +1 ms), deduplicación normalizada, `Results` y `EmptyNoResults(displayQuery)` | `SearchViewModel.kt#L51-L62`, `#L91-L108`, `#L120-L131` | `KEEP` |
| `SearchViewModelTest.overlappingSearches_andClearQuery_cancelInFlightRequestAndPreventStaleResults` | Cancelación cooperativa real vía `flatMapLatest` en búsquedas superpuestas (propagación de `CancellationException` sin error en UI) y cancelación inmediata + borrado de `SavedStateHandle` en `onClearQuery()` | `SearchViewModel.kt#L56`, `#L73-L76`, `#L92-L99` | `KEEP` |
| `SearchViewModelTest.searchErrors_handleFullscreenAndSyncErrorRetry_andSavedStateRestoresQuery` | Máquina de estados de error (`FullscreenError` vs `Results` + `syncError`), `onRetry()` sin *debounce* e idempotente con `isLoading`, y restauración en frío caja negra con `SavedStateHandle` (Trigger #18) | `SearchViewModel.kt#L42`, `#L78-L88`, `#L132-L143` | `KEEP` |

---

## 3.2 Verification & Edge-Case Audit (SHA `d181f38` -> Published `b9e0281`)

| Check / Mechanical Trace Probed | Verification Type (`Executed` / `Inspected` / `N/A` / `Inferred` / `Pending`) | Result | Concise Evidence |
| :--- | :---: | :---: | :--- |
| `static-audit.mjs --base feature/tvm-05-search-viewmodel --spec docs/features/tvm-05-search-viewmodel/spec.md` | `Executed` | `PASS` | `STATIC_AUDIT_STATUS=PASS`, `0` blockers, `4` warnings (todos falsos positivos `MODEL_DEFAULT_PARAM` en `SearchViewModel.kt:46,117,128,140`), `0` pre-existing info, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false`, `UNDECLARED_DIFF_SKILLS=none` @ `d181f38` |
| `.\gradlew.bat testDebugUnitTest :domain:test :usecases:test lintDebug assembleDebug --parallel --build-cache --configuration-cache` | `Executed` | `PASS` | `BUILD SUCCESSFUL` (exit `0`, 21s) dentro de `.worktrees/impl-tvm-05-search-viewmodel`; grafo Hilt y APK debug compilados sin errores @ `d181f38` |
| `.\gradlew.bat :app:testDebugUnitTest --rerun --tests "com.albertmartorell.tvmaze.ui.search.*"` | `Executed` | `PASS` | Ejecución fresca (`1 executed`) con `4/4` tests nuevos en verde según XML (`SearchViewModelTest`: 3/3; `ShowCardUiMapperTest`: 1/1); regresión en módulos previos verde (`SearchShowsUseCaseTest`: 3/3, `ShowMapperTest`: 2/2, `ShowRepositoryImplTest`: 3/3) @ `d181f38` |
| Android Lint XML & SARIF (`app/build/reports/lint-results-debug.{xml,sarif}`) | `Inspected` | `PASS` | `0` errores y `0` warnings en los 7 archivos nuevos de `:app`; solo 7 avisos preexistentes de versión en `gradle/libs.versions.toml` (sin modificar) @ `d181f38` |
| Arquitectura, SOLID, Process Death (#18), KDoc & Lens B (Memoria/Ciclo de vida) | `Inspected` | `PASS` | Cero `init {}`, `_query.update {}` atómico, cero `R.string`, `ShowCardUiModel` no nulo/sin defaults, `@HiltViewModel` + DIP, `SavedStateHandle` con clave privada y `remove()`, sin retención de `Context`/`Activity` ni fugas de scope (Lens A Compose UI: `N/A`, 0 archivos UI tocados) @ `d181f38` |
| Scoped PITest (`PITEST_REQUIRED=false`) & Roborazzi Visual Audit (`SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`) | `N/A` | `N/A` | `PITEST_REQUIRED=false` (módulo `:app` sin PITest) y `0` snapshots cambiados según manifest determinista @ `d181f38` |
| `[Phase 3A · Trace 1 — Untouched-Caller Ripple Trace]` | `Inspected` | `PASS` | 7 archivos nuevos exclusivamente en `:app` (`ui/search` y `test`); `0` cambios en `:domain`, `:usecases`, `:data`, `TVMazeNavHost.kt`, `Destinations.kt` ni Gradle. Cadena Hilt verificada de extremo a extremo (`SearchViewModel` -> `SearchShowsUseCase` -> `ShowRepository` -> `DataBindingsModule` -> `ShowRepositoryImpl` -> `TvMazeApi`/`InMemoryShowCache`/`SystemTimeProvider`, `@HiltAndroidApp`, `@AndroidEntryPoint`). Paquete de soporte de tests `com.albertmartorell.tvmaze.testing` sin colisión con el fake de `:usecases` @ `d181f38` |
| `[Phase 3A · Trace 2 — SDK Callback & Failure-Path Trace]` | `Inspected` | `PASS` | Inicialización pasiva (`SharingStarted.Lazily`, `0` `init {}`); `executeSearch` sin `try/catch` propaga `CancellationException` intacta; `safeCall` aguas abajo mapea toda excepción no cancelatoria a `Result.Error(DomainError)` con timeouts OkHttp de 15 s; `isLoading` no puede quedar atascado en `true`; `onRetry()` aplica guarda síncrona (`uiState.value.isLoading` + `isSearchable`) con `Channel(CONFLATED)` saltando *debounce* y `distinctUntilChanged`; `onClearQuery()` limpia `SavedStateHandle` y emite `Cleared` al instante; `Show.toCardUiModel()` formatea nulos/blancos con `Locale.US` sin lanzar excepciones @ `d181f38` |
| `[Phase 3A · Trace 3 — State/Data Continuity & Preview Trace]` | `Inspected` | `PASS` | Transiciones de estado (`EmptyInitial`, `Loading`, `Results`, `EmptyNoResults`, `FullscreenError`, `syncError` preservando `Results` previos ante error de resincronización y durante carga de reintento) verificadas; `SavedStateHandle` guarda únicamente `KEY_QUERY` (`"search_query"`) y lo elimina con `remove()` en blanco/`onClearQuery()`; restauración en frío rehidrata `_query` y relanza la consulta perezosamente al colectar. Parte de Compose `@Preview`: `N/A` (0 archivos UI tocados) @ `d181f38` |
| Guard de solo lectura (`git status --porcelain` & `HEAD`) | `Executed` | `PASS` | Worktree `.worktrees/impl-tvm-05-search-viewmodel` y repo raíz sin modificaciones (`git status --porcelain` vacío) y `HEAD == d181f3839688faa835c531040b466f4431650cf5` @ `d181f38` |

---

## 3.3 Level 4 Process Death & Recreation Matrix

`N/A` — Slice sin UI (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). La restauración en frío de `SavedStateHandle` se ha verificado mediante test JVM caja negra (`SearchViewModelTest.searchErrors_handleFullscreenAndSyncErrorRetry_andSavedStateRestoresQuery`). Los Probes 4A y 4B en emulador se ejecutarán al integrar `SearchViewModel` con `SearchScreen` en `tvm-06-search-screen`.
