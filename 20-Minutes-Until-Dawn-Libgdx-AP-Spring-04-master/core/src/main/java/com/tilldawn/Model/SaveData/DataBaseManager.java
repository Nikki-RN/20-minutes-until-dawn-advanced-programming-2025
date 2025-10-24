package com.tilldawn.Model.SaveData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseManager {
    private static final String URL = "jdbc:sqlite:user.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection()) {
            String sql =
                "CREATE TABLE IF NOT EXISTS users (" +
                    "username TEXT PRIMARY KEY, " +
                    "password TEXT NOT NULL, " +
                    "avatar TEXT, " +
                    "weapon TEXT, " +
                    "time TEXT, " +
                    "answerToSecurityQuestion TEXT, " +
                    "score INTEGER DEFAULT 0, " +
                    "killCount INTEGER DEFAULT 0, " +
                    "mostSurvivalTime REAL DEFAULT 0.0, " +
                    "hasUploadedAvatar INTEGER DEFAULT 0, " +
                    "uploadedAvatarPath TEXT" +
                    ");";
            conn.createStatement().execute(sql);
            System.out.println("DB path: " + new java.io.File("user.db").getAbsolutePath());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
