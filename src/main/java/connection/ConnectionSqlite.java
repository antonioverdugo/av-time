package connection;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Locale;

public class ConnectionSqlite {

    private static Connection connection;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            Path dbPath = resolveDbPath();
            Files.createDirectories(dbPath.getParent());
            connection = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
            createTablesIfNotExists();
        } catch (ClassNotFoundException | SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }

    private static void createTablesIfNotExists() {
        try (
            var stm = connection.prepareStatement(
                "CREATE TABLE IF NOT EXISTS countdowns (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "speaker TEXT NOT NULL," +
                    "minutes INTEGER NOT NULL," +
                    "seconds INTEGER NOT NULL);"
            )
        ) {
            stm.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static Path resolveDbPath() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        Path base;
        if (os.contains("win")) {
            String local = System.getenv("LOCALAPPDATA");
            base =
                local != null && !local.isBlank()
                    ? Path.of(local, "AvTime")
                    : Path.of(
                          System.getProperty("user.home"),
                          "AppData",
                          "Local",
                          "AvTime"
                      );
        } else if (os.contains("mac")) {
            base = Path.of(
                System.getProperty("user.home"),
                "Library",
                "Application Support",
                "AvTime"
            );
        } else {
            String xdg = System.getenv("XDG_DATA_HOME");
            base =
                xdg != null && !xdg.isBlank()
                    ? Path.of(xdg, "avtime")
                    : Path.of(
                          System.getProperty("user.home"),
                          ".local",
                          "share",
                          "avtime"
                      );
        }
        return base.resolve("avtime.db");
    }
}
