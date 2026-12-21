package com.boredpeople.api_cofilovers.models.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record AbrirTurnoSupervisorResponse(

        UUID id, String mensaje, String nombre, String correo, String rol, String accessToken, String tokenType,
        long expiresIn,

        Long turnoId, Long empleadoId, Long sucursalId, Long supervisorId, OffsetDateTime fechaInicio, String tipoSesion

) {

    @Override
    public String toString() {
        return "AbrirTurnoSupervisorResponse[accessToken=REDACTED]";
    }
}