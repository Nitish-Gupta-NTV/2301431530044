package com.example.backendrole.services;

import com.example.backendrole.Repository.ClientCredentialRepository;
import com.example.backendrole.model.ClientCredential;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.backendrole.dto.RegisterResponse;
import com.example.backendrole.dto.RegisterRequest;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ClientCredentialRepository repository;
    private final RestTemplate restTemplate;

    private static final String AUTH_URL =
            "http://20.244.56.144/evaluation-service/auth";

    public String generateToken(String email) {

        ClientCredential credential =
                repository.findByEmail(email)
                        .orElseThrow();

        RegisterResponse request = new RegisterResponse();

        request.setEmail(credential.getEmail());
        request.setName(credential.getName());
        request.setRollNo(credential.getRollNo());
        request.setAccessCode(credential.getAccessCode());
        request.setClientID(credential.getClientId());
        request.setClientSecret(
                credential.getClientSecret()
        );

        ResponseEntity<RegisterResponse> response =
                restTemplate.postForEntity(
                        AUTH_URL,
                        request,
                        RegisterResponse.class
                );

        return response.getBody()
                .getClientSecret();
    }
}
