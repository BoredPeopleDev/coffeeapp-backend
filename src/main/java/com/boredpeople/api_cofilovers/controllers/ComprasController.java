package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.*;
import org.springframework.http.CacheControl;
import com.boredpeople.api_cofilovers.services.CompraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/empleados/compras")
@RequiredArgsConstructor
public class ComprasController {

    private final CompraService compraService;

    @PostMapping
    public ResponseEntity<RegistrarCompraResponse> registrarCompra(

            @AuthenticationPrincipal Jwt jwt,

            @Valid @RequestBody RegistrarCompraRequest request) {

        SesionOperativa sesion = validarSesion(jwt);
        return ResponseEntity.status(HttpStatus.CREATED).cacheControl(CacheControl.noStore()).body(compraService.registrarCompra(sesion.usuarioId(), sesion.turnoId(), request));
    }

    @PostMapping("/identificar-cliente")
    public ResponseEntity<IdentificarClienteResponse> identificarCliente(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody IdentificarClienteRequest request) {
        SesionOperativa sesion = validarSesion(jwt);
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(compraService.identificarCliente(sesion.usuarioId(), sesion.turnoId(), request));
    }

    @PostMapping("/validar-ticket")
    public ResponseEntity<ValidarTicketResponse> validarTicket(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ValidarTicketRequest request) {
        SesionOperativa sesion = validarSesion(jwt);
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(compraService.validarTicket(sesion.usuarioId(), sesion.turnoId(), request));
    }

    private record SesionOperativa(UUID usuarioId, Long turnoId) {
    }

    private SesionOperativa validarSesion(Jwt jwt) {
        UUID usuarioId;

        try {

            usuarioId = UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException | NullPointerException ex) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "La identidad del usuario no es válida");
        }

        if (!"OPERATIVA".equals(jwt.getClaimAsString("tipoSesion"))) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "OPERATIONAL_SESSION_REQUIRED", "Se requiere una sesion operativa");
        }

        Object claim = jwt.getClaims().get("turnoId");

        if (!(claim instanceof Integer || claim instanceof Long) || ((Number) claim).longValue() <= 0) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_SHIFT_TOKEN", "El token no contiene un turno valido");
        }

        Long turnoId = ((Number) claim).longValue();

        return new SesionOperativa(usuarioId, turnoId);
    }
}
