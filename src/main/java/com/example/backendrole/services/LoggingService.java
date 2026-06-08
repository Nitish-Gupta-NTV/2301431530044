package com.example.backendrole.services;
import com.example.backendrole.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.backendrole.dto.RegisterRequest;
import com.example.backendrole.dto.RegisterResponse;
import com.example.backendrole.dto.LogRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpHeaders;


@Service
@RequiredArgsConstructor
public class LoggingService {

    private final AuthService authService;
    private final RestTemplate restTemplate;

    private static final String LOG_URL =
            "http://20.244.56.144/evaluation-service/logs";

    public void createLog(
            String email,
            String stack,
            String level,
            String packageName,
            String message
    ) {

        String token =
                authService.generateToken(email);

        LogRequest request = new LogRequest();

        request.setStack(stack);
        request.setLevel(level);
        request.setPackageName(packageName);
        request.setMessage(message);

        HttpHeaders headers =
                new HttpHeaders();

        headers.setBearerAuth(token);
        headers.setContentType(
                MediaType.APPLICATION_JSON
        );

        HttpEntity<LogRequest> entity =
                new HttpEntity<>(request, headers);

        restTemplate.exchange(
                LOG_URL,
                HttpMethod.POST,
                entity,
                String.class
        );
    }
}
