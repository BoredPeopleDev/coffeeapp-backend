package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EmpleadoRepository extends JpaRepository<Empleados, Long> {
    Optional<Empleados> findByUsuarioId(UUID usuarioId);
}
