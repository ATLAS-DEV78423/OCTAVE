---
name: understand-codebase
description: Read-only skill that makes an AI agent deeply understand an existing codebase (especially the backend) and write verified notes on how it works - the flows, data model, hidden assumptions, invariants, things the code already handles, landmines, and what to keep in mind when changing it. Use when the user says "understand this codebase", "analyze the backend", "map this project", "write notes on how this works", "onboard me or an agent to this repo", "what do I need to know before changing this", or when an agent is about to work in an unfamiliar or inherited codebase. Changes no source code. Produces concise, evidence-backed notes, not a file tree.
---

# Understand Codebase

Goal: turn an unfamiliar codebase into **short, verified, evidence-backed notes** that make the next agent (or human) safe and fast, mainly by recording what **cannot be seen by just reading the files**: assumptions, invariants, hidden coupling, reasons, and traps.

This skill **only reads and documents.** It never changes source code, config, or data. It does not refactor, fix, or review (if the user wants a refactor, that is a different job).

## What makes these notes useful (read this first)

Research on agent context files found that auto-generated overviews often do not help, and can hurt. Directory listings and "this folder contains..." summaries did not help agents find things faster, since agents can discover structure themselves. What helps is information the agent **cannot infer from the code**: non-obvious tooling, hidden rules, and the reasons behind decisions. So:

**Write down:**
- Invariants and assumptions the code relies on ("amounts are integer cents", "every query must filter by `tenant_id`", "this job must be idempotent").
- What the code **already handles**, so nobody re-implements it (retries, deduplication, sanitization, caching, rate limits, auth checks, soft deletes).
- Hidden coupling: "if you change X, you must also change Y."
- Landmines: fragile, surprising, or dangerous areas, and why.
- Reasons for odd-looking decisions (from git history, comments, or the user).
- The real way to run, test, and verify (especially non-standard tooling).
- Domain vocabulary and business rules embedded in the code.
- Open questions and things you could not determine.

**Do not write down:**
- Directory trees, file-by-file summaries, or dependency lists (derivable).
- General advice ("write clean code", "follow best practices").
- Anything you did not verify, presented as fact.
- Secrets, keys, tokens, passwords, or real personal data. Mention that a secret exists and where it is configured, never its value.
- Long code copies. Point to `path/file.ext:line` instead, because copies go stale.

A wrong note is worse than no note: it sends the next agent confidently in the wrong direction. Accuracy beats completeness.

## Ground rules

1. **Read-only.** Create files only inside the notes folder (below). If you must run something, run it locally with test data, never against production or real user data. Do not run destructive commands, migrations, or anything that writes to a real database.
2. **Evidence for every claim.** Each statement carries a file and line (`src/billing/charge.py:88`) or a command and its result, and a confidence tag:
   - **[Verified]** you confirmed it by running code, a test, or a query.
   - **[Read]** you read it directly in the code, but did not run it.
   - **[Inferred]** a reasoned guess. Say what it is based on.
   - **[Unknown]** could not determine. Put in open questions.
3. **Prefer "Unknown" over guessing.** Never invent behavior, APIs, or reasons.
4. **Ask when the code cannot answer.** The "why" behind a decision is often not in the code. Collect such questions and ask the user in one batch (max 7) near the end, with your best guess for each so they can answer "yes" or correct it.
5. **No secrets in notes.** Redact. Check the notes before saving.
6. **Plain language.** The reader may not code. Define jargon on first use.
7. **Short beats long.** Dense, scannable, specific. If a note would not change what someone does, cut it.

## Where notes go

Create `docs/codebase-notes/` (or the project's existing docs folder if it has a clear convention). Do not overwrite existing documentation. If `AGENTS.md` or `CLAUDE.md` exists, do not edit it without asking; propose the exact small addition instead.

```
docs/codebase-notes/
  README.md              index, how to use the notes, status and coverage, commit hash
  overview.md            what it is, how to run/test/verify, key terms (short)
  flows.md               the main flows traced end to end, with file:line
  data-model.md          entities, relationships, rules, lifecycle, migrations quirks
  assumptions-invariants.md   MOST IMPORTANT: the rules the code relies on
  already-handled.md     what the code takes care of, so nobody re-implements it
  landmines.md           fragile areas, traps, gotchas, and why
  change-guide.md        "if you change X, also check Y" and how to verify changes
  integrations-config.md external services, env vars (names only), jobs, deployment
  security-model.md      auth, permissions, trust boundaries, data protection
  open-questions.md      unknowns, suspected bugs (noted, NOT fixed), questions for the user
```

Create only the files that have real content. Skip empty ones. Small projects may merge several into one file.

## Workflow

### Step 0: Scope and safety

1. Check for existing notes in `docs/codebase-notes/`. **If they exist**, read `README.md` first, note the commit hash they were written at, run `git diff --stat <that commit>..HEAD`, and update only the notes affected by what changed. Do not start over.
2. Confirm scope with the user in one short message: backend only, or also frontend and infrastructure? A whole module, or the whole repo? Default: the backend and anything it depends on. Also ask whether the codebase is safe to run locally.
3. For large codebases, work module by module, most important first, and record coverage in `README.md`. Say clearly what is covered and what is not.

### Step 1: Reconnaissance (cheap and fast)

Gather the lay of the land, to know where to look, not to write it down:
- README, docs, package manifests, lockfiles, Dockerfile, CI config, `.env.example`, Makefile and scripts.
- Entry points: server start file, routes/controllers, CLI commands, queue and cron consumers, event handlers.
- Data layer: schema files, migrations, ORM models.
- Tests: they reveal intended behavior and show how things are meant to be used. Read the test names first.
- `git log` hot spots: most-changed files, recent changes, large or reverted commits.
- Signal words: search for `TODO`, `FIXME`, `HACK`, `XXX`, `WARNING`, `DO NOT`, `must`, `never`, `assume`, `workaround`, `legacy`, `deprecated`, `temporary`. These are where the traps live.

### Step 2: Run it (when safe)

If it can be run locally with test data, do it. Record the real commands that work, the real ones that do not, and any setup the README forgot. Run the existing tests and note the baseline (passes, failures, skips). Mark everything you confirmed this way as **[Verified]**.

If it cannot be run, say so in the notes and downgrade related claims to **[Read]**.

### Step 3: Trace the real flows

Pick the 3-7 most important paths (for a backend: the main requests, the main background jobs, the main write operations, login and permissions). For each, follow the code from entry to exit:
- Entry point, then middleware or guards, validation, business logic, data access, side effects (emails, queues, webhooks, cache writes), response, error paths.
- At each step ask: **what is assumed to be true here?** What happens if it is not? (null, duplicate, concurrent request, retry, partial failure, timeout.)
- Note transaction boundaries, ordering requirements, idempotency, and what happens on failure halfway through.

Use real traces, not guesses: logs, a debugger, a test, or a request to the local server.

### Step 4: Extract what is hidden

Go through each area and look specifically for the non-obvious:

| Area | Look for |
|---|---|
| **Data** | Units (cents vs dollars, UTC vs local), soft deletes, nullable fields that are "never null", enums with hidden meaning, denormalized copies that must stay in sync, migration history and data that no longer matches the schema |
| **Auth and permissions** | Where authorization is actually enforced (and where it is skipped), tenancy and ownership checks, admin bypasses, token and session lifetime |
| **Consistency** | Transactions, locks, ordering, idempotency keys, retries, at-least-once delivery, race conditions |
| **Validation and sanitization** | Where input is checked, what is trusted, what is escaped |
| **Errors and logging** | How errors surface, what is swallowed, what is logged, what must never be logged |
| **Config and environment** | Required variables (names only), defaults that are unsafe, behavior that differs by environment, feature flags |
| **External systems** | Timeouts, retries, rate limits, webhooks, versions pinned, what breaks if they are down |
| **Background work** | Schedules, queue behavior, failure and retry policy, jobs that must not overlap |
| **Performance** | Caches and their invalidation, known slow queries, N+1 risks, limits that exist for a reason |
| **Implicit conventions** | Naming, layering rules, "always go through X", patterns every file follows, code that looks wrong but is deliberate |
| **Already handled** | Deduplication, sanitization, retries, rate limiting, auditing, caching, pagination: what exists, and where |

For each candidate rule, **try to disprove it.** Search for a counterexample. A rule seen in 10 places and violated in 2 is a finding worth recording (a landmine, or a bug to note, not fix).

### Step 5: Learn the "why" from history

For odd or fragile code, run `git blame` and read the commit message and linked issue or PR. Fix commits and reverts often explain a rule ("added the lock because of double charges"). Record the reason and the commit. If no reason is findable, put it in open questions.

### Step 6: Write the notes

Use the formats below. Keep each note dense. Put the most valuable files (`assumptions-invariants.md`, `landmines.md`, `change-guide.md`) at the top of the index.

**Assumption / invariant entry:**
```
### Money is stored as integer cents
- Rule: all amounts in the database and API are integer cents; conversion happens only at the display layer.
- Evidence: src/models/order.py:31, src/api/serializers.py:12 [Read]; test_totals passes with this assumption [Verified]
- Breaks if: someone passes a float or dollars
- Violations found: src/reports/export.py:77 divides by 100 twice [Read]
```

**Landmine entry:**
```
### Order status changes must go through OrderService.transition()
- Why: it writes the audit log and emits the `order.updated` event. Direct DB updates skip both. (commit a1b2c3, "fix missing events")
- Evidence: src/services/order.py:140 [Read]
- Symptom if ignored: silent data drift, downstream systems out of sync
```

**Change-guide entry:**
```
### If you add a field to User
- Also: update the serializer (src/api/user.py), the migration, the admin export (src/admin/export.py), and the GDPR delete job (src/jobs/purge.py)
- Verify: run `make test-users` and check the export snapshot
```

**Flow entry:** a numbered list of steps with file:line, then a short "assumptions and failure behavior" list.

`README.md` must contain: what these notes are, the order to read them, **the commit hash and date they were written at**, a coverage table (area, status: covered / partial / not covered, confidence), and the line "If you change an assumption or invariant described here, update the notes."

### Step 7: Check the notes before handing over

1. **Redaction pass:** search the notes for secrets, tokens, keys, emails, and personal data. Remove them.
2. **Spot-check:** pick at least 10 claims at random (weighted toward the important files) and re-verify each against the code. Fix or remove any that fail.
3. **Test with a fresh reader:** if sub-agents are available, give a fresh one only the notes and ask it 5 realistic questions ("How does a refund get processed?", "What must I do if I add a column to X?", "Where is permission checked for Y?"). Answer them yourself from the code and compare. Wrong or missing answers mean the notes need work.
4. **Trim:** delete anything derivable, vague, or unverified. Shorter is better.

### Step 8: Review with the user

Do not just hand over a pile of files. Present:
- A summary in plain language: what the system is and the 5-10 most important things to know.
- The **top assumptions and landmines**, and ask the user to confirm or correct them. They know things the code does not say.
- Your batched questions (max 7), each with your best guess.
- What is **not** covered, and any suspected bugs (listed, not fixed).

Fold the answers back into the notes, and mark answered items as confirmed by the user.

### Step 9: Make future agents use the notes (optional, ask first)

Offer to add a small pointer (under ~15 lines) to `AGENTS.md` or `CLAUDE.md`, not a copy of the notes. A bloated always-loaded file costs context on every task, so keep it short:

```
## Codebase notes
Before changing code, read docs/codebase-notes/README.md. Always check
assumptions-invariants.md and change-guide.md for the area you touch.
If you change a rule or invariant, update the notes. Run: <real test command>.
```

Do not commit or push unless the user asks. Leave the files for them to review.

## Gotchas (mistakes this skill is designed to prevent)

- **Describing instead of understanding.** "This folder has the API routes" is useless. "Every route must call `requireTenant()` or it leaks other customers' data" is the point.
- **Trusting comments, docs, and names.** They go stale. Confirm with code and, when possible, by running it.
- **Confusing "no counterexample found" with "true."** Say how hard you looked.
- **Writing the happy path only.** The valuable knowledge is in failure, concurrency, retry, and edge behavior.
- **Fixing things while reading.** Record suspected bugs in `open-questions.md` and keep going. This skill is read-only.
- **Reading everything.** You cannot hold a large codebase in your head. Trace the important flows, sample the rest, and state the coverage honestly.
- **Notes that rot.** Always record the commit hash, and update affected notes when code changes.

## Quick checklist

- [ ] Scope confirmed (backend only or more); existing notes checked and updated, not restarted
- [ ] No source code, config, or data changed; nothing run against production
- [ ] Recon done: entry points, data layer, tests, git hot spots, TODO/HACK signals
- [ ] Ran it locally if safe; real commands and test baseline recorded
- [ ] 3-7 key flows traced end to end, including failure behavior
- [ ] Hidden assumptions, invariants, already-handled behavior, and landmines extracted and tested for counterexamples
- [ ] "Why" learned from git history where possible; the rest asked or left as unknown
- [ ] Every claim has evidence and a confidence tag; nothing invented
- [ ] No directory trees, generic advice, secrets, or long code copies
- [ ] Redaction pass, 10-claim spot-check, and fresh-reader test done
- [ ] Reviewed with the user; corrections folded in
- [ ] Commit hash, date, and coverage recorded in `README.md`
- [ ] Offered (not forced) a short pointer for `AGENTS.md`/`CLAUDE.md`
