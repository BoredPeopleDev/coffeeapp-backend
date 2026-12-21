package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record AbrirTurnoSupervisorRequest(

        @NotNull(message = "El empleado es obligatorio") @Positive(message = "El identificador del empleado no es válido") Long empleadoId,

        @NotBlank(message = "El NIP es obligatorio") @Pattern(regexp = "^[0-9]{4}$", message = "El NIP debe contener exactamente cuatro dígitos") String nip

) {

    @Override
    public String toString() {
        return "AbrirTurnoSupervisorRequest[empleadoId=" + empleadoId + ", nip=REDACTED]";
    }
}