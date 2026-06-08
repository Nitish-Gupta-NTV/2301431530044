package com.example.backendrole.services;

import com.example.backendrole.Repository.ClientCredentialRepository;
import com.example.backendrole.dto.RegisterRequest;
import com.example.backendrole.dto.RegisterResponse;
import com.example.backendrole.model.ClientCredential;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RestTemplate restTemplate;
    private final ClientCredentialRepository repository;

    private static final String REGISTER_URL =
            "http://20.244.56.144/evaluation-service/register";

    public RegisterResponse register(RegisterRequest request) {

        ResponseEntity<RegisterResponse> response =
                restTemplate.postForEntity(
                        REGISTER_URL,
                        request,
                        RegisterResponse.class
                );

        RegisterResponse registerResponse = response.getBody();

        ClientCredential credential =
                ClientCredential.builder()
                        .email(registerResponse.getEmail())
                        .name(registerResponse.getName())
                        .rollNo(registerResponse.getRollNo())
                        .accessCode(registerResponse.getAccessCode())
                        .clientId(registerResponse.getClientID())
                        .clientSecret(registerResponse.getClientSecret())
                        .build();

        repository.save(credential);

        return registerResponse;
    }
}
