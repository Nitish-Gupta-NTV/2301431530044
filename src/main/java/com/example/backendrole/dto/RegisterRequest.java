package com.example.backendrole.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String name;
    private String mobileNo;
    private String githubUsername;
    private String rollNo;
    private String accessCode;
}
