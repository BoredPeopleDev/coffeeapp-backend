package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record CerrarTurnoNipResultado(

        Boolean exito, String codigo, String mensaje, Long turnoId, Long empleadoId, Long sucursalId,
        OffsetDateTime fechaInicio, OffsetDateTime fechaFin, String estado, Integer intentosRestantes,
        OffsetDateTime bloqueadoHasta

) {
}