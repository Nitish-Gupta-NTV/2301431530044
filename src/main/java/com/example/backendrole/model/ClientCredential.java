package com.example.backendrole.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "client_credentials")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientCredential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String name;

    private String rollNo;

    private String accessCode;

    private String clientId;

    private String clientSecret;
}
