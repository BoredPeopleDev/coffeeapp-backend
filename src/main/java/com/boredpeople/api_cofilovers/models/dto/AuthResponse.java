package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;

public record AuthResponse(UUID id,
                           String mensaje,
                           String nombre,
                           String correo,
                           String rol,
                           String accessToken,
                           String tokenType,
                           long expiresIn

) {

    @Override
    public String toString() {
        return "AuthResponse[accessToken=REDACTED]";
    }
}
