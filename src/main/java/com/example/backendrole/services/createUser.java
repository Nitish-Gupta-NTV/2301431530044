package com.example.backendrole.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.backendrole.utility.Apploger;
@Service
@RequiredArgsConstructor
public class createUser {

    private final Apploger logger;

    public void createUser() {

        logger.info(
                "nitish@gmail.com",
                "service",
                "User creation started"
        );

        // business logic
    }}


