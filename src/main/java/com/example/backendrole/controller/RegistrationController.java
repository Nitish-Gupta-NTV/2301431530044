package com.example.backendrole.controller;

import com.example.backendrole.dto.RegisterRequest;
import com.example.backendrole.dto.RegisterResponse;
import com.example.backendrole.services.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping
    public RegisterResponse register(
            @RequestBody RegisterRequest request
    ) {
        return registrationService.register(request);
    }
}
