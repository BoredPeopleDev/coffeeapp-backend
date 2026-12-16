package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record CancelarCanjeResponse(

        Long canjeId,
        String estado,
        Integer puntosDisponibles,
        OffsetDateTime canceladoEn

) {
}