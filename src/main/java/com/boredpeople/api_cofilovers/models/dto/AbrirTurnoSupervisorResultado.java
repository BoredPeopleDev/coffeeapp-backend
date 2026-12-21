package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record AbrirTurnoSupervisorResultado(

        Boolean exito, String codigo, String mensaje, Long turnoId, Long empleadoId, UUID usuarioEmpleadoId,
        String nombreEmpleado, Long sucursalId, Long supervisorId, OffsetDateTime fechaInicio,
        Integer intentosRestantes, OffsetDateTime bloqueadoHasta

) {
}