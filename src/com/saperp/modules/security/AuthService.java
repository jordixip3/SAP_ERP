package com.saperp.modules.security;

import com.saperp.core.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    public User login(String username, String password) {
        Connection conn = DatabaseConnection.getInstance().getConnection();
        
        // Fallback to hardcoded if DB is not available
        if (conn == null) {
            if ("admin".equals(username) && "admin123".equals(password)) {
                return new User(1, "Administrator", "ADMIN");
            }
            return null;
        }
        
        // Real DB authentication
        String sql = "SELECT id, username, role FROM users WHERE username = ? AND password_hash = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password); // In production, compare hashed passwords
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                int id = rs.getInt("id");
                String user = rs.getString("username");
                String role = rs.getString("role");
                return new User(id, user, role);
            }
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
        }
        
        return null;
    }
}
