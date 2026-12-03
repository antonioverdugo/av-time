# AGENTS.md

Java 21 Swing desktop app "Av-Time" (speaker countdown/timer). All UI text is Spanish. Not a git repo.

## Build & run (Maven)

This is now a Maven project (`pom.xml`). Java 21 (temurin) is provisioned via `mise.toml`.

From the repo root:

```bash
mvn clean package
mvn exec:java -Dexec.mainClass=app.App
```

- Dependency: `org.xerial:sqlite-jdbc:3.53.2.0` (declared in `pom.xml`; no local `lib/` JAR required).
- Resources live under `src/main/resources/` (e.g. `src/main/resources/resources/icon.png`) and are copied to `target/classes/resources/icon.png` by Maven. Code loads via `AppIcon.class.getResource("/resources/icon.png")`.
- `target/Untitled.jar` is a stale Eclipse export from before Maven migration; ignore it.

### Quick run without Maven exec plugin quirks

```bash
mvn -q -DskipTests package
java -cp "target/avTime2-1.0.0.jar:$(mvn -q -Dexec.executable=echo -Dexec.args='%classpath' -Dexec.classpathScope=runtime org.codehaus.mojo:exec-maven-plugin:3.5.0:exec 2>/dev/null || true)" app.App
```

Or more simply, run with the dependency on the classpath via Maven:

```bash
mvn -q -DskipTests dependency:build-classpath -Dmdep.outputFile=/tmp/avtime.cp
java -cp "target/avTime2-1.0.0.jar:$(cat /tmp/avtime.cp)" app.App
```

(In Windows PowerShell use `;` as the classpath separator.)

## Architecture

- Entry: `app.App.main` → `app.Relations.init()` does **manual setter injection** of every view, DAO, and helper into `CountdownController` (the coordinator). New components must be wired in `Relations` or they won't exist at runtime.
- Layering: `views.*` → `CountdownController` → `CountdownDao` → `ConnectionSqlite`. Views never touch the DAO (verified: no `dao` imports in `views/`).
- `CountdownController.updateCountdown()` is implemented (delegates to `countdownDao.updateCountdown()`).

## SQLite gotchas

- DB path is relative (`jdbc:sqlite:avtime.db`, `ConnectionSqlite.java`), resolved against the **working directory** — the app uses whatever `avtime.db` is in CWD. Run from the repo root.
- The schema is auto-created on startup (`CREATE TABLE IF NOT EXISTS countdowns ...`) in `ConnectionSqlite.createTablesIfNotExists()`.
- Be careful with stray empty `avtime.db` files in unexpected folders; prefer the canonical DB in the repo root.

## Conventions

- Icons load from classpath: `/resources/icon.png`.
- Don't run the app in a headless environment — it opens fullscreen Swing windows (`WindowTimer` goes fullscreen via `setFullScreenWindow`).
