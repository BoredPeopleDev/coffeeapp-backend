package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;

public record TurnoActivoResponse(

        Long turnoId,
        Long empleadoId,
        String nombreEmpleado,
        Long sucursalId,
        String nombreSucursal,
        Long gerenteId,
        OffsetDateTime fechaInicio,
        String estado

) {
}