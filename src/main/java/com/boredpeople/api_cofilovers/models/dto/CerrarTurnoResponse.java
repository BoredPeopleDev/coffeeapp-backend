package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record CerrarTurnoResponse(

        Boolean exito,
        String codigo,
        String mensaje,
        Long turnoId,
        Long empleadoId,
        Long sucursalId,
        OffsetDateTime fechaInicio,
        OffsetDateTime fechaFin,
        String estado

) {
}