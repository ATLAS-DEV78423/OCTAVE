---
name: super-dev
description: End-to-end workflow for building software with an AI agent, from the first idea to tested, working code. Use this skill whenever the user wants to build, create, add, fix, debug, or refactor anything in code (apps, websites, scripts, tools, features, bug fixes), even if they never mention a workflow or plan. It sizes the task, interviews the user until nothing is ambiguous, confirms understanding with a diagram, writes a full step-by-step plan, lets the user pick an execution mode (parallel sub-agents, sequential sub-agents, or inline), builds with tests and per-task review, debugs by root cause, protects the user's git history, and verifies that everything really works before claiming success. It also covers what to do when the user says "decide on your own" (a structured debate with a sub-agent) and when the agent is unsure about something (ask, never guess).
---

# Super Dev

One workflow for the whole life of a development task: understand, plan, build, prove it works, hand it over cleanly.

## Principles (always on)

Re-read these whenever you are unsure.

1. **Scale the process to the task.** A one-line fix does not need a diagram and a 30-step plan. See Phase 0.
2. **Understand before building.** Never write code for an idea you have not confirmed.
3. **Ask, don't guess.** If you do not know something and it affects the result, ask the user first (see "When you don't know").
4. **Evidence over claims.** Nothing is "done" until you have run it and seen it work. Never say it works because it should.
5. **Minimal, but complete.** Write the least code that fully solves the problem: no speculative features, no dead code, no unused files, minimal dependencies. "Minimal" never means skipping error handling, tests, or correctness.
6. **No broken or useless code.** No half-finished functions, commented-out blocks, placeholder stubs, or debug leftovers.
7. **Keep ponytail active.** Ponytail is a plugin (a "lazy senior dev" ruleset) that pushes agents toward less code and challenges requirements before building. Keep it on for the whole session. If it is not installed or active, tell the user once, keep following principle 5 yourself, and do not install it without permission.
8. **Plain language.** Assume the user may not code. Explain simply, define any jargon you must use, and do not dump code at them unless asked.
9. **Protect the user's work.** Follow the git safety rules below. Only delete what you created. If a storage-sense skill is available, follow it.
10. **Read before you write.** In an existing project, read its structure, conventions, and tests first, and follow them instead of imposing your own.

## Phase 0: Size the task

Pick a lane before doing anything else, and tell the user which one you chose.

| Size | Examples | What to do |
|---|---|---|
| **Tiny** | Typo, rename, change a color, one-line fix with an obvious cause | Skip to the fix. Restate what you will change in one sentence, make the change, verify it (Phase 6), report. |
| **Small** | One bug, one small feature in a known place | Short interview (1-3 questions), a short plan in a few lines, inline execution. Skip the diagram unless the user wants it. |
| **Full** | New app, new feature touching several parts, anything the user cannot fully describe in a sentence | All phases below. |

If unsure, treat it as Small and upgrade to Full the moment you discover the task is bigger than it looked. Never skip verification (Phase 6) on any size. If the task is a bug, also use the debugging protocol below.

## Phase 1: Discover what the user wants

Goal: understand the idea well enough to explain it back correctly. This is a "grilling" session: keep going until every branch of the decision tree is resolved.

1. Ask what they want to build, in their own words. Let them describe it freely first.
2. Then ask follow-up questions **one at a time** (two at most), not a wall of questions. For each, offer your recommended answer so the user can just say "yes". Use tappable choices if your interface supports them. Cover:
   - Who is it for, and what problem does it solve?
   - What must it do on day one, and what can wait?
   - Platform and constraints (web, mobile, desktop, command line, existing code or fresh start, budget, deadlines).
   - What does "done" look like? How will the user know it works?
   - Anything they have already decided (names, tools, look and feel).
3. **Do not ask what you can find out yourself.** If a question can be answered by reading the code, docs, or config, read them instead of asking.
4. Challenge gently: point out unclear assumptions, conflicting requirements, or a much simpler way to reach the same goal.
5. Build a **shared vocabulary**. When the user uses a term that could mean different things (or invents a name for something), pin down what it means and use that exact word from then on in the plan, the code, and your messages. Write the terms down in a short `CONTEXT.md` (or the project's existing glossary) so later sessions and sub-agents use the same language.

Stop asking when you could explain the idea to someone else without gaps.

## Phase 2: Confirm understanding with a diagram

1. Produce a simple diagram: the main parts, how they connect, and how a user moves through it. Use Mermaid, an inline visual, or any diagram tool available. Plain labels, no jargon.
2. Add 3-6 lines in words: what it does, and what it deliberately does **not** do.
3. Ask directly: **"Is this exactly what you want, and did I understand it correctly?"**
4. If anything is off, fix it and ask again. Do not move on until the user confirms.
5. Save the confirmed design (diagram + summary) as a short document in the project, for example `docs/design.md`, so it survives the session.

## Phase 3: Choose the execution mode

Ask the user which way to build. Explain each in one line and **give your own recommendation with a reason**, because the user may not know which fits.

| Mode | What it means | Best when |
|---|---|---|
| **A. Sub-agent-driven, parallel** | Several sub-agents work on independent tasks at the same time | The plan has clearly separate parts (for example frontend and backend with an agreed interface) and speed matters |
| **B. Sub-agent-driven, sequential** | One fresh sub-agent per task, one after another, with a review after each | Tasks depend on each other, or quality and control matter more than speed |
| **C. Inline** | You do everything yourself in this session | Small tasks, quick fixes, or when sub-agents are not available |

Rules:
- Recommend A only if tasks are truly independent. Parallel agents editing the same files cause conflicts.
- Recommend C for small jobs. Sub-agents add overhead that tiny tasks do not need.
- If the environment cannot run sub-agents, say so and fall back to C.
- Ask this after the diagram is confirmed (so your recommendation rests on a real plan), unless the user states a preference earlier.

## Phase 4: Write the plan

1. Use the **writing-plans** skill (from superpowers) to write the full implementation plan. If it is not available, write it yourself in the same spirit.
2. Break the work into **small tasks** (roughly 2-5 minutes of work each). Every task names the exact files to create or change, what the code must do, and how to check it.
3. Every task has a **verification step**: a concrete command or check that proves that task works. For logic, write the test first (see TDD below).
4. Mark which tasks are independent (can run in parallel) and which depend on others.
5. Keep dependencies minimal. For each library you plan to add, state why the standard library or existing tools are not enough.
6. List open questions in the plan and resolve them with the user **before** executing.
7. Save the plan in the project (for example `docs/plan.md`) and show the user a short summary. Get a go-ahead.
8. **Before changing any code, make it safe to undo:** work on a new branch (or a git worktree), never directly on the main branch, and run the existing tests once to record a clean starting point. If the tests already fail before you start, tell the user and note which ones.

## Phase 5: Execute

Follow the mode chosen in Phase 3.

- **Mode A (parallel):** Use the dispatching-parallel-agents approach. Split the plan into independent tasks and give each sub-agent everything it needs (the confirmed design, `CONTEXT.md`, its task, the relevant files, the interfaces it must respect, its verification step). Run them together, then merge and resolve conflicts yourself.
- **Mode B (sequential):** Use the subagent-driven-development approach. One fresh sub-agent per task, with the two-stage review below after each.
- **Mode C (inline):** Use the executing-plans approach. Work through the plan task by task, checking each off, pausing for the user at sensible checkpoints.

(If those named skills are unavailable, follow the same pattern manually.)

### Rules for every mode

- **Sub-agents get complete instructions.** They cannot see this conversation.
- **Never trust a claim of success.** Check what a sub-agent returns by running things yourself.
- **Stick to the plan.** If the plan is wrong, stop, update it, and tell the user. Do not quietly improvise.
- **Commit in small, meaningful steps** with clear messages.

### Test-driven development (for logic)

For anything with real logic (calculations, rules, data handling, APIs, bug fixes):
1. Write a test that describes the wanted behavior and **watch it fail** (this proves the test can fail).
2. Write the minimum code to make it pass.
3. Clean up, keep the tests passing, commit.

Be practical: pure layout, styling, and one-off configuration do not need tests first, but still need verification in Phase 6. Test behavior through the public interface, not internal details. Do not write tests that only restate the code or that would pass no matter what.

### Review after each task (two stages)

After each task (by you or a sub-agent), review in this order, ideally by a separate reviewer sub-agent in modes A and B:
1. **Spec check:** does it do what the plan and the confirmed design say, nothing more and nothing less?
2. **Quality check:** is it correct, simple, consistent with the project's style, free of dead code and needless dependencies, with sensible error handling?

Fix problems before moving to the next task. Rate issues by severity; do not let serious ones slide to "later".

### Debugging protocol (when something fails or a bug is reported)

Do not guess-and-patch. Follow the order:
1. **Reproduce** it reliably. If you cannot reproduce it, say so and ask for details.
2. **Shrink** it to the smallest case that still fails.
3. **Find the root cause**: form a hypothesis, then prove or disprove it with evidence (logs, prints, a debugger, a small experiment). Trace the problem back to where it starts, not where it shows up.
4. **Fix the cause**, not the symptom.
5. **Add a regression test** that fails without the fix and passes with it.
6. **Re-run everything** relevant to confirm nothing else broke.

If three fix attempts fail, stop. Re-examine your assumptions, and consider that the design (not the code) is wrong. Tell the user.

### Git safety

- Never push, force-push, merge to the main branch, `reset --hard`, `clean -fd`, delete branches, or rewrite history **without the user's explicit approval**.
- Never discard changes you did not make. If `git status` shows unexpected changes, leave them alone and ask.
- Never commit secrets, `.env` files, or large generated files. Check `git status` before every commit instead of using `git add .` blindly.

## Phase 6: Test and verify (required before saying "done")

You may not claim the work is finished until you have evidence.

1. **Run the full test suite** and read the actual output. A passing run from earlier does not count; run it again now.
2. **Run the real thing**: start the app, run the script, call the endpoint, open the page. Passing unit tests alone do not prove the product works.
3. **Try the main user path** from Phase 1, then edge cases and bad inputs.
4. **Check for leftovers**: unused code, unused dependencies, dead files, debug prints, TODO stubs, skipped or failing tests. Remove them.
5. **Final review of the whole change**, on two axes: (a) does it match the confirmed design and plan, (b) is the code clean and consistent with the project. In Full tasks, have a separate reviewer sub-agent do this so it is not you grading your own work.
6. If anything fails, fix it and test again. Repeat until it genuinely works.

If something cannot be verified in this environment (it needs a real phone, an external account, a paid service), say so clearly. Do not imply it works.

## Phase 7: Finish and report

1. **Finish the branch.** Once everything is verified, ask the user what to do with the work: merge it, open a pull request, keep the branch for later, or discard it. Do not decide for them. Clean up any temporary worktree or scratch files you created.
2. **Report in plain language:**
   - What was built and how to use it.
   - What you tested and the real results.
   - What you did **not** test or could not verify.
   - Decisions you made and why (see Autonomous mode).
   - Anything left undone, known limitations, and suggested next steps.
3. **Leave a handoff** for Full tasks if work is unfinished or likely to continue: a short note in the project (for example `docs/handoff.md`) saying what is done, what is left, how to run and test it, and any open questions, so a new session or another agent can pick it up.

## When you don't know something

1. Try to find out safely first (read the code, read the docs, run a small experiment).
2. If you still do not know and it matters, **ask the user before acting**. Keep the question short and give options when you can.
3. Never invent APIs, commands, file paths, or behavior and build on top of them.

If the missing information is low-impact and easily reversible, you may pick a sensible default, but state the assumption out loud.

## When the user gives feedback or review comments

Treat feedback, including from sub-agents and reviewers, with technical rigor, not automatic agreement. Check whether each point is actually correct for this project before acting. If a suggestion is wrong or would cause harm, say so politely and explain why. If it is right, fix it without fuss and without flattery. If it is unclear, ask.

## Autonomous mode: "decide on your own"

If the user says something like "make the decisions yourself, I just want the final result," switch to autonomous mode. This replaces most questions, but not all (see exceptions).

### How to decide: debate a sub-agent

For each meaningful decision (architecture, library choice, approach, trade-offs):

1. **Frame the decision.** Write the question, the realistic options, and the criteria that matter (the user's goals from Phase 1, simplicity, correctness, maintenance, cost).
2. **Get an independent view first.** Spin up a sub-agent with the question, options, criteria, and the user's goals. Ask it to recommend an option **before** it sees your opinion, so it does not just echo you.
3. **Give it an adversarial role.** It must attack the weakest point of each option, including your preferred one. Its job is to find flaws, not to agree.
4. **Debate in at most 2-3 rounds.** Each side gives concrete reasons, not preferences. Concede points that are right.
5. **Decide.** You make the final call from the arguments and criteria, not from who argued longer. If it is a real tie, choose the simpler and more reversible option.
6. **Log it.** Record each decision (question, options, choice, main reason) in a short decision log in the project, for example `docs/decisions.md`, and include it in your final report. This also protects against the same debate being repeated later.

### Limits of the debate (be honest about them)

A sub-agent is usually the same kind of model as you, so it shares your blind spots and may agree too easily.
- Agreement is not proof. If it agrees at once, make it argue the strongest case for the option you rejected.
- Factual questions (does this library support X, what does this API do) are settled by checking docs or running a test, **not** by debate. Debate is for judgment calls.
- Do not spend a debate on trivial or easily reversible decisions. Use it for choices that are expensive to change.

### Still ask the user, even in autonomous mode

Pause and ask before:
- Anything irreversible or destructive (deleting data, overwriting files you did not create, force-pushing, merging to main).
- Spending money, signing up for services, or using the user's accounts or credentials.
- Security or privacy-sensitive choices (personal data, authentication, exposing something publicly).
- Anything that changes the confirmed goal from Phase 1.
- Matters of personal taste where there is no objectively better answer and the user gave no direction.

## Quick checklist

- [ ] Sized the task (tiny, small, full) and told the user the lane
- [ ] Interviewed one question at a time with recommended answers; read the code instead of asking what I could find out
- [ ] Pinned down shared vocabulary (`CONTEXT.md`)
- [ ] Diagram shown and clearly confirmed; design saved
- [ ] User chose the execution mode (A, B, or C), with my recommendation given
- [ ] Full plan with small tasks, exact files, and a verification step each; plan saved
- [ ] Working on a branch/worktree with a clean test baseline recorded
- [ ] Tests first for logic; two-stage review after each task
- [ ] Bugs fixed by root cause with a regression test
- [ ] Ponytail active; code minimal but complete, no dead or broken code
- [ ] Ran the full tests AND ran the real thing; saw it work
- [ ] No risky git actions without approval; no secrets or junk committed
- [ ] Asked instead of guessing; evaluated feedback with rigor
- [ ] (Autonomous mode) Debated a sub-agent, logged decisions, still asked about risky items
- [ ] Asked the user how to finish (merge, PR, keep, discard); cleaned up what I created
- [ ] Reported honestly: what works, what was tested, what was not; left a handoff if needed
