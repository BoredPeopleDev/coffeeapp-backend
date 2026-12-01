package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.Gerente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface GerenteRepository extends JpaRepository<Gerente, Long> {
    Optional<Gerente> findByUsuarioId(UUID usuarioId);
}
