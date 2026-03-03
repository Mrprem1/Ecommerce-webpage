package com.example;

public class Login {
    private String username;
    private String password;
    private boolean isLoggedIn;

    // Constructor
    public Login(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLoggedIn = false;
    }

    // Validate credentials
    public boolean validateCredentials(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Login method
    public boolean login(String username, String password) {
        if (validateCredentials(username, password)) {
            this.isLoggedIn = true;
            System.out.println("Login successful! Welcome, " + username);
            return true;
        } else {
            System.out.println("Login failed! Invalid credentials.");
            return false;
        }
    }

    // Logout method
    public void logout() {
        if (isLoggedIn) {
            System.out.println("Logging out user: " + username);
            this.isLoggedIn = false;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }

    // Check if user is logged in
    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
    }
}
