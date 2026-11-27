<!-- Computer Science Student Advisory Council Banner -->
![cssac banner][cssac-banner]

## Git & GitHub Bootcamp ##
An introductory, hands-on bootcamp focused on practical version control and collaborative software development using Git and GitHub. Through guided demonstrations and incremental exercises, participants will develop professional Git workflows while building and maintaining a Java-based Inventory Tracker project.

### 🚧 Status ###
**Day 3 Release** - This release covers remote synchronization, GitHub pull requests, and resolving merge conflicts.

### 🎯 Goals ###
1. **Understand Version Control** - Learn how Git tracks changes, records project history, and manages file lifecycle.
2. **Develop Professional Habits** - Practice atomic conventional commits, inspect history, and safely undo changes.
3. **Integrate Changes** - Develop features on separate branches, merge changes, and resolve integration conflicts.
4. **Explore Collaboration** - Synchronize remote repositories, create pull requests, and review code contributions.
5. **Build a Project Portfolio** - Initialize, develop, and publish a Java Inventory Tracker with a clear Git history.

### 📚 Outline ###
|Day|Topic|Coverage|
|---|---|---|
|[Day 1][day-1]|*Track & Publish*|Repository initialization, ignoring, staging, committing, and pushing to GitHub.|
|[Day 2][day-2]|*Manage & Integrate*|Commit history, restoring changes, reverting commits, branching, and merging.|
|[Day 3][day-3]|*Collaborate & Resolve*|Remote synchronization, GitHub pull requests, and resolving merge conflicts.|

### 🚀 Preparation ###
*(Note: Participants **MUST** complete the following preparation steps before attending the bootcamp.)*

**Prerequisites and Setup**
1. **Version Control** - Install [Git][git-url] to manage local repositories and verify by running `git --version`.
2. **Code Editor** - Install [Visual Studio Code][vscode-url] IDE with the [GitHub Pull Requests][pack-url] extension.
3. **Java Support** - Refer to the [project README][project-readme] to install JDK 17 and required Java extensions.

**Git and GitHub Configuration**
1. **Git Name** - Run `git config --global user.name "Your Name"` to set the author name recorded on your Git commits.
2. **Git Email** - Run `git config --global user.email "user@site.com"` to set the author email on your Git commits.
3. **Linking GitHub** - Create a [GitHub][github-url] account, open `Visual Studio Code`, and sign in via `Accounts`.

### 🧠 Workflow ###
**Repository Roles**
* **Bootcamp Repository** - Clone this repository to access lessons, starter files, and newly released materials.
* **Personal Repository** - Initialize an independent repository to complete exercises and maintain your Git history.

**Learning Process**
* **Daily Preparation** - Follow each lesson's opening instructions to prepare for the day's activities.
* **Content Updates** - Use `git pull` in the official repository to retrieve newly released learning materials.
* **Project Progression** - Copy newly provided project files without overwriting previously modified files.
* **Exercise Solutions** - Compare your work with released reference solutions in `solutions/` after each exercise.

### 🏛️ Structure ###
**Bootcamp Materials**
* **Visual Assets** - Stores illustrations and screenshots in `assets/` to support the learning experience.
* **Learning Materials** - Organizes daily lessons in `days/` with theoretical concepts and hands-on exercises.
* **Starter Project** - Provides the Inventory Tracker in `project/` as an unfinished template for participants.
* **Exercise Solutions** - Stores reference implementations in `solutions/`, released after their exercises.

**Repository Configuration**
* **Git Ignore** - Uses `.gitignore` to exclude local notes and generated editor or system files.
* **Git Attributes** - Uses `.gitattributes` to define consistent Git file handling and line endings.
* **Bootcamp README** - Documents the bootcamp in `README.md`, including its syllabus and preparation.
* **Legal Licensing** - Defines terms in `LICENSE` for learning materials and `LICENSE-CODE` for Java source code.

### ✏️ Feedback
* **Report an Issue** - To report a mistake or suggest fixes, please open a ticket on the [Issues][issues-url] tracker.
* **Join the Discussion** - To ask questions or share critiques, please visit the [Discussions][discussions-url] board.
* **Show Your Support** - If you found the bootcamp helpful in improving your Git skills, consider leaving a ⭐️!

### 📖 Credits ###
* **Author** - Prepared and delivered by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
* **CC BY-SA 4.0** - For learning materials, please check [LICENSE][content-license] file for details.
* **MIT-0 No Attribution** - For Java code, please check [LICENSE-CODE][code-license] file for details.
* **References** - Developed using [Pro Git][progit-url] and the [official Git documentation][gitdocs-url].

<!-- Web References -->
[git-url]: https://git-scm.com/downloads
[github-url]: https://github.com/
[vscode-url]: https://code.visualstudio.com/download
[pack-url]: https://marketplace.visualstudio.com/items?itemName=GitHub.vscode-pull-request-github
[issues-url]: https://github.com/actuallyhollow/git-bootcamp-cssac/issues
[discussions-url]: https://github.com/actuallyhollow/git-bootcamp-cssac/discussions
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
[progit-url]: https://git-scm.com/book/en/v2
[gitdocs-url]: https://git-scm.com/docs
<!-- File References -->
[cssac-banner]: ./assets/0-cssac-banner.jpeg
[day-1]: ./days/1-track-publish.md
[day-2]: ./days/2-manage-integrate.md
[day-3]: ./days/3-collaborate-resolve.md
[project-readme]: ./project/README.md
[content-license]: ./LICENSE
[code-license]: ./LICENSE-CODE