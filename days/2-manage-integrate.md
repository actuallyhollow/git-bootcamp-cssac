<!-- Computer Science Student Advisory Council Banner -->
![cssac banner][cssac-banner]

# Day 2: Manage & Integrate #

## 👋 Refresher ##
**Current Progress:**
* **Official Bootcamp Repository (`git-bootcamp-cssac`)** - Read-only reference for lessons, starters, and solutions.
* **Personal Project Repository (`inventory-tracker-java`)** - Your workspace with five atomic commits on `main/`.

**✏️ Learner's Note** - Need a fuller walkthrough of any concept below? Revisit [Day 1: Track & Publish][day-1].

### 📌 The Mental Model ###
**Deliberate Snapshots** - Git does not autosave edits; you choose which changes belong in each permanent commit.

**Core Concepts:**
* **Three Areas** - Edit files in `Working Directory`, stage edits in `Staging Area`, and commit in `Local Repository`.
* **File States** - Edited files move from `Untracked` or `Modified` to `Staged`, returning to `Unmodified` on commit.
* **Ignored Files** - `.gitignore` excludes compiled files (`/bin/*`, `*.class`) and local editor files from tracking.

**Workflow Loop:**
* `[Working Directory] --git add--> [Staging Area] --git commit--> [Local Repository] --git push--> [Remote Repository]`

**⭐️ Key Takeaway** - Every commit records a permanent snapshot of staged edits, forming a traceable project timeline.

### 📌 Commands & Habits ###
**Fundamental Commands:**
|Command|Purpose|
|---|---|
|`git init / git clone <url>`|Initializes a brand-new local repository. / Copies an existing remote repository.|
|`git status / git diff`|Inspects working tree file states. / Reviews line-by-line unstaged changes.|
|`git add . / git commit -m "..."`|Stages all working file changes. / Records staged changes as a permanent snapshot.|
|`git log --oneline`|Reviews the commit history in a compact single-line chronological timeline.|
|`git push -u <remote> <local>`|Publishes commits made on the local branch to the remote branch on GitHub.|

**Atomic Conventional Commits** - Record one logical change per commit using `type(scope): title` and the 50/72 rule.

**⭐️ Key Takeaway** - Clean, atomic commits turn Git history into a reliable log for debugging, recovery, and reviews.

## 🚀 Preparation ##
**Missed Day 1? Follow These Steps:**
1. **Clone the Bootcamp** - Use [Clone the Bootcamp Repository][day-1-clone] in Day 1 to clone `git-bootcamp-cssac`.
2. **Initialize Repository** - Follow [Initialize Your Repository][day-1-init] to create `inventory-tracker-java`.
3. **Copy Day 1 Solutions** - Copy all files from `solutions/track-publish/` into your `inventory-tracker-java` folder.
4. **Record Initial Commit** - Use [Track and Stage Changes][day-1-stage] and [Create Your First Commit][day-1-commit].

### 📌 Pull Day 2 Materials ###
**What is `git pull`?** - Fetches new commits from GitHub and updates your local `git-bootcamp-cssac` clone.

**Guided Steps:**
1. **Open the Bootcamp Clone** - In `Visual Studio Code`, select `File > Open Folder...` and open `git-bootcamp-cssac`.
2. **Pull Day 2 Updates** - Open a terminal, and run `git pull` to download the new materials and project files.
3. **Confirm New Materials** - Verify that `days/2-manage-integrate.md` and `solutions/track-publish/` appear locally.

**✏️ Learner's Note** - We used `git pull` just to update materials; **Remote Syncing** is covered in detail on Day 3.

### 📌 Bring In Day 2 Starter Files ###
**Introducing the View Layer** - Extend `inventory-tracker-java` with `Dashboard` for I/O and an updated `Main.java`.

**Guided Steps:**
1. **Create View Package** - Inside `src/main/.../inventory/` and `src/test/.../inventory/`, create new folder `view/`.
2. **Copy View Files** - Copy `Dashboard.java` and `DashboardTest.java` to `src/main/.../view/`, `src/test/.../view/`.
3. **Replace Entry Point** - Copy the updated `Main.java` to `src/main/.../inventory/`, replacing your existing file.

**✏️ Learner's Note** - Copy **ONLY** those three new files from `git-bootcamp-cssac` into `inventory-tracker-java`.

### 📌 Record the Day 2 Baseline ###
**Locking In the Setup** - Verify existing tests compile and commit the new starter files before modifying any files.

**Guided Steps:**
1. **Verify Existing Tests** - Run `Main.java` to confirm `ItemTest.execute()` and `CatalogTest.execute()` both pass.
2. **Stage Starter Files** - Stage `Dashboard.java`, `DashboardTest.java`, and `Main.java` in `Source Control` panel.
3. **Commit Baseline** - Commit with `chore(view): import starter files`, and verify `Source Control` panel is clean.

**✏️ Learner's Note** - Keep this baseline commit local for now; you will push your completed Day 2 work later.

## 🔍 Inspecting History & Undoing Changes ##
**Your Safety Net** - Mistakes happen in every project; Git lets you trace what changed and undo errors cleanly.

### 📌 Inspecting Commit History ###
**Navigating Project Snapshots** - Every commit gets a unique `hash` ID, while `HEAD` points to the latest commit.

**Essential Commands:**
* `git log --oneline` - Condenses the repository's commit history to one line per commit with short hashes and titles.
* `git log --oneline --graph` - Visualizes the commit history as a tree structure alongside compact one-line entries.
* `git show <hash>` - Displays a specific commit's author metadata, commit message, and exact line-by-line file diff.

**Guided Steps:**
1. **View History Graph** - Run `git log --oneline --graph` to inspect the full commit tree with `HEAD` at the top.
2. **Locate Refactor Commit** - Copy the short commit hash of the Day 1 `refactor(model)` commit from the output.
3. **Inspect Commit Diff** - Run `git show <hash>` to review the `validateId()` changes in `Catalog.java`.
4. **Inspect in Visual Studio Code** - Open `Source Control > Graph` and click any commit to inspect its diff.

**⭐️ Key Takeaway** - `HEAD` points to your latest commit, while commit hashes let you inspect any past snapshot.

### 📌 Discarding & Unstaging Changes ###
**Undoing Uncommitted Changes** - Discard Working Directory changes or move staged files out of the Staging Area.

**Essential Commands:**
* `git restore <file>` - Discards unstaged Working Directory edits, reverting the file to match the `HEAD`.
* `git restore --staged <file>` - Moves a staged file back to the Working Directory while preserving the edits.

**Git restore in Action:**
* `[Modified] --git restore <file>--> [Unmodified]`
* `[Staged] --git restore --staged <file>--> [Modified]`

**Guided Steps:**
1. **Simulate Edits** - Add a temporary comment inside `Item.java` and a temporary note at the end of `README.md`.
2. **Stage One File** - Run `git add README.md`, then run `git status` to inspect both staged and unstaged changes.
3. **Unstage Files** - Run `git restore --staged README.md` to unstage and return `README.md` to the Working Directory.
4. **Discard Both Edits** - Run `git restore Item.java README.md` and verify `Source Control` panel is clean again.

**✏️ Learner's Note** - `git restore <file>` (`Source Control > Discard Changes`) permanently deletes unstaged edits.

### 📌 Reverting Committed Changes ###
**Safe History Undo** - Undo any past commit without rewriting history by appending a brand-new inverse commit.

**Essential Commands:**
* `git revert <hash>` - Records a new inverse commit that reverses all changes introduced by the specified commit.
* `git revert HEAD` - Safely undoes your latest commit by recording an inverse commit on top of the history.

**Git revert HEAD in Action:**
* `[ [C1] --> [C2 (bug)] ] --git revert HEAD--> [ [C1] --> [C2 (bug)] --> [C3 (Revert C2)] ]`

**Guided Steps:**
1. **Introduce a Bug** - Open `Catalog.java` and temporarily change `total +=` inside `countUnits()` to `total -=`.
2. **Commit Broken Code** - Stage `Catalog.java` changes and commit with `fix(model): adjust unit total calculation`.
3. **Observe Test Failure** - Run `Main.java` to confirm `CatalogTest.execute()` fails on the broken calculation.
4. **Revert Bad Commit** - Run `git revert HEAD --no-edit` to append a new inverse with the default commit message.
5. **Verify Recovery** - Run `Main.java` to confirm all tests pass and `git log --oneline` shows the revert commit.

**⭐️ Key Takeaway** - `git revert` preserves existing history by adding a new commit, making it safe for pushed work.

### 📌 Resetting Local Commits ###
**Rewriting Unpushed History** - Move `HEAD` backward to undo recent local commits before pushing them to GitHub.

**Essential Commands:**
* `git reset --soft HEAD~1` - Moves `HEAD` back by one commit while preserving all your edits in the Staging Area.
* `git reset --hard HEAD~1` - Moves `HEAD` back by one commit and permanently discards all staged and working edits.

**Reset Modes:**
* **Soft Reset (`--soft`)** - Undoes the target commit while keeping your changes staged inside the Staging Area.
* **Hard Reset (`--hard`)** - Undoes the target commit and permanently deletes all staged and working edits.

**Guided Steps:**
1. **Make Local Commit** - Add a temporary note to `README.md`, stage it, and commit with `docs(readme): test reset`.
2. **Soft Reset Commit** - Run `git reset --soft HEAD~1`, then run `git status` to confirm your note stays staged.
3. **Hard Reset Commit** - Recommit with `docs(readme): test reset`, then run `git reset --hard HEAD~1` to wipe it.
4. **Verify Clean State** - Run `git log --oneline` to confirm the test commit is gone and `HEAD` is on the revert.

**✏️ Learner's Note** - Never run `git reset --hard` on commits already pushed to GitHub; use `git revert` instead.

### 📌 Choosing the Right Undo Command ###
**Matching Tool to State** - Choose the right undo command based on whether edits are uncommitted, local, or pushed.

**Undo Decision Table:**
|Scenario|Command|History Impact|
|---|---|---|
|Discard unstaged Working Directory edits|`git restore <file>`|No commit change; resets working file to match `HEAD`.|
|Unstage files back to Working Directory|`git restore --staged <file>`|No commit change; keeps edits in working tree.|
|Undo an unpushed commit and keep edits|`git reset --soft HEAD~1`|Moves `HEAD` back; leaves changes in Staging Area.|
|Discard an unpushed commit completely|`git reset --hard HEAD~1`|Moves `HEAD` back; deletes staged and working edits.|
|Safely undo any commit pushed to GitHub|`git revert <hash>`|Preserves existing history; records a new inverse commit.|

**⭐️ Key Takeaway** - Use `git restore` before committing, `git reset` for local work, and `git revert` once pushed.

## 📖 Credits ##
**Attribution & Licensing:**
* **Author** - Prepared and delivered by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
* **CC BY-SA 4.0** - For learning materials, please check [LICENSE][content-license] file for details.
* **MIT-0 No Attribution** - For Java code, please check [LICENSE-CODE][code-license] file for details.
* **References** - Developed using [Pro Git][progit-url] and the [official Git documentation][gitdocs-url].

### 📌 Supplementary Reading ###
**Pro Git:**
* **Remote Repositories** - [Working with Remotes][working-remotes-url].
* **Undoing Changes** - [Undoing Things][undoing-things-url].

**Git Docs:**
* **Pulling Changes** - [git-pull][git-pull-url].
* **Inspecting Commits** - [git-show][git-show-url].
* **Restoring Files** - [git-restore][git-restore-url].
* **Reverting Commits** - [git-revert][git-revert-url].
* **Resetting History** - [git-reset][git-reset-url].

<!-- Web References -->
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
[working-remotes-url]: https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes
[git-pull-url]: https://git-scm.com/docs/git-pull
[undoing-things-url]: https://git-scm.com/book/en/v2/Git-Basics-Undoing-Things
[git-show-url]: https://git-scm.com/docs/git-show
[git-restore-url]: https://git-scm.com/docs/git-restore
[git-revert-url]: https://git-scm.com/docs/git-revert
[git-reset-url]: https://git-scm.com/docs/git-reset
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-1]: ../days/1-track-publish.md
[day-1-clone]: ../days/1-track-publish.md#-clone-the-bootcamp-repository
[day-1-init]: ../days/1-track-publish.md#-initialize-your-repository
[day-1-stage]: ../days/1-track-publish.md#-track-and-stage-changes
[day-1-commit]: ../days/1-track-publish.md#-create-your-first-commit