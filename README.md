# AegisCare Emergency Medical Center

A JavaFX desktop app for hospital emergency patient management, built with
custom Data Structures (no `java.util` collections):

- **Emergency Queue** → hand-written array-based **Max-Heap** (`EmergencyPriorityQueue.java`) — highest severity treated first, ties broken by arrival time.
- **Regular Queue** → hand-written **Linked List Queue** (`LinkedQueue.java` + `QueueNode.java`) — strict FIFO.
- **Users & Treatment History** → hand-written dynamic array list (`CustomList.java`).

## Requirements

1. **JDK 21** — [download here](https://adoptium.net/) if you don't have it. Check with:
   ```
   java -version
   ```
2. **Maven** — [download here](https://maven.apache.org/download.cgi) if you don't have it. Check with:
   ```
   mvn -version
   ```
3. **VS Code** with these extensions installed (search in the Extensions panel, `Ctrl+Shift+X`):
   - **Extension Pack for Java** (Microsoft)
   - **JavaFX Support** or **Language Support for Java(TM) by Red Hat** (usually bundled in the pack above)

> You do **NOT** need to manually download the JavaFX SDK — Maven downloads the
> JavaFX libraries automatically the first time you build, since they're declared
> as dependencies in `pom.xml`.

## How to Run

### Option A — Run from VS Code (easiest)
1. Open the `aegiscare` folder in VS Code (`File → Open Folder`).
2. Wait a few seconds for the Java extension to detect the Maven project (you'll see a small loading spinner in the bottom-right).
3. Open a terminal in VS Code: `` Ctrl+` ``
4. Run:
   ```
   mvn clean javafx:run
   ```
5. The app window will open, starting on the **Login screen**.

### Option B — Run from any terminal
```bash
cd aegiscare
mvn clean javafx:run
```

## First-Time Login

A default staff account is pre-loaded so you can log in immediately:

- **Username:** `admin`
- **Password:** `admin123`

Or click **"Register here"** on the login screen to create your own account.

## App Walkthrough

| Screen | What it does |
|---|---|
| **Login / Register** | Staff authentication |
| **Dashboard** | Live stats (emergency waiting, regular waiting, treated count) + navigation |
| **Add Patient** | Register a new patient as Emergency (pick severity 1–5) or Regular |
| **Emergency Queue** | Shows patients sorted by severity (heap order). "Treat Next Patient" removes the most urgent one |
| **Regular Queue** | Shows patients in arrival order (FIFO). "Treat Next Patient" removes the longest-waiting one |
| **Treatment History** | Everyone treated so far, most recent first |

## Project Structure

```
aegiscare/
├── pom.xml
└── src/main/
    ├── java/com/aegiscare/
    │   ├── Main.java                     ← app entry point
    │   ├── model/
    │   │   ├── Patient.java
    │   │   └── User.java
    │   ├── datastructures/
    │   │   ├── EmergencyPriorityQueue.java   ← the Heap
    │   │   ├── LinkedQueue.java               ← the Linked-List Queue
    │   │   ├── QueueNode.java
    │   │   └── CustomList.java
    │   ├── service/
    │   │   └── HospitalService.java      ← business logic, shared across screens
    │   └── controller/
    │       └── (one controller per screen)
    └── resources/com/aegiscare/
        ├── fxml/   (one .fxml per screen)
        └── css/style.css   ← your color palette + hover animations
```

## Notes for Your Report

- **Note important**: important data (Users, Treatment History) intentionally avoids `ArrayList`/`LinkedList`/`PriorityQueue` from `java.util` — everything is built from scratch in `datastructures/` so you can explain every line in your viva/defense.
- The heap tie-break rule (`hasHigherPriority` in `EmergencyPriorityQueue.java`) is a good thing to highlight — it shows you thought about fairness, not just severity.
- `HospitalService` is a **Singleton**, which is worth mentioning under your OOP learning outcomes alongside encapsulation (private fields + getters) and MVC (Model = `model/`, View = `fxml/` + `css/`, Controller = `controller/`).

## Troubleshooting

- **"mvn: command not found"** → Maven isn't installed or not on your PATH. Reinstall and restart VS Code.
- **Nothing happens / blank window** → Make sure your screen resolution supports at least 900×600; the window has a minimum size set.
- **JavaFX runtime errors on first run** → This is almost always Maven still downloading dependencies. Wait for `mvn clean javafx:run` to finish downloading (only happens once) and try again.
