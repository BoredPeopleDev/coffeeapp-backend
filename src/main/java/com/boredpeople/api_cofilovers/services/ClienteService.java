package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.Clientes;
import com.boredpeople.api_cofilovers.models.Usuario;
import com.boredpeople.api_cofilovers.models.dto.ClienteMeResponse;
import com.boredpeople.api_cofilovers.models.dto.LealtadClientInfoResponse;
import com.boredpeople.api_cofilovers.repositories.ClientesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClientesRepository clientesRepository;

    @Transactional(readOnly = true)
    public ClienteMeResponse obtenerMiPerfil(UUID usuarioId) {

        Clientes cliente = clientesRepository
                .findByUsuarioId(usuarioId)
                .orElseThrow(() -> new BusinessException(
                        HttpStatus.FORBIDDEN,
                        "CLIENT_ACCESS_DENIED",
                        "No tienes acceso a este recurso"
                ));

        Usuario usuario = cliente.getUsuario();

        // Validar el estado actual de la cuenta
        if (usuario == null
                || !"T".equals(usuario.getActivo())
                || usuario.getEliminadoEn() != null
                || usuario.getRol() == null
                || !"T".equals(usuario.getRol().getActivo())
                || !"CLIENTE".equalsIgnoreCase(
                usuario.getRol().getNombre()
        )) {

            throw new BusinessException(
                    HttpStatus.FORBIDDEN,
                    "CLIENT_ACCESS_DENIED",
                    "No tienes acceso a este recurso"
            );
        }

        // Validar el estado actual del perfil
        if (!"T".equals(cliente.getCliActivo())
                || cliente.getCliEliminadoEn() != null) {

            throw new BusinessException(
                    HttpStatus.FORBIDDEN,
                    "CLIENT_ACCESS_DENIED",
                    "No tienes acceso a este recurso"
            );
        }

        // Consultar información de fidelidad en PostgreSQL
        LealtadClientInfoResponse lealtad = clientesRepository
                .findLealtadByClienteId(cliente.getCliId())
                .orElseThrow(() -> new BusinessException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "CLIENT_LOYALTY_UNAVAILABLE",
                        "No fue posible consultar la información de fidelidad"
                ));

        // Construir la respuesta pública
        return new ClienteMeResponse(
                cliente.getCliId(),
                cliente.getCliNombre(),
                cliente.getCliCorreo(),
                lealtad.codigoQr(),
                lealtad.sellosActuales(),
                lealtad.sellosMeta(),
                lealtad.puntosAcumulados()
        );
    }
}