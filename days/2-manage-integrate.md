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

**Git Docs:**
* **Pulling Changes** - [git-pull][git-pull-url].

<!-- Web References -->
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
[working-remotes-url]: https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes
[git-pull-url]: https://git-scm.com/docs/git-pull
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE
[day-1]: ../days/1-track-publish.md
[day-1-clone]: ../days/1-track-publish.md#-clone-the-bootcamp-repository
[day-1-init]: ../days/1-track-publish.md#-initialize-your-repository
[day-1-stage]: ../days/1-track-publish.md#-track-and-stage-changes
[day-1-commit]: ../days/1-track-publish.md#-create-your-first-commit