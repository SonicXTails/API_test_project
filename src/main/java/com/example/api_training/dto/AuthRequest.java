package com.example.api_training.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}