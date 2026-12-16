package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record SolicitarCanjeResponse(

        Long canjeId,
        Long recompensaId,
        String nombreRecompensa,
        Integer costoPuntos,
        Integer puntosDisponibles,
        Integer puntosDespuesDelCanje,
        String estado,
        OffsetDateTime solicitadoEn,
        OffsetDateTime codigoExpiraEn,
        String codigoQr

) {

    @Override
    public String toString() {

        return "SolicitarCanjeResponse[canjeId="
                + canjeId
                + ", estado=" + estado
                + ", codigoQr=REDACTED]";
    }
}