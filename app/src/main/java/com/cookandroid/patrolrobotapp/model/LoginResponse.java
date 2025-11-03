package com.cookandroid.patrolrobotapp.model;

public class LoginResponse {
    private String status;
    private String role;
    private String message;
    private String username;

    public LoginResponse() {}

    public String getStatus() { return status; }
    public String getRole() { return role; }
    public String getMessage() { return message; }
    public String getUsername() { return username; }

    public boolean isSuccess() {
        return "success".equalsIgnoreCase(status);
    }
}