package com.example.billingsystem.Network;

import com.example.billingsystem.Model.User;

public class LoginResponse {
    public boolean success;
    public String message;
    public User user;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }
}