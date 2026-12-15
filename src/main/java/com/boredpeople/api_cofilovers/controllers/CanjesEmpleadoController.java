
package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.ConfirmarCanjeRequest;
import com.boredpeople.api_cofilovers.models.dto.ConfirmarCanjeResponse;
import com.boredpeople.api_cofilovers.services.CanjeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/empleados/canjes")
@RequiredArgsConstructor
public class CanjesEmpleadoController {

    private final CanjeService canjeService;

    @PostMapping("/confirmar")
    public ResponseEntity<ConfirmarCanjeResponse> confirmarCanje(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody ConfirmarCanjeRequest request) {

        UUID usuarioId;

        // ==========================================
        // VALIDAR IDENTIDAD DEL USUARIO
        // ==========================================

        try {

            usuarioId = UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException | NullPointerException ex) {

            throw new BusinessException(
                    HttpStatus.UNAUTHORIZED,
                    "INVALID_TOKEN_SUBJECT",
                    "La identidad del usuario no es válida");
        }

        // ==========================================
        // VALIDAR SESION OPERATIVA
        // ==========================================

        if (!"OPERATIVA".equals(jwt.getClaimAsString("tipoSesion"))) {

            throw new BusinessException(
                    HttpStatus.FORBIDDEN,
                    "OPERATIONAL_SESSION_REQUIRED",
                    "Se requiere una sesion operativa");
        }

        // ==========================================
        // VALIDAR IDENTIFICADOR DEL TURNO
        // ==========================================

        Object claim = jwt.getClaims().get("turnoId");

        if (!(claim instanceof Number numero)
                || numero.longValue() <= 0) {

            throw new BusinessException(
                    HttpStatus.UNAUTHORIZED,
                    "INVALID_SHIFT_TOKEN",
                    "El token no contiene un turno valido");
        }

        Long turnoId = numero.longValue();

        // ==========================================
        // CONFIRMAR CANJE
        // ==========================================

        ConfirmarCanjeResponse response = canjeService.confirmarCanje(
                usuarioId,
                turnoId,
                request);

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }
}
