---
name: full-test
description: Builds and runs a complete, trustworthy test suite for an existing program, then checks that it is ready for release. Use this skill whenever the user says "full-test", "full test", "test everything", "write a full test suite", "make this release ready", "is this ready to ship", or asks for unit tests, end-to-end tests, security testing, or a pre-release check on a whole project. It surveys the codebase, writes unit, integration, end-to-end and security tests, fixes the code (never the tests, unless the test is genuinely wrong) until everything passes, proves the tests can actually catch bugs, and finishes with a release-readiness checklist and a clear GO or NO-GO verdict.
---

# Full-Test

Survey the program, write a full test suite, make it pass by fixing real bugs, prove the tests are meaningful, then run the release-readiness checks.

The goal is **justified confidence**, not a green checkmark. A green suite proves nothing if the tests are weak or were bent to fit the code. Everything below exists to keep the result honest.

## Ground rules (always on)

1. **Tests describe intended behavior, not current behavior.** A test that merely copies what the code does today locks in its bugs. Take the expected behavior from the README, docs, specs, comments, user instructions, and common sense. If the intended behavior is unclear, **ask the user** instead of guessing.
2. **Never cheat to get green.** Do not delete a failing test, skip it, weaken an assertion, widen an expected value, add blanket retries, catch-and-ignore errors, or mock away the thing being tested just to pass. A failing test is a finding, not an obstacle.
3. **Fix the code, not the test,** unless you can show the test itself is wrong (see Phase 5).
4. **Stay inside scope and safety limits.** Test only the user's own project, locally, with test data. Never run security tests or load tests against third-party systems, production systems, or real user data. Never use real credentials. Use fake data and throwaway databases.
5. **Respect storage.** Put temporary data, test databases, and artifacts in a scratch folder and delete them when done. If a storage-sense skill is available, follow it.
6. **Work on a branch.** Never test-and-fix directly on the main branch. Never push, merge, or force anything without the user's approval.
7. **Plain language.** The user may not code. Explain results simply.
8. **Be honest about limits.** Say what was not tested and what cannot be proven.

## Phase 1: Survey the program

Before writing a single test, understand what you are testing. Spend real effort here.

1. **Identify the stack:** languages, frameworks, package manager, build tool, how it runs (web app, API, CLI, mobile, library, script, desktop app).
2. **Map the structure:** entry points, main modules, folders, configuration, database, external services (APIs, payment, email, auth), background jobs.
3. **Find the existing tests** and how to run them. Run them now and record the baseline: how many pass, fail, are skipped. Pre-existing failures must be reported, not hidden.
4. **Find the intended behavior:** README, docs, specs, comments, issue notes, route and schema definitions.
5. **Build a risk map.** List what would hurt most if broken: money, user data, authentication and permissions, data loss, core user flows, anything that talks to the outside world. Test these deepest.
6. **Check the tooling.** What test frameworks and linters already exist? Use them. Prefer the project's own tools over installing new ones. Add new dev dependencies only when needed and tell the user.
7. **Write a short survey summary** (what it is, how it is structured, how to run it, the risk map, the planned test layers) and show it to the user. If something important is unclear, ask now.

## Phase 2: Plan the test suite

Choose the layers that fit this program. Use a **pyramid**: many fast unit tests, fewer integration tests, a small number of critical end-to-end tests. An upside-down suite (mostly slow end-to-end tests) is slow, fragile, and hard to debug.

Do not try to test everything equally. Go deep where the risk map says it matters, and lighter elsewhere. State the plan before executing.

### Test layers

| Layer | What it checks | Notes |
|---|---|---|
| **Static checks** | Linting, type checking, formatting, unused code and imports | Fast and catches many bugs for free. Run first. |
| **Unit tests** | Individual functions and classes in isolation | The bulk of the suite. Fast, deterministic. Cover normal cases, edge cases (empty, zero, null, huge, negative, unicode), and failure cases. |
| **Integration tests** | Several parts working together: database, API routes, services, file system | Use a real test database or in-memory equivalent where practical, not just mocks. |
| **API / contract tests** | Endpoints return the right status codes, shapes, errors, and respect auth | For any web API. Test bad input and missing auth too, not just the happy path. |
| **End-to-end (E2E) tests** | Real user journeys through the running program (browser, CLI, or API) | Few, focused on the critical paths: sign up, log in, core feature, checkout, data save and reload. |
| **UI / component tests** | Components render and respond correctly | For front ends. Test behavior users see, not internal implementation. |
| **Regression tests** | Every bug you find gets a test that fails before the fix and passes after | Mandatory (see Phase 5). |
| **Property-based / fuzz tests** | Logic holds for many generated inputs | Good for parsers, calculations, serialization, validation. |
| **Error handling and resilience** | Behavior when things go wrong: network down, timeout, bad file, full disk, missing config, invalid env var | Programs should fail clearly and safely, not crash or corrupt data. |
| **Concurrency tests** | Race conditions, double submits, parallel requests | Where shared state or databases are involved. |
| **Performance / load tests** | Response time and behavior under realistic load, memory growth, slow queries | Local only. Establish a baseline and flag obvious problems (N+1 queries, unbounded loops, memory leaks). |
| **Accessibility tests** | Keyboard use, labels, contrast, screen-reader basics | For user interfaces. Automated tools catch only part of it. |
| **Compatibility tests** | Supported browsers, devices, OS versions, runtime versions | As far as the environment allows. State what could not be covered. |
| **Install and smoke tests** | A clean install builds and starts, and the main path works | Run on the built artifact, not just the dev setup. |
| **Data and migration tests** | Migrations apply cleanly forward (and back if supported); data survives | If there is a database. |
| **Snapshot tests** | Output matches a saved reference | Use sparingly. They break easily and hide meaning. |

Skip layers that do not apply (a CLI script has no accessibility layer) and say why.

### Security testing (required)

Security is part of the suite, not an afterthought. Cover these, adapted to the program:

**Automated scans (run what fits the stack and is available; install only dev tools, with the user's awareness):**
- **Static analysis (SAST)** of the source for dangerous patterns. Examples: Semgrep, Bandit (Python), ESLint security rules, gosec, CodeQL.
- **Dependency scanning (SCA)** for known vulnerabilities in libraries. Examples: `npm audit`, `pip-audit`, `osv-scanner`, `cargo audit`, `govulncheck`.
- **Secrets scanning** of the code and git history for keys, tokens, and passwords. Examples: gitleaks, trufflehog. Also check that `.env` and key files are ignored by git.
- **Dynamic scanning (DAST)** of the running app, locally only. Example: OWASP ZAP baseline scan against `localhost`. Authenticated scans find more than unauthenticated ones.
- **Container and infrastructure scanning** if Docker or infrastructure-as-code files exist. Examples: Trivy, hadolint.
- **License check** of dependencies, to catch licenses that conflict with how the user plans to use the software.

**Written security tests (these catch what scanners miss, especially business-logic flaws):** map them to the OWASP Top 10 categories (use the current edition):
- **Access control:** a normal user cannot reach admin features; user A cannot read or change user B's data (test by changing IDs in requests); unauthenticated requests are rejected.
- **Authentication and sessions:** weak or missing passwords are rejected; brute-force and rate limits exist; sessions expire and are invalidated on logout; tokens cannot be forged or reused.
- **Injection:** SQL, command, template, and NoSQL injection attempts are neutralized; user input is validated and escaped (including XSS in anything rendered back to users).
- **Input validation:** oversized inputs, wrong types, special characters, path traversal (`../`), and malformed files are handled safely.
- **Cryptography and data protection:** passwords are hashed (never stored or logged in plain text), sensitive data is not exposed in responses, logs, or URLs, HTTPS is expected in production.
- **Security misconfiguration:** debug mode off in production, no default credentials, sensible security headers (CSP, HSTS, X-Content-Type-Options), CORS is not wide open, error messages do not leak internals.
- **Server-side request forgery (SSRF) and unsafe file handling:** user-supplied URLs and uploads cannot reach internal systems or execute code.
- **Insecure design and business logic:** try to abuse the rules (negative quantities, skipping steps, replaying a request, double spending, race conditions).
- **Logging and monitoring:** security-relevant events are logged, and secrets are not.
- **AI features, if present:** prompt injection, leaking system prompts or data, and unsafe actions triggered by model output.

Remember: no single tool finds every vulnerability, and scanners miss business-logic flaws. Findings should be reviewed, not blindly trusted (false positives exist). Automated testing lowers risk; it does not replace a professional penetration test for high-stakes software (payments, health data, large user bases). Say this plainly in the report when relevant.

## Phase 3: Write the tests

Rules for good tests:
- **One behavior per test,** with a name that states it: `rejects_negative_quantity`, not `test1`.
- **Arrange, act, assert,** with **specific assertions** that check real values and outcomes. A test with no meaningful assertion, or that only checks "no error was thrown," is worthless.
- **Test through the public interface** (what callers see), not internal details, so refactors do not break tests needlessly.
- **Cover three things for each unit:** the normal path, the edge cases, and the failure paths.
- **Deterministic and isolated.** No dependence on test order, the current time, random values, the network, or leftover data. Control time and randomness. Each test creates and cleans up its own data.
- **No sleeping to wait.** Wait for a condition instead of a fixed delay.
- **Mock only the boundaries** (external services, clocks, payment providers). Do not mock the code under test. Over-mocking produces tests that pass while the real thing is broken.
- **Follow the project's conventions** for file layout, naming, and framework.
- **Write E2E tests against real behavior,** using stable selectors and waiting for real conditions.
- **Keep test code clean.** It is code too: no dead tests, no commented-out blocks, shared helpers instead of copy-paste.

## Phase 4: Run, then iterate until everything passes

Run the whole suite. Read the real output, not just the summary line.

**Pass criteria:** every test passes, with no skipped or disabled tests hiding problems (unless each skip is justified and reported), linters and type checks are clean, and security scans have no unresolved serious findings.

### The fix loop

For every failure, **diagnose before changing anything.** Classify it:

1. **Code bug** (the program is wrong) → fix the code at the root cause (see debugging steps).
2. **Test bug** (the test is wrong) → only if you can show it, in writing, by pointing to the spec, docs, or user's stated intent that proves the test's expectation was wrong. Fix the test and note why in the report.
3. **Unclear expected behavior** → stop and ask the user. Do not pick whichever answer makes the test pass.
4. **Environment or flaky issue** → find the real cause (shared state, timing, ordering, missing setup) and fix it. Do not just retry until it passes. Run a suspect test several times and in random order to confirm it is stable.

Debugging steps for code bugs: reproduce reliably, shrink to the smallest failing case, find the root cause with evidence (logs, prints, a debugger), fix the cause not the symptom, confirm the regression test now passes, then re-run the **whole** suite to make sure nothing else broke.

**Rules for the loop:**
- Every bug fixed gets a regression test that failed before the fix.
- Make the smallest fix that is correct. Do not rewrite large parts of the program.
- If a fix would **change the program's intended behavior** (not just fix a defect), ask the user first.
- Do not leave the code in a worse state: no hacks, special cases that detect the test, or hard-coded expected values.
- **Iteration limit:** if the same failure survives 3 fix attempts, or the loop passes 10 full rounds without converging, **stop.** Re-examine your assumptions (the design may be wrong, or the expectation unclear), report what you tried, and ask the user. Endless looping wastes time and tends to produce hacks.
- Keep a short log of every failure found: what it was, the classification, and the fix.

## Phase 5: Prove the tests are meaningful

A passing suite can still be useless, especially when the same agent wrote both the code and the tests: the tests can share the code's blind spots, call every function, and assert almost nothing. Coverage numbers do not detect this. Do all of the following.

1. **Coverage report.** Measure line and branch coverage. Use it only to find **untested code**, not as proof of quality. Look at what is uncovered and decide whether it matters. A reasonable floor is about 80% line and 70% branch coverage on core logic, but never chase a number by writing empty tests.
2. **Mutation testing** on the core logic (the risk-map areas). Use a tool where one exists (Stryker for JavaScript/TypeScript, mutmut or cosmic-ray for Python, PIT for Java, cargo-mutants for Rust). Surviving mutants mean the tests did not notice a deliberate bug. Strengthen the tests until the important mutants are killed.
3. **Manual "break it" check** if no mutation tool is available: plant a small, plausible bug (flip a comparison, drop an edge case, return early, remove an auth check), run the suite, and confirm a test fails. Then undo the bug. Do this on the most critical code paths.
4. **Stability check:** run the suite several times, ideally in random order, to catch flaky tests. Fix them.
5. **Independent review.** For anything beyond a small project, have a separate reviewer (a fresh sub-agent or session, if available) read the tests **against the spec** and look for weak assertions, tests that mirror the implementation, missing edge cases, and untested requirements. The author should not be the only judge.
6. **Requirements check.** Walk through the documented features and confirm each has at least one test that would fail if it broke.

## Phase 6: Release-readiness checks

Only start this after Phases 4 and 5 are clean. Test the **built, installed** version, not just the dev setup. Mark each item pass, fail, or not applicable, with evidence.

**Build and install**
- [ ] A clean checkout installs and builds from scratch using the documented steps (no hidden local setup)
- [ ] The production build succeeds with no errors or serious warnings
- [ ] The built artifact starts and the main path works (smoke test)
- [ ] Dependencies are pinned or locked; no unused dependencies; no known serious vulnerabilities

**Configuration and secrets**
- [ ] No secrets, keys, or credentials in the code, git history, build output, or logs
- [ ] All required environment variables and settings are documented, with safe defaults and clear errors when missing
- [ ] Debug and development modes are off in the production configuration
- [ ] `.gitignore` covers env files, build output, and local data

**Security**
- [ ] All Phase 2 security scans and written security tests are clean or have documented, accepted risks
- [ ] Security headers, HTTPS expectation, CORS, and rate limiting are set sensibly (for web apps)
- [ ] Authentication, permissions, and data-protection checks pass
- [ ] Dependency licenses are acceptable

**Reliability and operations**
- [ ] Errors are handled gracefully with clear messages; no crashes on bad input; no leaked stack traces to users
- [ ] Logging exists, is useful, and contains no sensitive data
- [ ] A health check or equivalent exists for services
- [ ] Database migrations run cleanly on a copy of realistic data; a backup and rollback plan is documented
- [ ] Performance baseline is acceptable; no obvious memory leaks, slow queries, or unbounded resource use
- [ ] The program shuts down and restarts cleanly

**User experience and compatibility**
- [ ] Main user journeys work end to end
- [ ] Accessibility basics pass (for interfaces)
- [ ] Supported browsers, devices, and OS or runtime versions are stated and checked as far as possible

**Documentation and housekeeping**
- [ ] README explains what it is, how to install, configure, run, and test it
- [ ] Version number, changelog or release notes, and license are in place
- [ ] No leftover debug code, TODO stubs, dead code, commented-out blocks, or unused files
- [ ] CI configuration runs the full suite and the security scans automatically (offer to add it if missing)
- [ ] Tests and docs are committed on the branch; the working tree is clean

## Phase 7: Verdict and report

Give the user a plain-language report and save it in the project (for example `docs/test-report.md`):

1. **Verdict:** one of
   - **GO:** all required checks pass and no serious known risks.
   - **GO with known risks:** passes, but list the specific accepted risks and why.
   - **NO-GO:** list the blocking problems.
2. **Summary table:** test counts by layer (passed, failed, skipped), coverage, mutation results, security scan results.
3. **Bugs found and fixed,** briefly, each with its regression test.
4. **Test changes that were not bug fixes,** with the written justification for each.
5. **What was NOT tested or could not be verified** (for example real devices, real payment providers, production load, a professional penetration test) and what residual risk that leaves.
6. **How to re-run everything** with exact commands.
7. **Recommended next steps.**

Then ask what to do with the branch (merge, open a pull request, keep it, or discard). Do not decide for them. Clean up scratch files, test databases, and anything else you created.

## Quick checklist

- [ ] Surveyed the program, recorded the baseline, built a risk map, showed the user the plan
- [ ] Tests are based on intended behavior; unclear expectations were asked, not guessed
- [ ] Wrote unit, integration, API, E2E, error-handling, and other layers that fit, in a pyramid shape
- [ ] Ran security scans (static, dependencies, secrets, dynamic locally) and wrote security tests for OWASP-style risks
- [ ] Every failure diagnosed and classified; code fixed at the root cause; regression tests added
- [ ] No tests deleted, skipped, or weakened to get green; every test change justified
- [ ] Iteration limits respected; stopped and asked instead of hacking
- [ ] Coverage checked, mutation testing or manual break-it done, stability checked, independent review done
- [ ] Release-readiness checklist completed on the built version, with evidence
- [ ] Honest report with GO, GO with known risks, or NO-GO, and a clear list of what was not tested
- [ ] Only the user's own project and local test data touched; scratch files cleaned up; no merge or push without approval
