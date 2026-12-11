
package de.timonexus.planora.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    public static Path defaultDatabasePath() {
        return Path.of(
            System.getProperty("user.home"),
            ".planora",
            "planora.db"
        );
    }

    public static Connection getConnection() throws SQLException {
        Path path = defaultDatabasePath().toAbsolutePath();

        try {
            Files.createDirectories(path.getParent());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        Connection connection = DriverManager.getConnection(
            "jdbc:sqlite:" + path
        );

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        } catch (SQLException e) {
            connection.close();
            throw e;
        }

        return connection;
    }
}
