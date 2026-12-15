package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.services.CanjeNipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/empleados/canjes")
@RequiredArgsConstructor
public class CanjeNipController {
    private final CanjeNipService service;

    @PostMapping("/recompensas")
    public ResponseEntity<List<RecompensaEmpleadoResponse>> recompensas(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ConsultarRecompensasEmpleadoRequest request) {
        var s = validarSesion(jwt);
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(service.recompensas(s.usuarioId(), s.turnoId(), request.codigoQr()));
    }

    @PostMapping("/confirmar-nip")
    public ResponseEntity<CanjeNipResponse> confirmar(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ConfirmarCanjeNipRequest request) {
        var s = validarSesion(jwt);
        var r = service.confirmar(s.usuarioId(), s.turnoId(), request);
        // La transaccion REQUIRES_NEW ya termino antes de decidir el HTTP.
        int status;
        if (Boolean.TRUE.equals(r.exito()) && "OK".equals(r.codigo())) status = 200;
        else if (Boolean.FALSE.equals(r.exito())) status = switch (r.codigo()) {
            case "INVALID_PIN" -> 403;
            case "PIN_BLOCKED" -> 423;
            case "PIN_NOT_CONFIGURED" -> 409;
            default -> 500;
        };
        else status = 500;
        return ResponseEntity.status(status).cacheControl(CacheControl.noStore()).body(r);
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

