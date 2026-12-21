package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.Supervisor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SupervisorRepository
        extends JpaRepository<Supervisor, Long> {

    Optional<Supervisor> findByUsuarioIdAndEliminadoEnIsNull(UUID usuarioId);
}