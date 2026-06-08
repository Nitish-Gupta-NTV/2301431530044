package com.example.backendrole.Repository;

import com.example.backendrole.model.ClientCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientCredentialRepository
        extends JpaRepository<ClientCredential, Long> {

    Optional<ClientCredential> findByEmail(String email);
}
