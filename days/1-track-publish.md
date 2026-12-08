<!-- Computer Science Student Advisory Council Banner -->
![cssac banner][cssac-banner]

# Day 1: Track & Publish #

## 👋 Introduction ##
**The Scenario** - Imagine developing a project for weeks, making changes, trying new ideas, and working with others.

**Three Questions Arise:**
1. **Traceability** - How can we track what changed, when, and why?
2. **Experimentation** - Can we try new ideas and recover earlier versions if needed?
3. **Collaboration** - How can multiple developers work on the same project?

### 📌 The Answer: Version Control ###
**Version Control** - A systematic way to track changes, explore new ideas, recover work, and collaborate effectively.

**Without vs. With Version Control:**
| Aspect | Without Version Control | With Version Control |
| ----- | ----- | ----- |
| **Approach** | Keep multiple copies of the project manually. | Keep one working copy with recorded versions. |
| **Example** | `inventory/`, `inventory-v2/`, `inventory-final/` | `inventory/` with versions recorded in Git. |
| **History** | Hard to know which copy contains which changes. | Compare changes, pick a version, and switch to it. |

### 📌 Understanding Git ###
**Git** - A free, open-source, distributed VCS created by **Linus Torvalds (2005)** to manage Linux kernel development.

**Key Characteristics:**
1. **Repositories** - Keep project files and version history together in a Git-managed directory.
2. **Commits** - Record documented snapshots of the changes made, preserving key development milestones.
3. **History** - Review past commits, see project development, and compare changes between versions.
4. **Distributed** - Keeps repository history locally, allowing for commits without an internet connection.

**⭐️ Key Takeaway** - Git treats every project as a local repository, recording every version in the commit history.

### 📌 Understanding GitHub ###
**GitHub** - A cloud-based platform that hosts Git repositories and provides tools for sharing code and collaboration.

**Key Characteristics:**
1. **Remote Repositories** - Host Git repositories online so others can access their code and history.
2. **Pull Requests** - Propose changes, request reviews, and discuss code improvements before merging them.
3. **Issues** - Report bugs, suggest features, organize tasks, and discuss work that needs to be completed.
4. **Collaboration Tools** - Manage team access, coordinate contributions, and discuss work in shared spaces.

**Git vs. GitHub:**
| Aspect | Git | GitHub |
| ----- | ----- | ----- |
| **Type** | A distributed version control system. | An online development and collaboration platform. |
| **Environment** | Runs locally on your computer. | Provides online repository hosting and tools. |
| **Primary Role** | Records and manages project history. | Helps developers share code and collaborate. |
| **Relationship** | Works independently of GitHub. | Uses Git as its underlying version control system. |

**⭐️ Key Takeaway** - Git and GitHub are **NOT** the same. Git works locally; GitHub enables online collaboration.

### 📌 Our Learning Approach ###
**Project-Based Learning:**
1. **Java Inventory Tracker** - Build a simple Java application over three days while learning Git and GitHub.
2. **Hands-On Practice** - Implement features, fix bugs, and refactor code while recording meaningful changes with Git.
3. **Our Goal** - Understand not just how to use Git commands, but why version control matters in software development.

## 🚀 Preparation ##
**Readiness Check:**
* `git --version` - Displays the installed Git version.
* `java -version` - Displays the Java runtime version (17 or newer).
* `javac -version` - Displays the Java compiler version (17 or newer).

**✏️ Learner's Note** - Finish the [bootcamp setup][bootcamp-readme] first, then verify these commands in a terminal.

### 📌 Clone the Bootcamp Repository ###
**What is Cloning?** - Creating a local copy of an existing Git repository, including all its files and history.

**Guided Setup:**
1. **Choose a Save Location** - Open a new terminal and navigate to where you want the materials (e.g., `cd Desktop`).
2. **Clone from GitHub** - Run `git clone https://github.com/actuallyhollow/git-bootcamp-cssac.git` to start cloning.
3. **Open the Cloned Folder** - In `Visual Studio Code`, select `File > Open Folder...` and open `git-bootcamp-cssac`.
4. **Verify the Repository** - Run `git status` in the cloned folder to confirm Git recognizes the repository.

**The Two-Repository Layout on `Desktop`:**
* `git-bootcamp-cssac` - The official read-only repository to reference and copy `project/` files from.
* `inventory-tracker-java` - Your personal local repository to paste `project/` files into and complete exercises.

**✏️ Learner's Note** - Commands will be explained later; treat this clone as read-only and do **NOT** modify it.

## 🧠 Git Fundamentals ##
**The Big Picture** - Git does not record every edit automatically; instead, you choose what to include in each commit.

### 📌 Inside a Git Repository ###
**Key Components:**
* **Working Tree (Project Files)** - The source code, documents, and other files that you open, create, or modify.
* **Git Directory (`.git/`)** - A hidden directory where Git stores commit history and internal configuration.
* **Commit History** - The sequence of saved snapshots inside `.git/` that records how the project evolved.

**⭐️ Key Takeaway** - Adding a `.git/` directory turns an ordinary directory into a Git-tracked repository.

### 📌 Git's Three Areas ###
**Three Workspace Areas:**
| Area | Location | Primary Role |
| ------ | ------ | ------ |
| **Working Directory (Working Tree)** | The project folder | Edit, create, and delete files for current work. |
| **Staging Area (Index)** | Inside `.git/index` | Select and prepare specific changes for the next commit. |
| **Local Repository** | Inside `.git/` | Save committed snapshots permanently as project history. |

**Saving vs. Committing** - Saving updates the Working Directory; committing updates the Local Repository.
**Why a Staging Area?** - It lets you split work into clean, focused commits instead of bundling every edit.

**The Working File Flow Between Areas:**
* `[Working Directory] --select changes--> [Staging Area] --save commit--> [Local Repository]`

### 📌 Understanding File States ###
**Two Categories:**
1. **Untracked** - A new file Git has not included in a commit or staged yet.
2. **Tracked** - A file Git already knows about because it was staged or committed.

**Lifecycle of a Tracked File:**
1. **Unmodified** - The working file matches the version stored in the last commit.
2. **Modified** - Changes in the working file have not yet been staged.
3. **Staged** - A specific version of the file is selected for the next commit.

**The File State Cycle:**
* `[Unmodified] --edit file--> [Modified] --select changes--> [Staged] --record commit--> [Unmodified]`

**✏️ Learner's Note** - A file can hold both staged changes and newer unstaged edits at the same time.

### 📌 Ignoring Files ###
**Ignored Files (`.gitignore`)** - A configuration file listing patterns of files Git should intentionally skip.

**Why Ignore Files?** - Excluding compiled outputs and editor files keeps history focused on real source code.

**Examples of Frequently Ignored Files:**
* `*.class` - Compiled Java bytecode files.
* `/bin/*` - Java build output directory.
* `/.vscode/*` - Local Visual Studio Code workspace settings.

### 📌 The Basic Git Workflow ###
**The Core Cycle:**
1. **Edit** - Create, update, or delete files in the working directory.
2. **Review** - Inspect what changed and decide which edits belong together.
3. **Stage** - Select the specific changes to include in the next commit.
4. **Commit** - Record the staged snapshot permanently with a descriptive message.

**The Git Workflow Loop:**
* `[Edit] --> [Review] --> [Stage] --> [Commit] --> [Repeat]`

**⭐️ Key Takeaway** - You stay in control of history: a commit records only what was staged, not every edit on disk.

## 📦 Your First Repository ##
**From Theory to Practice** - Time to apply Git's workflow by creating your personal repository and committing changes.

### 📌 Initialize Your Repository ###
**What is `git init`?** - Initializing a brand-new Git repository inside a local directory rather than cloning one.

**Cloning vs. Initializing:**
* `git clone <url>` - Copies an existing remote repository (creates `.git/` with history).
* `git init` - Creates a brand-new empty repository (creates `.git/` with no history).

**Git `init` in Action:**
* `[inventory-tracker-java/...] --git init--> [inventory-tracker-java/.git/]`

**Guided Steps:**
1. **Create a Project Directory** - Create a new empty directory named `inventory-tracker-java` on your `Desktop`.
2. **Open the Project** - In `Visual Studio Code`, select `File > Open Folder...` and open `inventory-tracker-java`.
3. **Initialize Repository** - Run `git init` in `inventory-tracker-java` to create the hidden `.git/` directory.

**✏️ Learner's Note** - You can also open `Source Control` in `Visual Studio Code` and click `Initialize Repository`.

### 📌 Bring In the Starter Files ###
**Starter Setup** - Every repository needs configuration first; copy the pre-configured Java template to start.

**Guided Steps:**
1. **Open the Starter** - In a new `Visual Studio Code`, select `File > Open Folder...` and open `git-bootcamp-cssac`.
2. **Copy All Contents** - Select and copy every file and folder inside `project/` into `inventory-tracker-java`.
3. **Verify Hidden Files** - Confirm that `.gitignore`, `.gitattributes`, and `.vscode/` were copied over too.

**✏️ Learner's Note** - Copy rather than move the files so `git-bootcamp-cssac` remains intact as your reference.

### 📌 Track and Stage Changes ###
**Preparing Your Snapshot** - Before committing, check which files changed and select what enters the Staging Area.

**Essential Commands:**
* `git status` - Lists untracked, modified, and staged files in your repository.
* `git add <file>` - Stages changes in a single specific file for the next commit.
* `git add .` - Stages all new and modified files across the current directory.

**Git `add <file>` in Action:**
* `[Working Directory: file] | [Staging Area: ...] --git add--> [Working Directory: file] | [Staging Area: file]`

**Guided Steps:**
1. **Check Untracked Files** - Run `git status` to see the copied starter files listed under `Untracked files`.
2. **Stage Starter Files** - Run `git add .` to move all copied files from the Working Directory into the Staging Area.
3. **Confirm Staged State** - Run `git status` again to see them move under `Changes to be committed`.

**✏️ Learner's Note** - Run `git status --ignored` anytime to verify that `.gitignore` is skipping excluded files.

### 📌 Create Your First Commit ###
**Recording a Snapshot** - Once your files are staged, save them permanently as a milestone in the Local Repository.

**Essential Commands:**
* `git commit` - Saves staged changes and opens your configured text editor to write a commit message.
* `git commit -m "<message>"` - Saves staged changes immediately using an inline summary message (`-m` means message).

**Git `commit -m "..."` in Action:**
* `[Staging Area: file] | [Local Repository: ...] --git commit--> [Staging Area: file] | [Local Repository: file]`

**Guided Steps:**
1. **Record the Initial Commit** - Run `git commit -m "chore(repo): initialize inventory tracker project"` to save.
2. **Verify Clean Workspace** - Run `git status` to confirm Git reports `nothing to commit, working tree clean`.
3. **Safety Check** - If Git created `master` instead of `main`, run `git branch -M main` to rename it.

**Command Progression** - `git init` --> `git status` --> `git add <file>` --> `git commit -m "<message>"`

**✏️ Learner's Note** - Single dashes (`-m`) mark short flags, while double dashes (`--ignored`) mark full-word flags.

## 💪 Guided Exercises ##
**Real-World Habits** - Develop the Inventory Tracker step by step while practicing clean, meaningful commit history.

### 📌 Writing Meaningful Commits ###
**Atomic Commits** - Record one **self-contained** unit of work per commit so history stays clean and maintainable.

**Conventional Commits (`type(scope): <title>`):**
* **Type** - Categorizes the intent of the change (e.g., `feat`, `fix`, `docs`, `refactor`, `test`, or `chore`).
* **Scope** - Names the affected module or area in parentheses (e.g., `model`, `readme`, or `repo`).
* **Title** - Summarizes what the commit does in the **imperative mood** (e.g., `add Catalog search by ID operation`).

**Common Commit Types:**
| Type | Purpose | Example |
| ----- | ----- | ----- |
| `feat` | Adds a new feature or capability. | `feat(model): implement basic Catalog operations` |
| `fix` | Resolves a bug or incorrect behavior. | `fix(model): correct Item's adjustQuantity() logic` |
| `docs` | Updates documentation or README files. | `docs(readme): add developer credits to README` |
| `refactor` | Restructures code without changing behavior. | `refactor(model): extract ID validation helper` |
| `test` | Adds or updates test cases. | `test(model): add Catalog empty-list test cases` |
| `chore` | Handles setup, configuration, or maintenance. | `chore(repo): initialize inventory tracker project` |

**The 50/72 Rule:**
* **50-Character Title** - Keep the `type(scope): title` line at or under 50 characters with no trailing period.
* **Blank Line** - Separate the title from the optional body with one empty line.
* **72-Character Body** - Wrap optional body lines at 72 characters using **imperative** bullets (`*` or `-`).

**Example of a Multi-Line Commit:**

`feat(model): add Catalog search by ID operation`

* `Implement case-insensitive Item lookup and reject null or blank IDs.`
* `Test valid, unknown, padded, blank, or null inputs in CatalogTest.`
* `Supplement the added method and test cases with detailed Javadocs.`

**⭐️ Key Takeaway** - Good commit messages explain **why** and **what** changed without making others dig through code.

### 📌 Inspecting Changes & Source Control ###
**GUI Workflow** - Review line `diffs` and commit changes using `Visual Studio Code` GUI before starting the exercises.

**Essential Command:**
* `git diff` - Shows unstaged line additions (`+`) and deletions (`-`) across tracked files in the terminal.

**Using Visual Studio Code's Source Control Panel:**
1. **Open Source Control** - Click the `Source Control` icon in `Visual Studio Code`, or press `Ctrl + Shift + G`.
2. **View Side-by-Side Diff** - Click any file under `Changes` to compare the previous version with your edits.
3. **Stage Specific Files** - Hover over a file and click `+` (`Stage Changes`) to move it to `Staged Changes`.
4. **Write Multi-Line Commits** - Enter `type(scope): title`, a blank line, and `*` bullets, then click `Commit`.

**✏️ Learner's Note** - Check `git.inputValidation` in `Settings` (`Ctrl/Cmd + ,`) to enable 50/72 length warnings.

### 📌 Inventory Tracker Exercises ###
**Exercise 1: Complete the `Catalog` Feature:**
1. **Implement Methods** - Complete `TODOs` of `record()`, `fetch()`, `erase()`, `countUnits()`, and `locateIndex()`.
2. **Verify Tests** - Open `Main.java` and click `Run` above `main()` to confirm `CatalogTest.execute()` passes.
3. **Inspect Diff** - Run `git diff` once in the terminal, then open `Source Control` to view it side by side.
4. **Stage & Commit** - Stage `Catalog.java` with `+`, enter a `feat(model): ...` commit message, and click `Commit`.

**Exercise 2: Fix the `Item` Quantity Adjustment Bug:**
1. **Expose Failure** - In `Main.java`, uncomment `ItemTest.execute()` and run `main()` to see the failed call stack.
2. **Resolve Bug** - In `Item.java`, update `adjustQuantity()` so it adds `amount` instead of subtracting it.
3. **Verify Tests** - Run `Main.java` to confirm `CatalogTest.execute()` and `ItemTest.execute()` both pass.
4. **Inspect Diff** - Open `Source Control` and click `Main.java` and `Item.java` to review both diffs.
5. **Stage & Commit** - Stage both files with `+`, enter a `fix(model): ...` commit message, and click `Commit`.

**Exercise 3: Refactor the `Catalog` ID Validation:**
1. **Extract Helper** - Move the null/blank ID check from `fetch()` and `erase()` into `validateId()` helper.
2. **Reuse Helper** - Call `validateId()` inside `fetch()` and `erase()` to replace the duplicated checks.
3. **Verify Tests** - Run `Main.java` to confirm `CatalogTest.execute()` and `ItemTest.execute()` both pass.
4. **Inspect Diff** - Open `Source Control` and click `Catalog.java` to confirm only the validation changed.
5. **Stage & Commit** - Stage `Catalog.java` with `+`, enter a `refactor(model): ...` message, and click `Commit`.

**Exercise 4: Document the Project Credits in `README`:**
1. **Update Credits** - Uncomment `Development` and `[developer-url]`, replacing placeholders with your information.
2. **Inspect the Diff** - Open `Source Control` and click `README.md` to verify only the credit lines changed.
3. **Stage & Commit** - Stage `README.md` with `+`, enter a `docs(readme): ...` commit message, and click `Commit`.

**✏️ Learner's Note** - Running `Main.main()` executes `Main.runTests()` first and stops on any `AssertionError`.

### 📌 Reviewing Your History ###
**Inspecting Project History** - Review your recorded commit timeline to verify each milestone is clear and atomic.

**Essential Commands:**
* `git log` - Displays the full commit history with commit hashes, authors, dates, and messages.
* `git log --oneline` - Condenses each commit onto a single line showing its short hash and title.

**Using Visual Studio Code's Source Control Panel:**
1. **View Commit History** - Navigate to `Graph` inside the `Source Control` panel in `Visual Studio Code`.
2. **Inspect a Snapshot** - Click any commit in the timeline to view its full commit message and modified files.
3. **Verify Five Milestones** - Confirm your history shows the initial starter commit plus the four exercise commits.

**⭐️ Key Takeaway** - A clean commit log reads like a changelog, showing how your project evolved step by step.

## ☁️ Publishing to GitHub ##
**From Local to Cloud** - Now that Git tracks all our work locally, it is time to upload the repository to GitHub.

### 📌 Understanding Remotes & Pushing ###
**Remote Repositories** - A copy of a Git repository hosted on GitHub (usually named `origin`) for backup and sharing.

**Essential Commands:**
* `git remote add origin <url>` - Links your local repository to a remote GitHub repository URL.
* `git push -u origin main` - Uploads local `main` commits to `origin` and remembers it as the default target.

**Git `push -u origin main` in Action:**
* `[Local Repository: file] | [Remote Repository: ...] --git push--> [Local Repository: file] | Remote Repository: file`

**When to Push vs. Keep Local:**
* **Iterate Locally First** - Keep commits local while actively editing, since revising mistakes is easier locally.
* **Push Tested Milestones** - Publish commits once changes are verified and ready to back up or share online.

**⭐️ Key Takeaway** - Local commits are safe drafts; pushing publishes your verified milestones to GitHub.

**Local-to-Remote Flow:**
* `[Working Directory] --git add--> [Staging Area] --git commit--> [Local Repository] --git push--> [Remote Repository]`

### 📌 Publish Your Repository ###
**Privacy Requirement** - Publish your project as a **Private** repository using **either** the CLI or GUI method.

**Option A: Publish via `Command Line` (CLI):**
1. **Create Empty Repository** - On GitHub, create an empty **Private** repository named `inventory-tracker-java`.
2. **Connect Remote** - Run `git remote add origin <url>` inside your local `inventory-tracker-java` directory.
3. **Push Main Branch** - Run `git push -u origin main` to upload all five local commits to GitHub.
4. **Authorization** - GitHub may open a browser sign-in prompt on your first push; follow it to authorize.

**Option B (Preferred): Publish via `Visual Studio Code` (GUI):**
1. **Open Source Control** - Open `Source Control` panel (`Ctrl + Shift + G`) and click the `Publish Branch` button.
2. **Select Private Visibility** - Click `Publish to GitHub private repository` at the top prompt to upload.

**✏️ Learner's Note** - Skip adding `README` or `.gitignore` on GitHub so the generated files do not cause conflicts.

### 📌 Explore Your Remote Repository ###
**Inspecting the Remote** - Open your GitHub repository in a browser to inspect its uploaded files and history.

**Inside the `Code` Tab:**
* **Project Files & Branch** - Confirm `src/`, `README.md`, `.gitignore`, and `.gitattributes` appear on `main`.
* **Commit History** - Click `5 commits` above the file list to verify all five local commits arrived intact.
* **Rendered `README.md`** - Scroll down to confirm your personalized `Development` credit links to your profile.
* **`<> Code` & `About`** - Use `<> Code` to copy the repository URL for cloning, and `About` to add a summary.

**Other Repository Tabs:**
* **`Issues`** - Tracks bug reports, feature ideas, task lists, and ongoing work that needs attention.
* **`Pull requests`** - Coordinates code reviews and merges proposed changes (covered on Day 3).
* **`Discussions`** - Hosts community Q&A, announcements, and open conversations (when enabled in `Settings`).
* **`Settings`** - Manages repository options, collaborator access, and `Private` or `Public` visibility.

**✏️ Learner's Note** - Avoid uploading files directly on GitHub, leading to *pulls and conflicts* (covered on Day 3).

### 📌 Verify on Your GitHub Profile ###
**Portfolio Milestone** - Visit your GitHub profile (`github.com/<your-username>`) to see your project and activity.

**Profile Checklist:**
1. **Open Profile Page** - Click your avatar in the top-right corner of GitHub and select `Profile`.
2. **Check Repositories** - Open `Repositories` to confirm `inventory-tracker-java` appears with a `Private` badge.
3. **Inspect Contribution Graph** - Check your activity calendar to verify today's green contribution square appears.

**✏️ Learner's Note** - If today's square is hidden, click `Contribution settings` and enable `Private contributions`.

## ✏️ Summary ##
**Foundational Takeaways:**
* **Version Control** - Tracks changes systematically, enabling safe experimentation, recovery, and collaboration.
* **Git vs. GitHub** - Git tracks project history locally inside `.git/`; GitHub hosts repositories online for sharing.
* **Core Terminology** - A `Repository` stores files and `.git/`; `Commits` save snapshots; `History` orders them.
* **Three Git Areas** - Edit in `Working Directory`, select changes in `Staging Area`, and save in `Local Repository`.
* **File Lifecycle** - Files move from `Untracked` or `Modified` to `Staged`, then return to `Unmodified` on commit.
* **Ignored Files (`.gitignore`)** - Excludes compiled files (e.g., `/bin/*`, `*.class`) and editor files from history.
* **Basic Git Workflow** - Follow the repeatable local loop: `Edit --> Review --> Stage --> Commit --> Repeat`.
* **Atomic Conventional Commits** - Record one self-contained unit of work per commit using `type(scope): <title>`.
* **Local vs. Remote** - Iterate and verify locally first; push tested milestones to `origin` on GitHub.

**Git CLI Commands vs. `Visual Studio Code` GUI Commands:**
| Git CLI Command | `Visual Studio Code` GUI Command | Purpose |
| ----- | ----- | ----- |
| `git clone <url>` | `Source Control > Clone Repository` | Copies an existing remote repository onto your machine. |
| `git init` | `Source Control > Initialize Repository` | Initializes a brand-new local repository with `.git/`. |
| `git status` | `Source Control > Changes/Staged Changes` | Lists untracked, modified, and staged files. |
| `git add <file>` | Hover file under `Changes`, click `+` | Stages specific file changes for the next commit. |
| `git commit -m "..."` | Enter message in input box, click `Commit` | Saves staged changes as a permanent snapshot. |
| `git diff` | Click any modified file under `Changes` | Displays unstaged line-by-line additions and deletions. |
| `git log --oneline` | `Source Control > Graph` | Reviews recorded commit history in a compact timeline. |
| `git remote add origin <url>` | Handled by `Publish Branch` | Links your local repository to a GitHub remote URL. |
| `git push -u origin main` | `Source Control > Publish Branch` | Uploads local `main` commits to your GitHub remote. |

## 📖 Credits ##
**Attribution & Licensing:**
* **Author** - Prepared and delivered by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
* **CC BY-SA 4.0** - For learning materials, please check [LICENSE][content-license] file for details.
* **MIT-0 No Attribution** - For Java code, please check [LICENSE-CODE][code-license] file for details.
* **References** - Developed using [Pro Git][progit-url] and the [official Git documentation][gitdocs-url].

### 📌 Supplementary Reading ###
**Pro Git:**
* **Version Control** - [About Version Control][version-control-url].
* **Git Origins** - [A Short History of Git][git-history-url].
* **Git Overview** - [What is Git?][what-is-git-url].
* **Creating Repositories** - [Getting a Git Repository][getting-repo-url].
* **Recording Changes** - [Recording Changes to the Repository][recording-changes-url].
* **Commit Guidelines** - [Contributing to a Project][contributing-project-url].
* **Viewing History** - [Viewing the Commit History][viewing-history-url].
* **VS Code Integration** - [Git in Visual Studio Code][git-vscode-url].
* **Remote Repositories** - [Working with Remotes][working-remotes-url].

**Git Docs:**
* **Core Terminology** - [Git Glossary][git-glossary-url].
* **Ignoring Files** - [gitignore][git-gitignore-url].
* **Initializing Repositories** - [git-init][git-init-url].
* **Checking Status** - [git-status][git-status-url].
* **Staging Changes** - [git-add][git-add-url].
* **Recording Snapshots** - [git-commit][git-commit-url].
* **Comparing Changes** - [git-diff][git-diff-url].
* **Inspecting History** - [git-log][git-log-url].
* **Managing Remotes** - [git-remote][git-remote-url].
* **Publishing Commits** - [git-push][git-push-url].

**GitHub Docs:**
* **Platform Overview** - [What Is GitHub?][about-github-url].
* **Creating Repositories** - [Creating a new repository][new-repo-url].
* **Repository Visibility** - [About repositories][about-repos-url].
* **Profile & Contributions** - [Account and profile documentation][profile-docs-url].

**Commit Standards & Guides:**
* **Conventional Commits** - [Conventional Commits 1.0.0][conventional-commits-url].
* **50/72 & Message Style** - [How to Write a Git Commit Message][commit-style-url].

<!-- Web References -->
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
[version-control-url]: https://git-scm.com/book/en/v2/Getting-Started-About-Version-Control
[git-history-url]: https://git-scm.com/book/en/v2/Getting-Started-A-Short-History-of-Git
[about-github-url]: https://docs.github.com/en/get-started/start-your-journey/what-is-github
[what-is-git-url]: https://git-scm.com/book/en/v2/Getting-Started-What-is-Git%3F
[getting-repo-url]: https://git-scm.com/book/en/v2/Git-Basics-Getting-a-Git-Repository
[recording-changes-url]: https://git-scm.com/book/en/v2/Git-Basics-Recording-Changes-to-the-Repository
[git-glossary-url]: https://git-scm.com/docs/gitglossary
[git-gitignore-url]: https://git-scm.com/docs/gitignore
[git-init-url]: https://git-scm.com/docs/git-init
[git-status-url]: https://git-scm.com/docs/git-status
[git-add-url]: https://git-scm.com/docs/git-add
[git-commit-url]: https://git-scm.com/docs/git-commit
[contributing-project-url]: https://git-scm.com/book/en/v2/Distributed-Git-Contributing-to-a-Project
[conventional-commits-url]: https://www.conventionalcommits.org/en/v1.0.0/
[commit-style-url]: https://cbea.ms/git-commit/
[viewing-history-url]: https://git-scm.com/book/en/v2/Git-Basics-Viewing-the-Commit-History
[git-vscode-url]: https://git-scm.com/book/en/v2/Appendix-A:-Git-in-Other-Environments-Git-in-Visual-Studio-Code
[git-diff-url]: https://git-scm.com/docs/git-diff
[git-log-url]: https://git-scm.com/docs/git-log
[working-remotes-url]: https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes
[git-remote-url]: https://git-scm.com/docs/git-remote
[git-push-url]: https://git-scm.com/docs/git-push
[new-repo-url]: https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-new-repository
[about-repos-url]: https://docs.github.com/en/repositories/creating-and-managing-repositories/about-repositories
[profile-docs-url]: https://docs.github.com/en/account-and-profile
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[bootcamp-readme]: ../README.md
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE