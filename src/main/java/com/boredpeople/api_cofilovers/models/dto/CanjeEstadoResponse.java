package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record CanjeEstadoResponse(

        Long canjeId,
        Long recompensaId,
        String nombreRecompensa,
        Integer costoPuntos,
        String estado,
        OffsetDateTime solicitadoEn,
        OffsetDateTime confirmadoEn,
        OffsetDateTime canceladoEn

) {
}