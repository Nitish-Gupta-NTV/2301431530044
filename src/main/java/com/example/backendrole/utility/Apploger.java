package com.example.backendrole.utility;

import com.example.backendrole.services.LoggingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class Apploger {

        private final LoggingService loggingService;
        public void info(
                String email,
                String pkg,
                String message
        ) {
            loggingService.createLog(
                    email,
                    "backend",
                    "info",
                    pkg,
                    message
            );
        }

        public void error(
                String email,
                String pkg,
                String message
        ) {
            loggingService.createLog(
                    email,
                    "backend",
                    "error",
                    pkg,
                    message
            );
        }
    }

