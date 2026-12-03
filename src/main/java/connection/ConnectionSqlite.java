package connection;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSqlite {

	private static Connection connection;
	private static final String URL = "jdbc:sqlite:" + System.getProperty("user.dir") + File.separator + "avtime.db";

	static {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(URL);
            createTablesIfNotExists();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }


	public static Connection getConnection() {
		return connection;
	}

	private static void createTablesIfNotExists() {
        try (var stm = connection.prepareStatement(
                "CREATE TABLE IF NOT EXISTS countdowns ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "speaker TEXT NOT NULL,"
                + "minutes INTEGER NOT NULL,"
                + "seconds INTEGER NOT NULL);")) {
            stm.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
