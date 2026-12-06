# Skills

Project-level agent skills for this repository. Each skill lives in its own directory with a `SKILL.md` file.

## Available skills

| Skill | Description |
|---|---|
| [`understand-codebase`](./understand-codebase/SKILL.md) | Read-only deep analysis of an existing codebase; writes verified notes on flows, data model, invariants, landmines. |
| [`full-test`](./full-test/SKILL.md) | Build and run a complete, trustworthy test suite; release-readiness GO/NO-GO. |
| [`super-dev`](./super-dev/SKILL.md) | End-to-end workflow from idea to tested code, with planning, debugging, and verification. |
| [`storage-sense`](./storage-sense/SKILL.md) | Keep disk usage lean while coding, testing, building, and generating artifacts. |

## SimpMusic project skills

The SimpMusic app keeps its own Android/Compose/Kotlin skills under [`../SimpMusic/.claude/skills/`](../SimpMusic/.claude/skills/) (23 skills: android-architecture, compose-ui, kmp, kotlin-concurrency-expert, simpmusic-icons, etc.) and agents under [`../SimpMusic/.claude/agents/`](../SimpMusic/.claude/agents/).

## Global skills

Additional skills installed globally at `~/.agents/skills/` (181 skills) cover React Native (expo, margelo, callstack), Android/Compose (rcosteira79, aldefy, anhvt52, NI3singh, charliesbot, claude-android-ninja), Kotlin, and many more. Run `ls ~/.agents/skills` to browse.
