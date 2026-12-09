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

## 🤝 Pull Requests & Code Reviews ##
**Collaborating via `Visual Studio Code`** - Propose, review, and merge branches into `origin/main` before syncing.

### 📌 Understanding Pull Requests ###
**Proposing Changes (`base/ <- compare/`)** - A Pull Request (PR) proposes merging a pushed branch into `origin/main`.

**How Pull Requests Work:**
* **Merge Direction (`base/ <- compare/`)** - `base/` is the receiving branch; `compare/` is the branch to merge.
* **Creating in `Visual Studio Code`** - Open `GitHub Pull Requests` in the sidebar and click `Create Pull Request`.
* **Title & Description Fields** - Use Conventional Commits (`type(scope): title` + `* notes`); 50/72 rule is optional.
* **Live `compare/` Updates** - New pushes to `compare/` update the `Open` PR automatically for re-verification.

**Pull Request States:**
* **Open** - Active proposal under review or revision; new pushes to `compare/` appear here for re-verification.
* **Merged** - Approved, conflict-free changes have been integrated into `base/`, locking the PR from further edits.
* **Closed** - Proposal was canceled or declined without merging any of its commits into the `base/` branch.

**Pull Request Flow in Action:**
* `[feat/ (pushed)] --create PR--> [Open PR (main/ <- feat/)] --review & approve--> [Merged into origin/main]`

**⭐️ Key Takeaway** - A Pull Request is a live GitHub collaboration feature, not a frozen snapshot or Git command.

### 📌 Reviewing Code & Leaving Feedback ###
**Inspecting Diffs** - Reviewers inspect line-by-line diffs in every modified file before approving a PR merge.

**Reviewing in `Visual Studio Code` (`GitHub Pull Requests` Extension):**
1. **Inspect Modified Files** - Expand the PR in `GitHub Pull Requests` panel and click a file under `Files` for diffs.
2. **Add Inline Comments** - Hover beside any line number in the diff and click `+` to ask questions or suggest fixes.
3. **Leave Overall Comments** - Use `Review Pull Request` at the bottom-left sidebar of the PR for general feedback.
4. **Iterate on Feedback** - Commit fixes locally and click `Sync Changes` (or `git push`); new commits update the PR.

**Review Verdicts:**
|Verdict|When to Use|
|---|---|
|**Comment**|Leave general or inline feedback without approving or blocking the PR (works on any PR).|
|**Approve**|Confirm a peer's changes look clean and tested, clearing the PR for merge (peers only).|
|**Request Changes**|Flag bugs or missing fixes that must be resolved before merging (peers only).|

**✏️ Learner's Note** - Peer PRs unlock `Approve` and `Request Changes` via `Comment` in `Review Pull Request`.

### 📌 Merging Pull Requests ###
**Integrating into `origin/main`** - Once reviewed and verified free of conflicts, merge the Pull Request into `base/`.

**Merging in `Visual Studio Code` (`Pull Request #<n>` Tab):**
1. **Check Merge Status** - Confirm `Pull Request #<n>` shows `This branch has no conflicts with the base branch`.
2. **Select Merge Strategy** - Choose `Create Merge Commit` in `using method` and click `Merge Pull Request`.
3. **Confirm & Delete Branch** - Click `Create Merge Commit` to confirm, then click `Delete Branch` afterward.

**GitHub Merge Strategies:**
|Strategy|How It Updates `base/` (`origin/main`)|
|---|---|
|**Create a merge commit**|Keeps all feature branch commits and adds a merge commit (`--no-ff` style).|
|**Squash and merge**|Combines all feature commits into one clean commit on `origin/main`.|
|**Rebase and merge**|Places feature commits linearly onto `origin/main` without a merge commit.|

**⭐️ Key Takeaway** - Use **Create a merge commit** in this bootcamp so branch structure stays visible in `Graph`.

### 📌 Post-Merge Cleanup & Local Sync ###
**Finishing the Loop** - Sync the new merge commit back to local `main/` and delete the merged local branch.

**Post-Merge Steps:**
1. **Delete Remote Branch** - Click `Delete Branch` in `Pull Request #<n>` (or `git push origin --delete <branch>`).
2. **Switch & Sync `main/`** - Click `Checkout 'main'` and `Sync Changes` (or run `git switch main` and `git pull`).
3. **Delete Local Branch** - Select `Source Control > Branch > Delete Branch...` (or run `git branch -d <branch>`).

**Post-Merge Sync Flow:**
* `[PR Merged (origin/main)] --pull on main/--> [Local main/ Updated] --delete branch--> [Clean Workspace]`

**✏️ Learner's Note** - Always sync `main/` before creating your next branch; `Delete Branch` affects only the remote.

## 💪 Guided Exercises ##
**Practice Collaboration** - Build Inventory Tracker controller features via PRs, resolve conflicts, and sync `main/`.

### 📌 Inventory Tracker Exercises ###
**Exercise 1: Implement Item Actions & Open PR #1:**
1. **Create `feat/tracker-summaries`** - From `main/`, use `+ Create new branch...` to create `feat/tracker-summaries`.
2. **Create `feat/tracker-actions`** - Switch back to `main/` and create `feat/tracker-actions` from the same commit.
3. **Implement Action Cases** - In `Tracker.java`,  add cases `"1"`–`"3"` in `processOption()` next to the `// TODOs`.
4. **Complete Action Displays** - Complete the display TODOs in `handleRecord()`, `handleFetch()`, and `handleErase()`.
5. **Enable Action Tests** - In `Main.java`, uncomment `TrackerTest.executeActions();` inside `runTests()`.
6. **Verify & Commit** - Run `Main.main()` to verify tests, stage both files, and commit `feat(controller): ...`.
7. **Publish Feature Branch** - Open `Source Control` (`Ctrl + Shift + G`) and click `Publish Branch` to upload.
8. **Open PR #1** - In `GitHub Pull Requests`, click `Create Pull Request`, and set `main/ <- feat/tracker-actions`.

**Exercise 2: Review, Merge, and Sync PR #1:**
1. **Inspect PR #1 Diffs** - Expand `Pull Request #1` under `Files` in the sidebar and open `Tracker.java`.
2. **Add Inline Comment** - Hover beside any changed line number and click `+` to leave a review comment.
3. **Check Merge Status** - Open `Pull Request #1` and confirm `This branch has no conflicts with the base branch`.
4. **Merge Pull Request #1** - Pick `Create Merge Commit` in `using method`, click `Merge Pull Request`, and confirm.
5. **Delete Remote Branch** - Click `Delete Branch` in `Pull Request #1` to remove `feat/tracker-actions` on GitHub.
6. **Switch & Sync `main/`** - Click `Checkout 'main'` in `Pull Request #1`, then click `Sync Changes` to update.
7. **Delete Local Branch** - Select `Source Control > Branch > Delete Branch...` to remove `feat/tracker-actions`.

**✏️ Learner's Note** - `Sync Changes` updates local `main/` with PR #1's merge commit from GitHub automatically.

**Exercise 3: Implement Item Summaries & Open PR #2:**
1. **Switch to Parallel Branch** - Click the bottom-left branch name and switch to `feat/tracker-summaries` branch.
2. **Implement Summary Cases** - In `Tracker.java`, add cases `"4"`–`"5"` in `processOption()` next to the `// TODOs`.
3. **Complete Summary Displays** - Replace the display TODOs in `handleCountUnits()` and `handleDisplayItems()`.
4. **Wire Tests & Startup** - In `Main.java`, uncomment `TrackerTest.executeSummaries();` and `tracker.start();`.
5. **Verify & Commit** - Run `Main.main()` to verify tests, stage both files, and commit `feat(controller): ...`.
6. **Publish Feature Branch** - Open `Source Control` (`Ctrl + Shift + G`) and click `Publish Branch` to upload.
7. **Open PR #2** - In `GitHub Pull Requests`, click `Create Pull Request`, and set `main/ <- feat/tracker-summaries`.

**Exercise 4: Resolve PR #2 Conflict & Merge:**
1. **Inspect PR #2 Conflict** - GitHub blocks PR #2 because PR #1 already edited the same lines in `main/`.
2. **Merge `main/` Into Branch** - On `feat/tracker-summaries`, select `Source Control > Branch > Merge...` > `main/`.
3. **Resolve `Tracker.java`** - Under `Merge Changes`, click `Accept Both Changes` so cases `"1"`–`"5"` are all kept.
4. **Resolve `Main.java`** - Click `Accept Both Changes` in `Main.java` so both `TrackerTest` suites run together.
5. **Verify & Commit Merge** - Run `Main.main()` to confirm all tests pass, stage both files, and commit the merge.
6. **Push Resolution** - Click `Sync Changes` in `Source Control` so the merge commit updates PR #2 on GitHub.
7. **Merge PR #2** - Open `Pull Request #2`, confirm conflicts are cleared, and merge via `Create Merge Commit`.
8. **Clean Up Branches** - Click `Delete Branch` in PR #2, sync `main/`, and delete local `feat/tracker-summaries`.

**⭐️ Key Takeaway** - Merging `main/` into your feature branch resolves PR conflicts locally before merging on GitHub.

### 📌 Final Verification & Repository Graph ###
**Portfolio Milestone** - Sync final `main/`, test the live Inventory Tracker app, and inspect your 3-day graph.

**Guided Steps:**
1. **Sync Final `main/`** - Switch to `main/` via the status bar and click `Sync Changes` in `Source Control`.
2. **Run Full Application** - Run `Main.main()` to verify all four test suites pass and test the interactive menu.
3. **Inspect Commit Graph** - Open `Source Control > Graph` to inspect all three days of commits and PR merge shapes.
4. **Verify on GitHub** - Open your repository on GitHub and confirm both `Merged` PRs and final code appear.

**⭐️ Key Takeaway** - The `inventory-tracker-java` repository is now a tested portfolio project with clean Git history.

## ✏️ Summary ##
**Foundational Takeaways:**
* **Remote Tracking (`origin/<branch>`)** - Read-only local pointers tracking where branches last stood on GitHub.
* **Fetching vs. Pulling** - `Fetch` downloads remote commits safely; `Sync Changes` fetches and merges updates.
* **Merge Conflicts** - Occur when two divergent branches edit shared lines; resolved by selecting or combining edits.
* **Pull Requests (`base/ <- compare/`)** - Live GitHub proposals to review and merge branches into `origin/main`.
* **PR States & Verdicts** - `Open` PRs become `Merged` or `Closed` after `Comment`, `Approve`, or `Request Changes`.
* **GitHub Merge Strategies** - Use `Create a merge commit` so branch shape stays visible in `Source Control > Graph`.
* **Local Conflict Back-Merge** - Sync `main/` first, then merge it into your feature branch to fix PR conflicts.
* **Post-Merge Cleanup** - Click `Delete Branch` in the PR, then select `Source Control > Branch > Delete Branch...`.

**Git CLI Commands vs. `Visual Studio Code` GUI Commands:**
|Git CLI Command|`Visual Studio Code` GUI Command|Purpose|
|---|---|---|
|`git fetch`|`Source Control > ... > Fetch`|Downloads remote commits and updates `origin/...` pointers safely.|
|`git pull`|`Source Control > Sync Changes / ... > Pull`|Fetches remote commits and merges them into active branch.|
|`git push -u origin <branch>`|`Publish Branch`|Uploads a new local branch to GitHub and sets upstream tracking.|
|`git branch -r`|`Graph` (`origin/...` badges)|Lists remote-tracking branches fetched from your GitHub remote.|
|`git merge <branch>`|`Source Control > Branch > Merge...`|Merges another branch into your active branch locally.|
|`<<<<<<<` / `>>>>>>>` markers|`Resolve in Merge Editor`|Compares `Current` and `Incoming` edits to fix conflicts.|
|`git merge --abort`|`Discard Merge` / `Abort Merge`|Cancels an unresolved merge and restores your pre-merge state.|
|`git push origin --delete <branch>`|`Delete Branch` (PR)|Deletes a merged feature branch on the remote repository.|

**Pull Requests & Reviews: `Visual Studio Code` vs. `GitHub Web UI`:**
|Workflow Stage|`Visual Studio Code` (`GitHub Pull Requests`)|`GitHub Web UI`|
|---|---|---|
|Open PR|`Create Pull Request` (`base/` <- `compare/`).|`Pull requests > New pull request` (`base` <- `compare`).|
|Inspect Diffs|Expand PR > `Files` and click any changed file.|Open `Files changed` on the Pull Request page.|
|Inline Comments|Hover beside a diff line number and click `+`.|Hover beside a diff line number and click `+`.|
|Submit Verdict|Pick `Comment`, `Approve`, or `Request Changes`.|Click `Review changes`, pick verdict, and submit.|
|Fix Conflicts|Merge `main/` into feature branch locally and sync.|Use `Resolve conflicts` web editor (or fix locally).|
|Merge & Clean|`Merge Pull Request` > confirm > `Delete Branch`.|`Merge pull request` > confirm > `Delete branch`.|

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
* **Contributing via GitHub** - [Contributing to a Project][progit-github-url].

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
* **GitHub Flow** - [GitHub flow][github-flow-url].
* **Pull Requests & Reviews** - [Pull requests][github-prs-url].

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
[progit-github-url]: https://git-scm.com/book/en/v2/GitHub-Contributing-to-a-Project
[github-flow-url]: https://docs.github.com/en/get-started/using-github/github-flow
[github-prs-url]: https://docs.github.com/en/pull-requests
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-2]: ../days/2-manage-integrate.md
[day-2-prep]: ../days/2-manage-integrate.md#-preparation
[day-2-pull]: ../days/2-manage-integrate.md#-pull-day-2-materials
[day-2-starter]: ../days/2-manage-integrate.md#-bring-in-day-2-starter-files
[day-2-baseline]: ../days/2-manage-integrate.md#-record-the-day-2-baseline