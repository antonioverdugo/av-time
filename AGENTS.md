# AGENTS.md

Java 21 Swing desktop app "Av-Time" (speaker countdown/timer). All UI text is Spanish. Git repo, licensed GPLv3 (`LICENSE`).

## Build & run (Maven)

This is now a Maven project (`pom.xml`). Java 21 (temurin) is provisioned via `mise.toml`.

From the repo root:

```bash
mvn clean package                          # build (shaded, runnable JAR)
java -jar target/avTime2-1.0.0.jar         # run
mvn exec:java -Dexec.mainClass=app.App     # run without packaging (dev)
```

- Dependency: `org.xerial:sqlite-jdbc:3.53.2.0` (declared in `pom.xml`; no local `lib/` JAR required).
- `maven-shade-plugin` produces a **fat JAR** with `Main-Class: app.App` and sqlite-jdbc bundled, so `java -jar` works with no classpath juggling. The unshaded thin JAR is kept as `target/original-avTime2-1.0.0.jar`.
- Four OS/arch profiles auto-activate by `os`/`arch`: `linux-x86_64`, `windows-x86_64`, `mac-aarch64`, `mac-x86_64`. Each shades in only its own sqlite native libs and strips the rest; if the platform is unrecognized you get a thin JAR with no `Main-Class`.
- Resources live under `src/main/resources/` (e.g. `src/main/resources/images/icon.png`) and are copied verbatim to `target/classes/` by Maven. Code loads via `AppIcon.class.getResource("/images/icon.png")`.

### Packaging a Linux .deb

```bash
bash packaging/linux.sh
# or override the maintainer email:
DEB_MAINTAINER_EMAIL="correo@dominio" bash packaging/linux.sh
```

- `packaging/linux.sh` builds the fat JAR (`mvn clean package -DskipTests`) and runs `jpackage --type deb` into `target/installer/` (~33 MB, bundles a jlinked runtime).
- The app version is read from `pom.xml`; the JAR name is derived from it.
- The icon is used as-is from `src/main/resources/images/icon.png` (no ImageMagick step). Replace that file with a 256x256+ PNG for a sharp menu icon; the current 70x70 one still packages fine but looks blurry.
- Requires `jpackage` (JDK 21), Maven, `dpkg-deb`, and `unzip`. With `mise`, run it as `mise exec -- bash packaging/linux.sh` if `jpackage` is not on PATH.
- JVM flags are baked into the launcher via `--java-options` (`JAVA_OPTIONS` array in the script): `-Xms16m -Xmx192m -XX:+UseSerialGC -Xss512k -XX:MaxMetaspaceSize=64m -XX:+ExitOnOutOfMemoryError`. Measured effect: ~123 MB → ~100 MB RSS and 32 → 20 threads. Keep `-Xms` low (that is what lowers RSS) and `-Xmx` at 192m or more for 4K screens (a fullscreen back buffer is ~33 MB).
- `DEB_MAINTAINER_EMAIL` defaults to the placeholder `antonio@example.com` and the script warns when it does. jpackage builds the `Maintainer` field as `--vendor` + this email, so pass the address only.
- Windows/macOS packaging scripts are not written yet (`packaging/` is the place for them).

## Architecture

- Entry: `app.App.main` builds the UI inside `SwingUtilities.invokeLater` → `app.Relations.init()` does **manual setter injection** of every view, DAO, and helper into `CountdownController` (the coordinator). New components must be wired in `Relations` or they won't exist at runtime.
- Layering: `views.*` → `CountdownController` → `CountdownDao` → `ConnectionSqlite`. Views never touch the DAO (verified: no `dao` imports in `views/`).
- `CountdownController.updateCountdown()` is implemented (delegates to `countdownDao.updateCountdown()`).

## SQLite gotchas

- The DB is **not** in the working directory anymore. `ConnectionSqlite.resolveDbPath()` picks a per-OS user data dir and creates it with `Files.createDirectories(...)`:
  - Linux: `$XDG_DATA_HOME/avtime/avtime.db`, else `~/.local/share/avtime/avtime.db`
  - macOS: `~/Library/Application Support/AvTime/avtime.db`
  - Windows: `%LOCALAPPDATA%\AvTime\avtime.db`, else `%USERPROFILE%\AppData\Local\AvTime\avtime.db`
- Any `avtime.db` in the repo root is a leftover from the old CWD-relative behavior; it is gitignored and unused by the current code.
- The schema is auto-created on startup (`CREATE TABLE IF NOT EXISTS countdowns ...`) in `ConnectionSqlite.createTablesIfNotExists()`.
- To inspect the live data: `sqlite3 ~/.local/share/avtime/avtime.db 'select * from countdowns;'` (Linux).

## Conventions

- Icons load from classpath: `/images/icon.png`.
- Don't run the app in a headless environment — it opens fullscreen Swing windows (`WindowTimer` goes fullscreen via `setFullScreenWindow`).
- The countdown `Timer` runs at 100 ms on purpose. Do not raise it to save CPU: with a longer period the second change lands anywhere inside the period, so the display looks like it skips/jumps (750/1000/1250 ms between visible changes).
- `mise.toml` pins `temurin-21`, but `.zed/settings.json` points `jdtls` at a temurin-25 install path. Compilation targets 21 (`maven.compiler.release`), so either JDK works; if the editor path goes stale, fix `.zed/settings.json`.
- If jdtls shows phantom errors after a build (`Relations cannot be resolved`, etc.), just restart the language server. `mvn clean` deletes `target/classes`, which is also jdtls's output folder, and its incremental index can end up out of sync. Verified: a fresh jdtls workspace reports 0 diagnostics on this project.
- `.gitignore` covers `/target/`, `/avtime.db`, and common IDE folders. Packaging lives in `packaging/` (tracked).
