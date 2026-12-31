# Validation Report: tvm-05-search-viewmodel

> 🟢 **Validator**: `[VALIDATOR · workflow-validator]`
> **Verdict**: `accept`
> **Reviewed SHA**: `c1633ed` (`c1633ed156ce3a06a6af6dd2de07b330948ce612`)
> **Published Code SHA**: `70d9424` *(bit-for-bit code-tree parity verified against `c1633ed`; ronda inicial: `d181f38` -> `b9e0281`)*
> **Mode**: `Full 4-Level` (`Phase 3B: qa-verify`, `PR Review Round #1`, `PR #15`, `complexity: medium`, `Fast Path: false`)
> **Spec Contract**: `docs/features/tvm-05-search-viewmodel/spec.md` + `docs/features/tvm-05-search-viewmodel/validator/pr-review.md` (`## PR Review Round #1`)
> **Iteration**: 1 (`review-fix` Round #1)

---

## 1. 4-Level Validation Matrix

| Validation Level | Status (`PASS` / `FAIL` / `SKIPPED` / `FAST-PATH`) | Summary & Evidence |
| :--- | :--- | :--- |
| **1. Spec Contract, Behavior & Anti-Slop** | `PASS` | Fidelidad íntegra a `spec.md` (Scenarios 1–4 intactos) y a `pr-review.md` (`## PR Review Round #1`): los 4 ítems aprobados (`#2`, `#3`, `#4`, `#7`) están implementados con precisión mínima (`6` archivos en `:app`, `+45 / -24` líneas) y los 3 ítems rechazados/diferidos (`#1`, `#5`, `#6`) NO fueron tocados. Cero *slop*, cero código muerto y KDoc concisa en inglés solo en contratos públicos (`SearchUiState`, `SearchContent`, `ShowCardUiModel`, `SearchViewModel`; `0` KDoc en tests). |
| **2. Security & Scope Discipline** | `PASS` | Alcance `WIP=1` estrictamente acotado al delta de Round #1 (`d9063cc..c1633ed`, solo `:app/ui/search` y su test JVM). Cero cambios en `:domain`, `:usecases`, `:data`, `AndroidManifest.xml`, navegación, `strings.xml` ni Gradle. Sin secretos, logs de PII ni datos sensibles en `SavedStateHandle` (mantiene solo `KEY_QUERY` privado y limpieza con `remove()`). Los comentarios de PR se trataron estrictamente como datos no confiables filtrados por `pr-review.md`. |
| **3. `static-audit`, Compiler/Tests, Architecture, Perf & Memory** | `PASS` | `static-audit.mjs` en `PASS` (`0` blockers, `0` warnings, `0` pre-existing info, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false`, `UNDECLARED_DIFF_SKILLS=none`). Gate `@compiler` + `assembleDebug` verde (`BUILD SUCCESSFUL`, 23 s) con `:app:testDebugUnitTest` ejecutado en vivo (`4/4` tests JVM en verde según XML) y Lint XML/SARIF limpio (`0` errores/warnings en archivos tocados). Cumple MVVM pasivo, Flow/Coroutines (`Channel.CONFLATED` + `tryReceive()`), Hilt, Process Death (#18), Lens B de memoria/ciclo de vida y presupuesto estricto (`4 @Test`, máx. `3/clase`, sin MockK/Robolectric). |
| **4. Runtime, Activity Recreation & Process Death** | `SKIPPED` | `N/A` (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). Esta slice no toca pantallas Compose ni rutas; la restauración de `SavedStateHandle` y el drenado de reintento previo a la colección se validan en JVM (`SearchViewModelTest`), y los Probes 4A/4B en emulador corresponden a `tvm-06-search-screen` (`spec.md` §5 y §8). |

---

## 1.1 PR Review Round #1 Compliance Check (`d9063cc..c1633ed`)

### Approved Action Items (`ACCEPT`) — Verificados como implementados
- **`#2` (`PASS`)** — `SearchViewModel.kt:66,76`: `retryRequests.tryReceive()` se invoca al inicio de `onQueryChange(newQuery: String)` y `onClearQuery()` antes de actualizar `savedStateHandle` y `_query`. Regresión cubierta dentro de `SearchViewModelTest.kt:172-184` manteniendo el total en `3 @Test` en `SearchViewModelTest`.
- **`#3` (`PASS`)** — `SearchUiState.kt:1-13` conserva `SearchUiState`; `SearchContent` se extrajo a `SearchContent.kt:1-13` y `ShowCardUiModel` a `ShowCardUiModel.kt:1-13` manteniendo exactamente el paquete `com.albertmartorell.tvmaze.ui.search`, visibilidad pública, KDoc, no nulabilidad y cero valores por defecto en `ShowCardUiModel`.
- **`#4` (`PASS`)** — `SearchViewModel.kt:42`: lectura inicial simplificada a `private val _query: MutableStateFlow<String> = MutableStateFlow(savedStateHandle[KEY_QUERY] ?: "")`, alineada con el operador `savedStateHandle[KEY_QUERY] = newQuery`.
- **`#7` (`PASS`)** — `ShowCardUiMapper.kt:7,13`: extraída `private const val RATING_FORMAT = "%.1f"` junto a `SUBTITLE_SEPARATOR` y reutilizada en `String.format(Locale.US, RATING_FORMAT, it)` conservando `Locale.US`.

### Rejected / Deferred Items (`DO NOT IMPLEMENT`) — Verificados como NO implementados
- **`#1` (`PASS`)** — `SearchViewModel.kt:52-56`: `distinctUntilChanged` permanece intacto; no se actualiza `EmptyNoResults.query` por cambios solo de mayúsculas/minúsculas.
- **`#5` (`PASS`)** — `SearchViewModel.kt:154-159`: `private sealed interface SearchIntent` permanece sin cambios conforme a `spec.md` §7.
- **`#6` (`PASS`)** — `ShowCardUiMapper.kt:13`: `Locale.US` se mantiene sin cambios para el formato determinista `"9.2"`.

---

## 2. Findings

### 2.1 Blocking Findings (Critical / High / Medium)
No se han identificado hallazgos bloqueantes.

### 2.2 Code & Abstractions To Remove (Anti-Slop)
Ninguno — el delta de Round #1 es mínimo, limpio y estrictamente proporcional a los 4 ítems aprobados en `pr-review.md`.

### 2.3 Follow-ups, Spec-Smell Advisories & Non-Blocking Observations (Low / Out-of-Scope)
Ninguno nuevo en Round #1 (se mantienen únicamente las notas `Low` no bloqueantes ya documentadas en la ronda inicial de `tvm-05-search-viewmodel`).

### 2.4 ⚠️ Runtime Anomalies (Pre-Existing / Out-of-Scope ANRs & Crashes)
N/A — Level 4 no ejecutado (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). No se observaron crashes ni ANRs.

---

## 3. Security Assessment Summary
* **Status**: `No issues found`
* **Details**:
  - **Componentes Android e Intents (`android-intent-security`)**: `AndroidManifest.xml`, actividades, servicios y navegación sin cambios.
  - **Secretos y configuración**: Cero credenciales, claves, `System.getenv` ni lecturas de archivos locales en código o tests.
  - **Almacenamiento y privacidad (`SavedStateHandle`)**: Persiste únicamente la consulta `String` bajo `KEY_QUERY` privado y la limpia con `savedStateHandle.remove<String>(KEY_QUERY)` cuando está en blanco o al ejecutar `onClearQuery()`.
  - **Frontera de confianza de PR**: Solo se aplicaron los ítems explícitamente aprobados en `pr-review.md`; no se introdujeron cambios de red, scripts ni dependencias.

---

## 3.1 Per-Test Value & Falsifiability Audit

Presupuesto cumplido: `4 @Test` totales en la feature (`1` en `ShowCardUiMapperTest`, `3` en `SearchViewModelTest`; `ADDED_TESTS=0` en Round #1, dentro de `<= 3/clase` y `<= 6` por slice), 100 % JVM con `FakeShowRepository` manual y `MainDispatcherRule`, sin MockK/Mockito ni Robolectric.

| `@Test` | Subject & Real Complexity | Production Line That Breaks If Inverted | Verdict (`KEEP` / `CONSOLIDATE` / `DELETE`) |
| :--- | :--- | :--- | :---: |
| `SearchViewModelTest.overlappingSearches_andClearQuery_cancelInFlightRequestAndPreventStaleResults` *(modificado en Round #1)* | Cancelación cooperativa vía `flatMapLatest`, limpieza inmediata de `SavedStateHandle` y nueva aserción de regresión verificando que `onRetry()` antes de colectar seguido de `onClearQuery()` descarta el reintento en cola y mantiene `EmptyInitial` con 0 llamadas al repositorio | `SearchViewModel.kt#L66`, `#L76`, `#L56`, `#L94-L101` | `KEEP` |
| `SearchViewModelTest.initialState_isPassive_andQueryThresholdDebounceAndNormalizationFilterCalls` *(sin cambios en Round #1)* | Inicialización pasiva, umbral `< 2`, *debounce* 350 ms, deduplicación normalizada, `Results` y `EmptyNoResults` | `SearchViewModel.kt#L51-L62`, `#L93-L110` | `KEEP` |
| `SearchViewModelTest.searchErrors_handleFullscreenAndSyncErrorRetry_andSavedStateRestoresQuery` *(sin cambios en Round #1)* | `FullscreenError`, `Results` + `syncError`, `onRetry()` idempotente sin *debounce* y restauración en frío con `SavedStateHandle` (Trigger #18) | `SearchViewModel.kt#L42`, `#L81-L91`, `#L134-L145` | `KEEP` |
| `ShowCardUiMapperTest.toCardUiModel_formatsFullAndPartialShowFieldsWithoutNulls` *(sin cambios en Round #1)* | Formateo `RATING_FORMAT = "%.1f"` con `Locale.US`, separador `" · "` y mapeo sin nulos ni defaults | `ShowCardUiMapper.kt#L7`, `#L9-L17` | `KEEP` |

---

## 3.2 Verification & Edge-Case Audit (SHA `c1633ed` -> Published `70d9424`)

| Check / Mechanical Trace Probed | Verification Type (`Executed` / `Inspected` / `N/A` / `Inferred` / `Pending`) | Result | Concise Evidence |
| :--- | :---: | :---: | :--- |
| `static-audit.mjs --base d9063cc --spec docs/features/tvm-05-search-viewmodel/spec.md` & `--base feature/tvm-05-search-viewmodel` | `Executed` | `PASS` | `STATIC_AUDIT_STATUS=PASS`, `0` blockers, `0` warnings, `0` pre-existing info, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false`, `UNDECLARED_DIFF_SKILLS=none` (`6` archivos/+45 líneas en `d9063cc..c1633ed`; `8` archivos/+51 líneas frente a `feature/tvm-05-search-viewmodel`) @ `c1633ed` |
| `.\gradlew.bat testDebugUnitTest :domain:test :usecases:test lintDebug assembleDebug --parallel --build-cache --configuration-cache` | `Executed` | `PASS` | `BUILD SUCCESSFUL in 23s` (`EXIT=0`) en `.worktrees/impl-tvm-05-search-viewmodel`; `:app:testDebugUnitTest`, `:app:lintDebug` y `:data:lintDebug` ejecutados (`4 executed, 10 from cache, 109 up-to-date`), grafo Hilt y APK debug verificados @ `c1633ed` |
| XML Test Results (`app/build/test-results/testDebugUnitTest/TEST-*.xml`) | `Inspected` | `PASS` | `SearchViewModelTest`: `3/3` passed (`0` failures/errors/skipped, 0.314 s); `ShowCardUiMapperTest`: `1/1` passed (`0` failures/errors/skipped, 0.001 s) @ `c1633ed` |
| Android Lint XML & SARIF (`app/build/reports/lint-results-debug.{xml,sarif}`) | `Inspected` | `PASS` | `0` errores y `0` warnings en todos los archivos de `:app`; solo 7 avisos preexistentes de actualización de dependencias en `gradle/libs.versions.toml` (sin modificar) @ `c1633ed` |
| PR Review Round #1 Fidelity (`#2, #3, #4, #7` aceptados; `#1, #5, #6` no implementados), Arquitectura, SOLID, Process Death (#18), KDoc & Lens B | `Inspected` | `PASS` | 4/4 ítems aprobados implementados y 3/3 rechazados intactos; inicialización pasiva (0 `init {}`), `_query.update {}`, cero `R.string`, `ShowCardUiModel` no nulo/sin defaults, `@HiltViewModel` + DIP, `SavedStateHandle` privado con `remove()`, sin retención de `Context`/`Activity` ni fugas de scope (Lens A Compose UI: `N/A`) @ `c1633ed` |
| Scoped PITest (`PITEST_REQUIRED=false`) & Roborazzi Visual Audit (`SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`) | `N/A` | `N/A` | `PITEST_REQUIRED=false` (`:app` sin PITest) y `0` snapshots modificados según el manifest determinista @ `c1633ed` |
| `[Phase 3A · Trace 1 — Untouched-Caller Ripple Trace]` | `Inspected` | `PASS` | `SearchContent` movido a `SearchContent.kt:1-13` y `ShowCardUiModel` movido a `ShowCardUiModel.kt:1-13` con paquete idéntico (`com.albertmartorell.tvmaze.ui.search`), visibilidad pública, KDoc y campos no nulos sin defaults; `SearchUiState.kt:9-13`, `SearchViewModel.kt`, `ShowCardUiMapper.kt`, `SearchViewModelTest.kt` y `ShowCardUiMapperTest.kt` resuelven sin rupturas ni efectos colaterales en `:app`, `:domain`, `:usecases` ni `:data` @ `c1633ed` |
| `[Phase 3A · Trace 2 — SDK Callback & Failure-Path Trace]` | `Inspected` | `PASS` | `retryRequests.tryReceive()` en `SearchViewModel.kt:66` (`onQueryChange`) y `SearchViewModel.kt:76` (`onClearQuery`) drena de forma determinista el elemento único de `Channel.CONFLATED`, sin bloquear, suspender ni lanzar excepciones, es no-op seguro con colector activo y no interfiere con llamadas posteriores a `onRetry()`; `savedStateHandle[KEY_QUERY] ?: ""` (`SearchViewModel.kt:42`) tipado por `_query: MutableStateFlow<String>` coincide con las claves de escritura/borrado; `RATING_FORMAT = "%.1f"` (`ShowCardUiMapper.kt:7,13`) mantiene el formateo exacto con `Locale.US` @ `c1633ed` |
| `[Phase 3A · Trace 3 — State/Data Continuity & Preview Trace]` | `Inspected` | `PASS` | Un `onRetry()` previo a la suscripción seguido de `onClearQuery()` o `onQueryChange()` drena el `Retry` obsoleto antes de actualizar `_query` y `SavedStateHandle` (cubierto por `SearchViewModelTest.kt:172-184`); continuidad de restauración en frío intacta (`SearchViewModelTest.kt:287-305`). Parte de Compose `@Preview` y migraciones Room: `N/A` (0 archivos UI o Room tocados) @ `c1633ed` |
| Guard de solo lectura (`git status --porcelain` & `HEAD`) | `Executed` | `PASS` | Worktree `.worktrees/impl-tvm-05-search-viewmodel` y repo raíz sin modificaciones (`git status --porcelain` vacío) y `HEAD == c1633ed156ce3a06a6af6dd2de07b330948ce612` @ `c1633ed` |

---

## 3.3 Level 4 Process Death & Recreation Matrix

`N/A` — Slice sin UI (`UI Involved: no`, `EMULATOR_SERIAL = N/A`). La restauración en frío de `SavedStateHandle` y el descarte del reintento previo a la colección se validan en JVM (`SearchViewModelTest`). Los Probes 4A y 4B en emulador se ejecutarán al integrar `SearchViewModel` con `SearchScreen` en `tvm-06-search-screen`.
