# Validation Report: tvm-04-design-system-splash

> 🟢 **Validator**: `[VALIDATOR · workflow-validator]`
> **Verdict**: `accept`
> **Reviewed SHA**: `ba2f55e` (`ba2f55e02dcc8e8f9a60b6094fddf0557be617db`)
> **Published Code SHA**: `da4be42` *(verified tree parity `git diff --quiet ba2f55e da4be42 -- ':!PROGRESS.md' ':!feature_list.json' ':!docs/'` -> exit `0`)*
> **Mode**: `Full 4-Level`
> **Spec Contract**: `docs/features/tvm-04-design-system-splash/spec.md`
> **Iteration**: 1

---

## 1. 4-Level Validation Matrix

| Validation Level | Status (`PASS` / `FAIL` / `SKIPPED` / `FAST-PATH`) | Summary & Evidence |
| :--- | :--- | :--- |
| **1. Spec Contract, Behavior & Anti-Slop** | `PASS` | All 4 Acceptance Scenarios satisfied @ `ba2f55e`. Exact 10 hex tokens (`DESIGN.md`), typography `>= 12.sp`, shapes (`8/12/16/999.dp`), fixed dark `TVMazeTheme`, native `core-splashscreen` Option A 250 ms alpha fade-out (0 ms blocking delay) + `#121619` `windowBackground`/`colorBackground`, pure `VectorDrawable` `ic_splash_tvmaze.xml` within circular safe zone (max radius `~31.2 <= 36.0`) and `ic_arrow_back.xml` (`autoMirrored="true"`), zero raster copies of `docs/design/concepts/*.jpg`, `SharedTransitionLayout` + typed `SearchRoute`/`DetailRoute(showId)` + `showPosterSharedElementKey`, concise accurate English KDoc strictly on planned public contracts, zero slop/dead code. |
| **2. Security & Scope Discipline** | `PASS` | Strict `WIP=1` scope: all 15 changed files (`571` insertions, `14` deletions) match `spec.md` §4 exactly, confined to `:app` (zero Gradle, `:domain`, `:usecases`, `:data`, or protected-file changes). `AndroidManifest.xml` adds only `android:theme="@style/Theme.TVMaze.Splash"` on launcher `MainActivity`; no new exported components, intents, deep links, secrets, or cleartext flags. |
| **3. `static-audit`, Compiler/Tests, Architecture, Perf & Memory** | `PASS` | `static-audit.mjs --base feature/tvm-04-design-system-splash --spec ...` exited `0` (`0` blockers, `0` warnings, `0` undeclared skills, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`). Canonical `@compiler` gate (`testDebugUnitTest :domain:test :usecases:test lintDebug assembleDebug`) succeeded (`BUILD SUCCESSFUL in 9s`); `lint-results-debug.xml` has `0` warnings/errors on touched files. Clean Architecture, Compose modifier/hoisting/edge-to-edge/a11y (`>= 48.dp`, `>= 12.sp`, RTL), Process Death (#18 ID-only route), Compose Perf, and Activity/Animator lifecycle safety (`onDestroy()` cleanup + `removeOnce` guard) all pass. Test budget (`0` new tests per `spec.md` §7) respected. |
| **4. Runtime, Activity Recreation & Process Death** | `PASS` | Executed on `emulator-5554` (`API 37`). Cold start via launcher renders `#121619` edge-to-edge with crisp light status/navigation bar icons in both system Light (`night no`) and system Dark (`night yes`) modes. `run-probe.mjs` passed Probe 4A (`PID 24719 -> 24719`) and Probe 4B (`PID 24719 -> killed=true -> 25038`, `PID_AFTER != PID_BEFORE`) with `0` crashes, `0` ANRs, `0` DropBox entries, and exact UI restoration (`["TVMaze","Buscador de series"]`). Hygiene reset confirmed (`always_finish_activities=0 | Night mode: no`). |

---

## 2. Findings

### 2.1 Blocking Findings (Critical / High / Medium)
No blocking findings identified.

### 2.2 Code & Abstractions To Remove (Anti-Slop)
None — diff is minimal and proportionate.

### 2.3 Follow-ups, Spec-Smell Advisories & Non-Blocking Observations (Low / Out-of-Scope)
- **[Low · Lifecycle ordering]** `app/src/main/java/com/albertmartorell/tvmaze/MainActivity.kt#L48-L58`: `start()` is invoked inside `ObjectAnimator.ofFloat(...).apply { ... }` before the expression result is assigned to `splashExitAnimator`. While Android's `ValueAnimator.start()` dispatches end callbacks asynchronously on the next Choreographer frame (and `onDestroy()` always cancels/nulls `splashExitAnimator`), assigning `val animator = ...; splashExitAnimator = animator; animator.start()` avoids any hypothetical synchronous-completion ordering edge case.
- **[Low · Multipreview defaults]** `app/src/main/java/com/albertmartorell/tvmaze/ui/theme/Previews.kt#L23-L33`: `@TVMazeDevicePreview` omits `locale = "es"`, `uiMode = Configuration.UI_MODE_NIGHT_YES`, and `showBackground = true`. Current screen previews wrap `TVMazeTheme` + `Scaffold` (`#121619`) and default resources are already Spanish, so nothing is broken; adding those attributes later will keep standalone component previews consistent across device variants.
- **[Low · Minor string format note]** `app/src/main/res/values/strings.xml#L6` & `app/src/main/java/com/albertmartorell/tvmaze/ui/navigation/TVMazeNavHost.kt#L137`: `detail_placeholder_message` uses `#%1$s` with `showId.toString()` rather than `#%1$d` mentioned in `spec.md` §7. This is a net improvement for numeric IDs in Spanish locale (avoids thousands grouping like `#1.234`) while producing the exact intended output on the temporary placeholder.

### 2.4 ⚠️ Runtime Anomalies (Pre-Existing / Out-of-Scope ANRs & Crashes)
None — 0 crashes and 0 ANR/DropBox entries observed.

---

## 3. Security Assessment Summary
* **Status**: `No issues found`
* **Details**: Verified `AndroidManifest.xml` against `android-intent-security`: only `android:theme="@style/Theme.TVMaze.Splash"` was added to launcher `MainActivity` (`android:exported="true"`, `screenOrientation="portrait"`, `windowSoftInputMode="adjustResize"` preserved; no new exported components, custom intents, `PendingIntent`, deep links, or `usesCleartextTraffic`). Zero hardcoded secrets, zero PII logging, zero Gradle/dependency modifications, and zero `System.getenv`/sensitive file reads.

---

## 3.1 Per-Test Value & Falsifiability Audit
N/A — 0 unit tests added/modified (matches `spec.md` §7 closed test budget for a declarative Design System / Splash / thin navigation shell slice; existing `:usecases:test` and `:data:testDebugUnitTest` remain green).

---

## 3.2 Verification & Edge-Case Audit (SHA `ba2f55e`)

| Check / Mechanical Trace Probed | Verification Type (`Executed` / `Inspected` / `N/A` / `Inferred` / `Pending`) | Result | Concise Evidence |
| :--- | :---: | :---: | :--- |
| `static-audit.mjs --base feature/tvm-04-design-system-splash --spec docs/features/tvm-04-design-system-splash/spec.md` | `Executed` | `PASS` | `STATIC_AUDIT_STATUS=PASS`; `FILES_AUDITED=15`, `ADDED_LINES=571`, `ADDED_TESTS=0`, `BLOCKERS=0`, `WARNINGS=0`, `PRE_EXISTING_INFO=0`, `PITEST_REQUIRED=false`, `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`, `ROOM_MIGRATION_CHANGED=false`, `0` undeclared diff skills @ `ba2f55e`. |
| `[Phase 3A · Trace 1 — Untouched-Caller Ripple Trace]` | `Executed` | `PASS` | `git grep` across `app/`, `domain/`, `usecases/`, `data/` confirmed zero broken references or behavioral shifts in untouched files (`TVMazeApp.kt`, `mipmap-anydpi`, `res/xml/*`, `:domain`/`:usecases`/`:data`). `AndroidManifest.xml` preserves `Theme.TVMaze` on `<application>` and scopes `Theme.TVMaze.Splash` strictly to `MainActivity` without new exported components or deep links @ `ba2f55e`. |
| `[Phase 3A · Trace 2 — SDK Callback & Failure-Path Trace]` | `Inspected` | `PASS` | `MainActivity.kt` calls `installSplashScreen()` before `super.onCreate`, configures `setOnExitAnimationListener` (checking `!splashView.isAttachedToWindow`, cancelling prior animator, deduplicating `splashScreenView.remove()` via `removeOnce` on both `onAnimationEnd` and `onAnimationCancel`), calls `enableEdgeToEdge(SystemBarStyle.dark(TRANSPARENT), SystemBarStyle.dark(TRANSPARENT))` before `setContent`, and cancels/nulls `splashExitAnimator` in `onDestroy()`. `TVMazeAppState` uses `launchSingleTop = true` and `navigateUp()`; placeholders apply `.padding(innerPadding).consumeWindowInsets(innerPadding)` @ `ba2f55e`. |
| `[Phase 3A · Trace 3 — State/Data Continuity & Preview Trace]` | `Inspected` | `PASS` | `@Serializable` `SearchRoute` & ID-only `DetailRoute(showId: Int)` restore via `rememberNavController()` (`rememberSaveable`) after Process Death without `TransactionTooLargeException`. `Theme.TVMaze` sets both `windowBackground` and `colorBackground` to `#121619` (`@color/tvmaze_background`). `ic_splash_tvmaze.xml` keeps all stroked geometry inside radius `~31.2` of `(54, 54)` (within `36.0` Android 12+ circular safe zone). `ic_arrow_back.xml` sets `autoMirrored="true"`. `TVMazeTypography` enforces `>= 12.sp` across all styles (including `labelSmall`). Stateless `@TVMazeThemePreview` + `@TVMazeDevicePreview` wrap `TVMazeTheme` + dark `Scaffold` @ `ba2f55e`. |
| Canonical `@compiler` gate (`.\gradlew.bat testDebugUnitTest :domain:test :usecases:test lintDebug assembleDebug --parallel --build-cache --configuration-cache`) | `Executed` | `PASS` | `BUILD SUCCESSFUL in 9s` (119 actionable tasks: 2 executed, 117 up-to-date) @ `ba2f55e`. |
| Lint XML (`app/build/reports/lint-results-debug.xml`) | `Inspected` | `PASS` | `0` errors and `0` warnings across all 15 changed files (`0` `UnusedResources`); only 7 pre-existing dependency-version advisories in untouched `gradle/libs.versions.toml` @ `ba2f55e`. |
| Design Tokens, Typography, Shapes, Assets & KDoc Audit | `Inspected` | `PASS` | All 10 hex colors in `Color.kt`, `TVMazeTypography` (`>= 12.sp`), `TVMazeShapes` (`8/12/16/999.dp`), `ic_splash_tvmaze.xml` (2-color vector matching `splash-v1.jpg` inspiration, zero raster copy), `ic_arrow_back.xml`, and concise English KDoc on public contracts (`TVMazeTheme`, `SearchRoute`, `DetailRoute`, `showPosterSharedElementKey`, `TVMazeAppState`, `rememberTVMazeAppState`, `TVMazeNavHost`; zero KDoc in `@Preview`/private/token files) verified @ `ba2f55e`. |
| Scoped PITest (`PITEST_REQUIRED=false`) | `N/A` | `SKIPPED` | `static-audit.mjs` reported `PITEST_REQUIRED=false` (`:app` UI-only diff) @ `ba2f55e`. |
| Roborazzi Visual Audit (`SNAPSHOT_VISUAL_AUDIT_REQUIRED=0`) | `N/A` | `SKIPPED` | `static-audit.mjs` reported `SNAPSHOT_VISUAL_AUDIT_REQUIRED=0` @ `ba2f55e`. |
| Level 4 Edge-to-Edge Visual Audit (`emulator-5554`, `API 37`, system Light & Dark modes) | `Executed` | `PASS` | Cold-launched `com.albertmartorell.tvmaze/.MainActivity` via launcher under both `uimode night no` and `uimode night yes`; inspected screenshots via `read_file` confirming `#121619` draws edge-to-edge behind status & gesture bars with crisp white system icons and centered `TVMaze` / `Buscador de series` text @ `ba2f55e`. |
| Level 4 Runtime Probes 4A & 4B + Hygiene Reset (`run-probe.mjs` on `emulator-5554`) | `Executed` | `PASS` | Probe 4A `PASS` (`PID 24719 -> 24719`), Probe 4B `PASS` (`PID 24719 -> killed=true -> 25038`), `CRASHES=0`, `ANRS=0`, `DROPBOX_PRE_EXISTING_ANRS=0`, `UI_BEFORE == UI_AFTER == ["TVMaze","Buscador de series"]`. `--reset-only` confirmed `always_finish_activities=0 \| Night mode: no` @ `ba2f55e`. |

---

## 3.3 Level 4 Process Death & Recreation Matrix

| Screen / Destination & Active State | Probe 4A (Activity Recreation) | Probe 4B (LMK `am kill` + Recents) | Logcat & Restored UI Evidence |
| :--- | :---: | :---: | :--- |
| `SearchRoute` (`SearchPlaceholderScreen` — `"TVMaze"`, `"Buscador de series"`, dark `#121619` edge-to-edge) | `PASS` | `PASS` | `emulator-5554` (`API 37`) @ `ba2f55e`: `0` crashes, `0` ANRs, `DROPBOX_PRE_EXISTING_ANRS=0`; Probe 4A `PID 24719 -> 24719`; Probe 4B `PID 24719 -> killed=true -> 25038` (`PID_AFTER != PID_BEFORE`); Recents restore returned `com.albertmartorell.tvmaze/.MainActivity` with exact `["TVMaze","Buscador de series"]` UI. |

*Note on `DetailRoute(showId: Int)`: Per `spec.md` §3 (`Non-Goals`) and §5 (`Process Death & State Restoration`), `tvm-04` intentionally exposes no interactive navigation trigger into `DetailPlaceholderScreen` (wired in `tvm-06-search-screen` / `tvm-07-show-detail`). Its `@Serializable data class DetailRoute(val showId: Int)` ID-only contract and `backStackEntry.toRoute<DetailRoute>()` wiring were verified statically in Level 3.*
