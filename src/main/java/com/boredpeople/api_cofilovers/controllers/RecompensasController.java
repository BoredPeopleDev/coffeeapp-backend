package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.RecompensaResponse;
import com.boredpeople.api_cofilovers.services.RecompensaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.CacheControl;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clientes/me/recompensas")
@RequiredArgsConstructor
public class RecompensasController {

    private final RecompensaService recompensaService;

    @GetMapping
    public ResponseEntity<List<RecompensaResponse>> obtenerRecompensas(

            @AuthenticationPrincipal Jwt jwt) {

        UUID usuarioId;

        try {

            usuarioId = UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException | NullPointerException ex) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "La identidad del usuario no es válida");
        }

        List<RecompensaResponse> response = recompensaService.obtenerRecompensas(usuarioId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(response);
    }
}