package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.*;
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
@RequestMapping("/clientes/me/canjes")
@RequiredArgsConstructor
public class CanjesController {

    private final CanjeService canjeService;


    // ==========================================
    // SOLICITAR CANJE
    // ==========================================

    @PostMapping
    public ResponseEntity<SolicitarCanjeResponse> solicitarCanje(

            @AuthenticationPrincipal Jwt jwt, @Valid @RequestBody SolicitarCanjeRequest request) {

        SolicitarCanjeResponse response = canjeService.solicitarCanje(obtenerUsuarioId(jwt), request);

        return ResponseEntity.status(HttpStatus.CREATED).cacheControl(CacheControl.noStore()).body(response);
    }


    // ==========================================
    // CONSULTAR CANJE PENDIENTE
    // ==========================================

    @GetMapping("/pendiente")
    public ResponseEntity<CanjePendienteResponse> obtenerCanjePendiente(

            @AuthenticationPrincipal Jwt jwt) {

        return canjeService.obtenerCanjePendiente(obtenerUsuarioId(jwt))

                .map(response -> ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(response))

                .orElseGet(() -> ResponseEntity.noContent().cacheControl(CacheControl.noStore()).build());
    }


    // ==========================================
    // CONSULTAR ESTADO INDIVIDUAL
    // ==========================================

    @GetMapping("/{canjeId}")
    public ResponseEntity<CanjeEstadoResponse> obtenerEstadoCanje(

            @AuthenticationPrincipal Jwt jwt, @PathVariable("canjeId") Long canjeId) {

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(canjeService.obtenerEstadoCanje(obtenerUsuarioId(jwt), canjeId));
    }


    // ==========================================
    // RENOVAR CODIGO
    // ==========================================

    @PostMapping("/{canjeId}/codigo")
    public ResponseEntity<RenovarCodigoResponse> renovarCodigo(

            @AuthenticationPrincipal Jwt jwt, @PathVariable("canjeId") Long canjeId) {

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(canjeService.renovarCodigo(obtenerUsuarioId(jwt), canjeId));
    }


    // ==========================================
    // CANCELAR CANJE
    // ==========================================

    @PostMapping("/{canjeId}/cancelar")
    public ResponseEntity<CancelarCanjeResponse> cancelarCanje(

            @AuthenticationPrincipal Jwt jwt, @PathVariable("canjeId") Long canjeId) {

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(canjeService.cancelarCanje(obtenerUsuarioId(jwt), canjeId));
    }


    // ==========================================
    // OBTENER IDENTIDAD DESDE JWT
    // ==========================================

    private UUID obtenerUsuarioId(Jwt jwt) {

        try {

            return UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException | NullPointerException ex) {

            throw new BusinessException(

                    HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "La identidad del usuario no es válida"

            );
        }
    }
}