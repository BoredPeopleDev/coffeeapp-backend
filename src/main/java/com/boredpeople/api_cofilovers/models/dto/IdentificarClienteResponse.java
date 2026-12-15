package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
public record IdentificarClienteResponse(
    UUID clienteId, String nombre, Integer sellosActuales, Integer sellosMeta, Integer puntosAcumulados, Boolean tarjetaCompletada
) {}
