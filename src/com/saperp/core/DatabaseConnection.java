package com.saperp.core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DatabaseConnection {

    private static DatabaseConnection instance;
    private Connection connection;
    private String url = "jdbc:sqlite:saperp.db";

    private DatabaseConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            this.connection = DriverManager.getConnection(url);
            System.out.println("Database connected successfully to: " + url);
            initializeDatabase();
        } catch (Exception e) {
            System.err.println("DB Connection Warning: " + e.getMessage());
            System.err.println("Running in OFFLINE/SIMULATION mode.");
            // We allow null connection for simulation
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public boolean isConnected() {
        return connection != null;
    }

    private void initializeDatabase() {
        if (connection == null) return;
        
        try {
            Statement stmt = connection.createStatement();
            
            // Read and execute SQL file
            String sqlFile = "init_db.sql";
            StringBuilder sql = new StringBuilder();
            
            try (BufferedReader reader = new BufferedReader(new FileReader(sqlFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    // Skip comments and empty lines
                    if (line.trim().startsWith("--") || line.trim().isEmpty()) {
                        continue;
                    }
                    sql.append(line).append("\n");
                }
            } catch (IOException e) {
                System.err.println("Could not read init_db.sql: " + e.getMessage());
                return;
            }
            
            // Execute each statement
            String[] statements = sql.toString().split(";");
            for (String statement : statements) {
                if (!statement.trim().isEmpty()) {
                    stmt.execute(statement.trim());
                }
            }
            
            System.out.println("Database initialized successfully!");
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
}
