package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;

public record ClienteMeResponse(
        UUID clienteId,
        String nombre,
        String correo,
        UUID codigoQr,
        Integer sellosActuales,
        Integer sellosMeta,
        Integer puntosAcumulados) {
}
