package com.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // PostgreSQL database URL
    private static final String URL =
            "jdbc:postgresql://localhost:5432/student_management";

    // PostgreSQL username
    private static final String USER = "postgres";

    // PostgreSQL password
    private static final String PASSWORD = "system123";

    // Method to establish database connection
    public static Connection getConnection() {

        try {

            Connection connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database connected successfully!");

            return connection;

        } catch (SQLException exception) {

            System.out.println("Database connection failed!");

            exception.printStackTrace();

            return null;
        }
    }
}