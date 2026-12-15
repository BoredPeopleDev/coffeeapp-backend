package com.boredpeople.api_cofilovers.models.dto;

public record EmpleadoSucursalResponse(

        Long empleadoId,
        String nombre,
        Long sucursalId,
        Boolean nipConfigurado,
        Boolean turnoActivo

) {
}