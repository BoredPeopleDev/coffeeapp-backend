package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.Clientes;
import com.boredpeople.api_cofilovers.models.dto.LealtadClientInfoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientesRepository extends JpaRepository<Clientes, UUID> {

    Optional<Clientes> findByUsuarioId(UUID usuarioId);

    //Validar inicio de sesion
    Optional<Clientes> findByCliCorreoAndCliEliminadoEnIsNullAndCliActivo(
            String cliCorreo, String cliActivo);

    //Validar correo
    boolean existsByCliCorreo(String cliCorreo);

    //Regresa informacion para mapearla en el apartado de pefil
    @Query(value = "SELECT * FROM public.getclientinfo(:clienteId)", nativeQuery = true)
    Optional<LealtadClientInfoResponse> findLealtadByClienteId(@Param("clienteId") UUID clienteId);
}
