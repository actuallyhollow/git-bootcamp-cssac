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