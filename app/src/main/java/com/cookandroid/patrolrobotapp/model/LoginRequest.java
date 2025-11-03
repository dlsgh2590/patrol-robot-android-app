package com.cookandroid.patrolrobotapp.model;

public class LoginRequest {
    private String employee_number;
    private String username;
    private String password;

    public LoginRequest(String employee_number, String username, String password) {
        this.employee_number = employee_number;
        this.username = username;
        this.password = password;
    }
}