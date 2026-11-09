## Inventory Tracker ##
A lightweight, Java-based console application centered around inventory management. The project serves as a starter template for learning Git and GitHub, while focusing on incremental development and practical version control.

### 🎯 Goals ###
1. **Adopt Git's Mental Model** - Understand Git's file lifecycle, recognize commits as snapshots, and interpret diffs.
2. **Practice Version Control** - Record changes in atomic commits, write useful messages, and maintain clear history.
3. **Explore Collaboration** - Manage feature branches, merge changes, resolve conflicts, and use GitHub pull requests.

### 🚀 Running ###
**Prerequisites and Setup**
1. **Java Support** - Install [Java Development Kit 17][jdk-url] or higher and verify by running `java -version`.
2. **Code Editor** - Install [Visual Studio Code][vscode-url] IDE with the [Extension Pack for Java][pack-url].

**Running in Visual Studio Code**
1. **Open Project** - Open `Visual Studio Code`, click `File > Open Folder...` and select the root folder.
2. **Launch App** - Navigate to [src/main/java/.../Main.java][main-java] and click `Run` above the `main()` method.
3. **Reading Javadocs** - To collapse, press `Ctrl/Cmd + K, Ctrl/Cmd + /` and view them by hovering over method names.

### 🏛️ Structure ###
**Source Code**
* **Main Sources** - Contains application classes in `src/main/java/...`, organized into packages.
* **Test Sources** - Contains test classes in `src/test/java/...` to verify application behavior.
* **Model Layer** - Represents the application's data in `src/.../model/` and manages business logic.
* **View Layer** - Manages user interaction in `src/.../view/` by receiving input and presenting output.
* **Controller Layer** - Uses `src/.../controller/` to coordinate execution flow between Model and View.

**Project Configuration**
* **Java Settings** - Uses `.vscode/settings.json` to define Java source paths and compilation output.
* **Git Ignore** - Uses `.gitignore` to exclude generated build, editor, or system files and logs.
* **Git Attributes** - Uses `.gitattributes` to define consistent Git file handling and line endings.
* **Project README** - Documents the project in `README.md`, including its setup steps and structure.
* **Viewing Markdown** - Open `README.md` and press `Ctrl/Cmd + Shift + V` to view rendered Markdown.

### 📖 Credits
* **Template** - Designed and developed by [Omar Idris][author-url].
* **Bootcamp** - Organized by the [Computer Science Student Advisory Council (CSSAC)][cssac-url].
<!-- ToDo: Uncomment the entry below and replace [Your Name] with your name. -->
<!-- * **Development** - Extended and maintained by [Your Name][developer-url]. -->

<!-- URL References -->
[jdk-url]: https://adoptium.net/temurin/releases/?version=17&package=jdk
[vscode-url]: https://code.visualstudio.com/download
[pack-url]: https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack
[author-url]: https://github.com/actuallyhollow
[cssac-url]: https://linktr.ee/CCIS_SAC_CS
<!-- ToDo: Uncomment the reference below and replace [https://github.com/your-username] with your GitHub URL. -->
<!-- [developer-url]: [https://github.com/your-username] -->
<!-- File References -->
[main-java]: ./src/main/java/org/cssac/inventory/Main.java
[test-java]: ./src/test/java/org/cssac/inventory/Test.java