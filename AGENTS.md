# Instructions for Agents - TVMaze

## Project Overview & Architecture Map

Android mobile app (Spanish UI, portrait-only) consuming the public TVMaze API (`https://api.tvmaze.com`) for TV show search with coroutine task cancellation, 3-minute in-memory TTL cache, and Hero-transition show detail screen, built with Jetpack Compose and Clean Architecture.

* **UI Architecture**: `MVVM (Hybrid UI State & Passive Initialization)` (`.agents/skills/viewmodel-architecture-governance/SKILL.md`)
* **Module Topology**: `Layer-Based (:domain -> :usecases <- :data -> :app)` (`.agents/skills/module-architecture-governance/SKILL.md`)
* **Dependency Injection**: `Hilt` (`.agents/skills/hilt/SKILL.md`)
* **Caching / Persistence**: `In-Memory TTL Cache (3 min, no Room)` (`.agents/skills/repository-pattern-governance/SKILL.md`)

## Deterministic Quality & Safety Gates (The Harness)

* **Fast Compile Check (Iterative Coding)**: `./gradlew compileDebugKotlin` (fast Kotlin & KSP syntax check).
* **Full APK & Hilt DI Graph Check**: `./gradlew assembleDebug` (verifies full Hilt graph, resources, Manifest, and builds the APK).
* **Static Audit (`0` tokens)**: `node .agents/skills/workflow-validator/scripts/static-audit.mjs --base feature/<id>`
* **Canonical Verification Gate (`@compiler`)**: `./gradlew testDebugUnitTest :domain:test :usecases:test lintDebug --parallel --build-cache --configuration-cache`
* **CI Gate**: `.github/workflows/gate.yml` runs automatically on every Pull Request targeting `develop`, `main`, or `master`.
* **Active Pre-Execution Hooks**: Destructive commands (`rm -rf`, `git reset --hard`, autonomous `gh pr merge`), subagent harness edits, and commits exceeding `AGENTS.md` (120 lines / 6 KB) or `PROGRESS.md` (80 lines / 4 KB) budgets are blocked deterministically.

## Core Guardrails & Engineering Discipline

* **NEVER** push directly to `main`/`master`/`develop`, force-push, or merge Pull Requests autonomously (`@git-governance`).
* **NEVER** import `android.*` in `:domain`/`:usecases` or hardcode secrets/API keys.
* **Minimize accepted complexity**: Delete, simplify, or reuse existing code before adding helpers, wrappers, layers, or speculative code.
* **Review convergence**: Fix material findings with the smallest correct change; never expand scope or reopen resolved findings without new evidence.
* **Human-first prose & concept-first docs**: Write comments/KDoc in short plain English (non-obvious *why* only; no AI filler). In project README and `docs/*`, explain concepts and link to canonical sources instead of repeating exhaustive path/glob/flag lists.
* **Compact handoffs & honest evidence**: Keep `PROGRESS.md` as a concise live board (< 80 lines: state, active handoff, last 5 milestones) and tie verification claims (`Executed`/`Inspected`/`Inferred`/`Pending`) to the reviewed commit SHA.
* **ALWAYS** execute feature work in an isolated `git worktree` (`WIP=1`), preserve the `AGENTS.md` budget (< 120 lines / 6 KB), and codify recurring lessons in `CONSTRAINTS.md`.

## Context Routing (Read First)

1. `PROGRESS.md` — Compact live state board (current state, active handoff, last 5 milestones).
2. `feature_list.json` — Feature queue, `depends_on`, `complexity`, checkpoints (`require_review_after`), and status.
3. `CONSTRAINTS.md` — Durable `MUST` / `MUST NOT` rules discovered via harness feedback loops.
4. `CONTEXT.md` & `docs/build-brief.md` — Domain glossary and product scope.
5. `.agents/skills` — On-demand (*Just-In-Time*) modular skills and technical guardrails.

Read on demand: `DESIGN.md`, `docs/domain-model.md`, `docs/risks-and-open-questions.md`, `docs/features/<feature-id>/brief.md`, `docs/features/<feature-id>/spec.md`, `docs/features/<feature-id>/validator/validation-report.md`, and `docs/features/<feature-id>/validator/pr-review.md` (`Round #1..#N`).

---

## Unified Multi-Agent Workflow (`foundation`)

Every agent prefixes responses with its badge:
* 🟣 **`[ORCHESTRATOR · workflow-orchestrator]`** — Queue, single hydrated feature worktree, exclusive owner of `PROGRESS.md` & `feature_list.json`, durable `.md` updates, atomic `@git-governance` commits, and PR delivery.
* 🔵 **`[PLANNER · workflow-planner]`** — Feature diagnosis, semantic PR slicing, `complexity`, and unified contract (`docs/features/<feature-id>/spec.md`).
* 🟡 **`[IMPLEMENTER · workflow-implementer]`** — Clean Architecture code, concise English KDoc on public contracts, pure JVM tests, `static-audit.mjs`, and `@compiler` in `.worktrees/impl-<feature-id>`.
* 🟢 **`[VALIDATOR · workflow-validator]`** *(or 🔴 on `revise` / `block`)* — Read-only 4-level auditor inside `.worktrees/impl-<feature-id>` (Spec & Anti-Slop, Security/Scope, `static-audit.mjs` + Architecture/Perf/Memory, Runtime Probes; `MAX_REPAIR_ATTEMPTS = 2`).

### Human Checkpoints & Execution Modes
* **Checkpoints (`require_review_after`)**: Configurable per feature (`"planner"`, `"implementer"`, `"validator"`, or array). Default pattern for this project: supervise after `"planner"` (`spec.md`) and via GitHub Pull Request review.
* **Execution Modes**:
  1. **Backlog Mode**: `@build-brief` -> `@harness-starter` -> `@workflow-orchestrator` (checks open PR metadata & `depends_on` PR gates first, then runs ready features whose `depends_on` are accepted and merged into `develop`).
  2. **Standalone Mode**: Pass an ad-hoc feature to `@workflow-orchestrator` -> runs pre-flight open PR metadata & `depends_on` gate, plans, implements (with KDoc), validates in the shared feature worktree, consolidates, opens the PR, and supports `review-fix`.
  3. **Post-PR Review (`review-fix`)**: On a developer-selected open PR, extracts trusted GitHub PR comments via `fetch-pr-review.mjs` (`<untrusted_pr_comment>` trust boundary) into `pr-review.md` (`## PR Review Round #N`), repairs, re-validates (honoring `require_review_after` checkpoints and Fast Path for bounded deltas), and pushes the delta while blocking dependent features until merged.
