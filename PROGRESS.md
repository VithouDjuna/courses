# Learning Progress — GitHub Actions CI

**Learner level (start):** has written workflows before, not regularly
**Stack:** Java 21, Gradle 9.8 (wrapper), JUnit 6
**Repo:** https://github.com/VithouDjuna/ci-cd-courses

## Learning path
| # | Problem | Status |
|---|---|---|
| 1 | First CI: build + test on push/PR | ✅ done |
| 2 | Make it fast (Gradle caching) | ✅ done |
| 3 | Run only when it matters (filters, dispatch, concurrency) | ✅ done |
| 4 | Matrix builds | ⏳ in progress — Exercise 1 of 5 done |
| 5 | Multi-job pipelines (needs, outputs, artifacts) | — |
| 6 | Conditionals & failure handling | — |
| 7 | Integration tests with service containers | — |
| 8 | Secrets & permissions | — |
| 9 | Reusable workflows & composite actions | — |
| 10 | Supply-chain hardening | — |
| 11 | Debugging & optimizing CI | — |

**Overall:** 3 of 11 problems done, about 30% of the path.

## Session log
### 2026-11-28 — Session 1
- **Problem 1 (First CI):** done.
  - Ex 5 (Design choice: trigger filters): passed with help. Mixed up how the `push` branch filter works at first.
- **Problem 2 (Gradle caching):** done.
  - Learned: `setup-gradle` restores in its step and saves in the post step; caches are immutable and scoped by branch; only the default branch saves by default (10GB limit, eviction).
  - Ex 1 (Apply: `cache-read-only` for `release/**`): passed after 2 fixes (multi-line string, inverted logic).
  - Ex 2 (Break: step order + read-only on master): passed, step-order explanation needed help.
  - Ex 3 (Edge: cache evicted after 7 days): passed.
  - Ex 4 (Explain why only master saves): **struggled**, explained *how* instead of *why*.
  - Ex 5 (Design: `setup-gradle` vs `actions/cache`): passed with one hint.
- **Problem 3 (Run only when it matters):** done.
  - Learned: `paths-ignore` vs `paths` (`*` vs `**`, every file must match to skip), `workflow_dispatch:`, `concurrency` with cancel only on PRs.
  - Ex 1 (Apply: `paths` allowlist): passed, but forgot `ci.yml`, wrapper files, `gradlew` at first.
  - Ex 2 (Break: `paths` + `paths-ignore`, shared concurrency group): passed, group bug needed a hint.
  - Ex 3 (Edge: required check + paths filter → stuck PR): passed. Came up with the gate-job pattern on their own.
  - Ex 4 (Explain why cancel only on PRs): passed. "Cancelled" ≠ "failed".
  - Ex 5 (Design: allowlist vs denylist): passed with coaching. Reason was off at first ("hijack").
- **Problem 4 (Matrix builds):** in progress.
  - Learned: matrix = every combination, matrix keys are just variables, `fail-fast: false`, `exclude`, Windows runners are slower and cost more.
  - Ex 1 (Apply: Java 17/21/25 on Ubuntu, only 21 on Windows): passed with hints. Thought `include` removes jobs.

## Weak points
- Explains **how** something works when asked **why** (what it protects / what it costs). Improving, but still shows up in design-choice defenses.
- Counting matrix jobs: forgets that the lists always create every combination first.
- Allowlists: forgets less obvious build files (workflow file, wrapper, `gradlew`).
- Answers only part of a multi-part question. One question at a time works better.

## Due for review
- Problem 2: explaining *why* caching is scoped to master (Ex 4 struggled).
- Problem 3: required checks + path filters (gate-job pattern), to be built for real in Problem 5.
