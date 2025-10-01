# Dependable and Scalable Infrastructures | Group 3

This repository contains the materials, source code, and documentation for the **DSI Project (Group 3)**.  
The project is developed as part of the _Dependable and Scalable Infrastructures_ course at FH Campus Wien.

---

## 📂 Project Structure

```

.
├── alcatraz-doc/      # Generated documentation
├── alcatraz-lib.jar   # Provided library
├── alcatraz-local-*   # Demo application files
├── src/               # Source code
├── test/              # Unit tests
└── README.md

```

---

## ⚙️ Setup & Requirements

To ensure everyone in **Group 3** works with the same environment, we use **Java 21 (LTS)**.

### ✅ Prerequisites

- Install **Java 21** (OpenJDK or Oracle JDK).

  - [Download OpenJDK 21](https://jdk.java.net/21/)
  - Or install via package manager:
    - **macOS (Homebrew)**:
      ```bash
      brew install openjdk@21
      ```
    - **Ubuntu / Debian**:
      ```bash
      sudo apt update
      sudo apt install openjdk-21-jdk
      ```
    - **Windows (winget)**:
      ```powershell
      winget install Oracle.JDK.21
      ```

- Verify installation:
  ```bash
  java -version
  ```

Expected output (or similar):

```
openjdk version "21" 2023-09-19
```

### 📂 Project Initialization (TO BE UPDATED!!!)

1. Clone the repository:

   ```bash
   git clone <repo-url>
   cd dsi-project-group3
   ```

2. Compile the source code:

   ```bash
   javac -d out -cp alcatraz-lib.jar src/at/falb/**/*.java
   ```

3. Run the main program:

   ```bash
   java -cp out:alcatraz-lib.jar at.falb.fh.vtsys.Main
   ```

   _(On Windows, use `;` instead of `:` in the classpath.)_

4. Run the demo (optional):

   ```bash
   java -jar alcatraz-local-demo.jar
   ```

---

## 🧑‍🤝‍🧑 Collaboration & Best Practices

To ensure smooth collaboration within **Group 3**, please follow these guidelines:

### 🔀 Git Workflow

- **Main branch** (`main`) should always remain **stable** and compilable.
- Create feature branches for new tasks:

  ```bash
  git checkout -b feature/<short-description>
  ```

- Use pull requests (PRs) for merging changes. Another team member must review before merging.

### ✍️ Commit Messages

- Use **clear and descriptive** commit messages.
- Convention:

  - `feat: add <feature>`
  - `fix: correct <bug>`
  - `docs: update <documentation>`
  - `refactor: improve <code>`
  - `test: add/update <tests>`

- Example:

  ```bash
  feat: implement Prisoner class logic
  ```

### 📝 Code Style

- Follow **Java standard conventions**.
- Add **JavaDoc comments** to public methods and classes.
- Keep methods **short and modular**.

### ✅ Testing

- Place all test classes in the `test/` folder.
- Use `*Test.java` naming with JUnit.
- Ensure all tests pass before merging.

---

## 📖 Documentation

- API documentation is available in the `alcatraz-doc/` folder.
  Open `alcatraz-doc/index.html` in a browser to browse the generated Javadoc.

---

## ▶️ Running the Demo

### On Windows

Double-click `alcatraz-local-demo.bat`.

### On Linux / macOS

```bash
java -jar alcatraz-local-demo.jar
```

Requires **Java 21**.

---

## 🗂 Contribution Guidelines

1. Always work on a branch.
2. Pull the latest changes from `main` before starting:

   ```bash
   git pull origin main
   ```

3. Submit PRs with a short description of your changes.
4. Keep discussions and decisions documented.

---

## 👥 Group Members

- Podzuweit Gustavo
- Eminger Wolfgang
- Zhussup Nurzhanat
- Delen Lucio
- Svoboda Raffael Marc Pascal
- Adamian Edward

---

## 📅 Project Timeline

- **Week X**: Initial setup, repository creation
- **Week Y**: Implement basic features
- **Week Z**: Testing and refinement
- **Final Week**: Submission & presentation
