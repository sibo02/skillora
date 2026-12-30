package com.freelance;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    public static Connection connect() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found", e);
        }
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/skillora",
            "root",
            System.getenv("SKILLORA_DB_PASSWORD"));
    }
}
