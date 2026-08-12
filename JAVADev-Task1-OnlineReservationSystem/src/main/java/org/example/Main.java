package org.example;

import javax.swing.SwingUtilities;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        initializeDatabase();

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    private static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS users (username TEXT PRIMARY KEY, password TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS trains (train_no TEXT PRIMARY KEY, train_name TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS reservations (" +
                    "pnr TEXT PRIMARY KEY, passenger_name TEXT, train_no TEXT, " +
                    "class_type TEXT, journey_date TEXT, source TEXT, destination TEXT)");

            stmt.execute("INSERT OR IGNORE INTO users (username, password) VALUES ('admin', 'admin123')");
            stmt.execute("INSERT OR IGNORE INTO trains (train_no, train_name) VALUES ('12345', 'Rajdhani Express')");
            stmt.execute("INSERT OR IGNORE INTO trains (train_no, train_name) VALUES ('12004', 'Shatabdi Express')");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}