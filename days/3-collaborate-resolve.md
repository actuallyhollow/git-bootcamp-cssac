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

## ☁️ Remote Synchronization ##
**Connecting Local & Cloud** - Collaborating with others means syncing commits between your local machine and GitHub.

### 📌 Remote-Tracking Branches ###
**Mirroring Remote State** - Git tracks where branches sit on GitHub using read-only remote-tracking pointers.

**How Remote Tracking Works:**
* **The `origin/` Remote** - Points to your GitHub repository URL, serving as the default remote for pushes and pulls.
* **Remote-Tracking Pointers** - References like `origin/main` record where remote branches stood on your last sync.
* **Read-Only Snapshots** - You cannot commit directly onto `origin/main`; Git updates it only when syncing remotely.
* **Upstream Tracking** - Linking a local branch to `origin/<branch>` sets its default target for pushes and pulls.

**Essential Commands:**
* `git branch -r` - Lists all remote-tracking branches (such as `origin/main`) cached in your local repository.
* `git branch -a` - Displays both local branches and remote-tracking branches together in one combined list.
* `git push -u origin <branch>` - Publishes a new local branch to GitHub and saves its remote-tracking branch (`-u`).
* `git push origin --delete <branch>` - Removes a feature branch from GitHub after its changes merge into `main/`.

**Remote Pointers in Action:**
* `[C0] <-- [C1 (origin/main)] <-- [C2 (HEAD -> main/)]`

**⭐️ Key Takeaway** - `origin/main` does not update automatically when GitHub changes; it moves only when you sync.

### 📌 Fetching vs. Pulling Changes ###
**Receiving Remote Updates** - Download commits from GitHub with `git fetch` or integrate them directly via `git pull`.

**Essential Commands:**
* `git fetch origin` - Downloads new commits and updates `origin/*` pointers without altering local branches or files.
* `git pull` - Downloads new remote commits from GitHub and immediately merges them into your active local branch.

**Comparing Fetch and Pull:**
|Command|Updates `origin/*`?|Modifies Local Branch?|When to Use|
|---|---|---|---|
|`git fetch`|Yes|No|Inspect incoming remote commits safely before merging them.|
|`git pull`|Yes|Yes (`fetch` + `merge`)|Integrate remote updates directly into your active branch.|

**Fetching vs. Pulling in Action:**
* **Fetch Only:** `[origin/main: C0 | main: C0] --git fetch--> [origin/main: R1 | main: C0]`
* **Pull (Fetch + Merge):** `[origin/main: C0 | main: C0] --git pull--> [origin/main: R1 | main: R1]`

**⭐️ Key Takeaway** - `git pull` is a shortcut for `git fetch` followed by `git merge` into your active branch.

### 📌 Keeping Your Local Repository Synced ###
**Managing Divergence** - Spot out-of-date local branches early and keep your workspace aligned with GitHub.

**Common Sync Scenarios:**
|Scenario|What Changed|How to Sync|
|---|---|---|
|**Local Behind Remote**|Only `origin/main` gained new commits from a remote merge.|`git switch main` --> `git pull`|
|**Rejected Push**|Both local and remote added separate unpulled commits to the same branch.|`git pull` --> `git push`|
|**Outdated Feature Branch**|`main/` moved ahead of another local branch.|`git pull` (on `main/`) --> `git merge main`|

**Daily Sync Habits:**
* **Inspect Before Acting** - Run `git fetch` and `git status` to see if your branch is ahead or behind `origin/`.
* **Visualize Remote Pointers** - Run `git log --oneline --graph --all` to compare local and `origin/*` tips.
* **Sync via GUI** - Click `Sync Changes` in `Source Control` to pull incoming commits and push outgoing ones.

**✏️ Learner's Note** - Switch back to `main/` before running `git pull` so `origin/main` merges into the right branch.

## ⚡️ Resolving Merge Conflicts ##
**Handling Diverged Edits** - Conflicts occur when branches edit the same lines, requiring manual resolution first.

### 📌 Why Merge Conflicts Happen ###
**Overlapping Hunks** - When diverged branches edit the same hunk (a contiguous block of lines), Git pauses merging.

**How Conflicts Occur:**
* **Diverged Branches** - Two branches split from a common base commit and each records its own separate commits.
* **Auto-Merged Edits** - Git's three-way merge auto-combines changes in different files or separated line blocks.
* **Colliding Hunks** - When both branches modify the same or directly adjacent lines, Git cannot auto-merge them.
* **Paused Merge State** - Git flags `Unmerged paths` in `git status` and writes conflict markers into those files.

**Conflict Trigger in Action:**
* `[C0] <-- [C1 (main/: line 10 = A)] + [C2 (feat/: line 10 = B)] --git merge--> [Conflict]`

**⭐️ Key Takeaway** - A merge conflict is not a bug or error; Git simply pauses to ask what code to keep or combine.

### 📌 Reading Conflict Markers ###
**Anatomy of a Conflict** - Git inserts three marker lines inside conflicted files to show both versions.

**Example of a Conflict Block:**
```java
<<<<<<< HEAD
TrackerTest.execute();
=======
TrackerTest.executeActions();
>>>>>>> main
```

**Understanding Each Marker:**
* `<<<<<<< HEAD` - Marks the start of your **Current Change** on the active branch (`HEAD`).
* `=======` - Separates your current branch's version above from the incoming branch's version below.
* `>>>>>>> <branch>` - Marks the end of the **Incoming Change** arriving from the merged branch.

**✏️ Learner's Note** - Always delete all three marker lines (`<<<<<<<`, `=======`, `>>>>>>>`) before committing.

### 📌 Resolving & Aborting Conflicts ###
**Choosing the Final Code** - Combine or select the right changes in your editor, stage the file, and commit.

**Built-In Resolution Actions (`Visual Studio Code`):**
|Action|Effect|
|---|---|
|**Accept Current Change**|Keeps only your active branch (`HEAD`) code above `=======` and auto-removes markers.|
|**Accept Incoming Change**|Keeps only the merged branch's code below `=======` and auto-removes markers.|
|**Accept Both Changes**|Keeps both code blocks in order and deletes all three conflict markers.|
|**Compare Changes**|Opens a side-by-side diff comparing your current code against incoming code.|
|**Resolve in Merge Editor**|Opens a 3-pane editor (`Incoming`, `Current`, and `Result`) for complex conflicts.|

**Essential Command:**
* `git merge --abort` - Cancels an in-progress merge and restores files to their pre-merge state.

**Conflict Resolution Flow:**
* `[Conflict] --edit & save--> [git add <file>] --git commit--> [Merge Commit]`

**✏️ Learner's Note** - Inline accept/compare actions are built into `Visual Studio Code`; GitHub uses manual edits.

## 📖 Credits ##
**Attribution & Licensing:**
* **Author** - Prepared and delivered by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
* **CC BY-SA 4.0** - For learning materials, please check [LICENSE][content-license] file for details.
* **MIT-0 No Attribution** - For Java code, please check [LICENSE-CODE][code-license] file for details.
* **References** - Developed using [Pro Git][progit-url] and the [official Git documentation][gitdocs-url].

### 📌 Supplementary Reading ###
**Pro Git:**
* **Remote Branches** - [Remote Branches][remote-branches-url].
* **Remote Repositories** - [Working with Remotes][working-remotes-url].
* **Basic Merge Conflicts** - [Basic Branching and Merging][basic-conflicts-url].
* **Advanced Merging** - [Advanced Merging][advanced-merging-url].

**Git Docs:**
* **Fetching Changes** - [git-fetch][git-fetch-url].
* **Pulling Changes** - [git-pull][git-pull-url].
* **Publishing & Deleting Branches** - [git-push][git-push-url].
* **Inspecting Remote Branches** - [git-branch][git-branch-url].
* **Merging & Aborting** - [git-merge][git-merge-url].

**GitHub Docs:**
* **Managing Remotes** - [Managing remote repositories][github-remotes-url].
* **Pushing Commits** - [Pushing commits to a remote repository][github-push-url].
* **Getting Remote Changes** - [Getting changes from a remote repository][github-fetch-pull-url].
* **Rejected Pushes** - [Dealing with non-fast-forward errors][github-non-ff-url].
* **Merge Conflicts** - [About merge conflicts][github-conflicts-url].
* **CLI Conflict Resolution** - [Resolving a merge conflict using the command line][github-resolve-cli-url].

<!-- Web References -->
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
[remote-branches-url]: https://git-scm.com/book/en/v2/Git-Branching-Remote-Branches
[working-remotes-url]: https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes
[git-fetch-url]: https://git-scm.com/docs/git-fetch
[git-pull-url]: https://git-scm.com/docs/git-pull
[git-push-url]: https://git-scm.com/docs/git-push
[git-branch-url]: https://git-scm.com/docs/git-branch
[github-remotes-url]: https://docs.github.com/en/get-started/git-basics/managing-remote-repositories
[github-push-url]: https://docs.github.com/en/get-started/using-git/pushing-commits-to-a-remote-repository
[github-fetch-pull-url]: https://docs.github.com/en/get-started/using-git/getting-changes-from-a-remote-repository
[github-non-ff-url]: https://docs.github.com/en/get-started/using-git/dealing-with-non-fast-forward-errors
[basic-conflicts-url]: https://git-scm.com/book/en/v2/Git-Branching-Basic-Branching-and-Merging#_basic_merge_conflicts
[advanced-merging-url]: https://git-scm.com/book/en/v2/Git-Tools-Advanced-Merging
[git-merge-url]: https://git-scm.com/docs/git-merge
[github-conflicts-url]: https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/addressing-merge-conflicts/about-merge-conflicts
[github-resolve-cli-url]: https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/addressing-merge-conflicts/resolving-a-merge-conflict-using-the-command-line
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-2]: ../days/2-manage-integrate.md
[day-1-clone]: ../days/1-track-publish.md#-clone-the-bootcamp-repository
[day-1-init]: ../days/1-track-publish.md#-initialize-your-repository
[day-1-stage]: ../days/1-track-publish.md#-track-and-stage-changes
[day-1-commit]: ../days/1-track-publish.md#-create-your-first-commit