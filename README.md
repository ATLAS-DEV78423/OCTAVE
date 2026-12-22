# OCTAVE

Workspace containing the Octave app (a fork of SimpMusic by maxrave-dev, GPL-3.0), project skills, and reference material. Octave is by Atlas Dev (https://github.com/ATLAS-DEV78423).

## Layout

- [`SimpMusic/`](./SimpMusic) — Octave: FOSS YouTube Music client (Android + Desktop), Compose Multiplatform, Kotlin. The directory still carries the upstream name; the app itself is Octave. See [`SimpMusic/CLAUDE.md`](./SimpMusic/CLAUDE.md) for the project guide.
- [`skills/`](./skills) — Project-level agent skills (each a directory with `SKILL.md`). See [`skills/README.md`](./skills/README.md).
- [`reference/`](./reference) — Shallow-cloned reference/sample projects. See [`reference/README.md`](./reference/README.md).

## Dev toolchains

Installed and configured on the Linux dev machine: Node.js 26.7.0, Java (OpenJDK 27), Android SDK (`~/Android/Sdk`, `ANDROID_HOME` set), Gradle 9.8.1, Expo/EAS CLI. Environment exports live in `~/.bashrc` (before the interactive guard), `~/.profile`, and `~/.zshrc`.

The Windows laptop also has a build toolchain now (Temurin JDK 21 + Android SDK under `%USERPROFILE%\Android\Sdk`) for building and ADB-testing APKs with the phone plugged in here — see [`docs/build-windows.md`](./docs/build-windows.md).

## Skills inventory

- Project skills: 4 (see `skills/`).
- Octave app skills: 23 (see `SimpMusic/.claude/skills/`).
- Global skills: ~181 at `~/.agents/skills/` (React Native, Android/Compose, Kotlin, and more).
