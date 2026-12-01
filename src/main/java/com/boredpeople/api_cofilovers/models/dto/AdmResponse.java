package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;

public record AdmResponse(Long id, UUID usuarioId, String nombre, String correo, String rol) {
}
