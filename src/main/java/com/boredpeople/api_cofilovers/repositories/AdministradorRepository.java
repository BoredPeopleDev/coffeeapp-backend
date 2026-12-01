package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
    Optional<Administrador> findByUsuarioId(UUID usuarioId);
}
