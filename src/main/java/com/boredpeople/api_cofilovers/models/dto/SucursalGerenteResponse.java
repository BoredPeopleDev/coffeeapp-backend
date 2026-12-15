package com.boredpeople.api_cofilovers.models.dto;

public record SucursalGerenteResponse(

        Long sucursalId,

        String nombre,

        String ubicacion,

        Boolean esMatriz,

        String zonaHoraria

) {
}