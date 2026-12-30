# Validation Report: tvm-02-domain-contracts

> 🟢 **Validator**: `[VALIDATOR · workflow-validator]`
> **Verdict**: `accept`
> **Reviewed SHA (`VALIDATED_SHA`)**: `19c94523d6b66387dd3866f3d2b51d7b010b287c` (`19c9452`)
> **Published Code SHA (`PUBLISHED_CODE_SHA`)**: `f1e819a` *(paridad de árbol verificada: `PARITY_EXIT=0`)*
> **Base Ref**: `feature/tvm-02-domain-contracts` @ `5f0243b`
> **Mode**: `Fast Path` (`complexity: low`, `UI Involved: no`)
> **Spec Contract**: `docs/features/tvm-02-domain-contracts/spec.md`
> **Iteration**: 1
> **Enforcement Manifest (`static-audit.mjs`)**: `STATIC_AUDIT_STATUS=PASS` · `FILES_AUDITED=9` · `ADDED_LINES=190` · `ADDED_TESTS=3` · `BLOCKERS=0` · `WARNINGS=0` · `PRE_EXISTING_INFO=0` · `PITEST_REQUIRED=false` · `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0` · `ROOM_MIGRATION_CHANGED=false` · `TRIGGERED_DIFF_SKILLS=repository-pattern-governance,testing-setup` (`UNDECLARED_DIFF_SKILLS`: none)

---

## 1. Veredicto y matriz de validación (4 niveles)

Se **acepta** (`accept`) la implementación en `19c9452` (publicada con paridad exacta en `f1e819a`). Los 9 archivos añadidos cumplen íntegramente `spec.md`, `CONSTRAINTS.md` y las skills declaradas (`module-architecture-governance`, `repository-pattern-governance`, `testing-setup` y `kotlin-style`), sin hallazgos bloqueantes, sin cambios fuera de alcance y con el árbol de trabajo limpio e inalterado (solo lectura verificada).

| Nivel de validación | Estado | Resumen y evidencia |
| :--- | :---: | :--- |
| **1. Spec Contract, Behavior & Anti-Slop** | `PASS` | Los 4 *Acceptance Scenarios* se cumplen con lógica real en `:domain` y `:usecases`. `Show` sin valores por defecto ni nulables extra (exactamente los 5 campos opcionales de `docs/domain-model.md`). `Result` sin helpers FP especulativos. `NormalizedQuery` centraliza `trim().lowercase()` y `MIN_LENGTH = 2`. KDoc breve en inglés estrictamente en los 6 contratos de `spec.md` §6 (0 KDoc en `GetShowDetailUseCase`, `FakeShowRepository` y `SearchShowsUseCaseTest`). |
| **2. Security & Scope Discipline** | `PASS` | `WIP=1` estricto: exactamente los 9 archivos previstos en `spec.md`. Cero cambios en Gradle, `:data`, `:app` ni rutas protegidas. Cero imports `android.*`, `androidx.*`, Retrofit, OkHttp, Hilt, MockK, Mockito o Robolectric en `:domain` y `:usecases`. Sin secretos ni manejo de `Intent`/almacenamiento. |
| **3. `static-audit`, Compiler/Tests, Architecture, Perf & Memory** | `PASS` | `static-audit.mjs` ejecutado con `0 blockers`, `0 warnings`, `0 pre-existing`. Test XML fresco (`TEST-com.albertmartorell.tvmaze.usecases.SearchShowsUseCaseTest.xml`): `3/3` en verde (`0` fallos, `0` omitidos). Lint XML fresco: `:data` con `0` incidencias; `:app` con `0` errores y `7` avisos preexistentes de versión en `gradle/libs.versions.toml` (sin tocar). `app-debug.apk` generado en el worktree (`13,671,119` bytes). Pureza Kotlin/JVM, orden de modificadores (`suspend operator fun invoke`), `companion object` al final y ausencia de `try/catch` que trague `CancellationException` verificados. `PITEST_REQUIRED=false`. Presupuesto de tests cumplido (`3` en `:usecases`, `0` en `:domain`, *fake* manual). |
| **4. Runtime, Activity Recreation & Process Death** | `FAST-PATH` | `N/A (Fast Path)` — `complexity: low`, `UI Involved: no`; sin cambios de UI, navegación, estado persistible ni migraciones de Room. No se requiere emulador. |

---

## 2. Hallazgos

### 2.1 Blocking Findings (Critical / High / Medium)
No blocking findings identified.

### 2.2 Code & Abstractions To Remove (Anti-Slop)
None — diff is minimal and proportionate (`9` archivos nuevos, `190` líneas añadidas, cero wrappers especulativos, cero código muerto y cero KDoc en zonas prohibidas).

### 2.3 Follow-ups, Spec-Smell Advisories & Non-Blocking Observations (Low / Out-of-Scope)
- `ShowRepository.searchShows(query: String)` acepta `String` en lugar de `NormalizedQuery`: decisión intencional documentada en `spec.md` §1 para permitir que los tests de `:data` (`tvm-03-data-tvmaze-cache`) validen equivalencias de caché con texto bruto; `SearchShowsUseCase` siempre normaliza antes de delegar.
- `NormalizedQuery.isSearchable` usa `value.length >= MIN_LENGTH` (unidades UTF-16 de `String.length`): menor, sin impacto práctico en títulos de TVMaze.
- `GetShowDetailUseCase` omite KDoc de forma intencional (`spec.md` §6) por ser una pasarela 1:1 hacia `ShowRepository.getShowById`.
- Sin test dedicado de propagación de `CancellationException`: aceptable dentro del presupuesto cerrado de `3` `@Test` al no existir ningún bloque `try/catch` en `:domain` ni `:usecases`.
- `app/build/reports/lint-results-debug.xml` reporta `7` avisos preexistentes (`GradleDependency` / `NewerVersionAvailable`) sobre `gradle/libs.versions.toml`, fuera del alcance de `tvm-02-domain-contracts` (no bloqueante).

### 2.4 ⚠️ Runtime Anomalies
`N/A — sin emulador` (`UI Involved: no`, *Fast Path*; no se ejecutó Level 4).

---

## 3. Resumen de seguridad
* **Status**: `No issues found`
* **Details**: Slice exclusivamente Kotlin/JVM pura (`:domain` y `:usecases`). Sin componentes Android, `AndroidManifest.xml`, `Intent`, `PendingIntent`, almacenamiento local, red ni secretos. Cero dependencias de framework o librerías de mocking detectadas (`git grep` exit `1` en `:domain` y `:usecases`).

---

## 3.1 Auditoría de valor y falsabilidad por test

| `@Test` | Subject & Real Complexity | Production Line That Breaks If Inverted | Verdict |
| :--- | :--- | :--- | :---: |
| `SearchShowsUseCaseTest.invoke_normalizesQueryAndReturnsShows` | Transformación (`trim().lowercase()`) + límite exacto `MIN_LENGTH = 2` (`"Ok"`) + delegación de `Result.Success` | `NormalizedQuery.kt#L10`, `NormalizedQuery.kt#L16`, `SearchShowsUseCase.kt#L21` | `KEEP` |
| `SearchShowsUseCaseTest.invoke_queryShorterThanMinLength_returnsEmptyWithoutCallingRepository` | Guardia de rama `!normalizedQuery.isSearchable` y bordes con espacios (`""`, `"   "`, `"a"`, `" a "`) sin invocar repositorio (`recordedQueries.isEmpty()`) | `SearchShowsUseCase.kt#L18`, `NormalizedQuery.kt#L10`, `NormalizedQuery.kt#L16` | `KEEP` |
| `SearchShowsUseCaseTest.invoke_repositoryError_propagatesDomainError` | Propagación íntegra de `Result.Error` (`RateLimited`, `NetworkUnavailable`) sin envolver ni alterar | `SearchShowsUseCase.kt#L21` | `KEEP` |

*Presupuesto:* `3` `@Test` en 1 clase (`<= 3/clase`, `<= 6/feature`). `domain/src/test` no existe (`Test-Path` = `False`; `0` tests duplicados). `FakeShowRepository` manual (`internal class`), sin MockK/Mockito ni Robolectric.

---

## 3.2 Auditoría de verificación y casos borde (SHA `19c9452`)

| Check / Mechanical Trace Probed | Verification Type | Result | Concise Evidence |
| :--- | :---: | :---: | :--- |
| `static-audit.mjs --base feature/tvm-02-domain-contracts --spec docs/features/tvm-02-domain-contracts/spec.md` | `Executed` | `PASS` | `STATIC_AUDIT_STATUS=PASS`, `FILES_AUDITED=9`, `ADDED_LINES=190`, `ADDED_TESTS=3`, `BLOCKERS=0`, `WARNINGS=0`, `PRE_EXISTING_INFO=0`, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false` @ `19c9452` |
| `[Phase 3A · Trace 1 — Untouched-Caller Ripple Trace]` | `Inspected` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `19c9452`. Corroborado con `git grep` sobre `app` y `data` (`CALLER_GREP_EXIT=1`): cero referencias previas a los nuevos contratos en `:data` (sin fuentes) ni `:app` (plantilla `MainActivity.kt` / `TVMazeApp.kt`). |
| `[Phase 3A · Trace 2 — SDK Callback & Failure-Path Trace]` | `Inspected` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `19c9452`. Sin callbacks de Android SDK, bloques `catch`, `callbackFlow` ni `SavedStateHandle`. `DomainError` cerrado (5 `data object`), varianza correcta en `Result<out T, out E : DomainError>`, `CancellationException` propagada sin capturar, `lowercase()` invariante al locale en Kotlin stdlib (`2.4.21`) y `NormalizedQuery` desenvuelto a `String` al cruzar `ShowRepository`. |
| `[Phase 3A · Trace 3 — State/Data Continuity & Preview Trace]` | `Inspected / N/A` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `19c9452`. UI/`@Preview`, `SavedStateHandle`, `rememberSaveable` y Room son `N/A`. `Show` sin defaults y con los 5 nulables exactos de `docs/domain-model.md`; `NormalizedQuery` delega `equals`/`hashCode` al `String` normalizado; `SearchShowsUseCaseTest` valida `recordedQueries.isEmpty()` junto con `Result.Success(emptyList())`. |
| Pureza de módulos (`:domain`, `:usecases`) | `Executed` | `PASS` | `git grep` de `android.`, `androidx.`, `retrofit2.`, `okhttp3.`, `dagger.hilt.`, `io.mockk`, `org.mockito`, `org.robolectric` → `GREP_EXIT=1` (0 coincidencias). |
| KDoc y estilo Kotlin (`spec.md` §6, `kotlin-style`) | `Inspected` | `PASS` | 6/6 contratos públicos con KDoc inglesa breve (1–2 frases, precisa, sin relleno). 0 KDoc en `GetShowDetailUseCase`, `FakeShowRepository` y `SearchShowsUseCaseTest`. Sin wildcards, con comas finales, `suspend operator fun invoke` y `companion object` al final de `NormalizedQuery`. |
| Test XML (`usecases/build/test-results/test/TEST-com.albertmartorell.tvmaze.usecases.SearchShowsUseCaseTest.xml`) | `Inspected` | `PASS` | `tests="3" failures="0" errors="0" skipped="0" time="0.217"` (`timestamp="2026-12-29T19:20:10.346Z"`, previo al commit `19c9452` de `2026-12-29T19:20:43Z`). |
| Lint XML (`data` y `app`) + artefacto APK | `Inspected` | `PASS` | `data/build/reports/lint-results-debug.xml` (`2026-12-29T19:20:15Z`): 0 issues. `app/build/reports/lint-results-debug.xml` (`2026-12-29T19:20:29Z`): 0 errores, 7 avisos preexistentes en `gradle/libs.versions.toml`. `app-debug.apk` (`2026-12-29T19:20:25Z`, `13,671,119` bytes). *(Sin re-ejecución de Gradle en Phase 3B por tratarse de Fast Path con artefactos frescos.)* |
| Integridad read-only del worktree | `Executed` | `PASS` | `git status --porcelain` vacío; `HEAD` intacto en `19c94523d6b66387dd3866f3d2b51d7b010b287c`. |

---

## 3.3 Matriz Level 4 (actividad y process death)

`N/A (Fast Path)` — `complexity: low`, `UI Involved: no`; sin pantallas, rutas, `SavedStateHandle`, `rememberSaveable` ni migraciones de Room. No aplica emulador ni Probes 4A/4B.

---

## PR Review Round #1 Validation Addendum (`review-fix`)

> 🟢 **Validator**: `[VALIDATOR · workflow-validator]`
> **Verdict**: `accept`
> **Reviewed SHA (`VALIDATED_SHA`)**: `cb914312fae6e5619199fca99e1572e35633f31e` (`cb91431`)
> **Published Code SHA (`PUBLISHED_CODE_SHA`)**: `51a717b` *(paridad de árbol verificada: `PARITY_EXIT=0`)*
> **Base Ref**: `feature/tvm-02-domain-contracts` @ `24a18f7` *(previo aceptado: `f1e819a` / `19c9452`)*
> **Mode**: `Fast Path` (`complexity: low`, `UI Involved: no`, delta acotado `review-fix`)
> **Review Brief**: `docs/features/tvm-02-domain-contracts/validator/pr-review.md` (`## PR Review Round #1`)
> **Enforcement Manifest (`static-audit.mjs`)**: `STATIC_AUDIT_STATUS=PASS` · `HEAD_SHA=cb91431` · `FILES_AUDITED=2` · `ADDED_LINES=18` · `ADDED_TESTS=0` · `BLOCKERS=0` · `WARNINGS=1` (`PUBLIC_OBJECT` esperado en `QueryNormalizer.kt:6`) · `PRE_EXISTING_INFO=0` · `PITEST_REQUIRED=false` · `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0` · `ROOM_MIGRATION_CHANGED=false` · `UNDECLARED_DIFF_SKILLS`: none

---

### 1. Veredicto y matriz de validación (4 niveles — Round #1)

Se **acepta** (`accept`) el delta de `review-fix` Round #1 en `cb91431` (publicado con paridad exacta en `51a717b`). Los ítems aprobados #1 y #2 de `pr-review.md` sustituyen limpiamente `NormalizedQuery` por `object QueryNormalizer` conservando intacto el contrato conductual de `spec.md` (Scenarios 1–4) y dejando intacto el ítem rechazado (`GetShowDetailUseCase.kt:9`), sin cambios fuera de alcance y con el worktree verificado en solo lectura.

| Nivel de validación | Estado | Resumen y evidencia |
| :--- | :---: | :--- |
| **1. Spec Contract, Behavior & Anti-Slop** | `PASS` | Ítem #1 cumplido: `NormalizedQuery.kt` eliminado y sustituido por `object QueryNormalizer` (`MIN_LENGTH = 2`, `normalize(rawQuery)`, `isSearchable(normalizedQuery)`) con KDoc inglesa precisa de 1 frase. Ítem #2 cumplido: `SearchShowsUseCase` actualiza import, KDoc (`QueryNormalizer.MIN_LENGTH`), llamada a `normalize` y comprobación `isSearchable`. Ítem rechazado (`GetShowDetailUseCase.kt:9`) intacto sin KDoc. Reducción neta de código (`18` inserciones, `23` eliminaciones), cero código muerto ni wrappers especulativos. |
| **2. Security & Scope Discipline** | `PASS` | `WIP=1` estricto: solo 3 archivos tocados en `24a18f7..cb91431` (`NormalizedQuery.kt` eliminado, `QueryNormalizer.kt` creado, `SearchShowsUseCase.kt` actualizado). Cero cambios en Gradle, `:data`, `:app` ni rutas protegidas. Cero imports de framework Android, red o mocking en `:domain` y `:usecases` (`PURITY_GREP_EXIT=1`). |
| **3. `static-audit`, Compiler/Tests, Architecture, Perf & Memory** | `PASS` | `static-audit.mjs` ejecutado con `0 blockers`, `1 warning` esperado (`PUBLIC_OBJECT` en `QueryNormalizer.kt:6`, sin estado y necesario para reutilización entre `:usecases`, `:data` y `:app` según decisión del propietario) y `0 pre-existing`. Test XML fresco (`2026-12-30T12:58:53.771Z`, previo al commit `cb91431` de `12:59:26Z`): `SearchShowsUseCaseTest` `3/3` en verde (`0` fallos, `0` omitidos). Lint XML fresco: `:data` (`12:59:06Z`) `0` incidencias; `:app` (`12:59:16Z`) `0` errores y `7` avisos preexistentes en `gradle/libs.versions.toml` (sin tocar). Pureza Kotlin/JVM, orden canónico (`suspend operator fun invoke`), ausencia de `try/catch` que trague `CancellationException` y `PITEST_REQUIRED=false` verificados. |
| **4. Runtime, Activity Recreation & Process Death** | `FAST-PATH` | `N/A (Fast Path)` — `complexity: low`, `UI Involved: no`; delta puramente de dominio/casos de uso sin cambios de UI, navegación, estado persistible ni Room. |

---

### 2. Hallazgos (Round #1)

#### 2.1 Blocking Findings (Critical / High / Medium)
No blocking findings identified.

#### 2.2 Code & Abstractions To Remove (Anti-Slop)
None — diff is minimal and proportionate (`3` archivos, `18` inserciones / `23` eliminaciones, reducción neta de complejidad).

#### 2.3 Follow-ups, Spec-Smell Advisories & Non-Blocking Observations (Low / Out-of-Scope)
- `QueryNormalizer.isSearchable(normalizedQuery: String)` recibe un `String` sin tipo envolvente (a diferencia de `NormalizedQuery`), por lo que el llamador es responsable de pasar la salida de `QueryNormalizer.normalize(...)`; aceptable al seguir explícitamente el diseño aprobado por el propietario en `pr-review.md` (`comment 5098096243`).
- Aviso `PUBLIC_OBJECT` de `static-audit.mjs` sobre `QueryNormalizer.kt:6`: objeto sin estado diseñado para compartirse entre `:usecases`, `:data` (`tvm-03`) y `:app` (`tvm-05`); visibilidad pública necesaria entre módulos Gradle.
- `docs/features/tvm-02-domain-contracts/spec.md` mantiene la referencia original a `NormalizedQuery` en el contrato histórico inicial; `pr-review.md` documenta la simplificación acordada en Round #1.

#### 2.4 ⚠️ Runtime Anomalies
`N/A — sin emulador` (`UI Involved: no`, *Fast Path*; no se ejecutó Level 4).

---

### 3. Resumen de seguridad (Round #1)
* **Status**: `No issues found`
* **Details**: Refactorización puramente Kotlin/JVM en `:domain` y `:usecases`. Sin componentes Android, `Intent`, almacenamiento, red ni secretos (`PURITY_GREP_EXIT=1`).

---

### 3.1 Auditoría de valor y falsabilidad por test (Round #1)
`N/A — 0 unit tests added/modified.` *(Los 3 `@Test` existentes en `SearchShowsUseCaseTest.kt` permanecen intactos y revalidados en verde contra `QueryNormalizer` en el reporte XML fresco.)*

---

### 3.2 Auditoría de verificación y casos borde (SHA `cb91431`)

| Check / Mechanical Trace Probed | Verification Type | Result | Concise Evidence |
| :--- | :---: | :---: | :--- |
| `static-audit.mjs --base feature/tvm-02-domain-contracts --spec docs/features/tvm-02-domain-contracts/spec.md` | `Executed` | `PASS` | `STATIC_AUDIT_STATUS=PASS`, `FILES_AUDITED=2`, `ADDED_LINES=18`, `ADDED_TESTS=0`, `BLOCKERS=0`, `WARNINGS=1` (`PUBLIC_OBJECT` en `QueryNormalizer.kt:6`), `PRE_EXISTING_INFO=0`, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false` @ `cb91431` |
| `[Phase 3A · Trace 1 — Untouched-Caller Ripple Trace]` | `Inspected` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `cb91431`. Corroborado con `git grep`: `0` referencias residuales a `NormalizedQuery` en `domain`, `usecases`, `data` y `app` (`NORM_GREP_EXIT=1`); `QueryNormalizer` referenciado solo en `QueryNormalizer.kt:6` y `SearchShowsUseCase.kt:4,11,17,18`; firmas públicas de UseCases/Repository y tests intactos. |
| `[Phase 3A · Trace 2 — SDK Callback & Failure-Path Trace]` | `Inspected` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `cb91431`. Sin bloques `try/catch` que traguen `CancellationException`, `lowercase()` usa `Locale.ROOT` invariante en Kotlin stdlib, `SearchShowsUseCase` invoca `normalize` antes de `isSearchable`, callbacks de Android SDK `N/A`. |
| `[Phase 3A · Trace 3 — State/Data Continuity & Preview Trace]` | `Inspected / N/A` | `PASS` | `PHASE_3A_VERDICT: CLEAN` @ `cb91431`. `SearchShowsUseCaseTest.kt:14-62` ejercita trim/lowercase, límite de longitud mínima (`"Ok"` frente a `""`/`"   "`/`"a"`/`" a "`) y propagación de `DomainError`; UI/`@Preview`/`SavedStateHandle`/Room son `N/A`. |
| Cumplimiento de `pr-review.md` Round #1 y pureza JVM | `Executed` | `PASS` | `git diff 24a18f7..cb91431` confirma ítems ACCEPT #1 y #2 aplicados, `GetShowDetailUseCase.kt:9` (rechazado) intacto, `PURITY_GREP_EXIT=1` (0 imports Android/red/mocking en `:domain`/`:usecases`) y KDoc inglesa precisa en `QueryNormalizer` y `SearchShowsUseCase`. |
| Test XML (`usecases/build/test-results/test/TEST-com.albertmartorell.tvmaze.usecases.SearchShowsUseCaseTest.xml`) | `Inspected` | `PASS` | `tests="3" failures="0" errors="0" skipped="0" time="0.175"` (`timestamp="2026-12-30T12:58:53.771Z"`, previo al commit `cb91431` de `2026-12-30T12:59:26Z`). |
| Lint XML (`data` y `app`) | `Inspected` | `PASS` | `data/build/reports/lint-results-debug.xml` (`12:59:06Z`): `0` incidencias. `app/build/reports/lint-results-debug.xml` (`12:59:16Z`): `0` errores, `7` avisos preexistentes (`GradleDependency`/`NewerVersionAvailable`) en `gradle/libs.versions.toml` (fuera de alcance). |
| Integridad read-only del worktree | `Executed` | `PASS` | `git status --porcelain` vacío; `HEAD` intacto en `cb914312fae6e5619199fca99e1572e35633f31e`. |

---

### 3.3 Matriz Level 4 (actividad y process death — Round #1)

`N/A (Fast Path)` — `complexity: low`, `UI Involved: no`; delta acotado `review-fix` sin cambios de UI, navegación, `SavedStateHandle`, `rememberSaveable` ni Room.
