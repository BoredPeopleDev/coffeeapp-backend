package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record AbrirTurnoRequest(

        @NotNull(message = "El empleado es obligatorio")
        @Positive(message = "El identificador del empleado no es válido")
        Long empleadoId,

        @NotNull(message = "La sucursal es obligatoria")
        @Positive(message = "El identificador de la sucursal no es válido")
        Long sucursalId,

        @NotBlank(message = "El NIP es obligatorio")
        @Pattern(
                regexp = "^[0-9]{4}$",
                message = "El NIP debe contener exactamente cuatro dígitos"
        )
        String nip

) {

    @Override
    public String toString() {
        return "AbrirTurnoRequest[empleadoId=" + empleadoId
                + ", sucursalId=" + sucursalId
                + ", nip=REDACTED]";
    }
}