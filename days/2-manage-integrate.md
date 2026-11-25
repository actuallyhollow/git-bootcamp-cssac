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
* `[ [C1] <-- [C2 (bug)] ] --git revert HEAD--> [ [C1] <-- [C2 (bug)] <-- [C3 (Revert C2)] ]`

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

## 🌿 Branching & Merging ##
**Isolated Workflows** - Build new features on short-lived branches for single tasks and merge them back once tested.

### 📌 Understanding Branches ###
**Parallel Timelines** - A branch is a lightweight, movable pointer to a commit, not a separate copy of your project.

**How Git Branches Work:**
* **Movable Commit Pointers** - Each branch stores a commit hash and advances forward automatically as you commit.
* **The Default Branch** - Every new Git repository initializes with `main/` as its primary, stable integration branch.
* **Active Branch Pointer** - `HEAD` points to your active branch name (e.g., `HEAD -> main/`) instead of a commit hash.
* **Isolated Experimentation** - Feature branches keep incomplete edits off `main/` until all unit tests pass cleanly.

**Branch Pointers in Action:**
* `[C1] <-- [C2 (main/)] <-- [C3 (HEAD -> feat/)]`

**⭐️ Key Takeaway** - Branches are lightweight pointers on a straight chain that only fork when **BOTH** add commits.

### 📌 Creating & Switching Branches ###
**Navigating Branches** - Create named branches for separate tasks and move `HEAD` between them as your work shifts.

**Essential Commands:**
* `git branch` - Lists all local branches in your repository and highlights the active branch with an asterisk (`*`).
* `git branch <branch>` - Creates a new branch pointer at your current `HEAD` commit without switching branches.
* `git switch <branch>` - Moves `HEAD` to an existing branch and updates Working Directory files to match that snapshot.
* `git switch -c <branch>` - Creates a new branch at `HEAD` and immediately switches onto it (`-c` means create).

**Common Branch Types (`<type>/<topic>`):**
|Type|Purpose|Example|
|---|---|---|
|`feat`|Adds a new feature or capability.|`feat/dashboard-notices`|
|`fix`|Resolves a bug or incorrect behavior.|`fix/quantity-adjustment`|
|`docs`|Updates documentation or `README` files.|`docs/readme-credits`|
|`refactor`|Restructures code without changing behavior.|`refactor/id-validation`|
|`test`|Adds or updates test cases.|`test/dashboard-suite`|
|`chore`|Handles setup, configuration, or maintenance.|`chore/project-setup`|

**✏️ Learner's Note** - Click the branch name in `Visual Studio Code` bottom-left status bar to switch or create one.

### 📌 Integrating Work with Merges ###
**Combining Branch Work** - Merging combines completed commits from another branch into your currently active branch.

**Essential Commands:**
* `git merge <target>` - Combines the target branch into your current branch using fast-forward or three-way merge.
* `git merge --no-ff <target> -m "..."` - Forces a dedicated merge commit even when a fast-forward merge is possible.

**Three Non-Conflicting Merge Strategies:**
* **Fast-Forward Merge** - Slides the current branch to the target tip when current added zero commits since branching.
* **Non-Fast-Forward Merge** - Joins target to current using a `--no-ff` merge commit when current added zero commits.
* **Three-Way Merge** - Joins target to current with a merge commit when both branches added commits since branching.

**Merge Types in Action:**
* **Fast-Forward (`git merge feat/`):**
  * **Before:** `[C1 (*main/)] <-- [C2 (feat/)]`
  * **After:** `[C1] <-- [C2 (*main/, feat/)]`
* **Non-Fast-Forward (`git merge --no-ff feat/`):**
  * **Before:** `[C1 (*main/)] <-- [C2 (feat/)]`
  * **After:** `[C1] <-- [C2 (feat/)] <-- [M1 (*main/)]`
* **Three-Way Merge (`git merge feat/`):**
  * **Before:** `[C1] <-- [C2 (*main/)] + [C3 (feat/)]`
  * **After:** `[C1] <-- [C2] + [C3 (feat/)] <-- [M1 (*main/)]`

**Merge Strategy Summary:**
|Merge Type|When Git Uses It|Resulting Commit History|
|---|---|---|
|**Fast-Forward**|Current branch added zero commits since branching.|Slides current pointer forward; no merge commit.|
|**Non-Fast-Forward**|Forced manually via `--no-ff` on linear paths.|Creates a merge commit preserving branch history.|
|**Three-Way Merge**|Both branches added separate commits since split.|Combines both timelines into one merge commit.|

**⭐️ Key Takeaway** - `git merge` moves **ONLY** the active branch, so switch to the receiving `main/` branch first.

### 📌 Cleaning Up Merged Branches ###
**Tidying Completed Work** - Delete short-lived, local feature branches after merging to keep your branch list clean.

**Essential Commands:**
* `git branch -d <target>` - Safely deletes a local branch only after its commits are fully merged (`-d` means delete).
* `git branch -D <target>` - Force-deletes a local branch immediately even when it still holds unmerged commits.

**Post-Merge Maintenance:**
* **Commits Stay Preserved** - Deleting a merged branch removes only its pointer; every merged commit stays in `main/`.
* **Built-In Safety Guard** - Using lowercase `-d` prevents accidental work loss if a branch has unmerged commits.
* **Visualizing Merge Trees** - Run `git log --oneline --graph` to see where branches split and rejoined in history.

**Branch Lifecycle Loop:**
* `[*main/] --git switch -c--> [*feat/] --git merge--> [*main/, feat/] --git branch -d--> [*main/]`

**✏️ Learner's Note** - Git refuses to delete your current branch; switch back to `main/` first before `git branch -d`.

## 💪 Guided Exercises ##
**Branching in Practice** - Build Inventory Tracker view features across isolated branches, merge them, and clean up.

### 📌 Managing Branches in Source Control ###
**GUI Branch Workflow** - `Visual Studio Code` provides a GUI workflow for branching you can use before the exercises.

**Using Visual Studio Code's Branch Controls:**
1. **Create & Switch** - Click the branch name in the bottom-left status bar and select `+ Create new branch...`.
2. **Switch Branches** - Click the bottom-left branch indicator and pick any existing branch from the dropdown.
3. **Merge a Branch** - In `Source Control` (`Ctrl + Shift + G`), click `...` and select `Branch > Merge...` to merge.
4. **Delete a Branch** - In `Source Control`, click `...` and select `Branch > Delete Branch...` after merging.

**✏️ Learner's Note** - `Branch > Merge...` runs a default merge; use the terminal to run `git merge --no-ff` instead.

### 📌 Inventory Tracker Exercises ###
**Exercise 1: Complete the `Dashboard` Notice Guards (Fast-Forward Merge):**
1. **Create Feature Branch** - Create and switch to `feat/dashboard-notices` from `main/` using the GUI or terminal.
2. **Implement Notice Guards** - Complete `displayConfirmation()`, `displayError()`, and `displayUnits()` TODOs.
3. **Enable & Run Tests** - In `Main.java`, uncomment `DashboardTest.executeNotices()` and run `main()` to check tests.
4. **Inspect & Commit** - Review diffs in `Source Control`, stage both files, and commit with `feat(view): ...`.
5. **Merge & Clean Up** - Switch back to `main/`, merge `feat/dashboard-notices`, and delete the merged branch.

**Exercise 2: Complete the `Dashboard` Item Guards (Non-Fast-Forward Merge):**
1. **Create Feature Branch** - Create and switch to `feat/dashboard-items` from `main/` using the GUI or terminal.
2. **Implement Item Guards** - In `Dashboard.java`, complete the `displayItem()` and `displayItems()` TODOs.
3. **Enable & Run Tests** - In `Main.java`, uncomment `DashboardTest.executeItems()` and run `main()` to verify tests.
4. **Inspect & Commit** - Review diffs in `Source Control`, stage both files, and commit with `feat(view): ...`.
5. **Merge & Clean Up** - Switch to `main/`, run `git merge --no-ff feat/dashboard-items -m "..."`, and delete it.

**Exercise 3: Complete the `Dashboard` Input Guard (Three-Way Merge):**
1. **Create Feature Branch** - Create and switch to `feat/dashboard-input` from `main/` using the GUI or terminal.
2. **Implement Input Guard** - Complete the `readInput()` TODO in `Dashboard.java` before printing any prompt.
3. **Run Full Suite & Commit** - Use only `DashboardTest.execute()`, run `Main.main()`, and commit `feat(view): ...`.
4. **Diverge on `main/`** - Switch to `main/`, update `displayBanner()` dashes to `=`, and commit `style(view): ...`.
5. **Merge & Clean Up** - Merge `feat/dashboard-input` into `main/`, verify `Main.main()`, and delete the branch.

**✏️ Learner's Note** - Run `Main.main()` before every commit and delete each merged branch right after merging.

### 📌 Reviewing the Branch Graph ###
**Visualizing Merge Patterns** - Inspect how all three merge strategies appear in your repository's commit graph.

**Guided Steps:**
1. **View Terminal Graphs** - Run `git log --oneline --graph` to inspect commit hashes, pointers, and merge joins.
2. **View GUI Graphs** - In `Visual Studio Code`, navigate to `Source Control > Graph` to inspect the visual tree.
3. **Spot Three Merge Shapes** - Identify the linear fast-forward, the `--no-ff` loop, and the three-way diamond.
4. **Confirm Clean Branches** - Run `git branch` to verify only `main/` remains after deleting all feature branches.

**⭐️ Key Takeaway** - Visual commit graphs reveal when features branched off `main/` and how each merged back into it.

### 📌 Pushing Day 2 Updates to GitHub ###
**Publishing Milestones** - Upload your completed `Dashboard` commits and merge history to your GitHub repository.

**Guided Steps:**
1. **Verify Active Branch** - Run `git status` or check `Source Control` to confirm `main/` has a clean working tree.
2. **Push Local History** - Run `git push` or navigate to `Source Control > Sync Changes` to upload commits to GitHub.
3. **Confirm on GitHub** - Open your GitHub repository on `main/` to verify your updated files and merge history.

**✏️ Learner's Note** - We ran `git push -u origin main` once, so `git push` is enough unless changing target branches.

## ✏️ Summary ##
**Foundational Takeaways:**
* **Commit Hashes & `HEAD`** - Every commit has a unique hash ID; `HEAD` points to your active branch or commit.
* **History Inspection** - Use commit logs, visual graphs, and diffs to trace changes and verify past snapshots.
* **Restoring Edits** - Discard unwanted Working Directory edits or unstage files without losing your local work.
* **Reverting vs. Resetting** - Use `git revert` to safely undo pushed commits, and `git reset` for local commits.
* **Branches as Pointers** - A branch is a lightweight movable pointer to a commit, isolating work off `main/`.
* **Branch Lifecycle** - Create an isolated branch, commit tested changes, merge into `main/`, and delete the branch.
* **Merge Strategies** - Combine branches via linear fast-forwards, explicit `--no-ff` commits, or three-way merges.
* **Safe Branch Cleanup** - Deleting a merged branch with `-d` removes only its pointer while keeping all commits.

**Git CLI Commands vs. `Visual Studio Code` GUI Commands:**
|Git CLI Command|`Visual Studio Code` GUI Command|Purpose|
|---|---|---|
|`git pull`|`Source Control > ... > Pull`|Fetches and integrates new commits from your remote repository on GitHub.|
|`git log --oneline --graph`|`Source Control > Graph`|Visualizes commit history, branch pointers, and merge shapes.|
|`git show <hash>`|Click any commit in Graph|Displays a specific commit's metadata, message, and line-by-line diff.|
|`git restore <file>`|`Source Control > Discard Changes`|Discards unstaged Working Directory edits to match `HEAD`.|
|`git restore --staged <file>`|Click `-` on staged file|Unstages a file back to the Working Directory keeping edits.|
|`git revert <hash>`|Handled via `terminal CLI`|Appends a new inverse commit that safely undoes a specified commit.|
|`git reset --soft / --hard`|Handled via `terminal CLI`|Moves `HEAD` backward to undo recent unpushed local commits.|
|`git branch`|Click `branch` in status bar|Lists all local branches in your repository and highlights the active one.|
|`git switch <branch>`|`Status bar > select branch`|Moves `HEAD` and Working Directory files to an existing branch.|
|`git switch -c <branch>`|`Status bar > + Create new branch...`|Creates a new branch at `HEAD` and switches onto it.|
|`git merge <target>`|`Source Control > Branch > Merge...`|Integrates target branch commits into the active branch.|
|`git merge --no-ff <target> -m "..."`|Handled via `terminal CLI`|Forces a merge commit using a custom inline message.|
|`git branch -d <target>`|`Source Control > Branch > Delete Branch...`|Safely deletes a merged local branch pointer.|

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
* **Branching Model** - [Branches in a Nutshell][branches-nutshell-url].
* **Branching & Merging** - [Basic Branching and Merging][basic-branching-merging-url].
* **Branch Management** - [Branch Management][branch-management-url].
* **Branching Workflows** - [Branching Workflows][branching-workflows-url].

**Git Docs:**
* **Pulling Changes** - [git-pull][git-pull-url].
* **Inspecting Commits** - [git-show][git-show-url].
* **Restoring Files** - [git-restore][git-restore-url].
* **Reverting Commits** - [git-revert][git-revert-url].
* **Resetting History** - [git-reset][git-reset-url].
* **Managing Branches** - [git-branch][git-branch-url].
* **Switching Branches** - [git-switch][git-switch-url].
* **Merging Branches** - [git-merge][git-merge-url].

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
[branches-nutshell-url]: https://git-scm.com/book/en/v2/Git-Branching-Branches-in-a-Nutshell
[basic-branching-merging-url]: https://git-scm.com/book/en/v2/Git-Branching-Basic-Branching-and-Merging
[branch-management-url]: https://git-scm.com/book/en/v2/Git-Branching-Branch-Management
[git-branch-url]: https://git-scm.com/docs/git-branch
[git-switch-url]: https://git-scm.com/docs/git-switch
[git-merge-url]: https://git-scm.com/docs/git-merge
[branching-workflows-url]: https://git-scm.com/book/en/v2/Git-Branching-Branching-Workflows
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-1]: ../days/1-track-publish.md
[day-1-clone]: ../days/1-track-publish.md#-clone-the-bootcamp-repository
[day-1-init]: ../days/1-track-publish.md#-initialize-your-repository
[day-1-stage]: ../days/1-track-publish.md#-track-and-stage-changes
[day-1-commit]: ../days/1-track-publish.md#-create-your-first-commit