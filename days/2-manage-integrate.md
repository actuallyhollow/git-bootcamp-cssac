<!-- Computer Science Student Advisory Council Banner -->
![cssac banner][cssac-banner]

# Day 2: Manage & Integrate #

## 👋 Refresher ##
**Current Progress:**
* **Official Bootcamp Repository (`git-bootcamp-cssac`)** - Read-only reference for lessons, starters, and solutions.
* **Personal Project Repository (`inventory-tracker-java`)** - Your workspace with five atomic commits on `main/`.

**✏️ Learner's Note** - Missed [Day 1][day-1]? Copy the files from `solutions/track-publish/` into your repository.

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
[day-1]: ../days/1-track-publish.md