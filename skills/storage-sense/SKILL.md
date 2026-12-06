---
name: storage-sense
description: Keeps disk usage lean while an AI agent writes code and runs tests. Use this skill whenever the agent is coding, running tests (especially end-to-end, integration, load, or browser tests), building projects, downloading datasets or models, installing dependencies, generating logs, videos, screenshots, or any other artifacts that take up disk space. Make sure to use it even if the user never mentions storage, because the point is to prevent the disk from silently filling up. Covers checking free space before big jobs, working in a scratch directory, keeping only what is needed, committing real work to Git, and deleting temporary files as soon as they are no longer needed.
---

# Storage Sense

The goal: finish the task and leave the machine with about as much free space as you found it, plus only the files that matter. A full SSD breaks builds, crashes databases, corrupts writes, and can stop the whole machine. Treat disk space as a shared, limited resource.

## The core rules

1. **Know before you start.** Check free space before any heavy job.
2. **Contain the mess.** Put all temporary and generated files in one scratch directory.
3. **Keep only what is needed.** Source code, configs, and the results someone will actually read.
4. **Commit real work, not junk.** Source and small, useful results go to Git. Big or regenerable files do not.
5. **Clean up right after.** Delete temporary files the moment they are no longer needed, not at the end of the session.
6. **Only delete what you created.** Never delete anything you did not make in this task.

## 1. Check before heavy jobs

Before running anything that might use more than ~1 GB (big tests, builds, dataset or model downloads, Docker image pulls, video or screenshot capture):

```bash
df -h .                      # free space on the current disk
du -sh <dir> 2>/dev/null     # size of a specific folder
```

- Estimate how much the job will need. If you cannot estimate, run a small version first and measure.
- Keep a safety margin: do not start if the job would leave less than ~10 GB or ~10% of the disk free (whichever is larger). Stop and tell the user instead.
- If space is already tight, clean up your own old artifacts first (see section 5), then re-check.

## 2. Use one scratch directory

Create a single throwaway folder for everything temporary, so cleanup is one command and nothing is scattered.

```bash
SCRATCH="$(mktemp -d -t storage-sense-XXXXXX)"
export SCRATCH
```

- Point test output, downloads, caches, recordings, and build artifacts at `$SCRATCH` whenever the tool allows it.
- If a tool insists on writing inside the project (for example `./dist`, `./coverage`, `./test-results`), note that path as a cleanup target.
- Make sure scratch and build folders are listed in `.gitignore` so they never get committed by accident.

## 3. What to keep locally

Keep:
- Source code and config files the project needs.
- Test results someone will read: summary reports, pass/fail output, failing test logs, small screenshots of failures.
- Dependencies the project actively needs (but see caching notes below).

Do not keep once finished:
- Large test datasets, fixtures, or database dumps that can be re-downloaded or regenerated.
- Full video recordings, traces, and screenshots of passing tests.
- Build output, compiled binaries, and bundles that can be rebuilt.
- Verbose logs (keep the tail or the failures, not gigabytes of output).
- Docker images, containers, and volumes you created only for the test.
- Duplicated copies, `*.bak`, `*.tmp`, and abandoned experiment folders.

## 4. What goes to Git (and what does not)

Commit:
- Source code, tests, configs, docs.
- Small test results worth tracking (a summary file, a short report).

Do not commit:
- Anything over ~50 MB. GitHub rejects files over 100 MB, and large files bloat the repo permanently, because they stay in history even after deletion.
- Generated or regenerable output (build folders, caches, `node_modules`, virtual environments, coverage dumps).
- Secrets, API keys, `.env` files, credentials.
- Raw datasets or the 30 GB of test data. Instead commit a script or a note that explains how to regenerate or download them.

If a large file truly must be versioned, use Git LFS or external storage (a release asset or cloud bucket) and ask the user first.

Commit in small, meaningful chunks as work completes, so nothing important exists only on a local disk that might fail. Check `git status` before committing, and never use `git add .` blindly if large untracked files might be present.

## 5. Clean up as soon as a job ends

Delete temporary data right after the job that needed it finishes, whether the job passed or failed. Use `trap` or a `finally` block so cleanup runs even on failure:

```bash
SCRATCH="$(mktemp -d -t storage-sense-XXXXXX)"
trap 'rm -rf "$SCRATCH"' EXIT   # runs on success, failure, or interrupt

run_heavy_tests --output "$SCRATCH"

# Save only what matters before the trap deletes the rest
cp "$SCRATCH/summary.json" ./reports/summary.json
```

Example: an end-to-end test needs 30 GB of data.
1. Check there is comfortably more than 30 GB free.
2. Download or generate the data into `$SCRATCH`.
3. Run the test and copy out the summary and any failure logs (kilobytes, not gigabytes).
4. Delete the 30 GB immediately, then confirm with `df -h .` that the space came back.

Other common cleanup targets (only if you created them):
- Build and cache folders: `dist/`, `build/`, `.pytest_cache/`, `coverage/`, `test-results/`.
- Docker leftovers from your own run: `docker rm`, `docker rmi`, `docker volume rm` on the specific names you created.
- Package manager caches you filled during a one-off task.

## 6. Safety rules for deleting

Deleting is the riskiest part of this skill, so be careful.

- **Only delete what you created in this task.** Never delete user files, existing project data, or things you merely found.
- **Never run broad commands** such as `docker system prune -a`, `rm -rf ~/*`, `rm -rf /`, or `git clean -fdx` without explicit user approval. They can destroy things you did not create.
- **Always use specific paths.** Quote variables, and make sure a variable is not empty before using it in `rm`. For example, `rm -rf "${SCRATCH:?}"` fails safely if `SCRATCH` is unset.
- **Before deleting, confirm that anything worth keeping is saved** (committed, or copied to the results folder).
- **If you are unsure whether something is needed, do not delete it.** Ask the user.
- **Never delete uncommitted work.** If `git status` shows changes you did not make, leave them alone.

## 7. Report at the end

When the task is done, tell the user briefly:
- Free space before and after (`df -h .`).
- What you kept, and where.
- What you deleted.
- Anything left behind that you were unsure about, so they can decide.

## Quick checklist

- [ ] Checked free space before the heavy job
- [ ] Used a scratch directory, added to `.gitignore`
- [ ] Saved only the needed results out of scratch
- [ ] Committed source and small results; did not commit large or regenerable files
- [ ] Deleted temporary files right after the job (success or failure)
- [ ] Deleted only things I created
- [ ] Confirmed free space recovered
- [ ] Reported what was kept and deleted
