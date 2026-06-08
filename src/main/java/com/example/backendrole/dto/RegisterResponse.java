package com.example.backendrole.dto;

import lombok.Data;

@Data
public class RegisterResponse {
    private String email;
    private String name;
    private String rollNo;
    private String accessCode;
    private String clientID;
    private String clientSecret;
}
