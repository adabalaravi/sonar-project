package com.example;

public class UserService {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    public boolean login(String user, String pass) {
        if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
            return true;
        }
        return false;
    }

    public boolean alwaysTrue() {
        return true;
    }
}