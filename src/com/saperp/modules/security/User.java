package com.saperp.modules.security;

public class User {
    private int id;
    private String username;
    private String passwordHash; // In real app, store hash
    private String role; // ADMIN, USER, MANAGER

    public User(int id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
}
