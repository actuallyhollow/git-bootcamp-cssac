<!-- Computer Science Student Advisory Council Banner -->
![cssac banner][cssac-banner]

# Day 3: Collaborate & Resolve #

## 👋 Refresher ##
**Current Progress:**
* **Official Bootcamp Repository (`git-bootcamp-cssac`)** - Read-only reference for lessons, starters, and solutions.
* **Personal Project Repository (`inventory-tracker-java`)** - Workspace with tested model and view layers on `main/`.

**✏️ Learner's Note** - Need a fuller walkthrough of any concept below? Revisit [Day 2: Manage & Integrate][day-2].

### 📌 The Mental Model ###
**History & Isolation** - Inspect past snapshots, undo mistakes safely, and isolate features on short-lived branches.

**Core Concepts:**
* **Commit Hashes & `HEAD`** - Each commit has a unique hash ID, while `HEAD` tracks your active branch or commit.
* **Layered Recovery** - Use `git restore` before committing, `git reset` locally, and `git revert` once pushed.
* **Branches as Pointers** - Branches are lightweight commit pointers on a straight chain until both add commits.
* **Merge Strategies** - Combine branches via linear fast-forwards, explicit `--no-ff` loops, or three-way merges.

**Branch Lifecycle Loop:**
* `[*main/] --git switch -c--> [*feat/] --git merge--> [*main/, feat/] --git branch -d--> [*main/]`

**⭐️ Key Takeaway** - Short-lived branches keep `main/` stable while preserving clean, traceable integration history.

### 📌 Commands & Habits ###
**Fundamental Commands:**
|Command|Purpose|
|---|---|
|`git log --oneline --graph / git show <hash>`|Visualize the commit history tree. / Inspect individual commit diffs.|
|`git restore [--staged] <file>`|Discard unstaged Working Directory edits. / Unstage files back to Working Directory.|
|`git revert <hash> / git reset --soft, --hard`|Append a safe inverse commit. / Move `HEAD` back on local commits.|
|`git branch / git switch [-c] <branch>`|List local branches. / Switch to an existing branch. / Create a new branch.|
|`git merge [--no-ff] / git branch -d`|Integrate branch commits (or force `--no-ff`). / Delete merged branch pointers.|
|`git pull / git push`|Download new remote commits into your active branch. / Upload verified local commits to GitHub.|

**Branching & Cleanup Habits** - Isolate each task on a short-lived branch, merge into `main`, and clean up via `-d`.

**⭐️ Key Takeaway** - Mastering local branching and safe recovery prepares you to sync and collaborate on GitHub.

## 🚀 Preparation ##
**Missed Day 2? Follow These Steps:**
1. **Pull Day 3 Materials** - Use [Pull Day 2 Materials][day-2-pull] in Day 2 to pull updates in `git-bootcamp-cssac`.
2. **Copy Day 2 Starter** - Follow [Bring In Day 2 Starter Files][day-2-starter] to set up `view/` and `Main.java`.
3. **Copy Day 2 Solutions** - Copy `Dashboard.java` and `Main.java` from `solutions/manage-integrate/` into your repo.
4. **Commit Day 2 Baseline** - Use [Record the Day 2 Baseline][day-2-baseline] to verify tests and commit your setup.

**✏️ Learner's Note** - Missed Day 1 too? Complete [Day 2 Preparation][day-2-prep] first, then run the steps above.

### 📌 Pull Day 3 Materials ###
**Updating the Bootcamp Clone** - Use `git pull` to fetch Day 3 materials and the completed Day 2 solutions.

**Guided Steps:**
1. **Open the Bootcamp Clone** - In `Visual Studio Code`, select `File > Open Folder...` and open `git-bootcamp-cssac`.
2. **Pull Day 3 Updates** - Pull the latest changes via `git pull` in the terminal or `Source Control > ... > Pull`.
3. **Confirm New Materials** - Verify `days/3-collaborate-resolve.md` and `solutions/manage-integrate/` exist locally.

**✏️ Learner's Note** - Confirm you are signed into GitHub in `Visual Studio Code` with `GitHub Pull Requests` active.

### 📌 Bring In Day 3 Starter Files ###
**Introducing the Controller Layer** - Extend `inventory-tracker-java` with `Tracker` and an updated `Main.java`.

**Guided Steps:**
1. **Create Controller Package** - Inside `src/main/.../inventory/` and `src/test/.../inventory/`, add `controller/`.
2. **Copy Controller Files** - Copy `Tracker.java` and `TrackerTest.java` into their matching `controller/` folders.
3. **Replace Entry Point** - Copy the updated `Main.java` to `src/main/.../inventory/`, replacing your existing file.

**✏️ Learner's Note** - Copy **ONLY** those three new files from `git-bootcamp-cssac` into `inventory-tracker-java`.

### 📌 Record the Day 3 Baseline ###
**Locking In the Setup** - Verify existing tests compile, commit the starter files, and push `main` to GitHub.

**Guided Steps:**
1. **Verify Existing Tests** - Run `Main.java` to confirm `ItemTest`, `CatalogTest`, and `DashboardTest` all pass.
2. **Stage Starter Files** - Stage `Tracker.java`, `TrackerTest.java`, and `Main.java` in `Source Control` panel.
3. **Commit Baseline** - Commit with `chore(controller): import starter files` and verify `Source Control` is clean.
4. **Push Baseline to GitHub** - Run `git push` or go to `Source Control > Sync Changes` to update `origin/main`.

**✏️ Learner's Note** - Pushing this version ensures your upcoming feature branches and pull requests start on `main/`.

## 📖 Credits ##
**Attribution & Licensing:**
* **Author** - Prepared and delivered by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
* **CC BY-SA 4.0** - For learning materials, please check [LICENSE][content-license] file for details.
* **MIT-0 No Attribution** - For Java code, please check [LICENSE-CODE][code-license] file for details.
* **References** - Developed using [Pro Git][progit-url] and the [official Git documentation][gitdocs-url].

<!-- Web References -->
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-2]: ../days/2-manage-integrate.md
[day-1-clone]: ../days/1-track-publish.md#-clone-the-bootcamp-repository
[day-1-init]: ../days/1-track-publish.md#-initialize-your-repository
[day-1-stage]: ../days/1-track-publish.md#-track-and-stage-changes
[day-1-commit]: ../days/1-track-publish.md#-create-your-first-commit