package com.example.backendrole.services;

import com.example.backendrole.utility.Apploger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final Apploger logger;

    public void createUser() {

        logger.info(
                "nitish@gmail.com",
                "service",
                "User creation started"
        );

        // business logic
    }
}
