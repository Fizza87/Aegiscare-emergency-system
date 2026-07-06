package com.aegiscare.model;

/**
 * User.java
 *
 * Represents a staff member who can log in to AegisCare.
 * Passwords are stored as a simple hash (NOT plain text) using
 * Java's built-in hashCode-based scrambling. This is fine for a
 * university DSA project -- it is not meant to be production-grade security.
 */
public class User {

    private final String fullName;
    private final String username;
    private final String passwordHash;

    public User(String fullName, String username, String password) {
        this.fullName = fullName;
        this.username = username;
        this.passwordHash = hash(password);
    }

    public static String hash(String rawPassword) {
        // Simple, deterministic scrambling so we never keep plain text passwords.
        int h = 17;
        for (char c : rawPassword.toCharArray()) {
            h = 31 * h + c;
        }
        return Integer.toHexString(h);
    }

    public boolean checkPassword(String rawPassword) {
        return this.passwordHash.equals(hash(rawPassword));
    }

    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
}
