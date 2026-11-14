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
|---|---|---|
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
|---|---|---|
| **Type** | A distributed version control system. | An online development and collaboration platform. |
| **Environment** | Runs locally on your computer. | Provides online repository hosting and tools. |
| **Primary Role** | Records and manages project history. | Helps developers share code and collaborate. |
| **Relationship** | Works independently of GitHub. | Uses Git as its underlying version control system. |

**⭐️ Key Takeaway** - Git and GitHub are **NOT** the same. Git works locally, while GitHub enables online collaboration.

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

**Area Transitions** - `[Working Directory] --select changes--> [Staging Area] --save commit--> [Local Repository]`

### 📌 Understanding File States ###
**Two Categories:**
1. **Untracked** - A new file Git has not included in a commit or staged yet.
2. **Tracked** - A file Git already knows about because it was staged or committed.

**Lifecycle of a Tracked File:**
1. **Unmodified** - The working file matches the version stored in the last commit.
2. **Modified** - Changes in the working file have not yet been staged.
3. **Staged** - A specific version of the file is selected for the next commit.

**State Cycle** - `[Unmodified] --edit file--> [Modified] --select changes--> [Staged] --record commit--> [Unmodified]`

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

**Workflow Loop** - `[Edit] --> [Review] --> [Stage] --> [Commit] --> [Repeat]`

**⭐️ Key Takeaway** - You stay in control of history: a commit records only what was staged, not every edit in directory.

## 📦 Your First Repository ##
**From Theory to Practice** - Time to apply Git's workflow by creating your personal repository and committing changes.

### 📌 Initialize Your Repository ###
**What is `git init`?** - Initializing a brand-new Git repository inside a local directory rather than cloning one.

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

**Guided Steps:**
1. **Record the Initial Commit** - Run `git commit -m "chore(repo): initialize inventory tracker project"` to save.
2. **Verify Clean Workspace** - Run `git status` to confirm Git reports `nothing to commit, working tree clean`.

**Command Progression** - `git init` --> `git status` --> `git add <file>` --> `git commit -m "<message>"`

**✏️ Learner's Note** - Single dashes (`-m`) mark short flags, while double dashes (`--ignored`) mark full-word flags.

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

**Git Docs:**
* **Core Terminology** - [Git Glossary][git-glossary-url].
* **Ignoring Files** - [gitignore][git-gitignore-url].
* **Initializing Repositories** - [git-init][git-init-url].
* **Checking Status** - [git-status][git-status-url].
* **Staging Changes** - [git-add][git-add-url].
* **Recording Snapshots** - [git-commit][git-commit-url].

**GitHub Docs:**
* **Platform Overview** - [What Is GitHub?][about-github-url].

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
<!-- File References -->
[cssac-banner]: ../assets/0-cssac-banner.jpeg
[bootcamp-readme]: ../README.md
[content-license]: ../LICENSE
[code-license]: ../LICENSE-CODE