package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record CanjePendienteResponse(

        Long canjeId,
        Long recompensaId,
        Long cafeteriaId,
        String cafeteriaNombre,
        String nombreRecompensa,
        Integer costoPuntos,
        Integer puntosDisponibles,
        String estado,
        OffsetDateTime solicitadoEn,
        OffsetDateTime codigoExpiraEn,
        Boolean codigoVigente

) {
}