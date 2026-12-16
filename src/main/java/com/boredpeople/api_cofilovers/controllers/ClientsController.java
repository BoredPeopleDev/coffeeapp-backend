package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.models.dto.AuthResponse;
import com.boredpeople.api_cofilovers.models.dto.LoginRequest;
import com.boredpeople.api_cofilovers.models.dto.RegisterRequest;
import com.boredpeople.api_cofilovers.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.boredpeople.api_cofilovers.services.ClienteService;
import com.boredpeople.api_cofilovers.models.dto.ClienteMeResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.UUID;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClientsController {

    private final AuthService authService;
    private final ClienteService clienteService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@Valid @RequestBody RegisterRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrarCliente(request));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<ClienteMeResponse> obtenerMiPerfil(@AuthenticationPrincipal Jwt jwt) {
        UUID usuarioId = UUID.fromString(jwt.getSubject());
        ClienteMeResponse response = clienteService.obtenerMiPerfil(usuarioId);
        return ResponseEntity.ok(response);
    }
}
