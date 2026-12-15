package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ConfirmarCanjeResponse(

        Long canjeId,
        UUID clienteId,
        Long recompensaId,
        String nombreRecompensa,
        Long sucursalId,
        Integer puntosDescontados,
        Integer puntosAcumulados,
        Integer sellosActuales,
        Integer sellosMeta,
        String estado,
        OffsetDateTime confirmadoEn

) {
}